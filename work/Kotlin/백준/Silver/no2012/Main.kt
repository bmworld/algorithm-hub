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
  var x = 0
  while (r().also { b = it } in NUM) x = x * 10 + b - 48
  return x
}

const val WS = 19
val WB = ByteArray(WS)
fun w(
  x: Long
) {
  var v = if (x >= 0) x
  else {
    O.write(45)
    -x
  }
  var pos = WS - 1
  do {
    WB[pos--] = (v % 10 + 48).toByte()
    v /= 10
  } while (v > 0)
  O.write(WB, ++pos, WS - pos)
}

const val MAX = 500_000
const val MIN = 1
fun main() {
  val N = i()
  val cnds = IntArray(MAX + 1)

  var m = MAX
  var M = MIN
  repeat(N) {
    val x = i()
    cnds[x]++
    if (x < m) m = x
    if (x > M) M = x
  }

  var ans = 0L
  var s = 1
  repeat(M - m + 1) {
    val x = m + it
    var cnt = cnds[x]
    if (cnt == 0) return@repeat

    val e = s + cnt - 1

    val de = e - x
    val ds = s - x
    var far = maxOf(abs(de), abs(ds))
    var cls = minOf(abs(de), abs(ds))

    ans += if (de.toLong() * ds < 0) uf(far) + uf(cls) else uf(far) - uf(cls - 1)

    s = e + 1
  }

  w(ans)
  O.flush()
}

private fun uf(x: Int): Long = when {
  x <= 0 -> 0
  else -> x.toLong() * (x + 1) / 2
}

private fun abs(x: Int): Int = if (x < 0) -x else x

/**
[I]
6
5 5 10 10 10 10
[O]
29

[I]
6
1 1 1 2 2 2
[O]
12

[I]
3
2
2
2
[O]
2

 */
