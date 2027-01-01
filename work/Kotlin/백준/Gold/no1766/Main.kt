package 백준.Gold.no1766

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 22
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

  val h = MinHeap(N)
  repeat(N) { i ->
    val p = i + 1
    if (pCnt[p] == 0) h.push(p)
  }

  while (h.isNotEmpty()) {
    val p = h.pop()
    w(p)

    var e = eHead[p]
    while (e != EMPTY) {
      val c = eDstn[e]
      if (--pCnt[c] == 0) h.push(c)
      e = eNext[e]
    }
  }

  O.flush()
}

class MinHeap(size: Int) {

  val heap = IntArray(size + 1)
  val root = 1
  var len = 0

  fun isNotEmpty() = len > 0

  fun push(v: Int) {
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

  fun pop(): Int {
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
[I]
9 2
5 2
2 4
[O]
1 3 5 2 4 6 7 8 9

[I]
4 2
2 1
1 4
[O]
2 1 3 4

[I]
6 2
6 4
2 5
[O]
1 2 3 5 6 4
 */
