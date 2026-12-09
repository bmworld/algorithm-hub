package 백준.Gold.no11437

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 16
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
const val ROOT = 1
fun main() {
  val N = i()
  val tree = IntArray(N + 1) { it }
  repeat(N - 1) {
    var p = i()
    var c = i()
    if (p > c) {
      val t = p
      p = c
      c = t
    }

    tree[c] = p
  }

  val tracer = IntArray(N + 1) { EMPTY }
  val M = i()
  repeat(M) {
    val a = i()
    val b = i()
    trace(a, tracer, tree, false)

    var ans = ROOT
    var cur = b
    var dist = 0
    while (true) {
      val d = tracer[cur]
      if (d != EMPTY) {
        ans = cur
        break
      }

      val p = tree[cur]
      if (p == cur) break
      cur = p
      dist++
    }

    w(ans)

    trace(a, tracer, tree, true)
  }

  O.flush()
}

private fun trace(x: Int, tracer: IntArray, tree: IntArray, rollback: Boolean): Int {
  var cur = x
  var dist = 0
  while (true) {
    tracer[cur] = if (rollback) EMPTY else dist++
    val p = tree[cur]
    if (p == cur) break
    cur = p
  }
  return dist
}
