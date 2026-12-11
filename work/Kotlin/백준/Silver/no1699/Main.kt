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

val MAX_BASE = 317
fun main() {

  var N = i()
  val bases = IntArray(MAX_BASE + 1)
  bases[1] = 1

  var x = 2
  while (x * x <= N) {
    bases[x] = x * x
    x++
  }

  var ans = 0
  for (n in --x downTo 1) {
    val sqrd = bases[n]
    if (sqrd <= N) {
      val t = N / sqrd
      N -= sqrd * t
      ans += t
    } else if (N == 0) break
  }

  w(ans)
  O.flush()
}
