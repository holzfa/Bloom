package io.holzfa.bloom.analyser

import io.holzfa.bloom.messages.MessageBag
import io.holzfa.bloom.messages.MessageCollector
import io.holzfa.bloom.TextRange

abstract class AnalyzerModuleBase(bag: MessageBag, name: String): MessageCollector<TextRange>(bag, name)