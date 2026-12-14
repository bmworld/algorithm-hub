package 백준.Silver.no2012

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

val NUM = 48..57
fun i(): Int {
  var b: Byte
  var v = 0
  var s = 1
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

fun abs(x: Int): Int = if (x < 0) -x else x

fun main() {
  val N = i()

  val ranked = BooleanArray(N)
  val dubs = IntArray(N)
  var rmn = 0
  repeat(N) {
    val x = i() - 1
    if (!ranked[x]) ranked[x] = true
    else {
      dubs[x]++
      rmn++
    }
  }

  var ans = 0
  var dubX = 0
  l@ for (x in 0 until N) {
    if (ranked[x]) continue
    while (dubX < N) {
      if (dubs[dubX] == 0) {
        dubX++
        continue
      }

      dubs[dubX]--
      ranked[dubX] = true
      ans += abs(x - dubX)

      if (--rmn == 0) break@l
      else continue@l
    }
  }

  w(ans)
  O.flush()
}
