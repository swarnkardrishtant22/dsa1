# Maximum Number of Words Found in Sentences

| Field | Value |
|-------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Easy |
| **Language** | java |
| **Solved On** | December 29, 2026 |
| **Link** | [View Problem](https://leetcode.com/problems/maximum-number-of-words-found-in-sentences/) |
| **Runtime** | 4 ms |
| **Memory** | 43.7 MB |

## Problem Description

<p>A <strong>sentence</strong> is a list of <strong>words</strong> that are separated by a single space&nbsp;with no leading or trailing spaces.</p>

<p>You are given an array of strings <code>sentences</code>, where each <code>sentences[i]</code> represents a single <strong>sentence</strong>.</p>

<p>Return <em>the <strong>maximum number of words</strong> that appear in a single sentence</em>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> sentences = ["alice and bob love leetcode", "i think so too", <u>"this is great thanks very much"</u>]
<strong>Output:</strong> 6
<strong>Explanation:</strong> 
- The first sentence, "alice and bob love leetcode", has 5 words in total.
- The second sentence, "i think so too", has 4 words in total.
- The third sentence, "this is great thanks very much", has 6 words in total.
Thus, the maximum number of words in a single sentence comes from the third sentence, which has 6 words.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> sentences = ["please wait", <u>"continue to fight"</u>, <u>"continue to win"</u>]
<strong>Output:</strong> 3
<strong>Explanation:</strong> It is possible that multiple sentences contain the same number of words. 
In this example, the second and third sentences (underlined) have the same number of words.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= sentences.length &lt;= 100</code></li>
	<li><code>1 &lt;= sentences[i].length &lt;= 100</code></li>
	<li><code>sentences[i]</code> consists only of lowercase English letters and <code>' '</code> only.</li>
	<li><code>sentences[i]</code> does not have leading or trailing spaces.</li>
	<li>All the words in <code>sentences[i]</code> are separated by a single space.</li>
</ul>


##  Top Community Optimal Approach

<details>
<summary>Click to expand</summary>

**Title**: 2ms 99% | Easy Explanation | Java
**Author**: [@binayshaw7777](https://leetcode.com/binayshaw7777/)
**Upvotes**: 244 👍
**Link**: [View Original Post](https://leetcode.com/problems/maximum-number-of-words-found-in-sentences/solutions/1662598/)

---

This one is the same but slightly readable **(UPDATED)**

```
class Solution {
    public int mostWordsFound(String[] sentences) {
        int maxLen = 0;
		
        for (String currSent : sentences) {
            int currLen = currSent.split(" ").length;
            if (maxLen < currLen)
                maxLen = currLen;
        }
        return maxLen;
    }
}
```

**Old Code**
```
class Solution {
    public int mostWordsFound(String[] sentences) {
        int max=0;
        for(int i=0; i<sentences.length; i++) {
            max = Math.max(max,(sentences[i].split(" ")).length);
        }
        return max;
    }
}
```


So, first of all I initialized **int max = 0**. (It stores the **max words** in each sentences)
Now, we run a for loop which takes the **max between max and the words in that sentence.**

*Let\'s break it down!*
**sentences[i]** is nothing but the sentence at **\'i\' th index** of the String array.
We are **splitting up** all the whitespaces present in it to **calculate number of words.**
**Logic:** If you remove all the whitespaces of that sentence, you get number of words, right?
now we use **.length** method to find the number of words.

**Lets rewind at Math.max:**
Here max is initially 0, and we check **max vs number of words of the sentence present at index of the array.**

Here you get the max number of word, just **return it**!

If my solution and explanation was helpful then
**PLEASE UPVOTE**

Thank you :)

</details>
