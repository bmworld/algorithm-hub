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

  var l = 0
  var r = 0
  while (r < s2sz) {
    var l1 = posHead[s2[l].toInt()]
    while (l1 != EMPTY) {
      val maxD = minOf(s1sz - l1, s2sz - l)
      if (maxD <= r - l + 1) {
        l1 = posNext[l1]
        continue
      }

      for (d in 1 until maxD) {
        val nr2 = l + d
        if (s1[l1 + d] != s2[nr2]) break
        if (nr2 > r) r = nr2
      }

      l1 = posNext[l1]
    }

    l++
    r++
  }

  print(r - l + 1)
}
