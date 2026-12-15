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

private const val A: Byte = 65
private const val C: Byte = 67
private const val G: Byte = 71
private const val T: Byte = 84

fun main() {
  val N = i()
  val P = i()

  var b: Byte
  val dna = ByteArray(N)
  var i = 0
  while (r().also { b = it } >= A) dna[i++] = b
  
  var a = i()
  var c = i()
  var g = i()
  var t = i()

  var ans = 0
  var l = 0
  var r = -1

  fun subt() {
    when (dna[l++]) {
      A -> a++
      C -> c++
      G -> g++
      T -> t++
    }
  }

  fun add() {
    if (++r < N) when (dna[r]) {
      A -> a--
      C -> c--
      G -> g--
      T -> t--
    }
  }

  while (r < N) {
    val len = r - l + 1
    when {
      len < P -> add()
      len > P -> subt()
      else -> {
        if (a <= 0 && c <= 0 && g <= 0 && t <= 0) ans++
        subt()
        add()
      }
    }
  }

  w(ans)
  O.flush()
}

// ======================================================================
// ======================================================================
// ======================================================================
// ======================================================================

//const val af = 1 shl A.toInt()
//const val cf = 1 shl C.toInt()
//const val gf = 1 shl G.toInt()
//const val tf = 1 shl T.toInt()
//
//const val dnaSz = 4
//const val EXHAUSTED = 0
//const val EMPTY = -1
//const val MAX_LEN = 1_000_000
//
//fun basePos(base: Int, i: Int, CAP: Int): Int = base * CAP + i
//fun basePos(base: Byte, i: Int, CAP: Int): Int = base * CAP + i
//
//fun buildFlagByBases(a: Int, c: Int, g: Int, t: Int): Int {
//  var f = EXHAUSTED
//  if (a > 0) f = f or af
//  if (c > 0) f = f or cf
//  if (g > 0) f = f or gf
//  if (t > 0) f = f or tf
//  return f
//}
//
//fun toFlag(base: Byte): Int = when (base) {
//  A -> af
//  C -> cf
//  G -> gf
//  T -> tf
//  else -> throw Exception()
//}

//repeat(dnaSz) { b ->
//  repeat(N) { i ->
//    println("[$b][$i] ${baseLoc[basePos(b, i,N)]}")
//  }
//  println()
//}

//    println("[$l, $r] len = ${len}, ans=$ans ($a, $c, $g, $t)")
