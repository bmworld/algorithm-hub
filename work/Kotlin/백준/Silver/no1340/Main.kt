package 백준.Silver.no1340

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 5
const val OBS = 1 shl 5
val O = BufferedOutputStream(System.`out`, OBS)
val I = BufferedInputStream(System.`in`)
val IB = ByteArray(IBS)
var Ii = 0
var Il = 0
const val EOF = -1

var b: Byte = 0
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
  while (r().also { b = it } in NUM) v = v * 10 + b - 48
  return v
}

private const val A = 65
fun getM(): Int {
  val m = CharArray(10)

  var i = 0
  while (r().also { b = it } >= A) m[i++] = b.toInt().toChar()
  return when (m[0]) {
    'J' -> when (m[1]) {
      'a' -> 1
      'u' -> when (m[2]) {
        'n' -> 6
        'l' -> 7
        else -> throw IllegalArgumentException()
      }
      else -> throw IllegalArgumentException()
    }
    'F' -> 2
    'M' -> when (m[1]) {
      'a' -> when (m[2]) {
        'r' -> 3
        'y' -> 5
        else -> throw IllegalArgumentException()
      }
      else -> throw IllegalArgumentException()
    }
    'A' -> when (m[1]) {
      'p' -> 4
      'u' -> 8
      else -> throw IllegalArgumentException()
    }
    'S' -> 9
    'O' -> 10
    'N' -> 11
    'D' -> 12
    else -> throw IllegalArgumentException()
  }
}

val daysOfMonth = intArrayOf(0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31)
  .also { for (i in 2 until it.size) it[i] = it[i] + it[i - 1] }

fun isLy(y: Int) = y % 400 == 0 || y % 100 != 0 && y % 4 == 0

fun main() {

  val M = getM()
  val D = i() - 1
  r() // Space
  val Y = i()

  val HH = i()
  val MM = i()

  val now = ((daysOfMonth[M - 1] + D + if (isLy(Y) && M > 2) 1.0 else 0.0) * 24 + HH) * 60 + MM
  val total = (365 + if (isLy(Y)) 1 else 0) * 24 * 60
  print(now / total * 100)
}

/**
[I]
February 29, 2000 00:00
[O]
16.120218579234972

 */
