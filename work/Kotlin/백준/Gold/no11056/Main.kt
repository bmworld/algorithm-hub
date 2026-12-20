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
  while (r().also { b = it } >= a) buf[i++] = b
  return i
}

const val a: Byte = 97
const val MAX_SZ = 1_000

fun main() {
  val A = ByteArray(MAX_SZ)
  val C = s(A)
  val dp = IntArray(1 + C) { it }

  var r = 1
  while (r().also { b = it } >= a) {
    var bst = dp[0]
    dp[0] = r++
    repeat(C) { i ->
      val c = i + 1
      val prv = dp[c]
      val a = A[i]
      dp[c] = if (a == b) bst + 1 else minOf(dp[c - 1], prv) + 1
      bst = prv
    }
  }

  print(dp[C])
}

/*
[I]
abc
acab
[O]
5

[I]
abc
da
[O]
4

  println(
        "[${r - 1}][$c]" +
          " bst=$bst, prv= $prv" +
          "-> a=${toChar(a)} vs b=${toChar(b)} " +
          "-> dp=${dp.contentToString()}")
 */
