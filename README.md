# fp-in-scala

Exercise solutions and notes from working through *Functional Programming in Scala*, second edition.

## The book

- **Title:** Functional Programming in Scala, Second Edition (Scala 3)
- **Authors:** Michael Pilquist, Rúnar Bjarnason, Paul Chiusano
- **Publisher:** Manning, 2023, ISBN 9781617299582
- **Book page:** <https://www.manning.com/books/functional-programming-in-scala-second-edition>
- **Companion repo:** <https://github.com/fpinscala/fpinscala>, branch [`second-edition`](https://github.com/fpinscala/fpinscala/tree/second-edition) (exercise stubs, hints and answers; its README says to pick the branch that matches your edition)

## Why this repo exists

Boris Cherny, creator of Claude Code, has called this the technical book that most changed him as an engineer, because it teaches you to think in types: the type signature matters more than the code. This is a secondhand quote from a Ryan Peterman clip; no primary source was found. Rúnar Bjarnason, one of the authors, is Icelandic.

## Layout

- `project.scala`: Scala and munit versions, the JVM.
- `src/chapterNN/`: the exercises for one chapter.
- `test/chapterNN/`: the munit suites for that chapter.
- `docs/study-plan.md`: every chapter, its status and the key type it builds.

## How to run

Install [scala-cli](https://scala-cli.virtuslab.org). The JVM is pinned to 21 in `project.scala`, and scala-cli downloads it if needed.

```sh
# compile everything
scala-cli compile .

# test all chapters
scala-cli test .

# test one chapter (package chapter02)
scala-cli test . --test-only 'chapter02.*'
```

## How to work

For each exercise:

1. Write the type signature first, with the body as `???`. Read it and ask what the signature allows.
2. Write a failing test in `test/chapterNN/` and run it to see it fail.
3. Write the body until the test passes.
