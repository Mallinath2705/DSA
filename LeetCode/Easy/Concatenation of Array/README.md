# Concatenation of Array

| Field | Value |
|-------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Easy |
| **Language** | java |
| **Solved On** | January 2, 2027 |
| **Link** | [View Problem](https://leetcode.com/problems/concatenation-of-array/) |
| **Runtime** | 1 ms |
| **Memory** | 46.9 MB |

## Problem Description

<p>Given an integer array <code>nums</code> of length <code>n</code>, you want to create an array <code>ans</code> of length <code>2n</code> where <code>ans[i] == nums[i]</code> and <code>ans[i + n] == nums[i]</code> for <code>0 &lt;= i &lt; n</code> (<strong>0-indexed</strong>).</p>

<p>Specifically, <code>ans</code> is the <strong>concatenation</strong> of two <code>nums</code> arrays.</p>

<p>Return <em>the array </em><code>ans</code>.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> nums = [1,2,1]
<strong>Output:</strong> [1,2,1,1,2,1]
<strong>Explanation:</strong> The array ans is formed as follows:
- ans = [nums[0],nums[1],nums[2],nums[0],nums[1],nums[2]]
- ans = [1,2,1,1,2,1]</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> nums = [1,3,2,1]
<strong>Output:</strong> [1,3,2,1,1,3,2,1]
<strong>Explanation:</strong> The array ans is formed as follows:
- ans = [nums[0],nums[1],nums[2],nums[3],nums[0],nums[1],nums[2],nums[3]]
- ans = [1,3,2,1,1,3,2,1]
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>n == nums.length</code></li>
	<li><code>1 &lt;= n &lt;= 1000</code></li>
	<li><code>1 &lt;= nums[i] &lt;= 1000</code></li>
</ul>


##  Top Community Optimal Approach

<details>
<summary>Click to expand</summary>

**Title**: ✅Java Simple Solution || ✅Runtime 94.17% || ✅ Memory 99.57%
**Author**: [@Laziz_511](https://leetcode.com/Laziz_511/)
**Upvotes**: 137 👍
**Link**: [View Original Post](https://leetcode.com/problems/concatenation-of-array/solutions/3612143/)

---

# Intuition
The code aims to concatenate the given array nums with itself, forming a new array of length **\'2*len\'**, where len is the length of the input array. In other words, the code duplicates each element in nums and appends it to the end of the array.

# Approach
1. Create a new integer array \'**ans**\' of size \'**2*len**\', where \'**len**\' is the length of the input array \'**nums**\'.
2. Iterate over the elements of \'**nums**\' using a for loop.
3. For each element at index \'i\', assign \'**nums[i]**\' to \'**ans[i]**\' (copy the element).
4. Assign \'**nums[i]**\' to \'**ans[i+len]**\' (append the element to the end of the array).
5. Return the resulting array **\'ans\'**.

# Complexity
- Time complexity:

The code has a time complexity of **O(n)**, where n is the length of the input array nums. The loop iterates over each element in nums exactly once.

- Space complexity:

The code has a space complexity of **O(n)**, where n is the length of the input array nums. The additional space is used to store the resulting array ans, which has a size of 2*len.

# Code
```
class Solution {
    public int[] getConcatenation(int[] nums) {
        int len = nums.length;
        int[] ans = new int[2*len];
        for(int i = 0; i < len; i++){
            ans[i] = nums[i];
            ans[i+len] = nums[i];
        }
        return ans;
    }
}
```
![image.png](https://assets.leetcode.com/users/images/a77a67df-1d24-4a28-8b5a-9c11222c830d_1686204633.8794553.png)



</details>
