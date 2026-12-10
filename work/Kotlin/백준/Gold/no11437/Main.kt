package 백준.Gold.no11437

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 20
const val OBS = 1 shl 15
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

const val ROOT = 1
const val EMPTY = 0
const val INT_BIN_SZ = 32
const val DIST_ROW_CNT = 1
fun main() {
  val N = i()
  val sz = N + 1

  val tree = IntArray(sz) { it }
  val g = Array(sz) { mutableListOf<Int>() }

  repeat(N - 1) {
    val a = i()
    val b = i()
    g[a] += b
    g[b] += a
  }

  val R = INT_BIN_SZ - N.countLeadingZeroBits() + 1 + DIST_ROW_CNT
  val distR = R - 1
  val tracer = IntArray(R * sz) { EMPTY }
  setTree(tree, tracer, g, N, sz, distR)

  repeat(i()) { w(getLCA(i(), i(), tracer, distR, sz)) }

  O.flush()

}

private fun getLCA(x1: Int, x2: Int, tracer: IntArray, distR: Int,
  C: Int): Int {
  if (x1 == ROOT || x2 == ROOT) return ROOT

  var a = x1
  var b = x2

  var da = tracer[pos(distR, a, C)]
  var db = tracer[pos(distR, b, C)]
  if (da > db) {
    a = b.also { b = a }
    da = db.also { db = da }
  }

  var diff = db - da
  while (diff > 0) {
    val jump = getJump(diff)
    b = tracer[pos(jump, b, C)]
    diff = diff xor (1 shl jump)
  }

  if (a == b) return a

  var jump = getJump(da)
  while (jump >= 0) {
    val pa = tracer[pos(jump, a, C)]
    val pb = tracer[pos(jump, b, C)]
    if (pa != pb) {
      a = pa
      b = pb
    }
    jump--
  }

  return tracer[pos(0, a, C)]
}

fun setTree(
  tree: IntArray,
  tracer: IntArray,
  g: Array<MutableList<Int>>,
  N: Int,
  sz: Int,
  distR: Int) {

  val q = IntArray(N)
  val ch = BooleanArray(N + 1)
  var qh = 0
  var qt = 0
  q[qt++] = ROOT
  ch[ROOT] = true

  while (qh < qt) {
    val p = q[qh++]
    for (c in g[p]) if (!ch[c] && tree[c] == c) {
      ch[c] = true
      tree[c] = p
      q[qt++] = c
      trace(c, tracer, tree, sz, distR)
    }
  }
}

private fun trace(x: Int, tracer: IntArray, tree: IntArray, sz: Int, distR: Int) {
  var p = tree[x]
  val pDist = tracer[pos(distR, p, sz)]
  val dist = 1 + pDist

  tracer[pos(0, x, sz)] = p
  repeat(getJump(dist)) { pj ->
    tracer[pos(pj + 1, x, sz)] = tracer[pos(pj, p, sz)].also { p = it }
  }
  tracer[pos(distR, x, sz)] = dist
}

private fun pos(jump: Int, x: Int, CAP: Int) = jump * CAP + x
private fun getJump(dist: Int) = INT_BIN_SZ - dist.countLeadingZeroBits() - 1

/**
[IN]
15
1 2
2 3
3 4
4 5
5 6
6 7
7 8
8 9
9 10
10 11
11 12
12 13
10 14
14 15
6
13 15
13 8
15 12
14 9
13 11
12 15
[OUT]
10
8
10
9
11
10
 */
