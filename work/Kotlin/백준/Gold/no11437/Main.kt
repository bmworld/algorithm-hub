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

  val R = maxJump + 2
  val C = sz
  val distR = R - 1
  val jumpTracer = IntArray(R * C) { EMPTY }
  setTree(tree, g, N, jumpTracer, distR, C)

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
          var jump = getJump(ad)
          while (jump >= 0) {
            val nap = jumpTracer[pos(jump, ap, C)]
            val nbp = jumpTracer[pos(jump, bp, C)]
            if (nap != nbp) {
              ap = nap
              bp = nbp
            } else if (jump == 0) {
              ap = nap
              bp = nap
              break@l
            }

            jump--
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
          val jump = getJump(diff)
          bp = jumpTracer[pos(jump, bp, C)]
        }
      }
    }

    w(ap)
  }

  O.flush()
}

fun setTree(tree: IntArray, g: Array<MutableList<Int>>, N: Int, jumpTracer: IntArray, distR: Int,
  C: Int) {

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
      trace(c, jumpTracer, tree, C, distR)

    }
  }
}

private fun trace(x: Int, jumpTracer: IntArray, tree: IntArray, C: Int, distR: Int) {
  var c = x
  var dist = 1

  l@ while (c != ROOT) {
    val p = tree[c]
    if (dist.countOneBits() == 1) {
      val jump = dist++.countTrailingZeroBits()
      jumpTracer[pos(jump, x, C)] = p

      val pd = jumpTracer[pos(distR, p, C)]
      if (pd != EMPTY) {
        dist += pd
        repeat(getJump(pd)) { pj ->
          jumpTracer[pos(pj + 1, x, C)] = jumpTracer[pos(pj, p, C)]
        }
        break@l
      }

    } else dist++

    c = p
  }

  jumpTracer[pos(distR, x, C)] = --dist
}

private fun pos(jump: Int, x: Int, CAP: Int) = jump * CAP + x
private fun abs(x: Int): Int = if (x < 0) -x else x
private fun getJump(dist: Int) = INT_BIN_SZ - dist.countLeadingZeroBits() - 1
