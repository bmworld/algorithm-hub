package 백준.Silver.no1417

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 8
const val OBS = 1 shl 4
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
  var v = 0
  var s = 1
  var b: Byte
  while (r().also { b = it } in NUM || b == 45.toByte()) {
    when (b) {
      in NUM -> v = v * 10 + b - 48
      else -> s = -1
    }
  }
  return s * v
}

const val WS = 10
val WB = ByteArray(WS)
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
  O.write(WB, ++pos, WS - pos)
}

const val MAX_POLL = 100
fun main() {

  val n = i()
  val cnts = IntArray(MAX_POLL + 1)
  val a = i()
  var max = 0
  repeat(n - 1) {
    val b = i()
    for (poll in a..b) cnts[poll]++
    if (b > max) max = b
  }

  var cur = a
  var paid = 0
  for (comp in max downTo a) {
    val cnt = cnts[comp]
    if (cur > comp) break
    if (cnt == 0) continue
    val needed = comp - cur + 1
    if (needed <= cnt) {
      paid += needed
      break
    }

    paid += cnt
    cur += cnt
  }

  w(paid)
  O.flush()
}
