package chapter02

object GettingStarted:

  // Exercise 2.1: the nth Fibonacci number (0, 1, 1, 2, 3, 5, ...), tail recursive.
  def fib(n: Int): Int = ???

  // Exercise 2.2: is the array sorted according to the given ordering?
  def isSorted[A](as: Array[A], gt: (A, A) => Boolean): Boolean = ???

  // Exercise 2.3: turn a function of two arguments into a chain of one-argument functions.
  def curry[A, B, C](f: (A, B) => C): A => B => C = ???

  // Exercise 2.4: the inverse of curry.
  def uncurry[A, B, C](f: A => B => C): (A, B) => C = ???

  // Exercise 2.5: feed the output of g into f.
  def compose[A, B, C](f: B => C, g: A => B): A => C = ???
