package 백준.Gold.no24885

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 7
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

const val WS = 20
val WB = ByteArray(WS)
fun w(
  num: Long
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
  val M = i()
  val K = i()

  val price = IntArray(N) { i() }
  val bal = LongArray(N)
  val debt = LongArray(N)
  bal[0] = M.toLong()

  var ans = M.toLong()

  for (cur in 1 until N) {
    val prv = cur - 1

    val p = price[cur]
    val pp = price[prv]
    val pb = bal[prv]
    val pd = debt[prv]
    val maxB = (pb - pd) * (K + 1)
    val b = if (maxB >= pp) p * (maxB / pp) + (maxB % pp) else 0
    val d = (pb - pd) * K

    if (pb - pd < b - d) {
      bal[cur] = b
      debt[cur] = d
    } else {
      bal[cur] = pb
      debt[cur] = pd
    }

    if (b > ans) ans = b
  }

  w(ans)
  O.flush()
}

/**
[IN]
3 627 3
803 615 116
[OUT]
1944
 */
