package util


// ======================================================================
class QuickSorter {

  private fun swap(
    a: IntArray,
    i: Int,
    j: Int,
  ) {
    val tmp = a[i]
    a[i] = a[j]
    a[j] = tmp
  }

  fun qs3w(
    a: IntArray,
    l: Int,
    r: Int,
  ) {
    if (l >= r) return

    var pos = l
    var pl = l
    var pr = r
    val piv = a[(l + r) shr 1]

    while (pos <= pr) {
      val x = a[pos]
      when {
        x < piv -> swap(a, pos++, pl++)
        x > piv -> swap(a, pos, pr--)
        else -> pos++
      }
    }
    qs3w(a, l, pl - 1)
    qs3w(a, pr + 1, r)
  }

  fun qs(
    a: IntArray,
    l: Int,
    r: Int,
  ) {
    if (l >= r) return
    val p = (l + r) shr 1
    val piv = a[p]
    swap(a, p, r)

    var m = l
    for (i in l until r) if (a[i] < piv) swap(a, m++, i)
    if (piv < a[m]) swap(a, m, r)

    qs(a, l, m - 1)
    qs(a, m + 1, r)
  }

  private fun swap(
    a: LongArray,
    i: Int,
    j: Int,
  ) {
    val tmp = a[i]
    a[i] = a[j]
    a[j] = tmp
  }

  fun qs3w(
    a: LongArray,
    l: Int,
    r: Int,
  ) {
    if (l >= r) return

    var pos = l
    var pl = l
    var pr = r
    val piv = a[(l + r) shr 1]

    while (pos <= pr) {
      val x = a[pos]
      when {
        x < piv -> swap(a, pos++, pl++)
        x > piv -> swap(a, pos, pr--)
        else -> pos++
      }
    }
    qs3w(a, l, pl - 1)
    qs3w(a, pr + 1, r)
  }

  fun qs(
    a: LongArray,
    l: Int,
    r: Int,
  ) {
    if (l >= r) return
    val p = (l + r) shr 1
    val piv = a[p]
    swap(a, p, r)

    var m = l
    for (i in l until r) if (a[i] < piv) swap(a, m++, i)
    if (piv < a[m]) swap(a, m, r)

    qs(a, l, m - 1)
    qs(a, m + 1, r)
  }
}

// ======================================================================
class MergeSorter(
  private val a: IntArray
) {

  private val t = IntArray(a.size)

  fun sort(l: Int = 0, r: Int = a.lastIndex) {
    sortRange(l, r)
  }

  private fun merge(l: Int, r: Int, end: Int) {
    var li = l
    var ri = r + 1
    var ti = 0

    while (li <= r && ri <= end)
      t[ti++] = if (a[li] <= a[ri]) a[li++] else a[ri++]

    while (li <= r) t[ti++] = a[li++]
    while (ri <= end) t[ti++] = a[ri++]

    System.arraycopy(t, 0, a, l, ti)
  }

  private fun sortRange(l: Int, r: Int) {
    if (l >= r) return
    val m = (l + r) / 2
    sortRange(l, m)
    sortRange(m + 1, r)
    merge(l, m, r)
  }
}
