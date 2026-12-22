package 백준.Gold.no2230

import java.io.BufferedInputStream

const val IBS = 1 shl 20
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

const val EMPTY = -1
fun main() {
  val N = i()
  val M = i()
  val a = IntArray(N) { i() }
  qs3w(a, 0, N - 1)

  var ans = Int.MAX_VALUE
  for (i in 0 until N) {
    val x = a[i]
    val found = lowerBound(a, i, N - 1, x.toLong() + M)
    if (found == EMPTY) continue
    val diff = found - x
    if (diff < ans) {
      ans = diff
      if (ans == M) break
    }
  }

  print(ans)
}

fun lowerBound(a: IntArray, fr: Int, to: Int, x: Long): Int {
  var l = fr
  var r = to
  while (l <= r) {
    val m = (l + r) shr 1
    val mx = a[m]
    when {
      mx < x -> l = m + 1
      mx > x -> r = m - 1
      else -> return mx
    }
  }

  return if (l > to) EMPTY else a[l]
}

fun swap(
  a: IntArray,
  i: Int,
  j: Int,
) {
  val t = a[i]
  a[i] = a[j]
  a[j] = t
}

fun qs3w(
  a: IntArray,
  l: Int,
  r: Int,
) {
  if (l >= r) return

  var pos = l
  var pl = l
  var pr = r
  val piv = a[(l + r) shr 1]

  while (pos <= pr) {
    val x = a[pos]
    when {
      x < piv -> swap(a, pos++, pl++)
      x > piv -> swap(a, pos, pr--)
      else -> pos++
    }
  }
  qs3w(a, l, pl - 1)
  qs3w(a, pr + 1, r)
}
