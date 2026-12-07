package builtin.nodes.declarations

import DeclarationNode

interface InstanceNode: DeclarationNode {
    val declarations: List<DeclarationNode>?
}