package 백준.Gold.no2623

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 18
const val OBS = 1 shl 12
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

var b: Byte = 0
val NUM = 48..57
fun i(): Int {
  var x = 0
  while (r().also { b = it } in NUM) x = x * 10 + b - 48
  return x
}

const val WS = 10
val WB = ByteArray(WS + 1) { 10 }
fun w(n: Int) {
  var x = if (n < 0) n else -n
  var pos = WS - 1
  do {
    WB[pos--] = (48 - x % 10).toByte()
    x /= 10
  } while (x < 0)
  O.write(WB, ++pos, WS - pos + 1)
}

const val EMPTY = -1
const val ORPHANT = 0
fun main() {
  val C = i()
  val R = i()
  val eHead = IntArray(1 + C) { EMPTY }
  val eNext = IntArray(R * C)
  val eDstn = IntArray(R * C)
  val pCnt = IntArray(1 + C)

  var e = 0
  repeat(R) {
    val pdOpinions = i()
    var p = i()
    repeat(pdOpinions - 1) {
      val c = i()
      pCnt[c]++
      val h = eHead[p]
      eHead[p] = e
      eDstn[e] = c
      eNext[e] = if (h == EMPTY) EMPTY else h
      p = c
      e++
    }
  }

  val cnds = IntArray(C)
  var cndCnt = 0

  val q = IntArray(C)
  var sz = 0
  repeat(C) {
    val p = it + 1
    if (pCnt[p] != ORPHANT) return@repeat
    if (eHead[p] != EMPTY) q[sz++] = p
    cnds[cndCnt++] = p
  }

  while (sz > 0) {
    val p = q[--sz]
    var e = eHead[p]
    while (e != EMPTY) {
      val c = eDstn[e]
      if (--pCnt[c] == ORPHANT) q[sz++] = c.also { cnds[cndCnt++] = it }
      e = eNext[e]
    }
  }

  if (cndCnt == C) repeat(C) { w(cnds[it]) } else w(0)
  O.flush()
}

/**
[I]
10 3
3 1 2 3
3 10 5 2
2 3 10
[O]
0  ('2' 순서를 정할 수 없음)
 */
