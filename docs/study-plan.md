# Study plan

Chapter titles are from the Manning liveBook table of contents. Status values: not started, in progress, done.

## Part 1: Introduction to functional programming

| Ch | Title | Status | Key type it builds |
|----|-------|--------|--------------------|
| 1 | What is functional programming? | not started | Pure functions and referential transparency; no new type |
| 2 | Getting started with functional programming in Scala | not started | Higher-order and polymorphic functions: `A => B`, curry, compose |
| 3 | Functional data structures | not started | `List[A]` and `Tree[A]` as algebraic data types |
| 4 | Handling errors without exceptions | not started | `Option[A]`, `Either[E, A]` |
| 5 | Strictness and laziness | not started | `LazyList[A]` |
| 6 | Purely functional state | not started | `State[S, A]` and `Rand[A]` |

## Part 2: Functional design and combinator libraries

| Ch | Title | Status | Key type it builds |
|----|-------|--------|--------------------|
| 7 | Purely functional parallelism | not started | `Par[A]` |
| 8 | Property-based testing | not started | `Gen[A]`, `Prop` |
| 9 | Parser combinators | not started | `Parser[A]` |

## Part 3: Common structures in functional design

| Ch | Title | Status | Key type it builds |
|----|-------|--------|--------------------|
| 10 | Monoids | not started | `Monoid[A]` |
| 11 | Monads | not started | `Functor[F]`, `Monad[F]` |
| 12 | Applicative and traversable functors | not started | `Applicative[F]`, `Traverse[F]` |

## Part 4: Effects and I/O

| Ch | Title | Status | Key type it builds |
|----|-------|--------|--------------------|
| 13 | External effects and I/O | not started | `IO[A]` |
| 14 | Local effects and mutable state | not started | `ST[S, A]` |
| 15 | Stream processing and incremental I/O | not started | `Process[I, O]` |
