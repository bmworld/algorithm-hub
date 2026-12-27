package 백준.Silver.no1913

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 4
const val OBS = 1 shl 21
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

var b: Byte = 0
val NUM = 48..57
fun i(): Int {
  var x = 0
  while (r().also { b = it } in NUM) x = x * 10 + b - 48
  return x
}

const val WS = 10
val WB = ByteArray(WS + 1)
fun w(n: Int, nl: Boolean) {
  WB[WS] = if (nl) 10 else 32

  var x = if (n < 0) n else -n
  var pos = WS - 1
  do {
    WB[pos--] = (48 - x % 10).toByte()
    x /= 10
  } while (x < 0)
  O.write(WB, ++pos, WS - pos + 1)
}

fun main() {
  val N = i()
  val X = i()
  val a = IntArray(N * N)
  fun pos(r: Int, c: Int): Int = r * N + c

  var rr = 0
  var cc = 0
  fun ch(x: Int, r: Int, c: Int) {
    if (X == x) {
      rr = r + 1
      cc = c + 1
    }
  }

  var sz = N
  while (sz > 0) {
    var x = sz * sz
    val r = (N - sz) / 2
    val c = r
    
    a[pos(r, c)] = x--
    repeat(sz - 2) {
      val nr = r + it + 1
      val nc = c
      ch(x, nr, nc)
      a[pos(nr, nc)] = x--
    }
    repeat(sz - 1) {
      val nr = r + sz - 1
      val nc = c + it
      ch(x, nr, nc)
      a[pos(nr, nc)] = x--
    }
    repeat(sz - 1) {
      val nr = r + sz - 1 - it
      val nc = c + sz - 1
      ch(x, nr, nc)
      a[pos(nr, nc)] = x--
    }
    repeat(sz - 1) {
      val nr = r
      val nc = c + sz - 1 - it
      ch(x, nr, nc)
      a[pos(nr, nc)] = x--
    }
    sz -= 2
  }

  repeat(N) { r -> repeat(N) { c -> w(a[r * N + c], c == N - 1) } }
  w(rr, false)
  w(cc, false)
  O.flush()
}

//    println("[$r, $c] $x")
