package 백준.Silver.no1699

import java.io.BufferedInputStream
import java.io.BufferedOutputStream
import kotlin.math.sqrt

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
  val sqrds = IntArray(sqrt(N.toDouble()).toInt() + 1)
  val cnter = IntArray(N + 1)

  var b = 1
  var s = 1
  while (s <= N) {
    sqrds[b] = s
    val ns = (b + 1) * (b + 1)

    repeat(ns - s) {
      val x = s + it
      var cnt = x
      for (b2 in b downTo 1) {
        val rmn = x - sqrds[b2]
        val nxt = 1 + cnter[rmn]
        if (nxt < cnt) cnt = nxt
        if (cnt <= 2) break
      }

      if (x == N) {
        w(cnt)
        O.flush()
        return
      } else cnter[x] = cnt
    }

    b++
    s = ns
  }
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

//      println("[$x] base = $b")
