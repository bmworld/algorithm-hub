package 백준.Gold.no24891

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 7
const val OBS = 1 shl 7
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

const val A: Byte = 65
const val NL: Byte = 10
const val MAX_STRING_LEN = 5
val NONE = "NONE".toByteArray()

val buf = StringBuilder(MAX_STRING_LEN)
fun s(): String {
  var b: Byte
  while (r().also { b = it } != NL) buf.append(b.toInt().toChar())
  return buf.toString().also { buf.clear() }
}


fun main() {

  val L = i()
  val N = i()
  val arr = Array(N) { s() }
  qs(arr, 0, N - 1)

  var found = false
  val cnds = IntArray(L)

  fun dfs(r: Int, flag: Int) {
    if (r == L) {
      found = true
      return
    }

    l@ for (i in 0 until N) {
      if (found) return
      val nxt = flag or (1 shl i)
      if (flag == nxt) continue

      val cnd = arr[i]
      for (c in 0 until r)
        if (cnd[c] != arr[cnds[c]][r]) continue@l

      cnds[r] = i
      dfs(r + 1, nxt)
    }
  }

  dfs(0, 0)

  if (found) repeat(L) {
    O.write(arr[cnds[it]].toByteArray())
    O.write(10)
  }
  else O.write(NONE)

  O.flush()
}

fun swap(
  a: Array<String>,
  i: Int,
  j: Int,
) {
  val tmp = a[i]
  a[i] = a[j]
  a[j] = tmp
}

fun qs(
  a: Array<String>,
  l: Int,
  r: Int,
) {
  if (l >= r) return

  var pos = l
  var pl = l
  var pr = r
  val piv = a[(l + r) shr 1]

  while (pos <= pr) {
    val x = a[pos]
    when {
      x < piv -> swap(a, pos++, pl++)
      x > piv -> swap(a, pos, pr--)
      else -> pos++
    }
  }
  qs(a, l, pl - 1)
  qs(a, pr + 1, r)
}
