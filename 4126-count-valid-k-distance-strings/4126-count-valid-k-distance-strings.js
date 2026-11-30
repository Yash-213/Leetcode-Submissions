/**
 * @param {number} n
 * @param {number} k
 * @return {number}
 */
var countValidStrings = function (n, k) {
    const MOD = 1_000_000_007;
    let ans = 1;
    for (let i = 0; i < k; i++)
        ans = (ans * 26) % MOD;

    for (let i = k; i < n; i++)
        ans = (ans * 25) % MOD;
    return ans;
};