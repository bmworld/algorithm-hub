package 백준.Silver.no2012

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 20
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

const val WS = 19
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

fun abs(x: Int): Int = if (x < 0) -x else x

fun main() {
  val N = i()
  val cnds = IntArray(N + 1)
  var m = 500_000
  var M = 1
  repeat(N) {
    val x = i()
    cnds[x]++
    if (x < m) m = x
    if (x > M) M = x
  }
  var ans = 0L
  var r = 1
  for (x in m..M) {
    val cnt = cnds[x]
    ans += abs(r * cnt + (cnt - 1) * cnt / 2 - x * cnt)
    r += cnt
  }

  w(ans)
  O.flush()
}
