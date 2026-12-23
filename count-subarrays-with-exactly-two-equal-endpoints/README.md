# Count Subarrays With Exactly Two Equal Endpoints

Platform: LeetCode  
Difficulty: Medium  
Language: Java  
Problem Link: https://leetcode.com/problems/count-subarrays-with-exactly-two-equal-endpoints/submissions/2223385203/  
Submitted At: 2026-12-23

---

## Description

<p>You are given an integer array <code>nums</code>.</p>

<p>A <strong><span data-keyword="subarray-nonempty" class=" cursor-pointer relative text-dark-blue-s text-sm"></span></strong> is called <strong>valid</strong> if its first and last elements are <strong>equal</strong>, and that value occurs <strong>exactly twice</strong> in the subarray.</p>

<p>Return the number of <strong>valid subarrays</strong> in <code>nums</code>.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""></span></span><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">nums = [1,2,1,2,1]</span></p>

<p><strong>Output:</strong> <span class="example-io">3</span></p>

<p><strong>Explanation:</strong></p>

<p>The subarrays <code>nums[0..2] = [<strong>1</strong>, 2, <strong>1</strong>]</code>, <code>nums[1..3] = [<strong>2</strong>, 1, <strong>2</strong>]</code>, and <code>nums[2..4] = [<strong>1</strong>, 2, <strong>1</strong>]</code> are the valid subarrays.</p>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">nums = [2,2,2]</span></p>

<p><strong>Output:</strong> <span class="example-io">2</span></p>

<p><strong>Explanation:</strong></p>

<p>The subarrays <code>nums[0..1] = [<strong>2</strong>, <strong>2</strong>]</code> and <code>nums[1..2] = [<strong>2</strong>, <strong>2</strong>]</code> are the valid subarrays.</p>
</div>

<p><strong class="example">Example 3:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">nums = [1,2,3]</span></p>

<p><strong>Output:</strong> <span class="example-io">0</span></p>

<p><strong>Explanation:</strong></p>

<p>There are no valid subarrays.</p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= nums.length &lt;= 10<sup>5</sup></code></li>
	<li><code>1 &lt;= nums[i] &lt;= 10<sup>9</sup></code></li>
</ul>
