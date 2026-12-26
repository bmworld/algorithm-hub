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
fun main() {
  val N = i()
  val dp = IntArray((N + 2) * RGB)
  val prv = IntArray(RGB)
  fun pos(i: Int, rgb: Int) = i * RGB + rgb

  repeat(N - 1) {
    val i = it + 2

    val r = i()
    val g = i()
    val b = i()

    val rrr = dp[pos(i - 2, R)]
    val ggg = dp[pos(i - 2, G)]
    val bbb = dp[pos(i - 2, B)]

    val rr = prv[R]
    val gg = prv[G]
    val bb = prv[B]

    dp[pos(i, R)] = minOf(rrr + gg, rrr + bb, ggg + bb, bbb + gg) + r
    dp[pos(i, G)] = minOf(ggg + rr, ggg + bb, rrr + bb, bbb + rr) + g
    dp[pos(i, B)] = minOf(bbb + rr, bbb + gg, rrr + gg, ggg + rr) + b

    prv[R] = r
    prv[G] = g
    prv[B] = b
  }

  print(run {
    val r = i()
    val g = i()
    val b = i()

    val rrr = dp[pos(N - 1, R)]
    val ggg = dp[pos(N - 1, G)]
    val bbb = dp[pos(N - 1, B)]

    val rr = prv[R]
    val gg = prv[G]
    val bb = prv[B]

    minOf(ggg + bb + r, bbb + gg + r, rrr + bb + g, bbb + rr + g, rrr + gg + b, ggg + rr + b)
  })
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
