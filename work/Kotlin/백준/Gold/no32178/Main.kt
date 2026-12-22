package 백준.Gold.no32178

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
  var s = 1
  while (r().also { b = it } in NUM || b == 45.toByte())
    if (b in NUM) x = x * 10 + b - 48
    else s = -1

  return s * x
}

fun abs(x: Long): Long = if (x < 0) -x else x

fun main() {
  val N = i()
  val psum = LongArray(1 + N)
  repeat(N) { psum[it + 1] = psum[it] + i() }

  var ans = Int.MAX_VALUE
  var D = Int.MAX_VALUE
  var ol = 0
  var or = 0

  l@ for (l in 1..N) {
    val subt = psum[l - 1]
    for (r in l..N) {
      val comp = psum[r] - subt
      val d = abs(comp)
      if (d < D) {
        D = d.toInt()
        ans = comp.toInt()
        ol = l
        or = r
        if (ans == 0) break@l
      }
    }
  }

  println(ans)
  print("$ol $or")
}

//      println("[$l~$r] d=$d ($comp)")
