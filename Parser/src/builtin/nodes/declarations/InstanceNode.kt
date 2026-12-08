package builtin.nodes.declarations

import builtin.nodes.DeclarationNode

interface InstanceNode: DeclarationNode {
    val declarations: List<DeclarationNode>?
}