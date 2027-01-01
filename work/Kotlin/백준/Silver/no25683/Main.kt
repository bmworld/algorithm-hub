package 백준.Silver.no25683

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

fun main() {
  val N = i()
  val a = IntArray(1 + N)
  a[0] = i()
  a[1] = i()
  repeat(N - 1) { i -> i(); a[i + 2] = i() }

  fun divide(l: Int, r: Int): Long {
    if (l == r) return 0L
    val m = (l + r + 1) / 2
    return a[l] * a[m] * a[r + 1] + divide(l, m - 1) + divide(m, r)
  }
  print(divide(0, N - 1))
}

/**
[I]
4
12 10
10 9
9 9
9 9
[O]
2619 (ME: 2781)

[I]
2
6367 5185
5185 4462
[O]
147303537490 (ME: 1274649426)
 */
