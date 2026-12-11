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
  val bases = mutableListOf<Int>()
  var x = 1
  while (x * x <= N) bases.add(x++)

  val cnter = IntArray(N + 1) { it }

  for (n in 4..N) {
    var minCnt = n
    for (i in bases.lastIndex downTo 0) {
      val b = bases[i]
      val sqrd = b * b
      if (sqrd > n) continue
      val rmn = n - sqrd
      val nxt = 1 + cnter[rmn]
      if (nxt < minCnt) minCnt = minOf(minCnt, nxt)
      else break

    }
    cnter[n] = minCnt
  }

  w(cnter[N])
  O.flush()
}

//      println("[$N] = $n ($sqrd)")

/**
[IN]
42
[OUT]
3

[IN]
78
[OUT]
3
 */
