package 백준.Silver.no4659

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 10
const val OBS = 1 shl 10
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

const val a: Byte = 97
const val e: Byte = 101
const val i: Byte = 105
const val o: Byte = 111
const val u: Byte = 117

const val d: Byte = 100
const val n: Byte = 110

const val MAX_LEN = 20
const val THIS = '<'.code
val IS = "> is ".toByteArray()
val NOT = "not ".toByteArray()
val ACCEPTABLE = "acceptable.\n".toByteArray()

fun main() {
  var b: Byte

  val str = ByteArray(MAX_LEN)
  fun isVowel(char: Byte): Boolean = char == a || char == e || char == i || char == o || char == u
  var j = 0

  while (true) {
    var vowel = false
    var triple = false
    var double = false
    while (r().also { b = it } >= a) {
      str[j++] = b

      if (!vowel && (isVowel(b))) vowel = true

      if (!double && j >= 2) {
        val s1 = str[j - 1]
        val s2 = str[j - 2]
        if (s1 == s2) when (s1) {
          e, o -> if (j >= 3 && (str[j - 3] == e || str[j - 3] == o)) true
          else -> double = true
        }
      }

      if (!triple && j >= 3) {
        val s1 = str[j - 1]
        val s2 = str[j - 2]
        val s3 = str[j - 3]
        when {
          isVowel(s1) -> if (isVowel(s2) && isVowel(s3)) triple = true
          else -> if (!isVowel(s2) && !isVowel(s3)) triple = true
        }
      }
    }

    if (j == 3 && str[0] == e && str[1] == n && str[2] == d) break

    O.write(THIS)
    O.write(str.copyOf(j))
    O.write(IS)
    if (!vowel || triple || double) O.write(NOT)
    O.write(ACCEPTABLE)

    j = 0
  }

  O.flush()
}
