package 백준.Gold.no33943

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 14
const val OBS = 1 shl 4
val I = BufferedInputStream(System.`in`)
val O = BufferedOutputStream(System.`out`, OBS)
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

const val MP = 1_000
const val MN = -MP

fun abs(x: Int): Int = if (x < 0) -x else x

fun main() {

  val N = i()
  var M = i()

  fun cPos(x: Int): Int = x - MN
  val dubCh = BooleanArray(-MN + MP + 1)
  dubCh[cPos(0)] = true

  val c = IntArray(N)
  var ci = 0

  var maxC = 0
  var minC = 0
  repeat(N) {
    val x = i()
    val cp = cPos(x)
    if (dubCh[cp]) return@repeat
    dubCh[cp] = true

    c[ci++] = x
    if (x > maxC) maxC = x
    if (x < minC) minC = x
  }

  if (M == 0) {
    w(0)
    O.flush()
    return
  } else if (M < 0 && minC >= 0 || M > 0 && maxC <= 0) {
    w(-1)
    O.flush()
    return
  }

  val eop = maxOf(0, M) + maxC
  val eon = minOf(0, M) + minC
  val all = -eon + eop + 1
  val ch = BooleanArray(all)
  fun pos(x: Int): Int = x - eon

  val q = IntArray(all)
  var qh = 0
  var qt = 0
  q[qt++] = 0.also { ch[pos(it)] = true }

  var cnt = 0
  bfs@ while (qh < qt) {
    cnt++
    repeat(qt - qh) {
      val m = q[qh++]
      repeat(ci) coins@{ ci ->
        val nm = m + c[ci]
        if (nm > eop || nm < eon || ch[pos(nm)]) return@coins
        ch[pos(nm)] = true
        if (nm == M) {
          w(cnt)
          O.flush()
          return
        } else q[qt++] = nm
      }
    }
  }

  w(-1)
  O.flush()
}

/**
[I]
2 1
999 -1000
[O]
1997
 */
