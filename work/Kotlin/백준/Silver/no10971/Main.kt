package 백준.Silver.no10971

import java.io.BufferedInputStream

const val IBS = 1 shl 11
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

fun main() {
  val N = i()
  val costs = IntArray(N * N) { i() }
  fun pos(fr: Int, to: Int): Int = fr * N + to

  var ans = Int.MAX_VALUE
  fun travel(fr: Int, c: Int, cnds: Int) {
    if (cnds == 0) {
      val cost = costs[pos(fr, 0)]
      val nc = c + cost
      if (cost > 0 && nc < ans) ans = nc
      return
    }

    var rmn = cnds
    while (rmn > 0) {
      val to = rmn.countTrailingZeroBits()
      val nxt = 1 shl to
      val cost = costs[pos(fr, to)]
      if (cost > 0) travel(to, c + cost, cnds xor nxt)
      rmn = rmn xor nxt
    }
  }

  travel(0, 0, (1 shl N) - 1 - 1)
  print(ans)
}
