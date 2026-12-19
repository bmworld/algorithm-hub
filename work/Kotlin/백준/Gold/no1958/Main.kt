package 백준.Gold.no1958

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 8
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

fun s(buf: ByteArray): Int {
  var b: Byte
  var i = 0
  val a: Byte = 97
  while (r().also { b = it } >= a) buf[i++] = b
  return i
}

const val MAX_SZ = 100
fun main() {
  val s1 = ByteArray(MAX_SZ)
  val s1sz = s(s1)
  val s2 = ByteArray(MAX_SZ)
  val s2sz = s(s2)
  val s3 = ByteArray(MAX_SZ)
  val s3sz = s(s3)

  val Y = 1 + s2sz
  val Z = 1 + s3sz
  val prv = IntArray(Y * Z)
  val cur = IntArray(Y * Z)

  fun pos(y: Int, z: Int): Int = y * Z + z

  repeat(s1sz) { i ->
    val c1 = s1[i]
    repeat(s2sz) { j ->
      val y = j + 1
      val c2 = s2[j]
      repeat(s3sz) { k ->
        val z = k + 1
        val c3 = s3[k]
        val here = pos(y, z)
        prv[here] = cur[here]
        cur[here] =
          if (c1 == c2 && c2 == c3) prv[pos(y - 1, z - 1)] + 1
          else maxOf(prv[here], cur[pos(y, z - 1)], cur[pos(y - 1, z)])
      }
    }
  }

  w(cur[pos(Y - 1, Z - 1)])
  O.flush()
}

/**
[I]
dib
ibc
cb
[O]
1

[I]
ee
eney
ee
[O]
2
 */

//println("[y=$y, z=$z] cur=${cur[pos(y, z)]}" +
//" vs y-prv=${prv[pos(y, z)]}" +
//" vs y-cur=${cur[pos(y - 1, z - 1)]}" +
//" vs z-cur=${cur[pos(y, z - 1)]}" +
//" vs best=${prv[pos(y - 1, z - 1)]}")
