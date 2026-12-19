package 백준.Gold.no15482

fun main() {
  val s1 = readLine()!!
  val s1sz = s1.length
  val s2 = readLine()!!
  val s2sz = s2.length

  var dp = IntArray(1 + s2sz)

  repeat(s1sz) { i ->
    val c1 = s1[i]
    var prvBest = 0
    repeat(s2sz) { j ->
      val y = j + 1
      val c2 = s2[j]
      val prv = dp[y]
      dp[y] =
        if (c1 == c2) prvBest + 1
        else maxOf(prv, dp[y - 1])

      prvBest = prv
    }
  }

  print(dp[s2sz])
}
