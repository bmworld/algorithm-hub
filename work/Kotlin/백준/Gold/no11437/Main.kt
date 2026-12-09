package 백준.Gold.no11437

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 18
const val OBS = 1 shl 14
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
fun main() {
  val N = i()
  val maxJump = INT_BIN_SZ - N.countLeadingZeroBits()
  val sz = N + 1
  val g = Array(sz) { mutableListOf<Int>() }
  val tree = IntArray(sz) { it }

  repeat(N - 1) {
    val a = i()
    val b = i()
    g[a] += b
    g[b] += a
  }

  setTree(tree, g, N)

  val R = maxJump + 2
  val C = sz
  val distR = R - 1
  val jumpTracer = IntArray(R * C) { EMPTY }
  repeat(N - 1) { trace(ROOT + 1 + it, jumpTracer, tree, C, distR) }

  val M = i()
  repeat(M) {
    val a = i()
    val b = i()
    if (a == ROOT || b == ROOT) {
      w(ROOT)
      return@repeat
    }

    var ap = a
    var bp = b
    l@ while (ap != bp) {
      var ad = jumpTracer[pos(distR, ap, C)]
      var bd = jumpTracer[pos(distR, bp, C)]
      val diff = abs(ad - bd)
      when {
        diff == 0 -> {
          for (jump in 0..maxJump) {
            val nap = jumpTracer[pos(jump, ap, C)]
            val nbp = jumpTracer[pos(jump, bp, C)]
            if (nap != nbp) continue

            val isLCA = jump == 0
            if (isLCA) {
              ap = nap
              bp = nap
            } else {
              ap = jumpTracer[pos(jump - 1, ap, C)]
              bp = jumpTracer[pos(jump - 1, bp, C)]
            }
            break
          }
        }
        else -> {
          if (ad > bd) {
            val td = ad
            ad = bd
            bd = td

            val tp = ap
            ap = bp
            bp = tp
          }
          val jump = INT_BIN_SZ - diff.countLeadingZeroBits() - 1
          bp = jumpTracer[pos(jump, bp, C)]
        }
      }
    }

    w(ap)
  }

  O.flush()
}

fun setTree(tree: IntArray, g: Array<MutableList<Int>>, N: Int
) {
  val q = IntArray(N)
  val ch = BooleanArray(N + 1)
  var qh = 0
  var qt = 0
  q[qt++] = ROOT
  ch[ROOT] = true

  var dist = 0
  while (qh < qt) {
    dist++
    val p = q[qh++]
    for (c in g[p]) if (!ch[c] && tree[c] == c) {
      ch[c] = true
      tree[c] = p
      q[qt++] = c
    }
  }
}

private fun trace(x: Int, jumpTracer: IntArray, tree: IntArray, C: Int, distR: Int) {
  var c = x
  var dist = 1
  while (true) {
    val p = tree[c]
    if (dist.countOneBits() == 1)
      jumpTracer[pos(dist.countTrailingZeroBits(), x, C)] = p
    dist++
    if (p == ROOT) break
    c = p
  }

  jumpTracer[pos(distR, x, C)] = --dist
}

private fun pos(r: Int, c: Int, CAP: Int) = r * CAP + c
private fun abs(x: Int): Int = if (x < 0) -x else x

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

//
//// ======================================================================
//repeat(R) { r ->
//  print("[$r] ")
//  repeat(C - 1) { j ->
//    print("${jumpTracer[pos(r, j + 1, C)]} ")
//  }
//  println()
//}
//// ======================================================================
