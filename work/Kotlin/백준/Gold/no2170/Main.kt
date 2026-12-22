package 백준.Gold.no2170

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

fun main() {
  val N = i()
  val a = IntArray(N)
  val b = IntArray(N)
  repeat(N) {
    a[it] = i()
    b[it] = i()
  }

  qs3w(a, b, 0, N - 1)

  var i = 0
  var s = a[i]
  var e = b[i]

  var ans = 0
  fun draw() {
    ans += e - s
  }

  while (++i < N) {
    val ns = a[i]
    val ne = b[i]
    when {
      ns in s..e -> if (ne <= e) continue else e = ne
      else -> {
        draw()
        s = ns
        e = ne
      }
    }
  }

  draw()

  print(ans)
}

fun swap(
  a: IntArray,
  b: IntArray,
  i: Int,
  j: Int,
) {
  val t = a[i]
  a[i] = a[j]
  a[j] = t

  val t2 = b[i]
  b[i] = b[j]
  b[j] = t2
}

fun qs3w(
  a: IntArray,
  b: IntArray,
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
      x < piv -> swap(a, b, pos++, pl++)
      x > piv -> swap(a, b, pos, pr--)
      else -> pos++
    }
  }
  qs3w(a, b, l, pl - 1)
  qs3w(a, b, pr + 1, r)
}
