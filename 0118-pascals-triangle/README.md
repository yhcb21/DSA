<h2><a href="https://leetcode.com/problems/pascals-triangle/">118. Pascal's Triangle</a></h2><h3>Easy</h3><hr>
<p>Given an integer <code>numRows</code>, generate the first <code>numRows</code> rows of Pascal's triangle.</p>
<p>Each row starts and ends with 1. Interior entries are the sum of the two adjacent entries in the preceding row.</p>
<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>
<pre><strong>Input:</strong> numRows = 5
<strong>Output:</strong> [[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]</pre>
<p><strong class="example">Example 2:</strong></p>
<pre><strong>Input:</strong> numRows = 1
<strong>Output:</strong> [[1]]</pre>
<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>
<ul><li><code>1 &lt;= numRows &lt;= 30</code></li></ul>
<h3>Approach</h3>
<p>Build each row using a nested ArrayList. For row i, append 1 at both boundaries and calculate each interior value from the previous row at indices j - 1 and j. Append the completed row to the result.</p>
<p><strong>Time complexity:</strong> O(numRows²)<br>
<strong>Space complexity:</strong> O(numRows²), including the output.</p>
