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

const val INF = 1_000_000 + 1
fun main() {
  val N = i()
  val end = 0
  val FLAG = (1 shl N) - 1
  val costs = IntArray(N * N) { i() }
  val mem = IntArray(N * FLAG) { INF }
  fun pos(fr: Int, to: Int): Int = fr * N + to
  fun memoPos(fr: Int, f: Int): Int = fr * FLAG + f

  fun travel(fr: Int, f: Int): Int {
    val i = memoPos(fr, f)
    if (mem[i] != INF) return mem[i]
    if (f == end) {
      val c = costs[pos(fr, f)]
      return if (c == 0) INF else c.also { mem[i] = it }
    }

    var rmn = f
    while (rmn > 0) {
      val to = rmn.countTrailingZeroBits()
      val used = 1 shl to
      rmn = rmn xor used
      val c = costs[pos(fr, to)]
      if (c == 0) continue
      mem[i] = minOf(mem[i], c + travel(to, f xor used))
    }

    return mem[i]
  }

  println(travel(0, FLAG - 1))
}
