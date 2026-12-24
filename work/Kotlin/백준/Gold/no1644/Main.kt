package 백준.Gold.no1644

const val MAX_PRIME_CNT_UNTIL_MAX_N = 283_146 //  (1 ≤ N ≤ 4,000,000)
fun main() {

  val N = readLine()!!.toInt()
  val isPrime = BooleanArray(1 + N) { true }.also {
    it[0] = false
    it[1] = false

    var x = 2
    for (d in x * x..N step x) it[d] = false
    x++
    while (x <= N / x) {
      for (d in x * x..N step x) it[d] = false
      x += 2
    }
  }

  val primes = IntArray(minOf(N, MAX_PRIME_CNT_UNTIL_MAX_N + 1))
  var pCnt = 0
  if (N >= 2) primes[pCnt++] = 2
  for (d in 3..N step 2) if (isPrime[d]) primes[pCnt++] = d

  var ans = 0
  var l = 0
  var r = 0
  var acc = 2
  while (l <= r && r < pCnt) when {
    acc == N -> {
      ans++
      acc -= primes[l++]
      acc += primes[++r]
    }
    acc > N -> acc -= primes[l++]
    else -> acc += primes[++r]
  }

  print("$ans")
}
