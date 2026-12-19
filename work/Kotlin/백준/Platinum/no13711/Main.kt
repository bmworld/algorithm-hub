package 백준.Platinum.no13711

import java.io.BufferedInputStream

const val IBS = 1 shl 19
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
  var x = 0
  var c: Byte
  while (r().also { c = it } in 48..57) x = x * 10 + c - 48
  return x
}

fun main() {
  val N = i()
  val loc = IntArray(N + 1)
  repeat(N) { loc[i()] = it }

  val lis = IntArray(N)
  var len = 0
  repeat(N) {
    val x = loc[i()]
    if (len == 0 || x > lis[len - 1]) lis[len++] = x
    else updateLis(lis, 0, len - 1, x)
  }

  print(len)
}

fun updateLis(lis: IntArray, s: Int, e: Int, x: Int) {
  var l = s
  var r = e

  while (l < r) {
    val m = (l + r) shr 1
    when {
      x > lis[m] -> l = m + 1
      else -> r = m
    }
  }

  lis[l] = x
}
