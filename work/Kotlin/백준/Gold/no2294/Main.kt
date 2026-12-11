package 백준.Gold.no2294

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 7
const val OBS = 1 shl 4
val O = BufferedOutputStream(System.`out`, OBS)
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

val NUM = 48..57
fun i(): Int {
  var v = 0
  var s = 1
  var b: Byte
  while (r().also { b = it } in NUM || b == 45.toByte()) {
    when (b) {
      in NUM -> v = v * 10 + b - 48
      else -> s = -1
    }
  }
  return s * v
}

const val WS = 10
val WB = ByteArray(WS)
fun w(
  num: Int
) {
  var v = if (num >= 0) num
  else {
    O.write(45)
    -num
  }
  var pos = WS - 1
  do {
    WB[pos--] = (v % 10 + 48).toByte()
    v /= 10
  } while (v > 0)
  O.write(WB, ++pos, WS - pos)
}

const val MAX = 100_000
fun main() {

  val N = i()
  val K = i()
  val ch = BooleanArray(MAX + 1)
  val dp = IntArray(K + 1) { K + 1 }
  dp[0] = 0

  repeat(N) {
    val x = i()
    if (ch[x]) return@repeat
    ch[x] = true

    repeat(K - x + 1) {
      val k = x + it
      dp[k] = minOf(dp[k], dp[k - x] + 1)
    }
  }

  w(if (dp[K] > K) -1 else dp[K])
  O.flush()
}

/**
[IN]
5 72
4
16
22
20
32
[OUT]
3
 */

//          println("[$x] dp[$k] vs ${dp[k - x] + 1}")
