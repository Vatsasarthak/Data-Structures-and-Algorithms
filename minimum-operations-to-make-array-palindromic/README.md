# Minimum Operations to Make Array Palindromic

Platform: LeetCode  
Difficulty: Medium  
Language: Java  
Problem Link: https://leetcode.com/problems/minimum-operations-to-make-array-palindromic/submissions/2212988929/  
Submitted At: 2026-12-09

---

## Description

<p>You are given an integer array <code>nums</code>.</p>

<p>You may perform the following operation <strong>any</strong> number of times, including zero times:</p>

<ul>
	<li>Choose two integers <code>x</code> and <code>y</code>, and replace every occurrence of <code>x</code> in <code>nums</code> with <code>y</code>.</li>
</ul>

<p>Return the <strong>minimum</strong> number of operations required to transform <code>nums</code> into a <strong><span data-keyword="palindromic-array" class=" cursor-pointer relative text-dark-blue-s text-sm"></span></strong>.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""></span></span><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">nums = [1,2,3,3,1,4]</span></p>

<p><strong>Output:</strong> <span class="example-io">2</span></p>

<p><strong>Explanation:</strong></p>

<p>One sequence of operations to transform <code>nums</code> into a palindromic array is:</p>

<ul>
	<li>Choose <code>x = 1</code> and <code>y = 4</code> to transform <code>nums</code> into <code>[4, 2, 3, 3, 4, 4]</code>.</li>
	<li>Choose <code>x = 2</code> and <code>y = 4</code> to transform <code>nums</code> into <code>[4, 4, 3, 3, 4, 4]</code>, which is a palindromic array.</li>
</ul>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">nums = [1,2,3,4,5]</span></p>

<p><strong>Output:</strong> <span class="example-io">2</span></p>

<p><strong>Explanation:</strong></p>

<p>One sequence of operations to transform <code>nums</code> into a palindromic array is:</p>

<ul>
	<li>Choose <code>x = 1</code> and <code>y = 5</code> to transform <code>nums</code> into <code>[5, 2, 3, 4, 5]</code>.</li>
	<li>Choose <code>x = 4</code> and <code>y = 2</code> to transform <code>nums</code> into <code>[5, 2, 3, 2, 5]</code>, which is a palindromic array.</li>
</ul>
</div>

<p><strong class="example">Example 3:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">nums = [3,4,3]</span></p>

<p><strong>Output:</strong> <span class="example-io">0</span></p>

<p><strong>Explanation:</strong></p>

<p><code>nums</code> is already a palindromic array.</p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= nums.length &lt;= 10<sup>5</sup></code></li>
	<li><code>1 &lt;= nums[i] &lt;= 10<sup>9</sup></code></li>
</ul>
