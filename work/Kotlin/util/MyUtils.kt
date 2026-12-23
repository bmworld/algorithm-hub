package util

fun getIntArr(s: String): IntArray {
  return s.trim()
    .split(" ")
    .map { it.toInt() }
    .toIntArray()
}

fun toChar(c: Byte): Char = toChar(c.toInt())
fun toChar(c: Int): Char = c.toChar()
