package 백준.Gold.no17218

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 82
const val OBS = 40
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

private fun s(str: ByteArray): Int {
  var b: Byte
  do b = r()
  while (b == NL || b == SPACE)

  var i = 0
  while (b >= A) {
    str[i++] = b
    b = r()
  }
  return i
}

const val A: Byte = 65
const val NL: Byte = 10
const val SPACE: Byte = 32
const val MAX_SZ = 40

fun main() {
  val A = ByteArray(MAX_SZ)
  val Asz = s(A)
  val B = ByteArray(MAX_SZ)
  val Bsz = s(B)

  val R = 1 + Asz
  val C = 1 + Bsz
  val dp = IntArray(R * C)
  fun pos(r: Int, c: Int): Int = r * C + c

  repeat(Asz) { i ->
    val a = A[i]
    repeat(Bsz) { j ->
      dp[pos(i + 1, j + 1)] =
        if (a == B[j]) dp[pos(i, j)] + 1
        else maxOf(dp[pos(i + 1, j)], dp[pos(i, j + 1)])
    }
  }

  var len = dp[pos(R - 1, C - 1)]
  val ans = ByteArray(len)

  var r = R - 1
  var c = C - 1
  while (len > 0) {
    when (dp[pos(r, c)]) {
      dp[pos(r - 1, c)] -> r--
      dp[pos(r, c - 1)] -> c--
      else -> {
        ans[--len] = B[c - 1]
        r--
        c--
      }
    }
  }

  O.write(ans)
  O.flush()
}
