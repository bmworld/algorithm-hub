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

fun s(buf: ByteArray, posHead: IntArray?, posNext: IntArray?): Int {
  var b: Byte

  var len = 0
  while (r().also { b = it } >= A) buf[len] = (b - A).also { alpha ->
    if (posHead != null && posNext != null) {
      val h = posHead[alpha]
      posHead[alpha] = len
      if (h != EMPTY) posNext[len] = h
    }
    len++
  }.toByte()

  return len
}


const val A: Byte = 65
const val EMPTY = -1
const val ALPHBT_SZ = 26
const val MAX_SZ = 4_000

fun main() {
  val s1 = ByteArray(MAX_SZ)
  val posHead = IntArray(ALPHBT_SZ) { EMPTY }
  val posNext = IntArray(MAX_SZ) { EMPTY }
  val s1sz = s(s1, posHead, posNext)

  val s2 = ByteArray(MAX_SZ)
  val s2sz = s(s2, null, null)
  val dp = IntArray(s1sz)

  var ans = 0
  repeat(s2sz) {
    val i2 = s2sz - (it + 1)
    var i1 = posHead[s2[i2].toInt()]
    while (i1 != EMPTY) {
      val r = minOf(s1sz - i1, s2sz - i2)
      if (r <= ans) {
        i1 = posNext[i1]
        continue
      }

      var len = 1
      for (l in 1 until r) {
        val i = i1 + l
        if (s1[i] != s2[i2 + l] || l < dp[i]) break else {
          dp[i] = l
          len++
        }
      }

      if (len > ans) ans = len
      i1 = posNext[i1]
    }
  }

  print(ans)
}
