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
const val R = 1
fun main() {
  val N = i()
  val g = Array(N + 1) { mutableListOf<Int>() }
  val tree = IntArray(N + 1) { it }
  tree[R] = R
  val ch = BooleanArray(tree.size)
  ch[R] = true
  val q = IntArray(N)

  repeat(N - 1) {
    val a = i()
    val b = i()
    g[a] += b
    g[b] += a

    val ra = findR(a, tree)
    val rb = findR(b, tree)

    when {
      ra == R -> setTree(tree, ch, q, g, a)
      rb == R -> setTree(tree, ch, q, g, b)
    }
  }

  val tracer = IntArray(N + 1) { EMPTY }
  val M = i()
  repeat(M) {
    val a = i()
    val b = i()
    trace(a, tracer, tree, false)

    var ans = R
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

fun findR(x: Int, tree: IntArray): Int {
  val r = tree[x]
  return if (x == r) r
  else findR(r, tree)
}

fun setTree(tree: IntArray, ch: BooleanArray, q: IntArray, g: Array<MutableList<Int>>, x: Int
) {
  var qh = 0
  var qt = 0
  q[qt++] = x
  ch[x] = true
  while (qh < qt) {
    val p = q[qh++]
    for (c in g[p]) if (!ch[c] && tree[c] == c) {
      ch[c] = true
      tree[c] = p
      q[qt++] = c
    }
  }
}

private fun trace(x: Int, tracer: IntArray, tree: IntArray, rollback: Boolean): Int {
  var cur = x
  var dist = 1
  while (true) {
    tracer[cur] = if (rollback) EMPTY else dist++
    val p = tree[cur]
    if (cur == p) break
    cur = p
  }
  return dist
}

/**
[IN] 형제 노드 공통조상
5
1 5
5 2
5 3
3 4
2
2 3
2 4
[OUT]
5
5


[IN]
9
5 3
2 4
2 6
7 2
4 8
4 9
1 4
3 4
4
4 1
5 7
2 7
6 3
[OUT]
1
4
2
4

 */
