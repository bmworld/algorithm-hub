package util

class BinSearcher(private val a: IntArray) {

  private val NOT_FOUND = -1

  fun bs(x: Int, s: Int = 0, e: Int = a.lastIndex): Int {
    var l = s
    var r = e
    while (l <= r) {
      val m = (l + r) ushr 1
      val mx = a[m]
      when {
        mx < x -> l = m + 1
        mx > x -> r = m - 1
        else -> return m
      }
    }
    return NOT_FOUND
  }

  fun lb(x: Int, s: Int = 0, e: Int = a.lastIndex): Int {
    var l = s
    var r = e + 1
    while (l < r) {
      val m = (l + r) ushr 1
      if (a[m] < x) l = m + 1
      else r = m
    }
    return l
  }

  fun ub(x: Int, s: Int = 0, e: Int = a.lastIndex): Int {
    var l = s
    var r = e + 1
    while (l < r) {
      val m = (l + r) ushr 1
      if (a[m] <= x) l = m + 1
      else r = m
    }
    return l
  }

  fun cnt(x: Int, s: Int = 0, e: Int = a.lastIndex): Int =
    ub(x, s, e) - lb(x, s, e)
}
