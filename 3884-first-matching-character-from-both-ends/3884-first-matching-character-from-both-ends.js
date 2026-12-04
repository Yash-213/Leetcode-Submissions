/**
 * @param {string} s
 * @return {number}
 */
var firstMatchingIndex = function (s) {
    let l = 0;
    let r = s.length - 1;
    while (l <= r)
        if (s[l++] === s[r--])
            return l - 1;

    return -1;
};