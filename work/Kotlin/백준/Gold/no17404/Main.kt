package 백준.Gold.no17404

import java.io.BufferedInputStream

const val IBS = 1 shl 15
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

const val R = 0
const val G = 1
const val B = 2
const val RGB = 3
const val INF = 1_000_000 + 1
fun main() {
  val N = i()
  val a = IntArray(N * RGB) { i() }
  val dp = IntArray(RGB)

  var ans = INF
  fun paint(head: Int) {
    val r = if (head == R) a[R] else INF
    val g = if (head == G) a[G] else INF
    val b = if (head == B) a[B] else INF
    dp[R] = if (head == R) INF else minOf(g, b) + a[RGB + R]
    dp[G] = if (head == G) INF else minOf(r, b) + a[RGB + G]
    dp[B] = if (head == B) INF else minOf(r, g) + a[RGB + B]

    repeat(N - 3) {
      val pos = (it + 2) * RGB
      val rr = dp[R]
      val gg = dp[G]
      val bb = dp[B]
      dp[R] = minOf(gg, bb) + a[pos + R]
      dp[G] = minOf(rr, bb) + a[pos + G]
      dp[B] = minOf(rr, gg) + a[pos + B]
    }

    val pos = (N - 1) * RGB
    val rr = dp[R]
    val gg = dp[G]
    val bb = dp[B]
    dp[R] = if (head == R) INF else minOf(gg, bb) + a[pos + R]
    dp[G] = if (head == G) INF else minOf(rr, bb) + a[pos + G]
    dp[B] = if (head == B) INF else minOf(rr, gg) + a[pos + B]

    ans = minOf(ans, dp.min())
  }

  paint(R)
  paint(G)
  paint(B)

  print(ans)
}

/**
[I]
5
12 13 26
6 11 10
17 16 15
9 9 7
14 4 7
[O]
49
 */

fun printRGB(head: Int, dp: IntArray) {
  println(when (head) {
    R -> "[R]"
    G -> "[G]"
    else -> "[B]"
  } + " ${dp.contentToString()}")
}
//      println("${printRGB(head)} ${dp.contentToString()}")
