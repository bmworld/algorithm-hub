package 백준.Gold.no2294

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 10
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

const val IMPOSSIBLE = -1
const val EMPTY = Int.MAX_VALUE
fun main() {

  val N = i()
  val K = i()
  val ch = BooleanArray(K + 1)
  val c = IntArray(N)
  var cSz = 0
  repeat(N) {
    val x = i()
    if (x <= K && !ch[x]) {
      ch[x] = true
      c[cSz++] = x
    }
  }

  val dp = IntArray(K + 1) { EMPTY }
    .also {
      it[0] = 0

      repeat(K) { i ->
        val k = 1 + i
        repeat(cSz) { j ->
          val x = c[j]
          val rmn = k - x
          if (rmn < 0) return@repeat
          val rc = it[rmn]
          if (rc == EMPTY) return@repeat
          it[k] = minOf(it[k], 1 + rc)
        }
      }
    }

  w(if (dp[K] == EMPTY) IMPOSSIBLE else dp[K])
  O.flush()
}

/**
[IN]
5 72
4
16
22
20
32
[OUT]
3
 */

//    println("dp[$k] ${dp[k]}")
