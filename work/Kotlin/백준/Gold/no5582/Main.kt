package 백준.Gold.no5582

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

fun s(buf: ByteArray): Int {
  var b: Byte
  var i = 0
  while (r().also { b = it } >= A) buf[i++] = (b - A).toByte()
  return i
}

const val A: Byte = 65
const val MAX_SZ = 4_000

fun main() {
  val A = ByteArray(MAX_SZ)
  val Asz = s(A)
  val B = ByteArray(MAX_SZ)
  val Bsz = s(B)

  var ans = 0
  val prv = IntArray(1 + Asz)
  val cur = IntArray(1 + Asz)
  repeat(Bsz) { bi ->
    val b = B[bi]
    repeat(Asz) { ai ->
      val a = A[ai]
      val i = ai + 1
      prv[i] = cur[i]
      cur[i] = if (a != b) 0
      else (prv[i - 1] + 1).also { if (it > ans) ans = it }
    }
  }

  print(ans)
}
