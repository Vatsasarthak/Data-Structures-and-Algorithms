# Count Valid K

Platform: LeetCode  
Difficulty: Medium  
Language: Java  
Problem Link: https://leetcode.com/problems/count-valid-k-distance-strings/submissions/2207479763/  
Submitted At: 2026-12-01

---

## Description

<p>You are given two integers <code>n</code> and <code>k</code>.</p>

<p>A string <code>s</code> of length <code>n</code> consisting of lowercase English letters is <strong>valid</strong> if <code>s[i]</code> and <code>s[i + k]</code> are <strong>different</strong> for every index <code>0 &lt;= i &lt; n - k</code>.</p>
<p>Return the <strong>number</strong> of valid strings of length <code>n</code>, <strong>modulo</strong> <code>10<sup>9</sup> + 7</code>.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""></span></span><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">n = 3, k = 1</span></p>

<p><strong>Output:</strong> <span class="example-io">16250</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li>At index 0, we can have 26 options, from <code>'a'</code> to <code>'z'</code>.</li>
	<li>At index 1, we can have 25 options, from <code>'a'</code> to <code>'z'</code> except the character at index 0.</li>
	<li>At index 2, we can have 25 options, from <code>'a'</code> to <code>'z'</code> except the character at index 1.</li>
	<li>The total number of valid strings is <code>26 * 25 * 25 = 16250</code>.</li>
</ul>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">n = 3, k = 2</span></p>

<p><strong>Output:</strong> <span class="example-io">16900</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li>At index 0, we can have 26 options, from <code>'a'</code> to <code>'z'</code>.</li>
	<li>At index 1, we can have 26 options, from <code>'a'</code> to <code>'z'</code>.</li>
	<li>At index 2, we can have 25 options since it must be different from the character at index 0.</li>
	<li>The total number of valid strings is <code>26 * 26 * 25 = 16900</code>.</li>
</ul>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>2 &lt;= n &lt;= 10<sup>5</sup></code></li>
	<li><code>1 &lt;= k &lt; n</code></li>
</ul>
