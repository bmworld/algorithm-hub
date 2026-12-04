package 백준.Silver.no9291

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 14
const val OBS = 1 shl 13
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

fun getNum(): Int {
  var b: Byte
  while (r().also { b = it } !in NUM) {
  }
  return b - 48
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

const val N = 9
const val NUM_MASK = (1 shl N) - 1

val CASE = "Case ".toByteArray()
val IS = ": ".toByteArray()
val CORRECT = "CORRECT\n".toByteArray()
val INCORRECT = "INCORRECT\n".toByteArray()

fun main() {

  val arr = IntArray(N * N)
  repeat(i()) {
    val X = it + 1
    val ch = IntArray(N)
    var isValid = true
    repeat(N) { r ->
      repeat(N) { c ->
        val x = getNum()
        if (isValid) {
          isValid = check(ch, x, r, c)
          arr[pos(r, c)] = x
        }
      }
    }

    O.write(CASE)
    w(X)
    O.write(IS)
    O.write(if (isValid) CORRECT else INCORRECT)
  }

  O.flush()
}

fun pos(r: Int, c: Int): Int = r * N + c
fun square(r: Int, c: Int): Int = (r / 3) * 3 + c / 3
fun mergeFlag(ch: IntArray, r: Int, c: Int, b: Int): Int =
  ch[r] or (ch[c] shr N) or (ch[b] shr (2 * N))

fun check(ch: IntArray, x: Int, r: Int, c: Int): Boolean {
  val b = square(r, c)
  val flag = 1 shl (x - 1)
  val used = NUM_MASK and mergeFlag(ch, r, c, b)
  if (used and flag != 0) return false

  ch[r] = ch[r] or flag
  ch[c] = ch[c] or (flag shl N)
  ch[b] = ch[b] or (flag shl (2 * N))

  return true
}
