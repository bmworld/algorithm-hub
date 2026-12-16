package 백준.Gold.no1522

import java.io.BufferedInputStream

const val IBS = 1 shl 10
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

private const val a: Byte = 97
private const val NL = 10

fun main() {

  val isA = BooleanArray(1_000)
  var b: Byte
  var bCnt = 0
  var aCnt = 0
  var len = 0
  while (r().also { b = it } > NL) isA[len++] = (b == a).also { if (it) aCnt++ else bCnt++ }

  var ans = Int.MAX_VALUE
  if (aCnt <= bCnt) {
    repeat(len) { l ->
      var cnt = 0
      for (r in l until l + aCnt) {
        if (!isA[if (r < len) r else r - len])
          if (++cnt >= ans) return@repeat
      }

      ans = cnt
    }
  } else {
    repeat(len) { l ->
      var cnt = 0
      for (r in l until l + bCnt) {
        if (isA[if (r < len) r else r - len])
          if (++cnt >= ans) return@repeat
      }

      ans = cnt
    }
  }

  print(ans)
}
