package 백준.Gold.no2470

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

fun abs(x: Int): Int = if (x < 0) -x else x

fun main() {
  val N = i()
  val a = IntArray(N) { i() }
  qs3w(a, 0, N - 1)

  var minD = Int.MAX_VALUE
  var ml = 0
  var mr = N - 1

  var l = 0
  var r = N - 1
  while (l < r) {
    val al = a[l]
    val ar = a[r]
    val d = al + ar
    if (abs(d) < minD) {
      minD = abs(d)
      ml = al
      mr = ar
    }

    when {
      d < 0 -> l++
      d > 0 -> r--
      else -> break
    }
  }

  print("$ml $mr")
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
