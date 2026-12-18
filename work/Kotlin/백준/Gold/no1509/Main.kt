package 백준.Gold.no1509

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 12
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
  while (true) if (l < fr || r > to || !isPal(str, l, r)) break
  else {
    dp[r] = minOf(dp[r], dp[l - 1] + 1)
    l--
    r++
  }
}

fun isPal(str: ByteArray, l: Int, r: Int): Boolean {
  repeat((r - l + 1) / 2) {
    if (str[l + it] != str[r - it]) return false
  }
  return true
}

/**

[IN]
AAAACAACCB
[OUT]
4

[IN]
EECED
[OUT]
3

[IN]
BBBCCCCBBACC
[OUT]
4

[IN]
EBEECDCADBEEEAECD
[OUT]
10

[I]
CBCAACCACC
[O]
3

 */

////      println("[$m][${toChar(str[m])}] [CASE 1] [$l1,$r1] vs prv=${dp[l1 - 1]}, cur= ${dp[r1]}")
//  for (i in 0 until N) println("dp[$i] = ${dp[i]}")
