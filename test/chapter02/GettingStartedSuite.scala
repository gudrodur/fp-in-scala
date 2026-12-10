package chapter02

import GettingStarted.*

class GettingStartedSuite extends munit.FunSuite:

  test("fib: first terms") {
    assertEquals((0 to 10).map(fib).toList, List(0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55))
  }

  test("fib: large n runs in constant stack") {
    assertEquals(fib(46), 1836311903)
  }

  test("isSorted: empty and single element arrays are sorted") {
    assert(isSorted(Array.empty[Int], _ > _))
    assert(isSorted(Array(1), _ > _))
  }

  test("isSorted: ascending ints") {
    assert(isSorted(Array(1, 2, 2, 5), _ > _))
    assert(!isSorted(Array(1, 3, 2), _ > _))
  }

  test("isSorted: respects the given ordering") {
    assert(isSorted(Array("c", "b", "a"), _ < _))
    assert(!isSorted(Array("a", "b"), _ < _))
  }

  test("curry: applies one argument at a time") {
    val add = curry[Int, Int, Int](_ + _)
    assertEquals(add(2)(3), 5)
    val addTwo = add(2)
    assertEquals(addTwo(10), 12)
  }

  test("uncurry: undoes curry") {
    val add = uncurry[Int, Int, Int](a => b => a + b)
    assertEquals(add(2, 3), 5)
    assertEquals(uncurry(curry[Int, String, String]((n, s) => s * n))(3, "ab"), "ababab")
  }

  test("compose: runs g first, then f") {
    val f = compose[Int, Int, String](_.toString, _ + 1)
    assertEquals(f(41), "42")
    val toLen = compose[String, Int, Int](_ * 2, _.length)
    assertEquals(toLen("abc"), 6)
  }
