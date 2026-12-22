package io.holzfa.bloom.parser.builtin.builtin.rules

import io.holzfa.bloom.parser.builtin.Parser
import io.holzfa.bloom.parser.builtin.ParserRule
import io.holzfa.bloom.parser.builtin.builtin.rules.declarations.ClassRule
import io.holzfa.bloom.parser.builtin.builtin.rules.declarations.ComplementObjectRule
import io.holzfa.bloom.parser.builtin.builtin.rules.declarations.ConstructorRule
import io.holzfa.bloom.parser.builtin.builtin.rules.declarations.EnumRule
import io.holzfa.bloom.parser.builtin.builtin.rules.declarations.ExtensionsRule
import io.holzfa.bloom.parser.builtin.builtin.rules.declarations.FunctionRule
import io.holzfa.bloom.parser.builtin.builtin.rules.declarations.ImportRule
import io.holzfa.bloom.parser.builtin.builtin.rules.declarations.ModuleRule
import io.holzfa.bloom.parser.builtin.builtin.rules.declarations.ObjectRule
import io.holzfa.bloom.parser.builtin.builtin.rules.declarations.PropertyRule
import io.holzfa.bloom.parser.builtin.builtin.rules.declarations.StructRule
import io.holzfa.bloom.parser.builtin.builtin.rules.declarations.TraitRule
import io.holzfa.bloom.parser.builtin.builtin.rules.declarations.VariableDeclarationRule
import io.holzfa.bloom.parser.builtin.builtin.rules.expressions.ArrayLiteralRule
import io.holzfa.bloom.parser.builtin.builtin.rules.expressions.BinaryRule
import io.holzfa.bloom.parser.builtin.builtin.rules.expressions.BoxedRule
import io.holzfa.bloom.parser.builtin.builtin.rules.expressions.CallRule
import io.holzfa.bloom.parser.builtin.builtin.rules.expressions.IdentifierRule
import io.holzfa.bloom.parser.builtin.builtin.rules.expressions.IfRule
import io.holzfa.bloom.parser.builtin.builtin.rules.expressions.IndexRule
import io.holzfa.bloom.parser.builtin.builtin.rules.expressions.LiteralRule
import io.holzfa.bloom.parser.builtin.builtin.rules.expressions.MatchRule
import io.holzfa.bloom.parser.builtin.builtin.rules.expressions.MemberAccessRule
import io.holzfa.bloom.parser.builtin.builtin.rules.expressions.PostfixUnaryRule
import io.holzfa.bloom.parser.builtin.builtin.rules.expressions.RangeRule
import io.holzfa.bloom.parser.builtin.builtin.rules.expressions.UnaryRule
import io.holzfa.bloom.parser.builtin.builtin.rules.statements.AssignmentRule
import io.holzfa.bloom.parser.builtin.builtin.rules.statements.ExpressionStatementRule
import io.holzfa.bloom.parser.builtin.builtin.rules.statements.ForRule
import io.holzfa.bloom.parser.builtin.builtin.rules.statements.ReturnRule
import io.holzfa.bloom.parser.builtin.builtin.rules.statements.VariableStatementRule
import io.holzfa.bloom.parser.builtin.builtin.rules.statements.WhileRule

object VuraParserHandler {
    fun register(lexer: Parser) {
        for (rule in rules(lexer)) {
            lexer.registerRule(rule)
        }
    }

    val rules: (parser: Parser) -> List<ParserRule> = {
        listOf(
            /* DECLARATIONS */
            ImportRule(it),
            ModuleRule(it),
            StructRule(it),
            ClassRule(it),
            ObjectRule(it),
            TraitRule(it),
            ComplementObjectRule(it),
            EnumRule(it),
            ExtensionsRule(it),
            FunctionRule(it),
            PropertyRule(it),
            VariableDeclarationRule(it),

            // The last choice as it would otherwise catch on any identifier
            ConstructorRule(it),

            /* STATEMENTS */
            VariableStatementRule(it),
            AssignmentRule(it),
            ForRule(it),
            WhileRule(it),
            ReturnRule(it),
            ExpressionStatementRule(it),

            /* EXPRESSIONS */
            MemberAccessRule(it),
            LiteralRule(it),
            ReturnRule(it),
            IfRule(it),
            MatchRule(it),
            PostfixUnaryRule(it),
            ArrayLiteralRule(it),
            IndexRule(it),
            RangeRule(it),
            CallRule(it),
            BinaryRule(it),
            UnaryRule(it),
            PostfixUnaryRule(it),
            IdentifierRule(it),
            BoxedRule(it)
        )
    }
}