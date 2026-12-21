package 백준.Gold.no2473

import java.io.BufferedInputStream

const val IBS = 1 shl 18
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
fun abs(x: Long): Long = if (x < 0) -x else x

const val MAX_X = 1_000_000_000
const val INF = MAX_X * 3L + 1
fun main() {
  val N = i()
  val end = N - 1
  val a = IntArray(N) { i() }
  qs3w(a, 0, end)

  var minD = INF
  var x1 = 0
  var x2 = 0
  var x3 = 0

  repeat(N - 2) l@{ l ->
    val lx = a[l]
    repeat(end - (l + 1)) r@{ i ->
      val r = end - i
      val rx = a[r]
      val d2 = lx + rx
      val mx = findClosest(a, l + 1, r - 1, -d2)
      val d3 = abs(d2.toLong() + mx)
      when {
        d3 == 0L -> return print("$lx $mx $rx")
        d3 < minD -> {
          x1 = lx
          x2 = mx
          x3 = rx
          minD = d3
        }
        lx + rx <= 0 -> return@l
      }
    }
  }

  print("$x1 $x2 $x3")
}

fun findClosest(a: IntArray, s: Int, e: Int, x: Int): Int {
  var l = s
  var r = e
  while (l + 1 < r) {
    val m = (l + r) shr 1
    val mx = a[m]
    when {
      mx < x -> l = m
      mx > x -> r = m
      else -> return mx
    }
  }

  val lx = a[l]
  val rx = a[r]
  return if (abs(lx - x) <= abs(rx - x)) lx else rx
}

fun swap(
  a: IntArray,
  i: Int,
  j: Int,
) {
  val tmp = a[i]
  a[i] = a[j]
  a[j] = tmp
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

/**
[I]
6
0 7 -8 -7 6 4
[O]
-7 0 7

[I]
5
-11 -9 -7 4 7
[O]
-11 4 7

[I]
5
-9 -6 -5 10 11
[O]
-6 -5 11

[I]
10
-100 -9 -20 -4 -1 2 5 10 200 77
[O]
-9 -1 10

[I]
10
-10 -9 -8 -7 -6 -5 -4 -3 -2 -1
[O]
 */

//      println("[$l ~ $r] $d3 ($lx + $mx + $rx)")
