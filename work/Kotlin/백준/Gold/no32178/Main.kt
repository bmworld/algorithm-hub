package 백준.Gold.no32178

import java.io.BufferedInputStream

const val IBS = 1 shl 23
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
  var s = 1
  while (r().also { b = it } in NUM || b == 45.toByte())
    if (b in NUM) x = x * 10 + b - 48
    else s = -1

  return s * x
}

fun abs(x: Int): Int = if (x < 0) -x else x

fun main() {

  val N = i()
  val psum = LongArray(1 + N)
  val idx = IntArray(1 + N) { it }
  repeat(N) { psum[it + 1] = psum[it] + i() }
  MergeSorter(psum, idx).sort()

  var l = 0
  var r = 0
  var D = Int.MAX_VALUE
  for (i in 0 until N) {
    val lx = psum[i]
    val li = idx[i]
    val rx = psum[i + 1]
    val d = rx - lx
    if (d < abs(D)) {
      val ri = idx[i + 1]
      D = (if (li < ri) {
        l = li + 1
        r = ri
        d
      } else {
        l = ri + 1
        r = li
        -d
      }).toInt()
      if (D == 0) break
    }
  }

  println(D)
  print("$l $r")
}

class MergeSorter(
  private val a: LongArray,
  private val b: IntArray
) {

  private val ta = LongArray(a.size)
  private val tb = IntArray(b.size)

  fun sort(l: Int = 0, r: Int = a.lastIndex) {
    sortRange(l, r)
  }

  private fun merge(l: Int, r: Int, end: Int) {
    var li = l
    var ri = r + 1
    var ti = 0

    while (li <= r && ri <= end) {
      if (a[li] <= a[ri]) {
        tb[ti] = b[li]
        ta[ti] = a[li++]
      } else {
        tb[ti] = b[ri]
        ta[ti] = a[ri++]
      }
      ti++
    }

    while (li <= r) {
      tb[ti] = b[li]
      ta[ti++] = a[li++]
    }
    while (ri <= end) {
      tb[ti] = b[ri]
      ta[ti++] = a[ri++]
    }

    System.arraycopy(ta, 0, a, l, ti)
    System.arraycopy(tb, 0, b, l, ti)
  }

  private fun sortRange(l: Int, r: Int) {
    if (l >= r) return
    val m = (l + r) / 2
    sortRange(l, m)
    sortRange(m + 1, r)
    merge(l, m, r)
  }
}
