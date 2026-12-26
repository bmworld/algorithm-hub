package 백준.Gold.no17404

import java.io.BufferedInputStream

const val IBS = 1 shl 15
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

const val R = 0
const val G = 1
const val B = 2
const val RGB = 3
fun main() {
  val N = i()
  val dp = IntArray((N + 2) * RGB)
  val prv = IntArray(RGB)
  fun pos(i: Int, rgb: Int) = i * RGB + rgb

  repeat(N - 1) {
    val i = it + 2

    val r = i()
    val g = i()
    val b = i()

    val rr = dp[pos(i - 2, R)]
    val gg = dp[pos(i - 2, G)]
    val bb = dp[pos(i - 2, B)]

    val pr = prv[R]
    val pg = prv[G]
    val pb = prv[B]

    dp[pos(i, R)] = minOf(rr + pg, rr + pb, gg + pb, bb + pg) + r
    dp[pos(i, G)] = minOf(gg + pr, gg + pb, rr + pb, bb + pr) + g
    dp[pos(i, B)] = minOf(bb + pr, bb + pg, rr + pg, gg + pr) + b

    prv[R] = r
    prv[G] = g
    prv[B] = b
  }

  print(run {
    val rr = dp[pos(N, R)]
    val gg = dp[pos(N, G)]
    val bb = dp[pos(N, B)]

    val endR = minOf(gg, bb) + i()
    val endG = minOf(rr, bb) + i()
    val endB = minOf(rr, gg) + i()
    minOf(endR, endG, endB)
  })
}

/**
[I]
3
21 20 13
9 1 10
13 19 11
[O]
27
 
 */
//
//println("------")
//println("dp[${i - 2}] = ${rr}, $gg, $bb")
//println("dp[$i] = ${dp[pos(i, R)]}, ${dp[pos(i, G)]}, ${dp[pos(i, B)]}")
