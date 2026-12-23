package 백준.Gold.no32178

import java.io.BufferedInputStream

const val IBS = 1 shl 22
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

var b: Byte = 0
val NUM = 48..57
fun i(): Int {
  var x = 0
  var s = 1
  while (r().also { b = it } in NUM || b == 45.toByte())
    if (b in NUM) x = x * 10 + b - 48
    else s = -1

  return s * x
}

fun abs(x: Long): Long = if (x < 0) -x else x

fun main() {

  val N = i()
  val psum = LongArray(1 + N)
  val idx = IntArray(1 + N) { it }
  repeat(N) { psum[it + 1] = psum[it] + i() }
  qs3w(psum, idx, 1, N)

  var l = 0
  var r = 0
  var D = Long.MAX_VALUE
  var DX = Int.MAX_VALUE
  for (i in 1..N) {
    val x1 = psum[i]
    val x1pos = idx[i]

    val d = abs(x1)
    if (d < D) {
      l = 1
      r = x1pos
      D = d
      DX = x1.toInt()
      if (D == 0L) break
    }

    if (i + 1 > N) continue
    val x2 = psum[i + 1]
    val d2 = x2 - x1
    if (d2 < D) {
      val x2pos = idx[i + 1]
      D = d2
      DX = (if (x1pos < x2pos) {
        l = x1pos + 1
        r = x2pos
        d2
      } else {
        l = x2pos + 1
        r = x1pos
        -d2
      }).toInt()
      if (D == 0L) break
    }
  }

  println(DX)
  print("$l $r")
}

fun swap(
  a: LongArray,
  idx: IntArray,
  i: Int,
  j: Int,
) {
  val t1 = a[i]
  a[i] = a[j]
  a[j] = t1

  val t2 = idx[i]
  idx[i] = idx[j]
  idx[j] = t2
}

fun qs3w(
  a: LongArray,
  idx: IntArray,
  l: Int,
  r: Int,
) {
  if (l >= r) return

  var pos = l
  var pl = l
  var pr = r
  val piv = a[(l + r) shr 1]

  // TODO :
  // 시간초과 원인 추정: quickSort > Piv 을 더 잘 설정해야함
  // ㄴ 추정근거: 최악 N^2 -> 개선 N Log N
  // ㄴ 가설 1 : Piv = 최빈값 in l .. r

  while (pos <= pr) {
    val x = a[pos]
    when {
      x < piv -> {
        swap(a, idx, pos++, pl++)

      }
      x > piv -> swap(a, idx, pos, pr--)
      else -> pos++
    }
  }
  qs3w(a, idx, l, pl - 1)
  qs3w(a, idx, pr + 1, r)
}

//      println("[$l~$r] d=$d ($comp)")
//println("psum = ${psum.copyOfRange(1, N + 1).contentToString()}")
//println("idx = ${pos.copyOfRange(1, N + 1).contentToString()}")
