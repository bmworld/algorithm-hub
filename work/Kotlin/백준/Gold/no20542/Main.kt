package 백준.Gold.no20542

import java.io.BufferedInputStream

const val IBS = 1 shl 20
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
fun i(): Int {
  var x = 0
  while (r().also { b = it } in 48..57) x = x * 10 + b - 48
  return x
}

fun s(buf: ByteArray) {
  var i = 0
  while (r().also { b = it } >= a) buf[i++] = b
}

const val a: Byte = 97
const val Byte_i: Byte = 105
const val Byte_j: Byte = 106
const val Byte_l: Byte = 108
const val Byte_v: Byte = 118
const val Byte_w: Byte = 119
fun mark(c: Byte, ans: Byte): Boolean = when {
  c == Byte_i -> c == ans || ans == Byte_j || ans == Byte_l
  c == Byte_v -> c == ans || ans == Byte_w
  else -> c == ans
}

fun main() {
  val C = i()
  val R = i()
  val test = ByteArray(C).also { s(it) }
  val dp = IntArray(1 + C) { it }

  repeat(R) { i ->
    val r = i + 1
    var bst = dp[0]
    dp[0] = r

    val b = r()
    repeat(C) { i ->
      val c = i + 1
      val prv = dp[c]
      val a = test[i]
      dp[c] =
        if (mark(a, b)) bst
        else minOf(bst, dp[c - 1], prv) + 1
      bst = prv
    }
  }

  print(dp[C])
}

/**
[I]
5 5
iiivv
ijlvw
[O]
0

[I]
5 5
jjllw
ilijv
[O]
5
 */
