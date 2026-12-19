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

fun s(buf: ByteArray, head: IntArray?, next: IntArray?): Int {
  var b: Byte
  var i = 0
  while (r().also { b = it } >= A) buf[i] = (b - A).also { char ->
    if (head != null && next != null) {
      val h = head[char]
      head[char] = i
      if (h != EMPTY) next[i] = h
    }
    i++
  }.toByte()
  return i
}

const val A: Byte = 65
const val EMPTY = -1
const val ALPHBT_SZ = 26
const val MAX_SZ = 4_000

fun main() {
  val posHead = IntArray(ALPHBT_SZ) { EMPTY }
  val posNext = IntArray(MAX_SZ) { EMPTY }
  val s1 = ByteArray(MAX_SZ)
  val s1sz = s(s1, posHead, posNext)

  val s2 = ByteArray(MAX_SZ)
  val s2sz = s(s2, null, null)

  var l2 = 0
  var r2 = -1
  while (l2 < s2sz && r2 < s2sz) {
    var l1 = posHead[s2[l2].toInt()]
    while (l1 != EMPTY) {
      val maxD = minOf(s1sz - l1, s2sz - l2)
      if (maxD <= r2 - l2 + 1) {
        l1 = posNext[l1]
        continue
      }

      for (d in 1..maxD)
        if (d >= maxD || s2[l2 + d] != s1[l1 + d]) {
          r2 = maxOf(r2, l2 + d - 1)
          break
        }

      l1 = posNext[l1]
    }

    l2++
    r2++
  }

  print(maxOf(0, r2 - l2 + 1))
}
