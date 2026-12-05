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

const val ARMED = 0
const val UNARMED = 1_000_000
const val DIST_SEP = UNARMED * 10L
const val INF = Int.MAX_VALUE
val dr = intArrayOf(0, 1, 0, -1)
val dc = intArrayOf(1, 0, -1, 0)

fun main() {

  val R = i()
  val C = i()
  val size = R * C
  val end = size - 1
  val wall = BooleanArray(size) { isWall() }
  val cnts = IntArray(size) { INF }
  fun pos(r: Int, c: Int) = r * C + c

  /**
  우선순위: 종점과 근접 > 무장
  - 거리(4): 1~1999
  - 무장(1): 0, 1
  - 위치(6): 0~999999
   */
  val h = MinHeap(size * 2)
  fun encode(r: Int, c: Int, armed: Boolean): Long =
    (R - r + C - c - 2) * DIST_SEP + (if (armed) ARMED else UNARMED) + pos(r, c)

  h.push(encode(0, 0, !wall[0]))
  cnts[0] = 1

  var found = false
  bfs@ while (h.isNotEmpty()) {
    val dapos = h.pop()
    val apos = (dapos % DIST_SEP).toInt()
    val a = apos / UNARMED == ARMED
    val pos = apos % UNARMED
    val r = pos / C
    val c = pos % C
    var cnt = 1 + cnts[pos]
    if (!a && cnt < UNARMED) cnt += UNARMED

    for (i in 0..3) {
      val nr = r + dr[i]
      val nc = c + dc[i]
      if (nr !in 0 until R || nc !in 0 until C) continue
      val npos = pos(nr, nc)

      var na = a
      if (wall[npos]) {
        if (!a) continue
        na = false
      }

      if (cnt >= cnts[npos]) continue
      else cnts[npos] = cnt

      if (npos == end) {
        found = true
        w(cnt % UNARMED)
        break@bfs
      } else h.push(encode(nr, nc, na))
    }
  }

  if (!found) w(-1)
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
