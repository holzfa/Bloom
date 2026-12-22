package io.holzfa.bloom.debug.parser

import io.holzfa.bloom.parser.builtin.AstView
import io.holzfa.bloom.parser.builtin.AstVisitor
import io.holzfa.bloom.parser.builtin.FileView
import builtin.nodes.*
import builtin.nodes.declarations.*
import builtin.nodes.expressions.*
import builtin.nodes.statements.*
import io.holzfa.bloom.parser.builtin.builtin.nodes.BlockView
import io.holzfa.bloom.parser.builtin.builtin.nodes.types.GenericTypeView
import io.holzfa.bloom.parser.builtin.builtin.nodes.types.LambdaTypeView
import io.holzfa.bloom.parser.builtin.builtin.nodes.types.ScalarTypeView
import io.holzfa.bloom.parser.builtin.builtin.nodes.GenericView
import io.holzfa.bloom.parser.builtin.builtin.nodes.ImplementationView
import io.holzfa.bloom.parser.builtin.builtin.nodes.InstanceConstraintView
import io.holzfa.bloom.parser.builtin.builtin.nodes.MatchMemberView
import io.holzfa.bloom.parser.builtin.builtin.nodes.ParameterView
import io.holzfa.bloom.parser.builtin.builtin.nodes.PropertyAccessorView
import io.holzfa.bloom.parser.builtin.builtin.nodes.TypeConstraintView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.ClassView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.ComplementObjectView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.ConstructorView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.EnumMemberView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.EnumView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.ExtensionsView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.FunctionView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.ImportView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.ModuleView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.ObjectView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.PropertyView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.StructView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.TraitView
import io.holzfa.bloom.parser.builtin.builtin.nodes.declarations.VariableDeclarationView
import io.holzfa.bloom.parser.builtin.builtin.nodes.expressions.ArrayLiteralView
import io.holzfa.bloom.parser.builtin.builtin.nodes.expressions.BinaryView
import io.holzfa.bloom.parser.builtin.builtin.nodes.expressions.CallView
import io.holzfa.bloom.parser.builtin.builtin.nodes.expressions.IdentifierView
import io.holzfa.bloom.parser.builtin.builtin.nodes.expressions.IfView
import io.holzfa.bloom.parser.builtin.builtin.nodes.expressions.IndexView
import io.holzfa.bloom.parser.builtin.builtin.nodes.expressions.LiteralView
import io.holzfa.bloom.parser.builtin.builtin.nodes.expressions.MatchView
import io.holzfa.bloom.parser.builtin.builtin.nodes.expressions.MemberAccessView
import io.holzfa.bloom.parser.builtin.builtin.nodes.expressions.RangeView
import io.holzfa.bloom.parser.builtin.builtin.nodes.expressions.UnaryView
import io.holzfa.bloom.parser.builtin.builtin.nodes.statements.AssignmentView
import io.holzfa.bloom.parser.builtin.builtin.nodes.statements.ExpressionStatementView
import io.holzfa.bloom.parser.builtin.builtin.nodes.statements.ForView
import io.holzfa.bloom.parser.builtin.builtin.nodes.statements.ReturnView
import io.holzfa.bloom.parser.builtin.builtin.nodes.statements.VariableStatementView
import io.holzfa.bloom.parser.builtin.builtin.nodes.statements.WhileView

/** `fields` is what the hover shows, `children` are the nested nodes that are walked */
class NodeInfo(val fields: List<Pair<String, String>>, val children: List<AstView<*>>)

private class InfoBuilder {
    val fields = ArrayList<Pair<String, String>>()
    val children = ArrayList<AstView<*>>()

    fun value(name: String, value: Any?) {
        fields.add(name to (value?.toString() ?: "null"))
    }

    fun node(name: String, node: AstView<*>?) {
        if (node != null) children.add(node)
        fields.add(name to describe(node))
    }

    fun nodes(name: String, nodes: List<AstView<*>>?) {
        if (nodes != null) children.addAll(nodes)
        fields.add(name to when {
            nodes == null -> "null"
            nodes.isEmpty() -> "[]"
            else -> nodes.joinToString("\n") { describe(it) }
        })
    }

    private fun describe(node: AstView<*>?): String =
        if (node == null) "null" else "${node::class.simpleName} ${node.pos}"
}

private fun info(block: InfoBuilder.() -> Unit): NodeInfo {
    val builder = InfoBuilder()
    builder.block()
    return NodeInfo(builder.fields, builder.children)
}

object NodeInspector : AstVisitor<NodeInfo>("Debug UI") {
    init {
        register<FileView> { info { nodes("declarations", it.declarations) } }

        register<BlockView> { info { nodes("statements", it.statements) } }
        register<GenericView> {
            info {
                value("name", it.name)
                for (constraint in it.constraints) {
                    when (constraint) {
                        is TypeConstraintView -> node("constraint", constraint.type)
                        is InstanceConstraintView -> value("constraint", constraint.instanceType)
                        else -> value("constraint", constraint)
                    }
                }
            }
        }
        register<ImplementationView> {
            info {
                value("type", it.type)
                nodes("parameters", it.parameters)
            }
        }
        register<ParameterView> {
            info {
                value("kind", it.kind)
                value("name", it.name)
                node("type", it.type)
            }
        }
        register<PropertyAccessorView> { info { node("body", it.body) } }

        register<ModuleView> {
            info {
                value("path", it.path)
                nodes("declarations", it.declarations)
            }
        }
        register<ImportView> {
            info {
                value("path", it.path)
                value("selection", it.selection)
            }
        }
        register<StructView> {
            info {
                value("modifiers", it.modifiers)
                value("name", it.name)
                nodes("generics", it.generics)
                nodes("parameters", it.parameters)
                nodes("bases", it.bases)
                nodes("declarations", it.declarations)
            }
        }
        register<ClassView> {
            info {
                value("modifiers", it.modifiers)
                value("name", it.name)
                nodes("generics", it.generics)
                nodes("parameters", it.parameters)
                nodes("bases", it.bases)
                nodes("declarations", it.declarations)
            }
        }
        register<TraitView> {
            info {
                value("modifiers", it.modifiers)
                value("name", it.name)
                nodes("generics", it.generics)
                nodes("parameters", it.parameters)
                nodes("bases", it.bases)
                nodes("declarations", it.declarations)
            }
        }
        register<ObjectView> {
            info {
                value("modifiers", it.modifiers)
                value("name", it.name)
                nodes("bases", it.bases)
                nodes("declarations", it.declarations)
            }
        }
        register<ComplementObjectView> { info { nodes("declarations", it.declarations) } }
        register<ExtensionsView> {
            info {
                node("targetType", it.targetType)
                nodes("declarations", it.declarations)
            }
        }
        register<EnumView> {
            info {
                value("modifiers", it.modifiers)
                value("name", it.name)
                nodes("parameters", it.parameters)
                node("base", it.base)
                nodes("members", it.members)
            }
        }
        register<EnumMemberView> {
            info {
                value("name", it.name)
                nodes("values", it.values)
                node("initializer", it.initializer)
            }
        }
        register<FunctionView> {
            info {
                value("modifiers", it.modifiers)
                value("name", it.name)
                nodes("generics", it.generics)
                nodes("parameters", it.parameters)
                node("returnType", it.returnType)
                node("body", it.body)
            }
        }
        register<ConstructorView> {
            info {
                value("modifiers", it.modifiers)
                nodes("parameters", it.parameters)
                node("body", it.body)
            }
        }
        register<PropertyView> {
            info {
                value("modifiers", it.modifiers)
                value("name", it.name)
                node("type", it.type)
                node("getter", it.getter)
                node("setter", it.setter)
                node("initializer", it.initializer)
            }
        }
        register<VariableDeclarationView> {
            info {
                value("modifiers", it.modifiers)
                value("kind", it.kind)
                value("name", it.name)
                node("type", it.type)
                node("initializer", it.initializer)
            }
        }

        register<AssignmentView> {
            info {
                node("location", it.location)
                value("mod", it.mod)
                node("value", it.value)
            }
        }
        register<ExpressionStatementView> { info { node("expr", it.expr) } }
        register<ForView> {
            info {
                value("itemName", it.itemName)
                node("collection", it.collection)
                node("body", it.body)
            }
        }
        register<ReturnView> { info { node("value", it.value) } }
        register<VariableStatementView> {
            info {
                value("mod", it.mod)
                value("name", it.name)
                node("type", it.type)
                node("initialValue", it.initialValue)
            }
        }
        register<WhileView> {
            info {
                node("condition", it.condition)
                node("body", it.body)
            }
        }

        register<ArrayLiteralView> { info { nodes("elements", it.elements) } }
        register<CallView> {
            info {
                node("callee", it.callee)
                value("generics", it.generics)
                nodes("parameters", it.parameters)
                node("body", it.body)
            }
        }
        register<IdentifierView> {
            info {
                value("identifier", it.identifier)
            }
        }
        register<BinaryView> {
            info {
                value("operator", it.operator)
            }
        }
        register<UnaryView> {
            info {
                value("operator", it.operator)
            }
        }
        register<IfView> {
            info {
                node("condition", it.condition)
                node("thenBranch", it.thenBranch)
                node("elseBranch", it.elseBranch)
            }
        }
        register<IndexView> {
            info {
                node("callee", it.callee)
                node("index", it.index)
            }
        }
        register<LiteralView> {
            info {
                value("type", it.type)
                value("text", it.textRepresentation)
            }
        }
        register<MatchView> {
            info {
                node("target", it.target)
                nodes("members", it.members)
                node("default", it.default)
            }
        }
        register<MatchMemberView> {
            info {
                node("pattern", it.pattern)
                node("body", it.body)
            }
        }
        register<MemberAccessView> {
            info {
                node("parent", it.parent)
                node("child", it.child)
            }
        }
        register<UnaryView> { info { value("operator", it.operator) } }
        register<RangeView> {
            info {
                node("from", it.from)
                node("to", it.to)
            }
        }

        register<ScalarTypeView> {
            info {
                value("name", it.name)
                value("isNullable", it.isNullable)
            }
        }
        register<GenericTypeView> {
            info {
                value("name", it.name)
                nodes("genericTypes", it.genericTypes)
                value("isNullable", it.isNullable)
            }
        }
        register<LambdaTypeView> {
            info {
                nodes("parameters", it.parameters)
                node("returnType", it.returnType)
                value("isNullable", it.isNullable)
            }
        }
    }

    override fun handleDefault(node: AstView<*>): NodeInfo = info { value("note", "no inspector registered") }
}