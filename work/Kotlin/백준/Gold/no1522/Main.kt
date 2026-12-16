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

private const val NL = 10
private const val a: Byte = 97

fun main() {

  val isA = BooleanArray(1_000)
  var b: Byte

  var ac = 0
  var bc = 0
  var len = 0
  while (r().also { b = it } > NL) isA[len++] = (b == a).also { if (it) ac++ else bc++ }

  fun needSwap(i: Int): Boolean =
    if (ac <= bc) !isA[i] else isA[i]

  var ans = Int.MAX_VALUE
  val smllr = minOf(ac, bc)

  var cnt = 0
  repeat(smllr) { l -> if (needSwap(l)) cnt++ }
  if (cnt < ans) ans = cnt

  repeat(len - 1) {
    val l = it + 1
    var r = l + smllr - 1
    if (r >= len) r -= len

    if (needSwap(l - 1)) cnt--
    if (needSwap(r)) cnt++
    if (cnt < ans) ans = cnt
  }

  print(ans)
}
