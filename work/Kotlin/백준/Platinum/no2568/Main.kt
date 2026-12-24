package 백준.Platinum.no2568

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 20
const val OBS = 1 shl 16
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
val WB = ByteArray(WS + 1) { 10 }
fun w(n: Int) {
  var x = if (n < 0) n else -n
  var pos = WS - 1
  do {
    WB[pos--] = (48 - x % 10).toByte()
    x /= 10
  } while (x < 0)
  O.write(WB, ++pos, WS - pos + 1)
}

const val KEPT = -2
const val EMPTY = -1
fun main() {
  val N = i()
  val A = IntArray(N)
  val B = IntArray(N)
  repeat(N) {
    val a = i()
    val b = i()
    A[it] = a
    B[it] = b
  }

  MergeSorter(A, B).sort()

  val tracer = IntArray(N)
  fun mark(pos: Int, lisPos: Int) {
    tracer[pos] = lisPos
  }

  val lis = IntArray(N)
  var i = 0
  repeat(N) { pos ->
    val b = B[pos]
    when {
      i == 0 || b > lis[i - 1] -> {
        mark(pos, i)
        lis[i++] = b
      }
      else -> updateLis(lis, b, i - 1).also { mark(pos, it) }
    }
  }

  w(N - i)

  var lisPos = i - 1

  for (pos in N - 1 downTo 0)
    if (pos == 0 || tracer[pos] == lisPos && tracer[pos] >= tracer[pos - 1]) {
      tracer[pos] = KEPT
      if (--lisPos == 0) break
    }

  repeat(N) { if (tracer[it] != KEPT) w(A[it]) }

  O.flush()
}

private fun updateLis(lis: IntArray, x: Int, e: Int): Int {
  var l = 0
  var r = e
  while (l < r) {
    val m = (l + r) ushr 1
    when {
      x > lis[m] -> l = m + 1
      else -> r = m
    }
  }
  lis[l] = x
  return l
}

class MergeSorter(private val a: IntArray, private val b: IntArray) {

  private val t = IntArray(a.size)
  private val t2 = IntArray(b.size)

  fun sort(l: Int = 0, r: Int = a.lastIndex) {
    sortRange(l, r)
  }

  private fun merge(l: Int, r: Int, end: Int) {
    var li = l
    var ri = r + 1
    var ti = 0

    while (li <= r && ri <= end) {
      if (a[li] <= a[ri]) {
        t2[ti] = b[li]
        t[ti++] = a[li++]
      } else {
        t2[ti] = b[ri]
        t[ti++] = a[ri++]
      }
    }

    while (li <= r) {
      t2[ti] = b[li]
      t[ti++] = a[li++]
    }
    while (ri <= end) {
      t2[ti] = b[ri]
      t[ti++] = a[ri++]
    }

    System.arraycopy(t, 0, a, l, ti)
    System.arraycopy(t2, 0, b, l, ti)
  }

  private fun sortRange(l: Int, r: Int) {
    if (l >= r) return
    val m = (l + r) / 2
    sortRange(l, m)
    sortRange(m + 1, r)
    merge(l, m, r)
  }
}
