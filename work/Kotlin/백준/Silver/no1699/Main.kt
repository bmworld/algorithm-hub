package 백준.Silver.no1699

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 4
const val OBS = 1 shl 4
val O = BufferedOutputStream(System.`out`, OBS)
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

val NUM = 48..57
fun i(): Int {
  var v = 0
  var s = 1
  var b: Byte
  while (r().also { b = it } in NUM || b == 45.toByte()) {
    when (b) {
      in NUM -> v = v * 10 + b - 48
      else -> s = -1
    }
  }
  return s * v
}


const val WS = 10
val WB = ByteArray(WS)
fun w(
  num: Int
) {
  var v = if (num >= 0) num
  else {
    O.write(45)
    -num
  }
  var pos = WS - 1
  do {
    WB[pos--] = (v % 10 + 48).toByte()
    v /= 10
  } while (v > 0)
  O.write(WB, ++pos, WS - pos)
}

fun main() {

  val N = i()
  val sz = N + 1
  val bases = IntArray(sz)
  val sqrds = IntArray(sz)
  val minBases = IntArray(sz)
  minBases[1] = 1

  var b = 1
  var s = 1
  while (s <= N) {
    sqrds[b] = s
    bases[s] = b
    val curB = b++
    val ns = b * b
    for (i in s until minOf(ns, sz)) minBases[i] = curB
    s = ns
  }

  val cnter = IntArray(sz) { it }

  for (x in 4..N) {
    var minCnt = x
    val minBase = minBases[x]

    for (b in minBase downTo 1) {
      val s = sqrds[b]
      if (s == 0) continue
      val rmn = x - s
      val nxt = 1 + cnter[rmn]
      if (nxt < minCnt) minCnt = minOf(minCnt, nxt)
      if (minCnt == 1) break
    }
    cnter[x] = minCnt
  }

  w(cnter[N])
  O.flush()
}

/**
[IN]
42
[OUT]
3

[IN]
88
[OUT]
3
 */
