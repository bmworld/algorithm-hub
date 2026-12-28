package 백준.Silver.no13699

import java.io.BufferedInputStream

const val IBS = 1 shl 12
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
  val a = LongArray(1 + N)
  a[0] = 1

  repeat(N) {
    val t = it + 1
    var acc = 0L
    repeat((t + 1) / 2) { l ->
      val r = t - l - 1
      val cnt = if (l == r) 1 else 2
      acc += a[l] * a[r] * cnt
    }
    a[t] = acc
  }

  print(a[N])
}
