package 백준.Silver.no2531

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 19
const val OBS = 1 shl 4
val O = BufferedOutputStream(System.`out`, OBS)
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

const val WS = 10
val WB = ByteArray(WS)
fun w(
  num: Int
) {
  var v = if (num >= 0) num
  else {
    O.write(45)
    -num
  }
  var pos = WS - 1
  do {
    WB[pos--] = (v % 10 + 48).toByte()
    v /= 10
  } while (v > 0)
  O.write(WB, ++pos, WS - pos)
}

fun main() {
  val N = i()
  val D = i()
  val K = i()
  val C = i()
  val belt = IntArray(N) { i() }
  val cntr = IntArray(D + 1)

  var ans = 0
  var l = 0
  var r = -1
  var uniq = 0

  fun IntArray.add(i: Int) {
    this[i]++.also { cnt ->
      if (cnt == 0) (++uniq).also { comp -> if (comp > ans) ans = comp }
    }
  }

  fun IntArray.subt(i: Int) {
    (--this[i]).also { cnt -> if (cnt == 0) --uniq }
  }

  cntr.add(C)
  repeat(K) { cntr.add(belt[++r]) }
  repeat(N - 1) {
    cntr.subt(belt[l++])
    cntr.add(belt[if (++r < N) r else r - N])
  }

  w(ans)
  O.flush()
}

/**
[I]
5 14 2 3
6
13
6
1
7

[O]
3

[I]
6 6 5 6
5
6
1
4
1
2

[O]
5
 */
