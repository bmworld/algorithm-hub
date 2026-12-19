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
private const val FIRST_HEX_MASK_Of_HANGUL = 0x0F
private const val SECOND_AND_THIRD_HEX_MASK_Of_HANGUL = 0x3F
private fun readUnsigned(): Int = r().toInt() and HEX_MASK
fun readHangul(buf: CharArray, mapper: HashMap<Char, MutableList<Int>>?): Int {
  var i = 0
  var b1: Int
  do {
    b1 = readUnsigned()
  } while (b1 == 10)

  while (b1 in ㄱ_ㅎ) {
    b1 = b1 and FIRST_HEX_MASK_Of_HANGUL
    val b2 = r().toInt() and SECOND_AND_THIRD_HEX_MASK_Of_HANGUL
    val b3 = r().toInt() and SECOND_AND_THIRD_HEX_MASK_Of_HANGUL

    buf[i] = (
      (b1 shl 12)
        or (b2 shl 6)
        or b3
      ).toChar().also {
        if (mapper != null) {
          val list = mapper[it]
          if (list == null) mapper[it] = mutableListOf(i)
          else mapper[it]!! += i
        }
      }

    i++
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
  val locMapper = HashMap<Char, MutableList<Int>>()
  val s1 = CharArray(MAX_SZ)
  val s1sz = readHangul(s1, locMapper)
  val s2 = CharArray(MAX_SZ)
  val s2sz = readHangul(s2, null)

  val lis = IntArray(minOf(s1sz, s2sz))
  var len = 0

  repeat(s2sz) { i ->
    val loc = locMapper[s2[i]]
    if (loc == null) return@repeat
    for (j in loc.size - 1 downTo 0) {
      val x = loc[j]
      if (len == 0 || x > lis[len - 1]) lis[len++] = x
      else updateLis(lis, 0, len - 1, x)
    }
  }

  w(len)
  O.flush()
}

fun updateLis(lis: IntArray, s: Int, e: Int, x: Int) {
  var l = s
  var r = e

  while (l < r) {
    val m = (l + r) shr 1
    val mx = lis[m]
    when {
      x > mx -> l = m + 1
      else -> r = m
    }
  }

  lis[l] = x
}

/**
가 = 44032
힣 = 55203
println("[$s, $e] l=$l, $x, ${lis.contentToString()}")

 */
