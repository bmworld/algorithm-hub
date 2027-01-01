package 백준.Silver.no25683

import java.io.BufferedInputStream

const val IBS = 1 shl 24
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
  var h = i()
  var m = i()
  var ans = h.toLong() * m
  repeat(N - 2) { i -> i(); h = m; m = i(); ans += h * m }
  i()
  var t = i()
  print(ans * t)
}

/**
[I]
4
12 10
10 9
9 9
9 9
[O]
2619

[I]
4
3 2
2 2
2 2
2 2
[O]
28
 */
