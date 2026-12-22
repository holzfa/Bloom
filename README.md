<p align="center">
  <a href="https://github.com/holzfa/Vura-Docs">
    <img src="https://raw.githubusercontent.com/holzfa/Vura-Docs/refs/heads/main/assets/vura.svg" alt="Vura logo" height="120">
  </a>
</p>
<h1 align="center">Bloom</h1>

<p align="center">
  <a href="https://kotlinlang.org"><img src="https://img.shields.io/badge/Kotlin-7F52FF?logo=kotlin&logoColor=white" alt="Kotlin"></a>
  <a href="https://openjdk.org"><img src="https://img.shields.io/badge/JDK-25-orange?logo=openjdk&logoColor=white" alt="JDK 25"></a>
  <a href="https://www.jetbrains.com/compose-multiplatform/"><img src="https://img.shields.io/badge/Compose-Desktop-4285F4?logo=jetpackcompose&logoColor=white" alt="Compose Desktop"></a>
  <a href="https://github.com/users/holzfa/projects/1"><img src="https://img.shields.io/badge/status-WIP-yellow" alt="Status: WIP"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-Unlicense-green" alt="Unlicense"></a>
</p>

---

Bloom is a compiler front end for **Vura**, a statically typed language with a compact, expression-oriented syntax. It currently covers lexing and parsing source files (`.vu`) into an AST, and ships with a desktop debugger for inspecting the result.

```
module Vura.Tests
 
struct Pair<A, B>(val first: A, val second: B)
 
fun calculate(a: Int, b: Int) -> Int {
    a + b
}
 
fun first() -> T :> items[0]
```

## Language at a glance

- **Declarations:** `module`, `import` / `from ... import`, `struct`, `class`, `object`, `trait`, `enum`, `extensions`, `fun`, `prop`, `val` / `var` / `const`, `constructor`
- **Modifiers:** `public`, `internal`, `protected`, `private`, `abstract`, `open`, `impl`, `weak`, `extern`
- **Expressions:** `if`, `match`, ranges (`0..10`), indexing, calls with generics and trailing lambdas, `#` (number of), array literals
- **Blocks:** braced, or `:>` for a single-expression body
- **Operator functions:** `fun +(other: Complex) -> Complex`
- **Extensions and properties:** `fun Container<Int>.sum()`, `prop Container<Int>.total: Int`
- **Comments:** `//` and `/* */`; documentation comments are written `/*/ ... /*/`
  A larger sample that exercises most of the syntax is in [`Cli/src/io/holzfa/bloom/cli/test.vu`](Cli/src/io/holzfa/bloom/cli/test.vu).

## Project layout

| Module   | Type | Purpose |
|----------|------|---------|
| `Util`   | lib  | Shared types: text positions and ranges, messages, rollback support |
| `Lexer`  | lib  | Rule-based tokenizer and the Vura token rules |
| `Parser` | lib  | Rule-based parser, AST nodes and the Vura parser rules |
| `Debug`  | app  | Compose Desktop AST debugger |
| `Cli`    | app  | Command line entry point that parses a file and prints its declarations |

Dependencies: `Lexer` -> `Util`, `Parser` -> `Util`, `Lexer`, and both apps use all three libraries.

## Building

The project uses the JetBrains Kotlin build tool (`project.yaml` and per-module `module.yaml`). `Debug` requires JDK 25.

Open the repository in IntelliJ IDEA and run the `main` function of the app you want:

- `Debug/src/io/holzfa/bloom/debug/main.kt`
- `Cli/src/io/holzfa/bloom/cli/main.kt`
  `Cli` currently reads a hard-coded path to `test.vu`; adjust it in `Cli/src/io/holzfa/bloom/cli/main.kt` before running.

## Debugger

The debugger opens `.vu` files in an editor with syntax highlighting and code folding, then runs the lexer and parser and overlays the result on the source.

- Hover a token to see the innermost AST node with its fields and parent chain
- Nodes are tinted by category: declaration, statement, expression, type
- Errors are highlighted in the editor and listed in the message panel; click one to jump to it
- Node tints and node info on hover can be switched off in the `⚙` menu at the top right of the editor
  
| Shortcut     | Action      |
|--------------|-------------|
| `Ctrl+O`     | Open file   |
| `Ctrl+S`     | Save        |
| `Ctrl+Shift+S` | Save as   |
| `Ctrl+Enter` | Load        |

### Addons

Addons extend the debugger. Up to two can be open in side panels next to the editor, chosen with the `Left` and `Right` selectors in the toolbar. `Symbols` shows the symbol table of the last load as a tree, `AST` provides the editor overlays.

To add one, implement `Addon` in `Debug/src/io/holzfa/bloom/debug/addons` and add it to `Addons.all`.

### Session

Open panels, overlay settings, the opened file and unsaved text are restored on the next start. If the file changed on disk in the meantime, you are asked whether to keep the unsaved text.

The session is stored in `%APPDATA%\bloom-debug` on Windows, otherwise in `$XDG_CONFIG_HOME/bloom-debug` or `~/.config/bloom-debug`.

## Architecture

Both stages share a `MessageBag` that collects info, warning and error messages, so a run keeps going after the first problem.

- **Lexer:** an ordered list of `LexerRule`s; the first rule that matches at the cursor produces the token. Unknown characters become `Unknown` tokens plus an error.
- **Parser:** ordered `DeclarationRule`, `StatementRule` and expression rules. Expressions are split into pre rules (start an expression) and post rules (extend one, e.g. calls, indexing, member access, ranges). The reader supports `save` / `rollBack` / `commit` for backtracking.
- **Vura rules:** registered through `VuraLexerHandler` and `VuraParserHandler`, which keeps the engines independent of the language definition.

## License

This project is licensed under the [Unlicense](LICENSE), you may use this code in any way you want.
