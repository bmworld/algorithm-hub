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
const val EMPTY = -1
const val ALPHBT_SZ = 26
const val MAX_SZ = 4_000

fun main() {
  val head = IntArray(ALPHBT_SZ) { EMPTY }
  val next = IntArray(MAX_SZ) { EMPTY }
  val s1 = ByteArray(MAX_SZ)
  val s1sz = s(s1)
  repeat(s1sz) {
    val i = s1sz - (it + 1)
    val x = s1[i].toInt()
    val h = head[x]
    head[x] = i
    if (h != EMPTY) next[i] = h
  }

  val s2 = ByteArray(MAX_SZ)
  val s2sz = s(s2)

  var ans = 0
  var l = 0
  var r = 0
  while (l < s2sz && r <= s2sz) {
    var l1 = head[s2[l].toInt()]
    while (l1 != EMPTY) {
      val maxD = minOf(s1sz - l1, s2sz - l)
      if (maxD <= ans) break

      for (d in 1..maxD)
        if (d >= maxD || s2[l + d] != s1[l1 + d]) {
          r = maxOf(r, l + d)
          break
        }

      ans = maxOf(ans, r - l)
      l1 = next[l1]
    }

    l++
    r++
  }

  print(ans)
}
