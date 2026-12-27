package 백준.Silver.no1913

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 4
const val OBS = 1 shl 24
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
val WB = ByteArray(WS + 1) { 32 }
fun w(n: Int) {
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

  var sz = N
  while (sz > 0) {
    var x = sz * sz
    val r = (N - sz) / 2
    val c = r
    a[r * N + c] = x--
    repeat(sz - 2) { a[(r + it + 1) * N + c] = x-- }
    repeat(sz - 1) { a[(r + sz - 1) * N + (c + it)] = x-- }
    repeat(sz - 1) { a[(r + sz - 1 - it) * N + (c + sz - 1)] = x-- }
    repeat(sz - 1) { a[r * N + (c + sz - 1 - it)] = x-- }
    sz -= 2
  }

  var rr = 0
  var cc = 0
  repeat(N) { r ->
    repeat(N) { c ->
      w(a[r * N + c].also {
        if (it == X) {
          rr = r + 1
          cc = c + 1
        }
      })
    }
    O.write(10)
  }
  
  w(rr)
  w(cc)
  O.flush()
}
