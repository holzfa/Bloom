import builtin.nodes.DeclarationNode
import builtin.nodes.ErrorFile
import builtin.nodes.ExpressionNode
import builtin.nodes.FileNode
import builtin.nodes.StatementNode
import builtin.tokentypes.SymbolTokenType
import entityTree.EntityTree
import kotlin.reflect.KClass

class Parser(bag: MessageBag = MessageBag()) : MessageCollector<TextRange>(bag, "Parser") {
    private val rules = mutableListOf<ParserRule>()
    private val tree: EntityTree = EntityTree()

    /** Registers a rule that is used to parse an ASTNode */
    fun registerRule(rule: ParserRule) {
        rules.add(rule)
    }

    /** Parses a pre-lexed file and returns its AST tree */
    fun parse(tokens: List<Token>, filePath: String): EntityTree {
        val reader = ParserReader(tokens, filePath, bag)
        val fileRange = reader.range(Vec2(1,1), tokens.lastOrNull()?.pos?.endVec ?: Vec2(1,1))

        with(tree) {
            if (rules.isEmpty()) {
                doError("No parser rules were registered.", fileRange)
                submitRoot(ErrorFile(fileRange, uniqueId()))
            } else {
                val nodes = requestDeclarationsUntil(reader) { false }
                submitRoot(FileNode(nodes, fileRange, uniqueId()))
            }

            return this
        }
    }

    /** Requests a declaration node to be parsed and returns it if parsing was successful */
    fun requestDeclaration(reader: ParserReader): DeclarationNode? {
        for (rule in rules.filterIsInstance<DeclarationRule>()) {
            reader.save()
            val node = rule.tryDeclaration(reader, tree)
            if (node != null) {
                reader.commit()
                return node
            }
            reader.rollBack()
        }

        return null
    }

    /** Requests a statement node to be parsed and returns it if parsing was successful */
    fun requestStatement(reader: ParserReader): StatementNode? {
        for (rule in rules.filterIsInstance<StatementRule>()) {
            reader.save()
            val node = rule.tryStatement(reader, tree)
            if (node != null) {
                reader.commit()
                return node
            }
            reader.rollBack()
        }

        return null
    }

    /** Requests an expression node to be parsed by the specified rules and returns it if parsing was successful */
    fun requestExpression(reader: ParserReader, allowed: Set<KClass<out ExpressionRule>>): ExpressionNode? {
        return getExpression(reader, rules.filter { allowed.contains(it::class) })
    }

    /** Requests an expression node to be parsed and returns it if parsing was successful */
    fun requestExpression(reader: ParserReader): ExpressionNode? = getExpression(reader, rules)

    private fun getExpression(reader: ParserReader, rules: List<ParserRule>): ExpressionNode? {
        var saved: ExpressionNode? = null

        for (rule in rules.filterIsInstance<PreExpressionRule>()) {
            reader.save()
            val node = rule.tryExpression(reader, tree)
            if (node != null) {
                reader.commit()
                saved = node
                break
            }
            reader.rollBack()
        }

        if (saved != null) {
            var bound = true
            while (bound) {
                bound = false
                for (rule in rules.filterIsInstance<PostExpressionRule>()) {
                    reader.save()
                    val node = rule.tryExpression(reader, saved!!, tree)
                    if (node != null) {
                        reader.commit()
                        saved = node
                        bound = true
                        break
                    }
                    reader.rollBack()
                }

            }
        }

        return saved
    }

    /** Requests declaration nodes to be parsed until the condition is true *or* the reader has reached its end */
    fun requestDeclarationsUntil(reader: ParserReader, condition: (reader: ParserReader) -> Boolean): List<DeclarationNode> {
        val nodes = mutableListOf<DeclarationNode>()

        while (!reader.isAtEnd && !condition(reader)) {
            val startPos = reader.currentPos
            val match = requestDeclaration(reader)

            if (match == null) {
                val badToken = reader.advance()
                val range = reader.range(badToken.pos)
                doError("Unknown token '$badToken'", range)
            } else {
                if (reader.currentPos == startPos) {
                    val badToken = reader.advance()
                    error("Parser stuck: declaration consumed no tokens ${reader.range(badToken.pos)}")
                } else {
                    nodes.add(match)
                    while (reader.hope(SymbolTokenType.Semicolon) != null) { /* optional separators */ }
                }
            }
        }

        return nodes
    }

    /** Requests statement nodes to be parsed until the condition is true *or* the reader has reached its end */
    fun requestStatementsUntil(reader: ParserReader, condition: (reader: ParserReader) -> Boolean): List<StatementNode> {
        val nodes = mutableListOf<StatementNode>()

        while (!reader.isAtEnd && !condition(reader)) {
            val startPos = reader.currentPos
            val match = requestStatement(reader)

            if (match == null) {
                val badToken = reader.advance()
                val range = reader.range(badToken.pos)
                doError("Unknown token '$badToken'", range)
            } else {
                if (reader.currentPos == startPos) {
                    val position = reader.advance().pos
                    error("Parser stuck: statement consumed no tokens ${reader.range(position)}")
                } else {
                    nodes.add(match)
                }
            }
        }

        return nodes
    }
}