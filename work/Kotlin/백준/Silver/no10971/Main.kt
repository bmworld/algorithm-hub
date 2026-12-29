package 백준.Silver.no10971

import java.io.BufferedInputStream

const val IBS = 1 shl 10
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

var b: Byte = 0
val NUM = 48..57
fun i(): Int {
  var x = 0
  while (r().also { b = it } in NUM) x = x * 10 + b - 48
  return x
}

const val CITY_SEP = 100_000
const val COST_SEP = CITY_SEP * 100L
const val INF = Int.MAX_VALUE

fun main() {
  val N = i()

  var flag = (1 shl N) - 1
  fun pos(fr: Int, to: Int): Int = fr * N + to
  val costs = IntArray(N * N) { i() }

  val q = LongArray(10 * 9 * 8 * 7 * 6 * 5 * 4 * 3 * 2)
  var qh = 0
  var qt = 0
  q[qt++] = flag.toLong() - 1

  var ans = INF
  while (qh < qt) {
    val cxf = q[qh++]
    val c = (cxf / COST_SEP).toInt()
    val xf = (cxf % COST_SEP).toInt()
    val fr = xf / CITY_SEP
    val cnds = xf % CITY_SEP
    if (cnds == 0) {
      val cost = costs[pos(fr, 0)]
      val nc = c + cost
      if (cost > 0 && nc < ans) ans = nc
    }

    var rmn = cnds
    while (rmn > 0) {
      val to = rmn.countTrailingZeroBits()
      val nxt = 1 shl to
      val cost = costs[pos(fr, to)]
      if (cost > 0) q[qt++] = (c + cost) * COST_SEP + to * CITY_SEP + (cnds xor nxt)
      rmn = rmn xor nxt
    }
  }

  print(ans)
}

//println("$fr ($c) -> $to ($nc) (nf=${nf.toString(2)}")

/**
[I]
3
0 0 1
6 0 1
0 4 0

[O]
11
 */

//println("[$fr] c=$c (${cnds.toString(2)}) ")
//        println("$fr ($c) -> $to ($nc) (nf=${nf.toString(2)}")
