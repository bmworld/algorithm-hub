package 백준.Silver.no31575

import java.io.BufferedInputStream

const val IBS = 1 shl 15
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

val dr = intArrayOf(0, 1)
val dc = intArrayOf(1, 0)
const val YES = "Yes"
const val NO = "No"
fun main() {
  val C = i()
  val R = i()
  val sz = R * C
  val a = BooleanArray(sz) { i() == 1 }

  if (R == 1 && C == 1) return print(YES)

  val q = IntArray(sz)
  var qh = 0
  var qt = 0
  q[qt++] = 0
  a[0] = false

  while (qh < qt) {
    val e = q[qh++]
    val r = e / C
    val c = e % C
    repeat(dr.size) { i ->
      val nr = r + dr[i]
      val nc = c + dc[i]
      if (nr !in 0 until R || nc !in 0 until C) return@repeat
      val np = nr * C + nc
      if (!a[np]) return@repeat
      if (nr == R - 1 && nc == C - 1) return print(YES)
      q[qt++] = np
      a[np] = false
    }
  }

  print(NO)
}
