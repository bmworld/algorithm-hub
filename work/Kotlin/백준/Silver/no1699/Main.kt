package 백준.Silver.no1699

fun main() {
  val N = readln().toInt()
  val cnter = IntArray(N + 1)

  var b = 1
  var s = 1
  l@ while (s <= N) {
    val ns = (b + 1) * (b + 1)
    for (x in s until ns) {
      var cnt = x
      for (b2 in b downTo 1) {
        val nxt = 1 + cnter[x - b2 * b2]
        if (nxt < cnt) cnt = nxt
        if (cnt <= 2) break
      }

      cnter[x] = cnt
      if (x == N) break@l
    }

    b++
    s = ns
  }

  print(cnter[N])
}

/**
[IN]
42
[OUT]
3

[IN]
88
[OUT]
3
 */

//      println("[$x] base = $b")
