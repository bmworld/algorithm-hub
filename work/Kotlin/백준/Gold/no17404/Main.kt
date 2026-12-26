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
fun main() {
  val dp = IntArray(TYPES)
  repeat(i()) {
    val r = i()
    val g = i()
    val b = i()

    val rr = dp[RR]
    val rg = dp[RG]
    val rb = dp[RB]
    val gr = dp[GR]
    val gg = dp[GG]
    val gb = dp[GB]
    val br = dp[BR]
    val bg = dp[BG]
    val bb = dp[BB]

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

  print(dp.min())
}
