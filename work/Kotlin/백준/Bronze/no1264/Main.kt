package 백준.Bronze.no1264

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 8
const val OBS = 1 shl 4
val O = BufferedOutputStream(System.`out`, OBS)
val I = BufferedInputStream(System.`in`)
val IB = ByteArray(IBS)
var Ii = 0
var Il = 0
const val EOF = -1

var b: Byte = 0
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
  var x = 0
  while (r().also { b = it } in NUM) x = x * 10 + b - 48
  return x
}

const val WS = 10
val WB = ByteArray(WS + 1) { NL }
fun w(
  x: Int
) {
  var v = if (x >= 0) x
  else {
    O.write(45)
    -x
  }
  var pos = WS - 1
  do {
    WB[pos--] = (v % 10 + 48).toByte()
    v /= 10
  } while (v > 0)
  O.write(WB, ++pos, WS - pos + 1)
}

const val a = 97
const val A = 65
const val NL: Byte = 10
const val END: Byte = 35
const val SZ = 26

fun main() {
  val ch = BooleanArray(SZ).also {
    it['a'.code - a] = true
    it['e'.code - a] = true
    it['i'.code - a] = true
    it['o'.code - a] = true
    it['u'.code - a] = true
  }

  l@ while (true) {
    var ans = 0
    while (r().also { b = it } > NL)
      when {
        b in a until a + SZ && ch[b - a] -> ans++
        b in A until A + SZ && ch[b - A] -> ans++
        b == END -> break@l
      }
    w(ans)
  }

  O.flush()
}

/**
[I]
6
5 5 10 10 10 10
[O]
29

[I]
6
1 1 1 2 2 2
[O]
12

[I]
3
2
2
2
[O]
2
 */
