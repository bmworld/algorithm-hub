package 백준.Silver.no1652

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 12
const val OBS = 1 shl 5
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

val NUM = 48..57
fun i(): Int {
  var b: Byte
  var x = 0
  while (r().also { b = it } in NUM) x = x * 10 + b - 48
  return x
}

const val WS = 10
val WB = ByteArray(WS + 1) { SPACE }
fun w(
  x: Int
) {
  var v = if (x >= 0) x
  else {
    O.write(45)
    -x
  }
  var pos = WS - 1
  do {
    WB[pos--] = (v % 10 + 48).toByte()
    v /= 10
  } while (v > 0)
  O.write(WB, ++pos, WS - pos + 1)
}

fun s(): Boolean {
  var b: Byte
  while (r().also { b = it } < EMPTY) {
  }
  return b == EMPTY
}

const val SPACE: Byte = 32
const val EMPTY: Byte = 46
const val minSz = 2

fun main() {
  val N = i()
  val end = N - 1

  val room = BooleanArray(N * N) { s() }
  val vs = IntArray(N)
  fun pos(r: Int, c: Int): Int = r * N + c

  var vCnt = 0
  var hCnt = 0
  repeat(N) { r ->
    var h = 0
    repeat(N) { c ->
      if (room[pos(r, c)]) {
        vs[c]++
        h++
      } else {
        if (h >= minSz) hCnt++
        h = 0
        if (vs[c] >= minSz) vCnt++
        vs[c] = 0
      }
    }
    if (room[pos(r, end)]) if (h >= minSz) hCnt++
  }

  repeat(N) { c -> if (room[pos(end, c)]) if (vs[c] >= minSz) vCnt++ }

  w(hCnt)
  w(vCnt)
  O.flush()
}
