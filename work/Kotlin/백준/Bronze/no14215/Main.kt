package 백준.Bronze.no14215

import java.io.BufferedInputStream

const val IBS = 1 shl 4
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
  var v = 0
  var s = 1
  var b: Byte
  while (r().also { b = it } in NUM || b == 45.toByte()) {
    when (b) {
      in NUM -> v = v * 10 + b - 48
      else -> s = -1
    }
  }
  return s * v
}

fun main() {

  var r1 = i()
  var r2 = i()
  var r3 = i()
  if (r2 < r1) {
    val ta = r1
    r1 = r2
    r2 = ta
  }

  if (r3 < r1) {
    val ta = r1
    val tb = r2
    r1 = r3
    r2 = ta
    r3 = tb
  } else if (r3 < r2) {
    val tb = r2
    r2 = r3
    r3 = tb
  }

  r3 = minOf(r3, r1 + r2 - 1)

  print(r1 + r2 + r3)
}
