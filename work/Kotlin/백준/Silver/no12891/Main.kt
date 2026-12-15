package 백준.Silver.no12891

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 20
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

const val WS = 20
val WB = ByteArray(WS)
fun w(
  num: Long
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

const val A: Byte = 0
const val C: Byte = 1
const val G: Byte = 2
const val T: Byte = 3
const val af = 1 shl A.toInt()
const val cf = 1 shl C.toInt()
const val gf = 1 shl G.toInt()
const val tf = 1 shl T.toInt()

const val dnaSz = 4
const val EXHAUSTED = 0
const val EMPTY = -1
const val MAX_LEN = 1_000_000

fun main() {
  val N = i()
  val P = i()
  val baseTracer = IntArray(dnaSz * N) { EMPTY }
  val dna = parseDNA(N, baseTracer)
  var a = i()
  var c = i()
  var g = i()
  var t = i()

  val F = buildFlagByBases(a, c, g, t)
  val CAP = F
  val ch = IntArray(P) { F }

  var ans = 0L
  var l = 0
  var r = l

  while (true) {

    l++
    if (ch[0] == 0) break
    break
  }

  w(ans)
  O.flush()
}

fun parseDNA(N: Int, baseTracer: IntArray): ByteArray {
  val dna = ByteArray(N)
  var b: Byte
  var i = 0
  while (r().also { b = it } >= 65) {
    dna[i] = toBase(b).also { b1 ->
      if (i > 0) {
        repeat(dnaSz) { b2 -> baseTracer[basePos(b2, i, N)] = baseTracer[basePos(b2, i - 1, N)] }
      }

      baseTracer[basePos(b1, i, N)] = i
    }
    i++
  }
  return dna
}

fun basePos(base: Int, i: Int, CAP: Int): Int = base * CAP + i
fun basePos(base: Byte, i: Int, CAP: Int): Int = base * CAP + i

private fun buildFlagByBases(a: Int, c: Int, g: Int, t: Int): Int {
  var f = EXHAUSTED
  if (a > 0) f = f or af
  if (c > 0) f = f or cf
  if (g > 0) f = f or gf
  if (t > 0) f = f or tf
  return f
}

private fun toBase(char: Byte): Byte = when (char.toInt()) {
  65 -> A
  67 -> C
  71 -> G
  84 -> T
  else -> throw Exception()
}

private fun toFlag(base: Byte): Int = when (base) {
  A -> af
  C -> cf
  G -> gf
  T -> tf
  else -> throw Exception()
}

//repeat(dnaSz) { b ->
//  repeat(N) { i ->
//    println("[$b][$i] ${baseLoc[basePos(b, i,N)]}")
//  }
//  println()
//}
