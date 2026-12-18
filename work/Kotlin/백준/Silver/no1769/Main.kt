package 백준.Silver.no1769

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 20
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


const val WS = 10
val WB = ByteArray(WS + 1) { 10 }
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

const val ZERO: Byte = 48
fun main() {
  val cntr = IntArray(10)
  var b: Byte
  while (r().also { b = it } >= ZERO) cntr[b - ZERO]++

  var rmn = Int.MAX_VALUE
  var processed = 0

  while (rmn >= 10) {
    var sum = 0
    var digitCnt = cntr[0]

    repeat(9) {
      val n = 1 + it
      val c = cntr[n]
      sum += n * c
      digitCnt += c
      cntr[n] = 0
    }

    rmn = sum
    while (sum > 0) {
      cntr[sum % 10]++
      sum /= 10
    }

    if (digitCnt > 1) processed++
  }

  w(processed)
  O.write((if (rmn % 3 == 0) "YES" else "NO").toByteArray())
  O.flush()
}
