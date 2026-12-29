package 백준.Gold.no16991

import java.io.BufferedInputStream
import kotlin.math.sqrt

const val IBS = 1 shl 7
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

const val MINUS: Byte = 45
fun i(): Int {
  var b: Byte = 0
  var x = 0
  var s = 1
  while (r().also { b = it } in 48..57 || b == MINUS) {
    if (b == MINUS) s = -1
    else x = x * 10 + b - 48
  }
  return s * x
}

const val EMPTY = 0.0
const val MAX_N = 16
const val MAX_C = 2828 + 1.0
const val INF = MAX_C * MAX_N

fun main() {
  val N = i()
  val cost = DoubleArray(N * N)
  val xs = IntArray(N)
  val ys = IntArray(N)
  repeat(N) { xs[it] = i(); ys[it] = i() }

  for (i in 0 until N - 1) {
    val x = xs[i]
    val y = ys[i]
    for (j in i + 1 until N) {
      val dx = xs[j] - x
      val dy = ys[j] - y
      val c = sqrt((dx * dx + dy * dy).toDouble())
      cost[i * N + j] = c
      cost[j * N + i] = c
    }
  }

  val end = 0
  val flag = 1 shl N - 1
  val mem = DoubleArray(N * flag)
  fun pos(fr: Int, to: Int): Int = fr * N + to
  fun memoPos(fr: Int, f: Int): Int = fr * flag + f

  fun travel(fr: Int, f: Int): Double {
    val i = memoPos(fr, f)
    if (mem[i] != EMPTY) return mem[i]

    var best = INF
    if (f == end) {
      val c = cost[pos(fr, end)]
      if (c > 0) best = c
    } else {
      var rmn = f
      while (rmn > 0) {
        val zbCnt = rmn.countTrailingZeroBits()
        val to = zbCnt + 1
        val used = 1 shl zbCnt
        rmn = rmn xor used
        val c = cost[pos(fr, to)]
        if (c > 0) best = minOf(best, c + travel(to, f xor used))
      }
    }
    mem[i] = best
    return best
  }

  println(travel(end, flag - 1))
}
