package 백준.Gold.no2098

import java.io.BufferedInputStream

const val IBS = 1 shl 12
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

fun i(): Int {
  var b: Byte = 0
  var x = 0
  while (r().also { b = it } in 48..57) x = x * 10 + b - 48
  return x
}

const val EMPTY = 0
const val MAX_N = 16
const val MAX_C = 1_000_000
const val INF = MAX_C * MAX_N + 1

fun main() {
  val N = i()
  val end = 0
  val cost = IntArray(N * N) { i() }
  val flag = 1 shl N - 1
  val mem = IntArray(N * flag)
  fun pos(fr: Int, to: Int): Int = fr * N + to
  fun memoPos(fr: Int, f: Int): Int = fr * flag + f

  fun travel(fr: Int, f: Int): Int {
    val i = memoPos(fr, f)
    if (mem[i] != EMPTY) return mem[i]

    var best = INF
    if (f == end) {
      val c = cost[pos(fr, end)]
      if (c != 0) best = c
    } else {
      var rmn = f
      while (rmn > 0) {
        val zbCnt = rmn.countTrailingZeroBits()
        val to = zbCnt + 1
        val used = 1 shl zbCnt
        rmn = rmn xor used
        val c = cost[pos(fr, to)]
        if (c != 0) best = minOf(best, c + travel(to, f xor used))
      }
    }
    mem[i] = best
    return best
  }
  
  println(travel(0, flag - 1))
}
