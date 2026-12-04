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
    val NUM = it + 1
    val ch = IntArray(N)
    var isValid = true
    repeat(N) { r ->
      repeat(N) { c ->
        val x = i()
        val p = pos(r, c)
        if (isValid) {
          isValid = check(ch, x, r, c)
          arr[p] = x
        }
      }
    }

    O.write(CASE)
    w(NUM)
    O.write(IS)
    O.write(if (isValid) CORRECT else INCORRECT)
  }

  O.flush()
}

fun pos(r: Int, c: Int): Int = r * N + c
fun square(r: Int, c: Int): Int = (r / 3) * 3 + c / 3
fun mergeFlag(ch: IntArray, r: Int, c: Int, b: Int): Int {
  val f1 = ch[r]
  val f2 = ch[c] shr N
  val f3 = ch[b] shr (2 * N)
  return f1 or f2 or f3
}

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
