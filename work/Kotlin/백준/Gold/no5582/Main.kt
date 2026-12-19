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

  var ans = 0
  repeat(s2sz) { i2 ->
    var i1 = posHead[s2[i2].toInt()]
    while (i1 != EMPTY) {
      val len1 = s1sz - i1
      val len2 = s2sz - i2
      val len = minOf(len1, len2)
      if (len <= ans) {
        i1 = posNext[i1]
        continue
      }

      var t = 0
      for (i in 0 until len) {
        if (s1[i1 + i] != s2[i2 + i]) break
        t++
      }

      i1 = posNext[i1]
      if (t > ans) ans = t
    }
  }

  print(ans)
}

//  println("s1 = ${s1Head.contentToString()}")
//  println("s1 = ${s1Next.copyOf(s1sz).contentToString()}")

// println(
//        "s1[${i1}] = ${toChar(s1[i1] + A)} -> $t")
