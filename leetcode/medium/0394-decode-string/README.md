# Decode String

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an encoded string, return its decoded string.

The encoding rule is: `k[encoded_string]`, where the `encoded_string` inside the square brackets is being repeated exactly `k` times. Note that `k` is guaranteed to be a positive integer.

You may assume that the input string is always valid; there are no extra white spaces, square brackets are well-formed, etc. Furthermore, you may assume that the original data does not contain any digits and that digits are only for those repeat numbers, `k`. For example, there will not be input like `3a` or `2[4]`.

The test cases are generated so that the length of the output will never exceed `105`.

 

Original
Java
 **Example 1:** 

```
Input: s = "3[a]2[bc]"
Output: "aaabcbc"

```

 **Example 2:** 

```
Input: s = "3[a2[c]]"
Output: "accaccacc"

```

 **Example 3:** 

```
Input: s = "2[abc]3[cd]ef"
Output: "abcabccdcdcdef"

```

 

 **Constraints:** 

- `1 <= s.length <= 30`
- `s` consists of lowercase English letters, digits, and square brackets `'[]'`.
- `s` is guaranteed to be **a valid** input.
- All the integers in `s` are in the range `[1, 300]`.

## Solution

**Language:** Java  
**Runtime:** 11 ms (beats 7.12%)  
**Memory:** 45.9 MB (beats 11.48%)  
**Submitted:** 2026-12-28T16:41:04.066Z  

```java
class Solution {
    public String decodeString(String s) {
        Stack<Character> st = new Stack<>();
        for(int i = 0;i < s.length();i++){
            char ch = s.charAt(i);
            if(ch != ']')
                st.push(ch);
            else{
                StringBuilder sb = new StringBuilder();
                while(!st.isEmpty() && st.peek() != '['){
                    sb.append(st.pop());
                }
                st.pop();
                sb.reverse();
                StringBuilder count = new StringBuilder();
                while(!st.isEmpty() && Character.isDigit(st.peek())){
                    count.append(st.pop());
                }
                count.reverse();
                int con = Integer.parseInt(count.toString());
                String rep = sb.toString().repeat(con);
                for(char ch1 : rep.toCharArray()){
                    st.push(ch1);
                }
            }
        }
        StringBuilder res = new StringBuilder();
        for(char ch : st){
            res.append(ch);
        }
        return res.toString();
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/decode-string/)