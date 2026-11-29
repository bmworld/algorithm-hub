package 백준.Silver.no11501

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
const val MAX_LEN = 1_000_000
fun main() {

  val chart = ShortArray(MAX_LEN + 1)
  repeat(i()) {
    val n = i()

    var r = 0
    var top = 0
    var lSum = 0L
    var sum = 0L
    repeat(n) { i ->
      val pos = i + 1
      val p = i()
      sum += p
      chart[pos] = p.also {
        if (it > top) {
          top = it
          r = pos
          lSum = sum
        }
      }.toShort()
    }

    var ans = 0L

    var l = 0
    while (l < r) {
      ans += top.toLong() * (r - l) - lSum

      var nxt = 0
      var nr = 0
      lSum = 0
      sum = 0
      repeat(n - r) {
        val pos = r + 1 + it
        val p = chart[pos]
        sum += p
        if (p in nxt..top) {
          nxt = p.toInt()
          nr = pos
          lSum = sum
        }
      }

      l = r
      r = nr
      top = nxt
    }

    w(ans)
    O.write(NL)
  }
  O.flush()
}
