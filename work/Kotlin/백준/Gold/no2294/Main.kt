package 백준.Gold.no2294

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 10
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

const val EMPTY = 0
const val IMPOSSIBLE = -1
const val INF = Int.MAX_VALUE
fun main() {

  val N = i()
  val K = i()
  val ch = BooleanArray(K + 1)
  val c = IntArray(N)
  var ci = 0
  repeat(N) {
    val x = i()
    if (x <= K && !ch[x]) {
      ch[x] = true
      c[ci++] = x
    }
  }

  if (ci == 0) {
    w(IMPOSSIBLE)
    O.flush()
    return
  }

  qs(c, 0, ci - 1)

  val dp = IntArray(K + 1) { INF }
  dp[0] = 0

  var i = IMPOSSIBLE
  for (k in c[0]..K) {
    if (ch[k]) i++
    for (j in i downTo 0) {
      val x = c[j]
      val rmn = k % x
      val rCnt = dp[rmn]
      if (rmn > 0 && rCnt == INF) continue
      dp[k] = minOf(dp[k], k / x + rCnt)
    }
  }

  val ans = dp[K]
  w(if (ans == INF) IMPOSSIBLE else ans)
  O.flush()
}

fun qs(
  a: IntArray,
  l: Int,
  r: Int,
) {
  if (l >= r) return
  val p = (l + r) shr 1
  val piv = a[p]
  swap(a, p, r)

  var m = l
  for (i in l until r) if (a[i] < piv) swap(a, m++, i)
  if (piv < a[m]) swap(a, m, r)

  qs(a, l, m - 1)
  qs(a, m + 1, r)
}

fun swap(
  a: IntArray,
  i: Int,
  j: Int,
) {
  val tmp = a[i]
  a[i] = a[j]
  a[j] = tmp
}

//    println("dp[$k] ${dp[k]}")
