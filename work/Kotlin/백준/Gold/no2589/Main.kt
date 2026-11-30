package 백준.Gold.no2589

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 14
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

fun isLand(): Boolean {
  var b: Byte
  while (r().also { b = it } >= 10) when (b) {
    W, L -> break
    else -> continue
  }
  return b != W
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

const val W: Byte = 87
const val L: Byte = 76
const val EMPTY = -1
const val POS_SEP = 100
val dr = intArrayOf(0, 1, 0, -1)
val dc = intArrayOf(1, 0, -1, 0)
fun main() {
  var ans = 0

  val R = i()
  val C = i()
  fun pos(r: Int, c: Int): Int = r * C + c
  val cnds = IntArray(R * C)
  var cndSize = 0
  val land = BooleanArray(R * C) { i -> isLand().also { if (it) cnds[cndSize++] = i } }

  val q = IntArray(cndSize)
  val ch = IntArray(R * C) { EMPTY }

  repeat(cndSize) { trsctn ->
    val p = cnds[trsctn]
    val r = p / C
    val c = p % C

    var qh = 0
    var qt = 0
    q[qt++] = r * POS_SEP + c
    ch[p] = trsctn

    var dist = 0
    while (qh < qt) {
      val sizeByDist = qt - qh
      repeat(sizeByDist) {
        val r1c1 = q[qh++]
        val r1 = r1c1 / POS_SEP
        val c1 = r1c1 % POS_SEP
        repeat(4) { j ->
          val r2 = r1 + dr[j]
          val c2 = c1 + dc[j]
          if (r2 !in 0 until R || c2 !in 0 until C) return@repeat
          val p2 = pos(r2, c2)
          if (!land[p2] || ch[p2] == trsctn) return@repeat
          ch[p2] = trsctn
          q[qt++] = r2 * POS_SEP + c2
        }
      }
      if (qh < qt) dist++
    }

    if (dist > ans) ans = dist
  }

  w(ans)
  O.flush()
}
