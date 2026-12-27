package 백준.Gold.no11049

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
  var rmn = 1 + N
  val a = IntArray(rmn)
  a[0] = i()
  a[1] = i()
  repeat(N - 1) { i -> i(); a[i + 2] = i() }

  var ans = 0
  while (rmn > 2) {
    var best = Int.MAX_VALUE
    var t = 1
    var l = a[0]
    var m = a[t]
    repeat(rmn - 2) {
      val i = it + 2
      val r = a[i]
      val x = l * m * r
      if (x < best) {
        best = x
        t = i - 1
      }
      l = m
      m = r
    }

    System.arraycopy(a, t + 1, a, t, rmn - (t + 1))
    ans += best
    rmn--
  }

  print(ans)
}
