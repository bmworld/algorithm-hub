package util

import java.io.BufferedInputStream

class HangulReader {

  private val IBS = 1 shl 20
  private val I = BufferedInputStream(System.`in`)
  private val IB = ByteArray(IBS)
  private var Ii = 0
  private var Il = 0
  private val EOF = -1
  private fun r(): Byte {
    if (Ii == Il) {
      Il = I.read(IB, 0, IBS)
      if (Il == EOF) IB[0] = EOF.toByte()
      Ii = 0
    }
    return IB[Ii++]
  }

  private val ㄱ_ㅎ = 0xE0..0xEF
  private val HEX_MASK = 0xFF
  private val FIRST_HEX_MASK_Of_HANGUL = 0x3F
  private val SECOND_AND_THIRD_HEX_MASK_Of_HANGUL = 0x3F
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
}
