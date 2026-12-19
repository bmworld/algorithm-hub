package 백준.Gold.no15482

import java.io.BufferedInputStream

const val IBS = 1 shl 11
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

private const val EMPTY_LOC = -1
private const val 가_CODE = '가'.code
private const val 힣_CODE = '힣'.code
private val ㄱ_ㅎ = 0xE0..0xEF
private const val HEX_MASK = 0xFF
private const val FIRST_HEX_MASK_Of_HANGUL = 0x0F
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

    buf[i] = (
      (b1 shl 12)
        or (b2 shl 6)
        or b3
      ).toChar()

    i++
    b1 = readUnsigned()
  }

  return i
}

const val MAX_SZ = 1000
fun main() {
  val s1 = CharArray(MAX_SZ)
  val s1sz = readHangul(s1)
  val s2 = CharArray(MAX_SZ)
  val s2sz = readHangul(s2)

  val locHead = IntArray(힣_CODE - 가_CODE + 1) { EMPTY_LOC }
  val locNext = IntArray(s1sz) { EMPTY_LOC }
  fun locPos(x: Char): Int = x.code - 가_CODE

  repeat(s1sz) { loc ->
    val x = s1[loc]
    val pos = locPos(x)
    val h = locHead[pos]
    locHead[pos] = loc
    if (h != EMPTY_LOC) locNext[loc] = h
  }

  val lis = IntArray(minOf(s1sz, s2sz))
  var len = 0
  repeat(s2sz) { i ->
    var x = locHead[locPos(s2[i])]
    while (x != EMPTY_LOC) {
      if (len == 0 || x > lis[len - 1]) lis[len++] = x
      else updateLis(lis, 0, len - 1, x)
      x = locNext[x]
    }
  }

  print(len)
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
