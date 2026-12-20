package 백준.Gold.no11056

import java.io.BufferedInputStream

const val IBS = 1 shl 13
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
fun s(buf: ByteArray): Int {
  var i = 0
  while (r().also { b = it } >= A) buf[i++] = b
  return i
}

const val A: Byte = 65
const val MAX_SZ = 1_000

fun main() {
  val a = ByteArray(MAX_SZ)
  val C = s(a)

  val dp = IntArray(1 + C) { it }
  dp[0] = Int.MAX_VALUE

  while (r().also { b = it } >= A) {
    var prvRPrvC = 0
    repeat(C) { i ->
      val c = i + 1
      val prvC = dp[c]
      dp[c] = if (a[i] == b) prvRPrvC + 1 else minOf(dp[c - 1], prvC) + 1
      prvRPrvC = prvC
    }
  }

  print(dp[C])
}
