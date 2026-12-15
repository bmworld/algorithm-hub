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

fun s(buf: ByteArray): Int {
  var b: Byte
  var len = 0
  while (r().also { b = it } >= A) buf[len++] = b
  return len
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

const val A: Byte = 65
const val C: Byte = 67
const val G: Byte = 71
const val T: Byte = 84
const val MAX_LEN = 1_000_000
const val EXHAUSTED = 0
const val USABLE = 1

val af = 1 shl 0
val cf = 1 shl 1
val gf = 1 shl 2
val tf = 1 shl 3
fun main() {
  val N = i()
  val P = i()

  val str = ByteArray(MAX_LEN)
  s(str)

  val a = i()
  val c = i()
  val g = i()
  val t = i()

  val F = buildUsableFlag(a, c, g, t)
  val ch = IntArray(P) { F }
  val cnter = IntArray(4)
  cnter[toDNAIdx(A)] = a
  cnter[toDNAIdx(C)] = c
  cnter[toDNAIdx(G)] = g
  cnter[toDNAIdx(T)] = t

  var ans = 0
  fun dfs(dep: Int, stt: Int) {
    if (dep == P) {
      ans++
      return
    }

    for (i in stt until N) {
      val f = toFlag(str[i])
      val di = toDNAIdx(str[i])
      val cur = ch[dep]
      if (cur and f == EXHAUSTED || cnter[di] == 0) continue

      val nxt = cur xor f
      ch[dep] = nxt
      cnter[di]--
      dfs(dep + 1, i + 1)
      cnter[di]++

      if (nxt == EXHAUSTED) break
    }

    ch[dep] = F
  }

  dfs(0, 0)

  w(ans)
  O.flush()
}

private fun buildUsableFlag(a: Int, c: Int, g: Int, t: Int): Int {
  var f = EXHAUSTED
  if (a > 0) f = f or af
  if (c > 0) f = f or cf
  if (g > 0) f = f or gf
  if (t > 0) f = f or tf
  return f
}

private fun toFlag(c: Byte): Int = when (c) {
  A -> af
  C -> cf
  G -> gf
  T -> tf
  else -> throw Exception()
}

private fun toDNAIdx(b: Byte): Int = when (b) {
  A -> 0
  C -> 1
  G -> 2
  T -> 3
  else -> throw Exception()
}
