class Solution {
    public String resultingString(String s) {
        Stack<Character> sk = new Stack<>();
        for (char c : s.toCharArray()) {
            boolean flag = !sk.isEmpty() 
                            && (Math.abs(c - sk.peek()) == 1 ||
                                Math.abs(c - sk.peek()) == 25);
            if (flag) {
                sk.pop();
            } else {
                sk.push(c);
            }
        }
        StringBuilder sb = new StringBuilder();
        while (!sk.isEmpty()) {
            sb.append(sk.pop());
        }
        return sb.reverse().toString();
    }
}