package 백준.Bronze.no27160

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

val fBuf = CharArray(11)
fun f(): Int {
  var b: Byte
  var i = 0
  while (r().also { b = it } >= A) fBuf[i++] = b.toInt().toChar()
  return when (fBuf[0]) {
    'B' -> 0
    'L' -> 1
    'P' -> 2
    else -> 3
  }
}

const val A = 65
val YES = "YES".toByteArray()
val NO = "NO".toByteArray()

fun main() {

  val fruit = IntArray(4)
  val N = i()
  repeat(N) {
    fruit[f()] += i()
  }

  var valid = false
  for (cnt in fruit) if (cnt == 5) {
    valid = true
    break
  }

  O.write(if (valid) YES else NO)
  O.flush()
}
