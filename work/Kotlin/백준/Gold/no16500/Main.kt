package 백준.Gold.no16500

import java.io.BufferedInputStream

const val IBS = 1 shl 11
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
  var x = 0
  var c: Byte
  while (r().also { c = it } in NUM) x = x * 10 + c - 48
  return x
}

private const val a: Byte = 97
private const val MAX_LEN = 100
private const val CAP = MAX_LEN + 1
fun s(buf: ByteArray, r: Int, CAP: Int): Int {
  var b: Byte
  var len = 0
  while (r().also { b = it } >= a) buf[pos(r, len++, CAP)] = b
  buf[r * CAP + (CAP - 1)] = len.toByte()
  return len
}

fun pos(r: Int, c: Int, CAP: Int): Int = r * CAP + c

fun main() {
  val s = ByteArray(CAP)
  val sSz = s(s, 0, CAP)

  val N = i()
  val C = MAX_LEN + 1
  val A = ByteArray(N * C)
  repeat(N) { r -> s(A, r, C) }

  val ch = BooleanArray(sSz)
  val q = IntArray(sSz)
  var qh = 0
  var qt = 0

  q[qt++] = 0
  bfs@ while (qh < qt) {
    var i = q[qh++]
    repeat(N) { r ->
      val sz = A[pos(r, C - 1, C)].toInt()
      val ni = i + sz
      if (ni > sSz || ch[ni - 1]) return@repeat
      val aOffset = pos(r, 0, C)

      for (j in aOffset until aOffset + sz)
        if (A[j] != s[i + j - aOffset]) return@repeat
      ch[ni - 1] = true

      if (ni == sSz) {
        print(1)
        return
      } else q[qt++] = ni
    }
  }

  print(0)
}

/**
[I]
aaaaaaaaaaab
3
aaaaa
aaa
b
[O]
1

[I]
asdfg
2
asd
fz
[O]
0
 */

//        println("[$r] [$sz] A[$j] = ${toChar(A[j])} vs str[${i + j}] ${toChar(s[i + j - stt])}")
