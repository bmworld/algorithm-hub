package 백준.Gold.no16500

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
  var x = 0
  var c: Byte
  while (r().also { c = it } in NUM) x = x * 10 + c - 48
  return x
}

private const val a: Byte = 97
private const val MAX_LEN = 100
val sb = StringBuilder(MAX_LEN)
fun s(): String {
  var b: Byte
  while (r().also { b = it } >= a) sb.append(b.toInt().toChar())
  val r = sb.toString()
  sb.clear()
  return r
}

const val SEP = 1_000
const val ASZ = 26
fun main() {
  val S = s()
  val EOS = S.length

  val A = Array(ASZ) { mutableListOf<String>() }
  fun getIdx(ch: Char): Int = ch.code - a

  val N = i()
  repeat(N) {
    val s = s()
    A[getIdx(s[0])].add(s)
  }

  val dist = IntArray(EOS) { EOS + 1 }
  val q = IntArray(EOS * N)
  var qh = 0
  var qt = 0

  var cnt = 0
  q[qt++] = 0

  bfs@ while (qh < qt) {
    cnt++

    repeat(qt - qh) {
      var i = q[qh++]
      a@ for (a in A[getIdx(S[i])]) {
        val eoa = a.length
        val ni = i + eoa
        if (ni > EOS) continue@a

        for (j in 1 until eoa)
          if (a[j] != S[i + j]) continue@a

        if (cnt >= dist[ni - 1]) continue@a
        dist[ni - 1] = cnt

        if (ni == EOS) {
          print(1)
          return
        } else q[qt++] = ni
      }
    }
  }

  print(0)
}

/**
[I]
aaaaaaaaaaab
3
aaaaa
aaa
b
[O]
1

[I]
asdfg
2
asd
fz
[O]
0
 */

//println("[$qh ~ $qt] i=$i (${toChar(S[i].code)}, $cnt) -> $ni [$s]")
