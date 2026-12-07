# OOPSFUND21

Platform: CodeChef  
Difficulty: Practice  
Language: C++  
Problem Link: https://www.codechef.com/practice/course/advanced-java/JAVAOOP/problems/OOPSFUND21  
Submitted At: 2026-12-07

---

## Description

<div class="_problemStatementWrapper_bh3c4_33"><div class="_problemBodyContent_bh3c4_71"><h3 class="notranslate">Library Membership Management</h3><p>A university library manages two categories of members: Regular Members and Premium Members. Both categories can borrow books, but their borrowing limits and overdue fine calculations differ.</p>
<p>The library needs to calculate each member's overdue fine and determine whether they are eligible to borrow another book.</p>
<p>Your task is to implement a library membership system using abstraction, inheritance, method overriding, and runtime polymorphism.</p>
<hr>
<p><strong>1. LibraryMember Interface</strong></p>
<ul>
<li>
<p>Create an abstract type named <code>LibraryMember</code> that declares the following public methods:</p>




















<table><thead><tr><th>Method</th><th>Return type</th><th>Description</th></tr></thead><tbody><tr><td><code>Calculate_Fine()</code></td><td>64-bit integer</td><td>Return the member's overdue fine</td></tr><tr><td><code>Borrowing_Status()</code></td><td>String</td><td>Return <code>Eligible</code> or <code>Not Eligible</code></td></tr></tbody></table>
</li>
<li>
<p>The <code>LibraryMember</code> type must define a common contract without implementing the fine calculation or borrowing eligibility rules. It must not be instantiated directly.</p>
</li>
</ul>
<p><strong>2. RegularMember Class</strong></p>
<ul>
<li>
<p>Create a class named <code>RegularMember</code> that implements the <code>LibraryMember</code> contract.</p>
</li>
<li>
<p>The class must contain two private integer data members:</p>
<ul>
<li><code>borrowed</code> — Number of books currently borrowed.</li>
<li><code>late</code> — Number of days overdue.</li>
</ul>
</li>
<li>
<p>Implement the constructor <code>RegularMember(borrowed, late)</code> to initialize both members.</p>
</li>
<li>
<p><strong>Fine calculation</strong></p>
<ul>
<li>Regular members are charged 2 units for each overdue day.</li>
<li><span class="math math-inline"><span class="katex"><span class="katex-mathml"><math xmlns="http://www.w3.org/1998/Math/MathML"><semantics><mrow><mtext>Fine</mtext><mo>=</mo><mn>2</mn><mo>×</mo><mtext>late</mtext></mrow><annotation encoding="application/x-tex">\text{Fine} = 2 \times \text{late}</annotation></semantics></math></span><span class="katex-html" aria-hidden="true"><span class="base"><span class="strut" style="height: 0.6833em;"></span><span class="mord text"><span class="mord">Fine</span></span><span class="mspace" style="margin-right: 0.2778em;"></span><span class="mrel">=</span><span class="mspace" style="margin-right: 0.2778em;"></span></span><span class="base"><span class="strut" style="height: 0.7278em; vertical-align: -0.0833em;"></span><span class="mord">2</span><span class="mspace" style="margin-right: 0.2222em;"></span><span class="mbin">×</span><span class="mspace" style="margin-right: 0.2222em;"></span></span><span class="base"><span class="strut" style="height: 0.6944em;"></span><span class="mord text"><span class="mord">late</span></span></span></span></span></span></li>
</ul>
</li>
<li>
<p><strong>Borrowing eligibility</strong></p>
<ul>
<li>Return <code>Eligible</code> only when both conditions are satisfied:
<ul>
<li>The member currently has fewer than 5 borrowed books.</li>
<li>The overdue fine is zero.</li>
</ul>
</li>
<li>Otherwise, return <code>Not Eligible</code>.</li>
</ul>
</li>
</ul>
<p><strong>3. PremiumMember Class</strong></p>
<ul>
<li>Create a class named <code>PremiumMember</code> that implements the <code>LibraryMember</code> contract.</li>
<li>The class must contain two private integer data members:
<ul>
<li><code>borrowed</code> — Number of books currently borrowed.</li>
<li><code>late</code> — Number of days overdue.</li>
</ul>
</li>
<li>Implement the constructor <code>PremiumMember(borrowed, late)</code> to initialize both members.</li>
<li><strong>Fine calculation</strong>
<ul>
<li>Premium members receive the first 3 overdue days without a fine. Starting from the fourth overdue day, each additional day costs 1 unit.</li>
<li><span class="math math-inline"><span class="katex"><span class="katex-mathml"><math xmlns="http://www.w3.org/1998/Math/MathML"><semantics><mrow><mtext>Fine</mtext><mo>=</mo><mi>max</mi><mo>⁡</mo><mo stretchy="false">(</mo><mn>0</mn><mo separator="true">,</mo><mtext>late</mtext><mo>−</mo><mn>3</mn><mo stretchy="false">)</mo></mrow><annotation encoding="application/x-tex">\text{Fine} = \max(0, \text{late} - 3)</annotation></semantics></math></span><span class="katex-html" aria-hidden="true"><span class="base"><span class="strut" style="height: 0.6833em;"></span><span class="mord text"><span class="mord">Fine</span></span><span class="mspace" style="margin-right: 0.2778em;"></span><span class="mrel">=</span><span class="mspace" style="margin-right: 0.2778em;"></span></span><span class="base"><span class="strut" style="height: 1em; vertical-align: -0.25em;"></span><span class="mop">max</span><span class="mopen">(</span><span class="mord">0</span><span class="mpunct">,</span><span class="mspace" style="margin-right: 0.1667em;"></span><span class="mord text"><span class="mord">late</span></span><span class="mspace" style="margin-right: 0.2222em;"></span><span class="mbin">−</span><span class="mspace" style="margin-right: 0.2222em;"></span></span><span class="base"><span class="strut" style="height: 1em; vertical-align: -0.25em;"></span><span class="mord">3</span><span class="mclose">)</span></span></span></span></span></li>
</ul>
</li>
<li><strong>Borrowing eligibility</strong>
<ul>
<li>Return <code>Eligible</code> only when both conditions are satisfied:
<ul>
<li>The member currently has fewer than 10 borrowed books.</li>
<li>The overdue fine is zero.</li>
</ul>
</li>
<li>Otherwise, return <code>Not Eligible</code>.</li>
</ul>
</li>
</ul>
<p><strong>Implementation Requirements</strong></p>
<ul>
<li>Implement the complete <code>LibraryMember</code>, <code>RegularMember</code>, and <code>PremiumMember</code> types.</li>
<li>Keep the specified data members private and methods public.</li>
<li>Use an interface or abstract base class to define the shared contract.</li>
<li>Use inheritance or interface implementation and method overriding for the two member categories.</li>
<li>Ensure both methods support runtime polymorphism through the common <code>LibraryMember</code> type.</li>
<li>Use <code>Calculate_Fine()</code> within <code>Borrowing_Status()</code> to determine whether the member has an outstanding fine.</li>
<li>Both methods must return values without printing output.</li>
<li>Implement all required types in a single source file, above the locked main function.</li>
</ul>
<hr>
<div class="notranslate">
<h3>Input Format</h3>
<ul>
<li>The first line contains an integer <code>T</code>, denoting the number of members.</li>
<li>Each of the next <code>T</code> lines contains three space-separated values:</li>
</ul>
<p><code>type borrowed late</code></p>
<p>Where <code>type</code> is either <code>REGULAR</code> or <code>PREMIUM</code>, <code>borrowed</code> is the number of books currently borrowed, and <code>late</code> is the number of overdue days.</p>
</div><div class="notranslate">
<h3>Output Format</h3>
<p>For each member, print exactly one line:</p>
<p><code>type Fine: F Borrowing: S</code></p>
<p>Where <code>F</code> is the overdue fine and <code>S</code> is either <code>Eligible</code> or <code>Not Eligible</code>.</p>
</div>
<h3 class="notranslate">Constraints</h3>
<div class="_html_code__block_bh3c4_219 notranslate">
<ul>
<li><span class="math math-inline"><span class="katex"><span class="katex-mathml"><math xmlns="http://www.w3.org/1998/Math/MathML"><semantics><mrow><mn>1</mn><mo>≤</mo><mi>T</mi><mo>≤</mo><mn>500</mn></mrow><annotation encoding="application/x-tex">1 \le T \le 500</annotation></semantics></math></span><span class="katex-html" aria-hidden="true"><span class="base"><span class="strut" style="height: 0.7804em; vertical-align: -0.136em;"></span><span class="mord">1</span><span class="mspace" style="margin-right: 0.2778em;"></span><span class="mrel">≤</span><span class="mspace" style="margin-right: 0.2778em;"></span></span><span class="base"><span class="strut" style="height: 0.8193em; vertical-align: -0.136em;"></span><span class="mord mathnormal" style="margin-right: 0.13889em;">T</span><span class="mspace" style="margin-right: 0.2778em;"></span><span class="mrel">≤</span><span class="mspace" style="margin-right: 0.2778em;"></span></span><span class="base"><span class="strut" style="height: 0.6444em;"></span><span class="mord">500</span></span></span></span></span></li>
<li><span class="math math-inline"><span class="katex"><span class="katex-mathml"><math xmlns="http://www.w3.org/1998/Math/MathML"><semantics><mrow><mn>0</mn><mo>≤</mo><mtext>borrowed</mtext><mo>≤</mo><mn>20</mn></mrow><annotation encoding="application/x-tex">0 \le \text{borrowed} \le 20</annotation></semantics></math></span><span class="katex-html" aria-hidden="true"><span class="base"><span class="strut" style="height: 0.7804em; vertical-align: -0.136em;"></span><span class="mord">0</span><span class="mspace" style="margin-right: 0.2778em;"></span><span class="mrel">≤</span><span class="mspace" style="margin-right: 0.2778em;"></span></span><span class="base"><span class="strut" style="height: 0.8304em; vertical-align: -0.136em;"></span><span class="mord text"><span class="mord">borrowed</span></span><span class="mspace" style="margin-right: 0.2778em;"></span><span class="mrel">≤</span><span class="mspace" style="margin-right: 0.2778em;"></span></span><span class="base"><span class="strut" style="height: 0.6444em;"></span><span class="mord">20</span></span></span></span></span></li>
<li><span class="math math-inline"><span class="katex"><span class="katex-mathml"><math xmlns="http://www.w3.org/1998/Math/MathML"><semantics><mrow><mn>0</mn><mo>≤</mo><mtext>late</mtext><mo>≤</mo><mn>30</mn></mrow><annotation encoding="application/x-tex">0 \le \text{late} \le 30</annotation></semantics></math></span><span class="katex-html" aria-hidden="true"><span class="base"><span class="strut" style="height: 0.7804em; vertical-align: -0.136em;"></span><span class="mord">0</span><span class="mspace" style="margin-right: 0.2778em;"></span><span class="mrel">≤</span><span class="mspace" style="margin-right: 0.2778em;"></span></span><span class="base"><span class="strut" style="height: 0.8304em; vertical-align: -0.136em;"></span><span class="mord text"><span class="mord">late</span></span><span class="mspace" style="margin-right: 0.2778em;"></span><span class="mrel">≤</span><span class="mspace" style="margin-right: 0.2778em;"></span></span><span class="base"><span class="strut" style="height: 0.6444em;"></span><span class="mord">30</span></span></span></span></span></li>
<li><code>type</code> is either <code>REGULAR</code> or <code>PREMIUM</code>.</li>
</ul>
</div>
<h3 class="notranslate">Sample 1:</h3>
<div class="_input_output__table_bh3c4_231 notranslate"><div class="_text_copy__container_bh3c4_235"><div class="_text_copy_bh3c4_235 _input_top__box_bh3c4_248"><span>Input</span><div aria-label="Copy to clipboard" class="undefined css-1eiukdk" style="pointer-events: all;"><span class="_icon__box_10bs7_2 _dark_10bs7_27 undefined"><i class="_copy__icon_10bs7_14"></i></span></div></div><div class="_text_copy_bh3c4_235 _ouput_top__box_bh3c4_251"><span>Output</span><div aria-label="Copy to clipboard" class="undefined css-1eiukdk" style="pointer-events: all;"><span class="_icon__box_10bs7_2 _dark_10bs7_27 undefined"><i class="_copy__icon_10bs7_14"></i></span></div></div></div><div class="_values__container_bh3c4_254"><div class="_values_bh3c4_254"><pre>6
REGULAR 5 2
PREMIUM 5 2
REGULAR 8 0
PREMIUM 12 5
REGULAR 3 4
PREMIUM 15 0</pre></div><div class="_values_bh3c4_254"><pre>REGULAR Fine: 4 Borrowing: Not Eligible
PREMIUM Fine: 0 Borrowing: Eligible
REGULAR Fine: 0 Borrowing: Not Eligible
PREMIUM Fine: 2 Borrowing: Not Eligible
REGULAR Fine: 8 Borrowing: Not Eligible
PREMIUM Fine: 0 Borrowing: Not Eligible</pre></div></div></div>
<h3 class="notranslate">Explanation:</h3>
<div class="notranslate">
<p>For the first member, the regular fine is <span class="math math-inline"><span class="katex"><span class="katex-mathml"><math xmlns="http://www.w3.org/1998/Math/MathML"><semantics><mrow><mn>2</mn><mo>×</mo><mn>2</mn><mo>=</mo><mn>4</mn></mrow><annotation encoding="application/x-tex">2 \times 2 = 4</annotation></semantics></math></span><span class="katex-html" aria-hidden="true"><span class="base"><span class="strut" style="height: 0.7278em; vertical-align: -0.0833em;"></span><span class="mord">2</span><span class="mspace" style="margin-right: 0.2222em;"></span><span class="mbin">×</span><span class="mspace" style="margin-right: 0.2222em;"></span></span><span class="base"><span class="strut" style="height: 0.6444em;"></span><span class="mord">2</span><span class="mspace" style="margin-right: 0.2778em;"></span><span class="mrel">=</span><span class="mspace" style="margin-right: 0.2778em;"></span></span><span class="base"><span class="strut" style="height: 0.6444em;"></span><span class="mord">4</span></span></span></span></span>, and the member has reached the 5-book limit.</p>
<p>For the second member, the premium membership allows 3 overdue days without a fine. With only 5 books borrowed, the member is eligible.</p>
<p>For the fourth member, the fine is <span class="math math-inline"><span class="katex"><span class="katex-mathml"><math xmlns="http://www.w3.org/1998/Math/MathML"><semantics><mrow><mn>5</mn><mo>−</mo><mn>3</mn><mo>=</mo><mn>2</mn></mrow><annotation encoding="application/x-tex">5 - 3 = 2</annotation></semantics></math></span><span class="katex-html" aria-hidden="true"><span class="base"><span class="strut" style="height: 0.7278em; vertical-align: -0.0833em;"></span><span class="mord">5</span><span class="mspace" style="margin-right: 0.2222em;"></span><span class="mbin">−</span><span class="mspace" style="margin-right: 0.2222em;"></span></span><span class="base"><span class="strut" style="height: 0.6444em;"></span><span class="mord">3</span><span class="mspace" style="margin-right: 0.2778em;"></span><span class="mrel">=</span><span class="mspace" style="margin-right: 0.2778em;"></span></span><span class="base"><span class="strut" style="height: 0.6444em;"></span><span class="mord">2</span></span></span></span></span>, and the member has exceeded the borrowing limit of 10 books.</p>
</div><div></div></div></div>
