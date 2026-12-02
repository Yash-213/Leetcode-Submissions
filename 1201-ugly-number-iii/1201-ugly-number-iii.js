var gcd = function(a, b) {
    while (b !== 0) {
        let temp = b;
        b = a % b;
        a = temp;
    }
    return a;
};

var lcm = function(a, b) {
    return (a / gcd(a, b)) * b;
};

/**
 * @param {number} n
 * @param {number} a
 * @param {number} b
 * @param {number} c
 * @return {number}
 */
var nthUglyNumber = function(n, a, b, c) {

    let ab = lcm(a, b);
    let bc = lcm(b, c);
    let ac = lcm(a, c);

    let abc = lcm(ab, c);

    let low = 1;
    let high = 2000000000;

    while (low < high) {

        let mid = low + Math.floor((high - low) / 2);

        let count = Math.floor(mid / a)
                  + Math.floor(mid / b)
                  + Math.floor(mid / c)
                  - Math.floor(mid / ab)
                  - Math.floor(mid / bc)
                  - Math.floor(mid / ac)
                  + Math.floor(mid / abc);

        if (count < n) {
            low = mid + 1;
        } else {
            high = mid;
        }
    }

    return low;
};
