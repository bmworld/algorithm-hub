package 백준.Silver.no10971

import java.io.BufferedInputStream
import java.util.*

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
const val IMPOSSIBLE = -1

fun main() {
  val N = i()
  val flag = (1 shl N) - 1 - 1

  val costs = IntArray(N * N) { i() }
  fun pos(fr: Int, to: Int): Int = fr * N + to

  val q = PriorityQueue<Long>()
  q.add(flag.toLong())

  while (q.isNotEmpty()) {
    val cxf = q.poll()
    val c = cxf / COST_SEP
    val xf = (cxf % COST_SEP).toInt()
    val fr = xf / CITY_SEP
    val cnds = xf % CITY_SEP

    if (cnds == 0) {
      print(c + costs[pos(fr, 0)])
      return
    }

    var rmn = cnds
    while (rmn > 0) {
      val to = rmn.countTrailingZeroBits()
      val f = 1 shl to
      q.add((c + costs[pos(fr, to)]) * COST_SEP + to * CITY_SEP + (cnds xor f))

      rmn = rmn xor f
    }
  }

  print(IMPOSSIBLE)
}
