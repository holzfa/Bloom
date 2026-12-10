package parser

import builtin.nodes.AstView
import AstVisitor
import builtin.nodes.*
import builtin.nodes.InstanceConstraintData
import builtin.nodes.TypeConstraintData
import builtin.nodes.declarations.*
import builtin.nodes.expressions.*
import builtin.nodes.statements.*
import builtin.nodes.types.GenericTypeView
import builtin.nodes.types.LambdaTypeView
import builtin.nodes.types.ScalarTypeView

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
        register<VariableView> {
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