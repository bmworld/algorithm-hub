package 백준.Gold.no15681

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 20
const val OBS = 1 shl 16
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

var b: Byte = 0
val NUM = 48..57
fun i(): Int {
  var x = 0
  while (r().also { b = it } in NUM) x = x * 10 + b - 48
  return x
}

const val WS = 10
val WB = ByteArray(WS + 1) { 10 }
fun w(
  num: Int
) {
  var v = if (num >= 0) num
  else {
    O.write(45)
    -num
  }
  var pos = WS - 1
  do {
    WB[pos--] = (v % 10 + 48).toByte()
    v /= 10
  } while (v > 0)
  O.write(WB, ++pos, WS - pos + 1)
}

const val EMPTY = -1
const val ORPHANT = -2
const val TWO_WAY = 2
fun main() {
  val N = i()
  val R = i()
  val Q = i()

  val edgeSz = N - 1
  val nodeSz = 1 + N
  val headE = IntArray(nodeSz) { EMPTY }
  val nextE = IntArray(edgeSz * TWO_WAY) { EMPTY }
  val dstn = IntArray(edgeSz * TWO_WAY) { EMPTY }

  fun addNode(fr: Int, to: Int, e: Int) {
    val h = headE[fr]
    headE[fr] = e
    if (h != EMPTY) nextE[e] = h
    dstn[e] = to
  }

  fun link(a: Int, b: Int, e: Int) {
    val l = e * TWO_WAY
    val r = l + 1
    val min = minOf(a, b)
    val max = maxOf(a, b)
    addNode(min, max, l)
    addNode(max, min, r)
  }

  repeat(edgeSz) { edge -> link(i(), i(), edge) }

  val size = IntArray(nodeSz)
  fun makeTree(c: Int, p: Int): Int {
    var sz = 1
    var e = headE[c]
    while (e != EMPTY) {
      val cc = dstn[e]
      if (cc != p) sz += makeTree(cc, c)
      e = nextE[e]
    }
    size[c] = sz
    return sz
  }

  makeTree(R, ORPHANT)

  repeat(Q) { w(size[i()]) }
  O.flush()
}
