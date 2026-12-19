package 백준.Gold.no15482

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 11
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

private val ㄱ_ㅎ = 0xE0..0xEF
private const val HEX_MASK = 0xFF
private const val FIRST_HEX_MASK_Of_HANGUL = 0x3F
private const val SECOND_AND_THIRD_HEX_MASK_Of_HANGUL = 0x3F
private fun readUnsigned(): Int = r().toInt() and HEX_MASK
fun readHangul(buf: CharArray): Int {
  var i = 0
  var b1: Int
  do {
    b1 = readUnsigned()
  } while (b1 == 10)

  while (b1 in ㄱ_ㅎ) {
    b1 = b1 and FIRST_HEX_MASK_Of_HANGUL
    val b2 = r().toInt() and SECOND_AND_THIRD_HEX_MASK_Of_HANGUL
    val b3 = r().toInt() and SECOND_AND_THIRD_HEX_MASK_Of_HANGUL

    buf[i++] = (
      (b1 shl 12)
        or (b2 shl 6)
        or b3
      ).toChar()

    b1 = readUnsigned()
  }

  return i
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


const val MAX_SZ = 1000
fun main() {
  val s1 = CharArray(MAX_SZ)
  val s1sz = readHangul(s1)
  val s2 = CharArray(MAX_SZ)
  val s2sz = readHangul(s2)

  val Y = 1 + s2sz
  val prv = IntArray(Y)
  val cur = IntArray(Y)

  repeat(s1sz) { i ->
    val c1 = s1[i]
    repeat(s2sz) { j ->
      val y = j + 1
      val c2 = s2[j]
      prv[y] = cur[y]
      cur[y] =
        if (c1 == c2) prv[y - 1] + 1
        else maxOf(prv[y], cur[y - 1])
    }
  }

  w(cur[Y - 1])
  O.flush()
}

/**
[I]
가나다라가나다라
가다나가다라
[O]
5
 */

//s1.copyOf(s1sz).forEach { println("[s1] $it") }
//s2.copyOf(s2sz).forEach { println("[s2] $it") }
