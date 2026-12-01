package builtin.symbols

data class SymbolTable(
    val instances: MutableList<InstanceSymbol> = mutableListOf(),
    val functions: MutableList<FunctionSymbol> = mutableListOf(),
    val operators: MutableList<OperatorSymbol> = mutableListOf(),
    val values: MutableList<ValueSymbol> = mutableListOf(),
    val extensions: MutableList<ExtensionSymbol> = mutableListOf()
)
