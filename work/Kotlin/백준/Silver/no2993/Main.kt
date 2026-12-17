package 백준.Silver.no2993

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 50
const val OBS = 50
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

const val PARTS = 3
const val a: Byte = 97
const val MAX_LEN = 50

fun main() {
  var b: Byte
  val str = ByteArray(MAX_LEN)
  var e = 0
  while (r().also { b = it } >= a) str[e++] = b

  var s = 0
  repeat(PARTS) { i ->
    var best = s
    for (comp in s + 1 until e - (PARTS - 1) + i)
      if (comp(str, s, best, comp)) best = comp

    val len = best - s + 1
    repeat(len / 2) { j ->
      val l = s + j
      var r = s + (len - 1) - j
      swap(str, l, r)
    }
    s = best + 1
  }

  O.write(str, 0, e)
  O.flush()
}

fun swap(str: ByteArray, l: Int, r: Int) {
  str[l].also {
    str[l] = str[r]
    str[r] = it
  }
}

fun comp(str: ByteArray, s: Int, a: Int, b: Int): Boolean {
  repeat(a - s + 1) {
    val ca = str[a - it]
    val cb = str[b - it]
    if (ca < cb) return false
    if (ca > cb) return true
  }
  return false
}
