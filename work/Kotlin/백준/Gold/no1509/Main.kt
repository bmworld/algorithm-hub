package 백준.Gold.no1509

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 10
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

fun s(buf: ByteArray, offset: Int): Int {
  var b: Byte
  var i = offset
  val A: Byte = 65
  while (r().also { b = it } >= A) buf[i++] = b
  return i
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

const val MAX_SZ = 2_500
fun main() {
  val str = ByteArray(1 + MAX_SZ)
  val fr = 1
  val N = s(str, fr)
  val to = N - 1

  val dp = IntArray(N) { it }
  dp[0] = 0

  for (m in 1 until to) {
    dp[m] = minOf(dp[m], dp[m - 1] + 1)
    findPal(str, m - 1, m + 1, fr, to, dp)
    findPal(str, m, m + 1, fr, to, dp)
  }

  w(minOf(dp[to], dp[to - 1] + 1))
  O.flush()
}

fun findPal(str: ByteArray, s: Int, e: Int, fr: Int, to: Int, dp: IntArray) {
  var l = s
  var r = e
  while (l >= fr && r <= to)
    if (str[l] != str[r]) break
    else {
      dp[r] = minOf(dp[r], dp[l - 1] + 1)
      l--
      r++
    }
}

/**
[IN]
EBEECDCADBEEEAECD
[OUT]
10

[I]
CBCAACCACC
[O]
3
 */
