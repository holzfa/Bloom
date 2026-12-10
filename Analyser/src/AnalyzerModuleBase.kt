import entityTree.EntityTree

abstract class AnalyzerModuleBase(bag: MessageBag, name: String): MessageCollector<TextRange>(bag, name)