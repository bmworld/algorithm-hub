package 백준.Silver.no20529

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 19
const val OBS = 1 shl 5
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
val WB = ByteArray(WS + 1).also { it[WS] = 10 }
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
  O.write(WB, ++pos, WS - pos + 1)
}


fun getMBTI(): Int {
  var b: Byte
  var mbti = 0
  while (r().also { b = it } >= A) {
    val c = 1 shl (b - A)
    mbti = mbti or c
  }

  return mbti
}

const val A = 65
const val MAX_N = 100_000

fun main() {

  val stdns = IntArray(MAX_N)
  fun getD(a: Int, b: Int) = 4 - (a and b).countOneBits()
  
  repeat(i()) {
    val N = i()
    repeat(N) { i ->
      stdns[i] = getMBTI()
    }

    var ans = Int.MAX_VALUE
    l@ for (i in 0 until N - 2) {
      val a = stdns[i]
      for (j in i + 1 until N - 1) {
        val b = stdns[j]
        val d1 = getD(a, b)
        for (k in j + 1 until N) {
          val c = stdns[k]
          val r = d1 + getD(a, c) + getD(b, c)
          if (r < ans) {
            ans = r
            if (ans == 0) break@l
          }
        }
      }
    }
    w(ans)
  }
  O.flush()
}
