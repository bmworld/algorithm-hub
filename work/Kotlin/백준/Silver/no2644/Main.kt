package 백준.Silver.no2644

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 9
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
  val N = i()
  val a = i()
  val b = i()
  val tree = IntArray(N + 1) { it }
  val M = i()
  repeat(M) {
    val p = i()
    val c = i()
    tree[c] = p
  }

  var ans = -1
  val aCh = IntArray(N)
  val at = traceRoot(a, aCh, tree)

  var cur = b
  var bi = 0
  l@ while (bi < N) {
    for (ai in 0 until at) {
      if (cur == aCh[ai]) {
        ans = ai + bi
        break@l
      }
    }
    val nxt = tree[cur]
    if (cur == nxt) break@l
    cur = nxt
    bi++
  }

  w(ans)
  O.flush()
}

private fun traceRoot(x: Int, ch: IntArray, tree: IntArray): Int {
  val N = ch.size
  var cnt = 0
  var prnt = x
  while (cnt < N) {
    ch[cnt++] = prnt
    val r = tree[prnt]
    if (r == prnt) break
    prnt = r
  }

  return cnt
}
