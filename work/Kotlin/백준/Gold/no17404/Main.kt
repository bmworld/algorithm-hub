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

const val RR = 0
const val RG = 1
const val RB = 2
const val GR = 3
const val GG = 4
const val GB = 5
const val BR = 6
const val BG = 7
const val BB = 8
const val TYPES = 9
const val INF = 1_000_000 + 1
fun main() {
  val N = i()
  val dp = IntArray(TYPES)
  val r = i()
  val g = i()
  val b = i()
  val r2 = i()
  val g2 = i()
  val b2 = i()
  dp[RG] = r + g2
  dp[RB] = r + b2
  dp[GB] = g + b2
  dp[GR] = g + r2
  dp[BR] = b + r2
  dp[BG] = b + g2

  repeat(N - 3) {
    val r = i()
    val g = i()
    val b = i()

    val rr = if (dp[RR] == 0) INF else dp[RR]
    val rg = dp[RG]
    val rb = dp[RB]
    val gr = dp[GR]
    val gg = if (dp[GG] == 0) INF else dp[GG]
    val gb = dp[GB]
    val br = dp[BR]
    val bg = dp[BG]
    val bb = if (dp[BB] == 0) INF else dp[BB]

    dp[RR] = minOf(rg, rb) + r
    dp[RG] = minOf(rr, rb) + g
    dp[RB] = minOf(rr, rg) + b
    dp[GR] = minOf(gg, gb) + r
    dp[GG] = minOf(gr, gb) + g
    dp[GB] = minOf(gr, gg) + b
    dp[BR] = minOf(bg, bb) + r
    dp[BG] = minOf(br, bb) + g
    dp[BB] = minOf(br, bg) + b
  }

  val ans = run {
    val r = i()
    val g = i()
    val b = i()
    val rr = if (dp[RR] == 0) INF else dp[RR]
    val rg = dp[RG]
    val rb = dp[RB]
    val gr = dp[GR]
    val gg = if (dp[GG] == 0) INF else dp[GG]
    val gb = dp[GB]
    val br = dp[BR]
    val bg = dp[BG]
    val bb = if (dp[BB] == 0) INF else dp[BB]

    val endR = minOf(gg, bg, gb, bb) + r
    val endG = minOf(rr, br, rb, bb) + g
    val endB = minOf(rr, gr, rg, gg) + b

    minOf(endR, endG, endB)
  }

  print(ans)
}
