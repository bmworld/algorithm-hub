package 백준.Silver.no11501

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

const val NL = 10
const val MAX = 10_000
fun main() {

  repeat(i()) {
    val N = i()
    var max = 0
    var min = MAX

    val ch = BooleanArray(N)
    val price = IntArray(N)
    val posByPrice = Array(MAX + 1) { mutableListOf<Int>() }
    repeat(N) { i ->
      val p = i()
      price[i] = p
      posByPrice[p].add(i)
      if (p > max) max = p
      if (p < min) min = p
    }

    var ans = 0L
    repeat(max - min + 1) {
      val p1 = max - it
      for (i in posByPrice[p1]) if (!ch[i]) {
        ch[i] = true
        for (j in i - 1 downTo 0) {
          val p2 = price[j]
          if (p2 >= p1) break
          ch[j] = true
          ans += p1 - p2
        }
      }
    }
    w(ans)
    O.write(NL)
  }
  O.flush()
}
