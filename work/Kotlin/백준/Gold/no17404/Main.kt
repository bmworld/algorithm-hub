package 백준.Gold.no17404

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

const val R = 0
const val G = 1
const val B = 2
const val RGB = 3
const val INF = 1_000_000 + 1
fun pos(head: Int, tail: Int) = head * RGB + tail
fun main() {
  val N = i()
  val loc = IntArray(RGB * RGB) { INF }
  loc[pos(R, R)] = i()
  loc[pos(G, G)] = i()
  loc[pos(B, B)] = i()

  repeat(N - 2) {
    val r = i()
    val g = i()
    val b = i()
    repeat(RGB) { head ->
      val rr = loc[pos(head, R)]
      val gg = loc[pos(head, G)]
      val bb = loc[pos(head, B)]
      loc[pos(head, R)] = minOf(gg, bb) + r
      loc[pos(head, G)] = minOf(rr, bb) + g
      loc[pos(head, B)] = minOf(rr, gg) + b
    }
  }

  run {
    val r = i()
    val g = i()
    val b = i()
    repeat(RGB) { head ->
      val rr = loc[pos(head, R)]
      val gg = loc[pos(head, G)]
      val bb = loc[pos(head, B)]
      loc[pos(head, R)] = if (head == R) INF else minOf(gg, bb) + r
      loc[pos(head, G)] = if (head == G) INF else minOf(rr, bb) + g
      loc[pos(head, B)] = if (head == B) INF else minOf(rr, gg) + b
    }
  }

  print(loc.min())
}
