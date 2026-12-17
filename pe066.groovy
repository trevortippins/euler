#!/usr/bin/env groovy

def _ticks = System.nanoTime()

/**********************************************************************
 https://projecteuler.net/problem=66
 http://keyzero.wordpress.com/YYYY/MM/DD/project-euler-problem-66/
 *********************************************************************/

def pell(D) {

    def sqrt_D = (int)Math.sqrt(D)
    def (i, j, a) = [0, 1, sqrt_D]               // continued fraction state
    def (p1, q1, p2, q2) = [1G, 0G, 0G, 1G]      // convergent state

    while (true) {
        def (p, q) = [a * p1 + p2, a * q1 + q2]    // generate next convergent
        if (p * p - D * q * q == 1G) return p      // is this a solution to Pell's equation?
        (p1, q1, p2, q2) = [p, q, p1, q1]          // move convergent history on
        i = j * a - i                              // generate next CF coefficient:
        j = (D - i * i).intdiv(j)                  //   essentially the #64 algorithm
        a = (sqrt_D + i).intdiv(j)
    }
}

def (max_D, max_X, answer) = [ 1000, 0G, 0 ]

(2..max_D).findAll { (int)Math.sqrt(it) ** 2 != it }.each { D ->
    def x = pell(D)
    if (x > max_X) (max_X, answer) = [x, D]
}

_ticks = System.nanoTime() - _ticks

println "Answer: $answer, max_X = $max_X"
println "Elapsed: ${_ticks / 1e6} ms"

