package 백준.Gold.no2565

import java.io.BufferedInputStream

const val IBS = 1 shl 10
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

  val lis = IntArray(N)
  var i = 0
  repeat(N) { pos ->
    val b = B[pos]
    when {
      i == 0 || b > lis[i - 1] -> lis[i++] = b
      else -> updateLis(lis, b, i - 1)
    }
  }

  print(N - i)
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
