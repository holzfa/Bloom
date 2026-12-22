package io.holzfa.bloom.io.holzfa.bloom.cli

import io.holzfa.clui.parser.Application
import io.holzfa.clui.parser.Option
import io.holzfa.clui.parser.annotations.App
import io.holzfa.clui.parser.annotations.Metadata

@App("Bloom", "bloom", "0.1.4", showHeader = true, showVersion = true)
object Bloom: Application() {
    @Metadata("Shows this help message.")
    val help by Option.Value("--help; -h")

    @Metadata("Compiles the specified files/projects.")
    val compile by Option.Values("--compile; -c")
}