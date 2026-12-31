package 백준.Gold.no11049

import java.io.BufferedInputStream

const val IBS = 1 shl 12
val I = BufferedInputStream(System.`in`)
val IB = ByteArray(IBS)
var Ii = 0
var Il = 0
const val EOF = -1

fun r(): Byte {
  if (Ii == Il) {
    Il = I.read(IB, 0, IBS)
    if (Il == EOF) IB[0] = EOF.toByte()
    Ii = 0
  }
  return IB[Ii++]
}

var b: Byte = 0
val NUM = 48..57
fun i(): Int {
  var x = 0
  while (r().also { b = it } in NUM) x = x * 10 + b - 48
  return x
}

fun main() {
  val N = i()
  val a = IntArray(1 + N)
  val dp = IntArray(N * N)
  a[0] = i()
  a[1] = i()
  repeat(N - 1) { i -> i(); a[i + 2] = i() }
  repeat(N - 1) { i ->
    val o = 1 + i
    repeat(N - o) { l ->
      val r = l + o
      val base = l * N
      val htx = a[l] * a[r + 1]

      var best = Int.MAX_VALUE
      repeat(r - l) { j ->
        val m = l + 1 + j
        val comp = htx * a[m] + dp[base + (m - 1)] + dp[m * N + r]
        if (comp < best) best = comp
      }
      dp[base + r] = best
    }
  }

  print(dp[N - 1])
}

/**
[I]
4
92 89
89 3
3 70
70 65
[O]
56154
 */

// ---------------------------------------------------------------------
//      println("[$l~$r][o=$o] $best")
//repeat(N) { r ->
//  repeat(N) { c ->
//    println("[$r,$c] = ${dp[pos(r, c)]}")
//  }
//}
// ---------------------------------------------------------------------
