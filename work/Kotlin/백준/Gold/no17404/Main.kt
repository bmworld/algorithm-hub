package 백준.Gold.no17404

import java.io.BufferedInputStream

const val IBS = 1 shl 14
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
const val EMPTY = -1
fun main() {
  val N = i()
  val dp = IntArray(3) { i() }
  val init = dp.copyOf()
  repeat(N - 1) {
    val rr = dp[R]
    val gg = dp[G]
    val bb = dp[B]
    dp[R] = minOf(gg, bb) + i()
    dp[G] = minOf(rr, bb) + i()
    dp[B] = minOf(rr, gg) + i()
  }

  if (N >= 3) {
    var mRGB = EMPTY
    var mx1 = Int.MAX_VALUE
    var mx2 = Int.MAX_VALUE
    repeat(3) { rgb ->
      val x = init[rgb]
      if (x < mx1) {
        mRGB = rgb
        mx2 = mx1
        mx1 = x
      } else if (x < mx2) {
        mx2 = x
      }
    }
    dp[mRGB] += -mx1 + mx2
  }

  print(minOf(dp[R], dp[G], dp[B]))
}
