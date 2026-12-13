package 백준.Silver.no25418

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 4
const val OBS = 1 shl 4
val I = BufferedInputStream(System.`in`)
val O = BufferedOutputStream(System.`out`, OBS)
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

  val A = i()
  var K = i()

  val ch = BooleanArray(K + 1)
  val q = IntArray(K - A)
  var qh = 0
  var qt = 0

  var cnt = 0
  var ans = 0
  fun push(x: Int) {
    if (x > K || ch[x]) return
    if (x == K) {
      ans = cnt
      return
    }
    ch[x] = true
    q[qt++] = x
  }

  push(A)
  bfs@ while (ans == 0 && qh < qt) {
    cnt++
    repeat(qt - qh) {
      val a = q[qh++]
      push(a + 1)
      push(a * 2)
    }
  }

  w(ans)
  O.flush()
}

/**
[I]
2 1
999 -1000
[O]
1997
 */
