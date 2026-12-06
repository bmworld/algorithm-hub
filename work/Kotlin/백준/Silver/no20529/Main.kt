package 백준.Silver.no20529

import java.io.BufferedInputStream
import java.io.BufferedOutputStream

const val IBS = 1 shl 19
const val OBS = 1 shl 5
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
val WB = ByteArray(WS + 1).also { it[WS] = 10 }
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
  O.write(WB, ++pos, WS - pos + 1)
}

fun getMBTI(): Int {
  var b: Byte
  var mbti = 0
  while (r().also { b = it } >= A) {
    val c = 1 shl (b - A)
    mbti = mbti or c
  }
  return mbti
}

const val A = 65
const val MBTI_TYPES = 16
const val INF = Int.MAX_VALUE

fun main() {

  val cnter = IntArray(MBTI_TYPES)
  val mapper = HashMap<Int, Int>()
  fun getD(a: Int, b: Int) = 4 - (a and b).countOneBits()

  var UID = 0
  repeat(i()) {
    val N = i()
    repeat(N) {
      val mbti = getMBTI()
      var id = mapper[mbti]
      if (id == null) {
        id = UID++
        mapper[mbti] = id
      }

      cnter[id]++
    }

    var ans = INF
    when {
      N >= MBTI_TYPES * 2 + 1 -> ans = 0

      N >= MBTI_TYPES + 1 -> l@ for ((a, ai) in mapper) {
        val aCnt = cnter[ai]
        if (aCnt == 0) continue
        if (aCnt >= 3) {
          ans = 0
          break@l
        }

        for ((b, bi) in mapper) if (ai != bi) {
          val bCnt = cnter[bi]
          if (bCnt == 0) continue
          if (bCnt >= 3) {
            ans = 0
            break@l
          }

          ans = minOf(ans, getD(a, b))
        }
      }

      else -> l@ for ((a, ai) in mapper) {
        val aCnt = cnter[ai]
        if (aCnt == 0) continue
        if (aCnt >= 3) {
          ans = 0
          break@l
        }

        for ((b, bi) in mapper) if (ai != bi) {
          val bCnt = cnter[bi]
          if (bCnt == 0) continue
          if (bCnt >= 3) {
            ans = 0
            break@l
          }

          for ((c, ci) in mapper) if (ai != ci && bi != ci) {
            val cCnt = cnter[ci]
            if (cCnt == 0) continue
            if (cCnt == 3) {
              ans = 0
              break@l
            }

            ans = minOf(ans, getD(a, b) + getD(a, c) + getD(b, c))
          }
        }
      }
    }

    w(ans)
    repeat(MBTI_TYPES) { cnter[it] = 0 }
  }
  O.flush()
}
