package 백준.Gold.no2252

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 23
const val OBS = 1 shl 17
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
val WB = ByteArray(WS + 1) { 32 }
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
  val N = i()
  val M = i()
  val eHead = IntArray(1 + N) { EMPTY }
  val eNext = IntArray(M)
  val eDstn = IntArray(M)
  val pCnt = IntArray(1 + N)

  repeat(M) { e ->
    val p = i()
    val c = i()
    pCnt[c]++

    val h = eHead[p]
    eHead[p] = e
    eDstn[e] = c
    eNext[e] = if (h != EMPTY) h else EMPTY
  }

  val q = IntArray(N)
  var qh = 0
  var qt = 0
  repeat(N) {
    val x = it + 1
    if (pCnt[x] == ORPHANT) q[qt++] = x.also { w(it) }
  }

  while (qh < qt) {
    val p = q[qh++]
    var e = eHead[p]
    while (e != EMPTY) {
      val c = eDstn[e]
      if (--pCnt[c] == ORPHANT) q[qt++] = c.also { w(it) }
      e = eNext[e]
    }
  }

  O.flush()
}

/**
[I]
9 9
9 5
6 1
6 7
6 2
8 7
2 4
1 5
1 4
1 3
[O]
6 8 9 2 1 7 3 4 5
 */
