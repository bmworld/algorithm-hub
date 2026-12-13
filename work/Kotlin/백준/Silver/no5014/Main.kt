package 백준.Silver.no5014

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 6
const val OBS = 1 shl 4
val I = BufferedInputStream(System.`in`)
val O = BufferedOutputStream(System.`out`, OBS)
val IB = ByteArray(IBS)
var Ii = 0
var Il = 0
const val EOF = -1

var b: Byte = 0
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

val X = "use the stairs".toByteArray()
fun main() {

  val top = i()
  val s = i()
  val e = i()
  val u = i()
  val d = i()

  if (s == e) {
    w(0)
    O.flush()
    return
  } else if (s < e && u == 0 || s > e && d == 0) {
    O.write(X)
    O.flush()
    return
  }

  var moved = 0

  val ch = BooleanArray(top + 1)
  val q = IntArray(top)
  var qh = 0
  var qt = 0

  l@ fun moveTo(x: Int): Boolean {
    if (x > top || x < 1 || ch[x]) return false
    if (x == e) {
      w(moved)
      O.flush()
      return true
    }

    ch[x] = true
    q[qt++] = x
    return false
  }

  moveTo(s)
  while (qh < qt) {
    moved++
    repeat(qt - qh) {
      val x = q[qh++]
      if (moveTo(x + u)) return
      if (moveTo(x - d)) return
    }
  }

  O.write(X)
  O.flush()
}
