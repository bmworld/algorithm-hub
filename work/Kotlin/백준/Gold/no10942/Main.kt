package 백준.Gold.no10942

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 20
const val OBS = 1 shl 18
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
val WB = ByteArray(WS + 1) { 10 }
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
  O.write(WB, ++pos, WS - pos + 1)
}

fun main() {
  val N = i()
  val board = IntArray(N) { i() }
  val ch = BooleanArray(N * N)
  fun pos(r: Int, c: Int): Int = r * N + c

  fun isPalindrome(s1: Int, s2: Int) {
    var l = s1
    var r = s2
    while (l >= 0 && r < N) {
      if (board[l] != board[r]) break
      ch[pos(l--, r++)] = true
    }
  }

  for (m in 0 until N) {
    ch[pos(m, m)] = true
    isPalindrome(m - 1, m + 1)
    isPalindrome(m, m + 1)
  }

  repeat(i()) {
    val s = i() - 1
    val e = i() - 1
    w(if (ch[pos(s, e)]) 1 else 0)
  }

  O.flush()
}
