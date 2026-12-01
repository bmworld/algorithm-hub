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
const val EMPTY = -1
const val MAX_R = 8
const val ALPH_CNT = 26
fun main() {

  val N = i()
  var R = 0
  val C = ALPH_CNT
  val seen = BooleanArray(C)
  val cnds = IntArray(C)
  var cndCnt = 0
  val cnter = IntArray(C)
  fun addCnt(r: Int, c: Int) {
    cnter[c] += pow(10, r)
    if (!seen[c]) {
      seen[c] = true
      cnds[cndCnt++] = c
    }
  }

  val words = Array(N) {
    val word = IntArray(MAX_R) { EMPTY }
    var b: Byte
    var len = 0
    while (r().also { b = it } >= A) word[len++] = b - A
    if (len > R) R = len
    repeat((len + 1) / 2) { l ->
      val r = len - (l + 1)
      if (l == r) addCnt(l, word[l])
      else {
        val lc = word[l]
        val rc = word[r]
        word[l] = rc
        word[r] = lc
        addCnt(l, rc)
        addCnt(r, lc)
      }
    }

    word
  }

  var ans = 0
  for (d in 9 downTo 1) {
    var max = 0
    var winner = 0
    repeat(cndCnt) { i ->
      val acc = cnter[cnds[i]] * d
      if (acc > max) {
        max = acc
        winner = i
      }
    }

    var rmn = 0
    repeat(cndCnt--) { i ->
      if (i == winner) ans += max else cnds[rmn++] = cnds[i]
    }
  }

  w(ans)
  O.flush()
}

fun pow(base: Int, exp: Int): Int {
  var v = 1
  var a = base
  var b = exp
  while (b > 0) {
    if (b % 2 == 1) v *= a
    a *= a
    b /= 2
  }

  return v
}

/**
[IN]
2
KWQQR
NPQEREP
[OUT]
9940131

[IN]
4
KRRRT
TQTQK
MTK
D
[OUT]
185349
 */
