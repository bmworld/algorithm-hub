package 백준.Gold.no16933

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
const val POS_SEP = MAX_K * 10

const val DAY = 0
const val NIGHT = 1
const val DAY_PHASE_SEP = POS_SEP * 1_000_000
const val CNT_SEP = DAY_PHASE_SEP * 10L

const val EMPTY = 0
val dr = intArrayOf(0, 0, -1, 1)
val dc = intArrayOf(1, -1, 0, 0)

fun main() {

  val R = i()
  val C = i()
  val K = i()
  val size = R * C
  val end = size - 1
  val wall = BooleanArray(size) { isWall() }

  if (size == 1) {
    w(1)
    O.flush()
    return
  }

  val cnterCap = K + 1
  val cnter = IntArray(size * cnterCap)
  fun encode(cnt: Int, dayPhase: Int, pos: Int, k: Int): Long =
    cnt * CNT_SEP + dayPhase * DAY_PHASE_SEP + pos * POS_SEP + k


  val h = MinHeap(size * cnterCap)
  h.push(encode(1, DAY, 0, K - if (wall[0]) 1 else 0))
  cnter[0] = 1

  var ans = -1
  bfs@ while (h.isNotEmpty()) {
    val cdpk = h.pop()
    val cnt = (cdpk / CNT_SEP).toInt()
    val dpk = (cdpk % CNT_SEP).toInt()
    val d = dpk / DAY_PHASE_SEP
    val pk = dpk % DAY_PHASE_SEP
    val p = pk / POS_SEP
    val k = pk % POS_SEP

    val r = p / C
    val c = p % C

    move@ for (i in 0..3) {
      val nr = r + dr[i]
      val nc = c + dc[i]
      if (nr !in 0 until R || nc !in 0 until C) continue@move

      var nd = d + 1
      var nk = k
      var nCnt = cnt + 1
      val nPos = nr * C + nc

      if (wall[nPos]) {
        if (nk-- == 0) continue@move
        if (d == NIGHT) {
          nd++
          nCnt++
        }
      }

      val nUsedK = K - nk
      val cnterPos = nPos * cnterCap
      if (cnter[cnterPos + nUsedK] != EMPTY) continue@move
      cnter[cnterPos + nUsedK] = nCnt


      if (nPos == end) {
        ans = nCnt
        break@bfs
      } else h.push(encode(nCnt, nd % 2, nPos, nk))
    }
  }

  w(ans)
  O.flush()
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

// ======================================================================

//fun minCntValidator(cnter: IntArray, cnterPos: Int, usedK: Int, cnt: Int): Boolean {
//  for (used in 0..usedK) {
//    val comp = cnter[cnterPos + used]
//    if (comp != EMPTY && cnt >= comp) return false
//  }
//  cnter[cnterPos + usedK] = cnt
//  return true
//}

/**
[IN]
7 3 3
010
000
000
111
100
011
110

[OUT]
9
 */

//    println("[$r,$c] d=$d, k=$k, cnt=$cnt")
//// ======================================================================
//printArr(cnter, R, C, K)
//// ======================================================================
fun printArr(a: IntArray, R: Int, C: Int, K: Int) {
  val CAP = K + 1
  repeat(R) { r ->
    repeat(C) { c ->
      val pos = r * C + c
      repeat(CAP) { k ->
        w(a[pos * CAP + k])
        O.write(32)
      }
      O.write(32)
      O.write(32)

    }
    O.write(10)
  }
  O.write(10)
}
