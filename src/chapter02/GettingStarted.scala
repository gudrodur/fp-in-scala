package chapter02

object GettingStarted:

  // Exercise 2.1: the nth Fibonacci number (0, 1, 1, 2, 3, 5, ...), tail recursive.
  def fib(n: Int): Int =
    @annotation.tailrec
    def go(n: Int, prev: Int, curr: Int): Int =
      if n == 0 then prev else go(n - 1, curr, prev + curr)
    go(n, 0, 1)

  // Exercise 2.2: is the array sorted according to the given ordering?
  def isSorted[A](as: Array[A], gt: (A, A) => Boolean): Boolean =
    @annotation.tailrec
    def go(i: Int): Boolean =
      if i >= as.length - 1 then true
      else if gt(as(i), as(i + 1)) then false
      else go(i + 1)
    go(0)

  // Exercise 2.3: turn a function of two arguments into a chain of one-argument functions.
  def curry[A, B, C](f: (A, B) => C): A => B => C =
    a => b => f(a, b)

  // Exercise 2.4: the inverse of curry.
  def uncurry[A, B, C](f: A => B => C): (A, B) => C =
    (a, b) => f(a)(b)

  // Exercise 2.5: feed the output of g into f.
  def compose[A, B, C](f: B => C, g: A => B): A => C =
    a => f(g(a))
