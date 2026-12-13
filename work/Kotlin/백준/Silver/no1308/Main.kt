package 백준.Silver.no1308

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

val GG = "gg".toByteArray()
val D_ = "D-".toByteArray()

val mCnt = intArrayOf(0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31)
  .also { for (i in 2 until it.size) it[i] = it[i] + it[i - 1] }

fun main() {

  val y1 = i()
  val m1 = i()
  val d1 = i()

  val y2 = i()
  val m2 = i()
  val d2 = i()

  if (needGG(y1, m1, d1, y2, m2, d2)) O.write(GG)
  else {
    O.write(D_)
    val e = ymdCnt(y2, m2, d2)
    val s = ymdCnt(y1, m1, d1)
    val lyDays = lyCnt(y1, m1, d1, y2, m2, d2)
    w(e - s + lyDays)
  }

  O.flush()
}

fun needGG(y1: Int, m1: Int, d1: Int, y2: Int, m2: Int, d2: Int) =
  y1 + 1000 < y2 || y1 + 1000 == y2 && (m1 < m2 || m1 == m2 && d1 <= d2)

fun ymdCnt(y: Int, m: Int, d: Int): Int = y * 365 + mdCnt(m, d)

fun mdCnt(m: Int, d: Int): Int = mCnt[m - 1] + d

/** 윤년 개수 계산*/
fun lyCnt(y1: Int, m1: Int, d1: Int, y2: Int, m2: Int, d2: Int): Int {
  fun lyCntUntil(y: Int) = y / 4 - y / 100 + y / 400

  var cnt = lyCntUntil(y2 - 1) - lyCntUntil(y1 - 1)
  if (isLyYear(y1) && m1 > 2) cnt--
  if (isLyYear(y1) && m2 > 2) cnt++
  return cnt
}

fun isLyYear(y: Int) = (y % 400 == 0 || y % 100 != 0 && y % 4 == 0)
