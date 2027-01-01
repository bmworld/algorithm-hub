package 백준.Gold.no2056

import java.io.BufferedInputStream

const val IBS = 1 shl 22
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

const val EMPTY = -1
const val MAX_K = 100
fun main() {
  val N = i()
  val C = 1 + N
  val rmns = IntArray(C)
  val times = IntArray(C)
  val eHead = IntArray(C) { EMPTY }
  val eNext = IntArray(N * MAX_K)
  val eDstn = IntArray(N * MAX_K)

  var e = 0
  repeat(N) { i ->
    val c = i + 1
    times[c] = i()

    val cnt = i()
    rmns[c] = cnt
    repeat(cnt) {
      val p = i()
      val h = eHead[p]
      eHead[p] = e
      eDstn[e] = c
      eNext[e] = if (h != EMPTY) h else EMPTY
      e++
    }
  }

  val h = MinHeap(N)
  repeat(N) { i ->
    val p = i + 1
    if (rmns[p] == 0) h.push(times[p].toLong() * C + p)
  }

  var ans = 0
  while (h.isNotEmpty()) {
    val tp = h.pop()
    val t = tp / C
    val p = (tp % C).toInt()
    var e = eHead[p]
    while (e != EMPTY) {
      val c = eDstn[e]
      if (--rmns[c] == 0) h.push((t + times[c]) * C + c)
      e = eNext[e]
    }

    if (!h.isNotEmpty()) ans = t.toInt()
  }

  print(ans)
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
