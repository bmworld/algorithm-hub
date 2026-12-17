package 백준.Silver.no1652

import java.io.BufferedInputStream

const val IBS = 1 shl 14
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

val NUM = 48..57
fun i(): Int {
  var b: Byte
  var x = 0
  while (r().also { b = it } in NUM) x = x * 10 + b - 48
  return x
}

fun s(): Boolean {
  var b: Byte
  while (r().also { b = it } < EMPTY) {
  }
  return b == EMPTY
}

const val EMPTY: Byte = 46

fun main() {
  val N = i()
  val end = N - 1

  var vCnt = 0
  var hCnt = 0

  var h = 0
  val v = IntArray(N)
  repeat(N) { r ->
    repeat(N) { c ->
      val x = s()
      if (x) {
        v[c]++
        h++
      } else {
        if (h >= 2) hCnt++
        h = 0
        if (v[c] >= 2) vCnt++
        v[c] = 0
      }

      if (r == end) if (v[c] >= 2) vCnt++
      if (c == end) {
        if (h >= 2) hCnt++
        h = 0
      }
    }
  }

  print(hCnt)
  print(" ")
  print(vCnt)
}
