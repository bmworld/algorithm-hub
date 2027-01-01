package 백준.Gold.no2252

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 22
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

const val ORPHANT = 0
fun main() {
  val N = i()
  val ps = IntArray(1 + N)
  val cs = Array(1 + N) { mutableListOf<Int>() }
  val pCnt = IntArray(1 + N)
  val used = BooleanArray(1 + N)

  repeat(i()) {
    val c = i()
    val p = i()
    ps[c] = p
    pCnt[c]++
    cs[p].add(c)
  }

  val ans = IntArray(N)
  var i = 0

  val q = IntArray(N)
  var qh = 0
  var qt = 0
  repeat(N) {
    val c = it + 1
    if (pCnt[c] == ORPHANT) {
      used[c] = true
      q[qt++] = c
      ans[i++] = c
    }
  }

  while (qh < qt) {
    val p = q[qh++]
    for (c in cs[p]) {
      if (--pCnt[c] == ORPHANT && !used[c]) {
        used[c] = true
        q[qt++] = c
        ans[i++] = c
      }
    }
  }

  repeat(N) { w(ans[N - (it + 1)]) }
  O.flush()
}
