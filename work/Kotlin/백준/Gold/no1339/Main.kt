package 백준.Gold.no1339

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 7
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

const val A = 65
const val NL: Byte = 10
const val MAX_LEN = 8
const val EMPTY = -1
const val ALPH_CNT = 26
fun main() {

  val N = i()
  var maxLen = 0
  val mapper = IntArray(ALPH_CNT) { EMPTY }
  val words = Array(N) {
    var len = 0
    var b: Byte
    val word = IntArray(MAX_LEN) { EMPTY }
    while (r().also { b = it } >= NL) {
      if (b == NL) break
      word[len++] = b - A
    }
    if (len > maxLen) maxLen = len

    repeat(len / 2) { l ->
      val r = len - (l + 1)
      val tmp = word[l]
      word[l] = word[r]
      word[r] = tmp
    }

    word
  }

  var x = 9
  for (digit in maxLen - 1 downTo 0) {
    val cnter = IntArray(ALPH_CNT)
    var maxCnt = 0
    for (word in words) {
      val c = word[digit]
      if (c != EMPTY && mapper[c] == EMPTY) maxCnt = maxOf(maxCnt, ++cnter[c])
    }

    if (maxCnt > 0)
      for (c in 0 until ALPH_CNT)
        if (cnter[c] == maxCnt) mapper[c] = x--
  }

  var ans = 0
  for (w in words) {
    var num = 0
    for (i in MAX_LEN - 1 downTo 0) {
      val c = w[i]
      if (c == EMPTY) continue
      num = num * 10 + mapper[c]
    }
    ans += num
  }

  w(ans)
  O.flush()
}

//      println("[$w] ${(c + A).toChar()} -> $c -> ${mapper[c]}")
