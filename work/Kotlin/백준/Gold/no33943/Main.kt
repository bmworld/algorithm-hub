package 백준.Gold.no33943

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 14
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

const val MAX_M = 10_000
const val MP = 1_000
const val MN = -MP
const val NOT_FOUND = -1
fun main() {

  val N = i()
  var M = i()
  val neg = if (M < 0) {
    M = -M
    true
  } else false

  fun cPos(x: Int): Int = x - MN
  val ch = BooleanArray(-MN + MP + 1)
  ch[cPos(0)] = true

  val c = IntArray(N)
  var cSz = 0

  var Mp = 0
  var Mn = 0
  repeat(N) {
    val x = i() * if (neg) -1 else 1
    val cp = cPos(x)
    if (ch[cp]) return@repeat
    ch[cp] = true

    c[cSz++] = x
    if (x > Mp) Mp = x
    if (x < Mn) Mn = x
  }

  if (M == 0) {
    w(0)
    O.flush()
    return
  } else if (M < 0 && Mn >= 0 || M > 0 && Mp <= 0) {
    w(-1)
    O.flush()
    return
  }

  val mp = maxOf(1, M, Mp)
  val mn = minOf(-1, M, Mn)
  val mrgn = MAX_M + MP
  val INF = 1 + mrgn
  val dp = IntArray(2 * mrgn + 1) { INF }
  fun pos(x: Int): Int = x + mrgn
  dp[pos(0)] = 0

  var ans = NOT_FOUND
  fun dfs(s: Int, cnt: Int, accM: Int) {
    val accCnt = cnt * (s + 1)

    for (i in s until cSz) {
      if (ans != NOT_FOUND) return
      val m = cnt * c[i] + accM
      if (abs(m) > mrgn || m >= dp[pos(m)]) continue
      dp[pos(m)] = accCnt
      if (m == M) {
        ans = accCnt
        return
      }

      if (abs(M - m) <= mrgn) {
        val rmnCnt = dp[pos(M - m)]
        if (rmnCnt != INF) {
          ans = accCnt + rmnCnt
          return
        }
      }

      dfs(i + 1, cnt, m)
    }
  }

  l@ for (cnt in 1..maxOf(mp, -mn, M))
    dfs(0, cnt, 0)

  w(ans)
  O.flush()
}

fun abs(x: Int): Int = if (x < 0) -x else x

/**
[I]
2 1
33 -34
[O]
65

[I]
3 19
4 6 9
[O]
3
 */

//  println("MN=$mn, MP=$mp, mrgn=$mrgn")
//      println("[s=$s] [cnt=$cnt] [acc=$accM] i=$i, cur=$m, mrgn=$mrgn")
