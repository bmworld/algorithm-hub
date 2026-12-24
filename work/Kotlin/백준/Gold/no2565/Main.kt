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

  QuickSorter(A, B).qs()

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

class QuickSorter(
  private val a: IntArray,
  private val b: IntArray,
) {

  private fun swap(
    i: Int,
    j: Int,
  ) {
    val tmp = a[i]
    a[i] = a[j]
    a[j] = tmp

    val t2 = b[i]
    b[i] = b[j]
    b[j] = t2
  }

  fun qs(
    l: Int = 0,
    r: Int = a.lastIndex,
  ) {
    if (l >= r) return
    val p = (l + r) shr 1
    val piv = a[p]
    swap(p, r)

    var m = l
    for (i in l until r) if (a[i] < piv) swap(m++, i)
    if (piv < a[m]) swap(m, r)

    qs(l, m - 1)
    qs(m + 1, r)
  }
}
