package 백준.Silver.no2644

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 9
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

const val EMPTY = -1
fun main() {
  val N = i()
  val a = i()
  val b = i()
  val tree = IntArray(N + 1) { it }
  val M = i()
  repeat(M) {
    val p = i()
    val c = i()
    tree[c] = p
  }

  var ans = -1

  val aDists = IntArray(N + 1) { EMPTY }
  var cur = a
  var dist = 0
  while (true) {
    aDists[cur] = dist++
    val p = tree[cur]
    if (p == cur) break
    cur = p
  }

  cur = b
  dist = 0
  while (true) {
    val d = aDists[cur]
    if (d != EMPTY) {
      ans = d + dist
      break
    }

    val p = tree[cur]
    if (p == cur) break
    cur = p
    dist++
  }

  w(ans)
  O.flush()
}
