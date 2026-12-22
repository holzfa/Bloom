package io.holzfa.bloom.parser.builtin

import io.holzfa.bloom.lexer.builtin.tokentypes.SymbolTokenType
import io.holzfa.bloom.entityTree.EntityId
import io.holzfa.bloom.entityTree.EntityList
import io.holzfa.bloom.entityTree.EntityTree
import io.holzfa.bloom.entityTree.EntityTreeBuilder
import io.holzfa.bloom.messages.MessageBag
import io.holzfa.bloom.messages.MessageCollector
import io.holzfa.bloom.TextRange
import io.holzfa.bloom.Vec2
import io.holzfa.bloom.lexer.Token
import kotlin.reflect.KClass

class Parser(bag: MessageBag = MessageBag()) : MessageCollector<TextRange>(bag, "io.holzfa.bloom.parser.builtin.Parser") {
    private val rules = mutableListOf<ParserRule>()

    /** Registers a rule that is used to parse an ASTNode */
    fun registerRule(rule: ParserRule) {
        rules.add(rule)
    }

    /** Parses a pre-lexed file and returns its AST tree */
    fun parse(tokens: List<Token>, filePath: String): EntityTree {
        val reader = ParserReader(tokens, filePath, bag)
        val fileRange = reader.range(Vec2(1, 1), tokens.lastOrNull()?.pos?.endVec ?: Vec2(1, 1))

        with(EntityTreeBuilder(deduplicationEnabled = true)) {
            return if (rules.isEmpty()) {
                doError("No parser rules were registered.", fileRange)
                build(add(ErrorFileData(fileRange)))
            } else {
                val nodes = requestDeclarationsUntil(reader, this) { false }
                build(add(FileData(nodes, fileRange)))
            }
        }
    }

    /** Requests a declaration node to be parsed and returns it if parsing was successful */
    fun requestDeclaration(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        for (rule in rules.filterIsInstance<DeclarationRule>()) {
            reader.save()
            val node = rule.tryDeclaration(reader, builder)
            if (node != null) {
                reader.commit()
                return node
            }
            reader.rollBack()
        }

        return null
    }

    /** Requests a statement node to be parsed and returns it if parsing was successful */
    fun requestStatement(reader: ParserReader, builder: EntityTreeBuilder): EntityId? {
        for (rule in rules.filterIsInstance<StatementRule>()) {
            reader.save()
            val node = rule.tryStatement(reader, builder)
            if (node != null) {
                reader.commit()
                return node
            }
            reader.rollBack()
        }

        return null
    }

    /** Requests an expression node to be parsed by the specified rules and returns it if parsing was successful */
    fun requestExpression(reader: ParserReader, builder: EntityTreeBuilder, allowed: Set<KClass<out ExpressionRule>>): EntityId? {
        return getExpression(reader, builder, rules.filter { allowed.contains(it::class) })
    }

    /** Requests an expression node to be parsed and returns it if parsing was successful */
    fun requestExpression(reader: ParserReader, builder: EntityTreeBuilder): EntityId? = getExpression(reader, builder, rules)

    private fun getExpression(reader: ParserReader, builder: EntityTreeBuilder, rules: List<ParserRule>): EntityId? {
        var saved: EntityId? = null

        for (rule in rules.filterIsInstance<PreExpressionRule>()) {
            reader.save()
            val node = rule.tryExpression(reader, builder)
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
                    val node = rule.tryExpression(reader, saved!!, builder)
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
    fun requestDeclarationsUntil(reader: ParserReader, builder: EntityTreeBuilder, condition: (reader: ParserReader) -> Boolean): EntityList {
        val nodes = mutableListOf<EntityId>()

        while (!reader.isAtEnd && !condition(reader)) {
            val startPos = reader.currentPos
            val match = requestDeclaration(reader, builder)

            if (match == null) {
                val badToken = reader.advance()
                val range = reader.range(badToken.pos)
                doError("Unknown token '$badToken'", range)
            } else {
                if (reader.currentPos == startPos) {
                    val badToken = reader.advance()
                    error("io.holzfa.bloom.parser.builtin.Parser stuck: declaration consumed no tokens ${reader.range(badToken.pos)}")
                } else {
                    nodes.add(match)
                    while (reader.hope(SymbolTokenType.Semicolon) != null) { /* optional separators */ }
                }
            }
        }

        return nodes
    }

    /** Requests statement nodes to be parsed until the condition is true *or* the reader has reached its end */
    fun requestStatementsUntil(reader: ParserReader, builder: EntityTreeBuilder, condition: (reader: ParserReader) -> Boolean): EntityList {
        val nodes = mutableListOf<EntityId>()

        while (!reader.isAtEnd && !condition(reader)) {
            val startPos = reader.currentPos
            val match = requestStatement(reader, builder)

            if (match == null) {
                val badToken = reader.advance()
                val range = reader.range(badToken.pos)
                doError("Unknown token '$badToken'", range)
            } else {
                if (reader.currentPos == startPos) {
                    val position = reader.advance().pos
                    error("io.holzfa.bloom.parser.builtin.Parser stuck: statement consumed no tokens ${reader.range(position)}")
                } else {
                    nodes.add(match)
                }
            }
        }

        return nodes
    }
}