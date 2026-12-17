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
  var len = 0
  while (r().also { b = it } >= a) str[len++] = b
  val end = len - 1

  var s = 0
  val cntOfRetrievingBest = PARTS - 1
  repeat(cntOfRetrievingBest) { i ->
    var best = s
    for (comp in s + 1 until len - cntOfRetrievingBest + i)
      if (comp(str, s, best, comp)) best = comp

    repeat((best - s + 1) / 2) { j -> swap(str, s + j, best - j) }
    s = best + 1
  }

  repeat((end - s + 1) / 2) { j -> swap(str, s + j, end - j) }

  O.write(str, 0, len)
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

/**
[I] zaazza
[O] aazzaz (=aaz/z/az)
[I] abcd
[O] abdc (=a/b/dc)
 */
