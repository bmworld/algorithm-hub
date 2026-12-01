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
  val cnter = IntArray(MAX_R * C)
  var cndCnt = 0
  fun pos(r: Int, c: Int): Int = r * C + c
  fun addCnt(r: Int, c: Int) {
    cnter[pos(r, c)]++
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

  var d = 9
  val cndsToNum = IntArray(cndCnt)
  val mapper = IntArray(C) { EMPTY }

  repeat(cndCnt) {
    var max = 0
    var winner = 0

    repeat(cndCnt) { i ->
      val c = cnds[i]
      var acc = 0
      for (w in words) {
        var num = 0
        for (j in w.size - 1 downTo 0) {
          val comp = w[j]
          if (comp == EMPTY) continue
          num = num * 10 + if (comp == c) d else 0
        }
        acc += num
      }
      cndsToNum[i] = acc
      if (acc > max) {
        max = acc
        winner = i
      }
    }

    var rmn = 0
    repeat(cndCnt) { i ->
      val c = cnds[i]
      if (i == winner) mapper[c] = d-- else cnds[rmn++] = c
    }

    cndCnt = rmn
  }

  var ans = 0
  for (w in words) {
    var num = 0
    for (i in w.size - 1 downTo 0) {
      val c = w[i]
      if (c != EMPTY) num = num * 10 + mapper[c]
    }
    ans += num
  }

  w(ans)
  O.flush()
}

/**
[IN]
2
KWQQR
NPQEREP

OUT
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
