package 백준.Silver.no18870

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 22
const val OBS = 1 shl 20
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
  var s = 1
  while (r().also { b = it } in NUM || b == 45.toByte())
    if (b in NUM) x = x * 10 + b - 48
    else s = -1

  return s * x
}

const val WS = 10
val WB = ByteArray(WS + 1) { 32 }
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
  O.write(WB, ++pos, WS - pos + 1)
}

fun main() {
  val N = i()
  val arr = IntArray(N)
  repeat(N) { arr[it] = i() }

  val copy = arr.copyOf()
  qs3w(copy, 0, N - 1)

  val mapper = HashMap<Int, Int>()
  var prv = copy[0]
  var i = 0
  mapper[prv] = i++
  repeat(N - 1) {
    val cur = copy[it + 1]
    if (cur == prv) return@repeat
    mapper[cur] = i++
    prv = cur
  }
  repeat(N) { w(mapper[arr[it]]!!) }
  O.flush()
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
