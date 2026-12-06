package 백준.Gold.no2206

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 20
const val OBS = 1 shl 5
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

fun isWall(): Boolean {
  var b: Byte
  while (r().also { b = it } !in NUM) {
  }
  return (b - 48) == 1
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

const val MAX_K = 10
const val K_SEP = 1_000_000
const val POS_SEP = K_SEP * 100L
const val INF = Int.MAX_VALUE
val dr = intArrayOf(1, 0, 0, -1)
val dc = intArrayOf(0, 1, -1, 0)

fun main() {

  val R = i()
  val C = i()
  val K = 1
  val size = R * C
  val end = size - 1
  val wall = BooleanArray(size) { isWall() }

  if (size == 1) {
    w(1)
    O.flush()
    return
  }

  val cnterCap = K + 1
  val cnter = IntArray(size * cnterCap) { INF }

  fun encode(pos: Int, k: Int, cnt: Int): Long =
    pos * POS_SEP + (MAX_K - k) * K_SEP + cnt

  val q = MinHeap(size * cnterCap)
  q.push(encode(0, if (wall[0]) 0 else 1, 1))

  cnter[0] = 1

  var ans = INF
  bfs@ while (q.isNotEmpty()) {
    val pkc = q.pop()
    val pos = (pkc / POS_SEP).toInt()
    val kc = pkc % POS_SEP
    val k = MAX_K - (kc / K_SEP).toInt()
    val usedK = K - k
    val cnt = (kc % K_SEP).toInt()
    val nCnt = cnt + 1

    val r = pos / C
    val c = pos % C

    drlu@ for (i in 0..3) {
      val nr = r + dr[i]
      val nc = c + dc[i]
      if (nr !in 0 until R || nc !in 0 until C) continue

      var nk = k
      val npos = nr * C + nc

      if (wall[npos]) {
        if (nk == 0) continue@drlu
        else nk--
      }

      if (!cntValidator(cnter, usedK, npos, nCnt, cnterCap)) continue@drlu

      cnter[npos * cnterCap + usedK] = nCnt

      if (npos == end) {
        ans = minOf(ans, nCnt)
      } else q.push(encode(npos, nk, nCnt))
    }
  }

  w(if (ans == INF) -1 else ans)
  O.flush()
}

fun cntValidator(cnter: IntArray, usedK: Int, pos: Int, cnt: Int, cnterCap: Int): Boolean {
  val i = pos * cnterCap
  for (used in 0..usedK)
    if (cnt >= cnter[i + used]) return false

  return true
}


class MinHeap(size: Int) {

  val heap = LongArray(size + 1)
  val root = 1
  var len = 0

  fun isNotEmpty() = len > 0

  fun push(v: Long) {
    var ci = ++len
    heap[len] = v
    while (ci > root) {
      val pi = ci shr 1
      val p = heap[pi]
      val c = heap[ci]
      if (p > c) {
        heap[pi] = c
        heap[ci] = p
        ci = pi
      } else break
    }
  }

  fun pop(): Long {
    if (len == 0) return 0
    val v = heap[root]
    val x = heap[len--]

    var pi = root
    var ci = root shl 1
    while (ci <= len) {
      val ri = ci + 1
      if (ri <= len && heap[ri] < heap[ci]) ci++
      if (heap[ci] >= x) break
      heap[pi] = heap[ci]
      pi = ci
      ci = pi shl 1
    }
    heap[pi] = x
    return v
  }
}

/**
[IN]
2 6
010010
000110
[OUT]
9

[IN]
5 2
00
10
01
01
00
[OUT]
6

[IN]
3 5
01000
00011
10000
[OUT]
7
 */
