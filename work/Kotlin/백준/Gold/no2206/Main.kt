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
const val CNT_SEP = UNARMED * 10L
const val INF = Int.MAX_VALUE
val dr = intArrayOf(0, 1, 0, -1)
val dc = intArrayOf(1, 0, -1, 0)

fun main() {

  val R = i()
  val C = i()
  val size = R * C
  val end = size - 1
  val wall = BooleanArray(size) { isWall() }

  if (size == 1) {
    w(1)
    O.flush()
    return
  }

  val cnter = IntArray(size * 2) { INF }
  fun encode(cnt: Int, armed: Boolean, pos: Int): Long =
    cnt * CNT_SEP + (if (armed) ARMED else UNARMED) + pos

  val h = MinHeap(size * 2)
  h.push(encode(1, !wall[0], 0))

  var ans = -1
  bfs@ while (h.isNotEmpty()) {
    val capos = h.pop()
    val apos = (capos % CNT_SEP).toInt()
    val a = apos / UNARMED == ARMED
    val pos = apos % UNARMED
    val r = pos / C
    val c = pos % C
    val cnt = (capos / CNT_SEP).toInt() + 1

    for (i in 0..3) {
      val nr = r + dr[i]
      val nc = c + dc[i]
      if (nr !in 0 until R || nc !in 0 until C) continue

      var na = a

      val npos = nr * C + nc
      val armedPos = npos * 2
      val unarmedPos = armedPos + 1

      if (wall[npos]) {
        if (!na || cnt >= cnter[armedPos] || cnt >= cnter[unarmedPos]) continue
        cnter[armedPos] = cnt
        cnter[unarmedPos] = cnt
        na = false
      } else {
        if (cnt >= cnter[armedPos]) continue

        cnter[
          if (na) armedPos
          else unarmedPos
        ] = cnt
      }

      if (npos == end) {
        ans = cnt
        break@bfs
      } else h.push(encode(cnt, na, npos))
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

/**
[IN]
6 3
000
001
011
010
000
000
[OUT]
8

[IN]
2 6
010010
000110
[OUT]
9
 */

fun printArr(a: IntArray, R: Int, C: Int) {
  repeat(R) { r ->
    repeat(C) { c ->
      val cnt = a[r * C + c]
      print("${if (cnt == INF) 0 else cnt} ")
    }
    println()
  }
}

// ======================================================================
//  printArr(cnts, R, C)
// ======================================================================
