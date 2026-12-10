# LeetCode Problems

My Java solutions to LeetCode problems, plus a few notes on core algorithms and data structures I wrote while practicing.

**61 problems solved:** 40 Easy · 21 Medium

## Requirements

- **JDK 25 (LTS).** The solutions target Java 25, the current long-term-support release. Any JDK 25 distribution works, for example [Amazon Corretto 25](https://corretto.aws/).
- No other libraries or build tools are needed: the solutions use only the Java standard library.
- IntelliJ IDEA is optional. Its project files (`.idea/` and `*.iml`) are not in the repository.

## Getting started

### IntelliJ IDEA

1. Clone the repository:
   ```bash
   git clone git@github.com:BekhruzAbsamitov/leetcode-problems.git
   ```
2. Open the folder in IntelliJ IDEA.
3. In **File → Project Structure → Project**, set the SDK to JDK 25 and the language level to 25.
4. Open any solution that has a `main` method and click the green run arrow next to it.

### Command line

From the repository root, compile everything into `out/`:

```bash
javac -d out $(find src -name '*.java')
```

Run a solution that has a `main` method by its full class name:

```bash
java -cp out arrays_and_hashing.easy.QuickSort
# [3, 4, 5, 7, 7]
```

Many solutions have no `main` method, because LeetCode calls the solution method directly. To try one locally, add a `main` method that calls it with example input.

## Project structure

```
src/
└── arrays_and_hashing/
    ├── easy/      # mostly Easy problems, plus algorithm notes
    └── medium/    # Medium problems
```

Each file holds the solution to one problem, and the class is named after the problem. The `easy/` and `medium/` folders follow how hard a problem felt while solving it, so a few problems in `easy/` are rated Medium on LeetCode. The **Difficulty** column in the table below shows LeetCode's official rating.

## Problems

🔒 marks a LeetCode Premium problem.

| # | Problem | Difficulty | Solution |
|---:|---|:---:|---|
| 1 | [Two Sum](https://leetcode.com/problems/two-sum/) | Easy | [TwoSum.java](src/arrays_and_hashing/easy/TwoSum.java) |
| 3 | [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Medium | [LongestSubstringWithoutRepeatingCharacters.java](src/arrays_and_hashing/easy/LongestSubstringWithoutRepeatingCharacters.java) |
| 11 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Medium | [ContainerWithMostWater.java](src/arrays_and_hashing/easy/ContainerWithMostWater.java) |
| 14 | [Longest Common Prefix](https://leetcode.com/problems/longest-common-prefix/) | Easy | [LongestCommonPrefix.java](src/arrays_and_hashing/easy/LongestCommonPrefix.java) |
| 27 | [Remove Element](https://leetcode.com/problems/remove-element/) | Easy | [RemoveElement.java](src/arrays_and_hashing/easy/RemoveElement.java) |
| 49 | [Group Anagrams](https://leetcode.com/problems/group-anagrams/) | Medium | [GroupAnagrams.java](src/arrays_and_hashing/medium/GroupAnagrams.java) |
| 57 | [Insert Interval](https://leetcode.com/problems/insert-interval/) | Medium | [InsertInterval.java](src/arrays_and_hashing/easy/InsertInterval.java) |
| 66 | [Plus One](https://leetcode.com/problems/plus-one/) | Easy | [PlusOne.java](src/arrays_and_hashing/easy/PlusOne.java) |
| 118 | [Pascal's Triangle](https://leetcode.com/problems/pascals-triangle/) | Easy | [PascalTriangle.java](src/arrays_and_hashing/easy/PascalTriangle.java) |
| 125 | [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Easy | [ValidPalindrome.java](src/arrays_and_hashing/easy/ValidPalindrome.java) |
| 128 | [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | Medium | [LongestConsecutiveSequence.java](src/arrays_and_hashing/easy/LongestConsecutiveSequence.java) |
| 152 | [Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/) | Medium | [MaxProductSubarray.java](src/arrays_and_hashing/easy/MaxProductSubarray.java) |
| 161 | [One Edit Distance](https://leetcode.com/problems/one-edit-distance/) 🔒 | Medium | [OneEditDistance.java](src/arrays_and_hashing/medium/OneEditDistance.java) |
| 169 | [Majority Element](https://leetcode.com/problems/majority-element/) | Easy | [MajorityElement.java](src/arrays_and_hashing/easy/MajorityElement.java) |
| 186 | [Reverse Words in a String II](https://leetcode.com/problems/reverse-words-in-a-string-ii/) 🔒 | Medium | [ReverseWordsStringII.java](src/arrays_and_hashing/medium/ReverseWordsStringII.java) |
| 189 | [Rotate Array](https://leetcode.com/problems/rotate-array/) | Medium | [RotateArray.java](src/arrays_and_hashing/easy/RotateArray.java) |
| 205 | [Isomorphic Strings](https://leetcode.com/problems/isomorphic-strings/) | Easy | [IsomorphicStrings.java](src/arrays_and_hashing/easy/IsomorphicStrings.java) |
| 209 | [Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/) | Medium | [MinimumSizeSubarraySum.java](src/arrays_and_hashing/easy/MinimumSizeSubarraySum.java) |
| 217 | [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | Easy | [ContainsDuplicates.java](src/arrays_and_hashing/easy/ContainsDuplicates.java) |
| 232 | [Implement Queue using Stacks](https://leetcode.com/problems/implement-queue-using-stacks/) | Easy | [MyQueue.java](src/arrays_and_hashing/easy/MyQueue.java) |
| 242 | [Valid Anagram](https://leetcode.com/problems/valid-anagram/) | Easy | [ValidAnagram.java](src/arrays_and_hashing/easy/ValidAnagram.java) |
| 249 | [Group Shifted Strings](https://leetcode.com/problems/group-shifted-strings/) 🔒 | Medium | [GroupShiftedStrings.java](src/arrays_and_hashing/easy/GroupShiftedStrings.java) |
| 266 | [Palindrome Permutation](https://leetcode.com/problems/palindrome-permutation/) 🔒 | Easy | [PalindromePermutation.java](src/arrays_and_hashing/easy/PalindromePermutation.java) |
| 290 | [Word Pattern](https://leetcode.com/problems/word-pattern/) | Easy | [WordPattern.java](src/arrays_and_hashing/easy/WordPattern.java) |
| 303 | [Range Sum Query - Immutable](https://leetcode.com/problems/range-sum-query-immutable/) | Easy | [NumArray.java](src/arrays_and_hashing/easy/NumArray.java) |
| 346 | [Moving Average from Data Stream](https://leetcode.com/problems/moving-average-from-data-stream/) 🔒 | Easy | [MovingAverage.java](src/arrays_and_hashing/easy/MovingAverage.java) |
| 347 | [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | Medium | [TopKFrequentElements.java](src/arrays_and_hashing/easy/TopKFrequentElements.java) |
| 350 | [Intersection of Two Arrays II](https://leetcode.com/problems/intersection-of-two-arrays-ii/) | Easy | [IntersectionOfTwoArraysII.java](src/arrays_and_hashing/easy/IntersectionOfTwoArraysII.java) |
| 359 | [Logger Rate Limiter](https://leetcode.com/problems/logger-rate-limiter/) 🔒 | Easy | [Logger.java](src/arrays_and_hashing/easy/Logger.java) |
| 392 | [Is Subsequence](https://leetcode.com/problems/is-subsequence/) | Easy | [IsSubsequence.java](src/arrays_and_hashing/easy/IsSubsequence.java) |
| 451 | [Sort Characters By Frequency](https://leetcode.com/problems/sort-characters-by-frequency/) | Medium | [SortCharactersByFrequency.java](src/arrays_and_hashing/easy/SortCharactersByFrequency.java) |
| 485 | [Max Consecutive Ones](https://leetcode.com/problems/max-consecutive-ones/) | Easy | [MaxConsecutiveOnes.java](src/arrays_and_hashing/easy/MaxConsecutiveOnes.java) |
| 531 | [Lonely Pixel I](https://leetcode.com/problems/lonely-pixel-i/) 🔒 | Medium | [LonelyPixelOne.java](src/arrays_and_hashing/easy/LonelyPixelOne.java) |
| 604 | [Design Compressed String Iterator](https://leetcode.com/problems/design-compressed-string-iterator/) 🔒 | Easy | [StringIterator.java](src/arrays_and_hashing/easy/StringIterator.java) |
| 605 | [Can Place Flowers](https://leetcode.com/problems/can-place-flowers/) | Easy | [CanPlaceFlowers.java](src/arrays_and_hashing/easy/CanPlaceFlowers.java) |
| 624 | [Maximum Distance in Arrays](https://leetcode.com/problems/maximum-distance-in-arrays/) | Medium | [MaximumDistanceArrays.java](src/arrays_and_hashing/easy/MaximumDistanceArrays.java) |
| 643 | [Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/) | Easy | [MaximumAverageSubArrI.java](src/arrays_and_hashing/easy/MaximumAverageSubArrI.java) |
| 705 | [Design HashSet](https://leetcode.com/problems/design-hashset/) | Easy | [DesignHashset.java](src/arrays_and_hashing/easy/DesignHashset.java) |
| 706 | [Design HashMap](https://leetcode.com/problems/design-hashmap/) | Easy | [MyHashMap.java](src/arrays_and_hashing/easy/MyHashMap.java) |
| 724 | [Find Pivot Index](https://leetcode.com/problems/find-pivot-index/) | Easy | [FindPivotIndex.java](src/arrays_and_hashing/easy/FindPivotIndex.java) |
| 734 | [Sentence Similarity](https://leetcode.com/problems/sentence-similarity/) 🔒 | Easy | [SentenceSimilarity.java](src/arrays_and_hashing/easy/SentenceSimilarity.java) |
| 929 | [Unique Email Addresses](https://leetcode.com/problems/unique-email-addresses/) | Easy | [UniqueEmailAddresses.java](src/arrays_and_hashing/easy/UniqueEmailAddresses.java) |
| 973 | [K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/) | Medium | [KClosestPointToOrigin.java](src/arrays_and_hashing/easy/KClosestPointToOrigin.java) |
| 986 | [Interval List Intersections](https://leetcode.com/problems/interval-list-intersections/) | Medium | [IntervalListIntersections.java](src/arrays_and_hashing/easy/IntervalListIntersections.java) |
| 1051 | [Height Checker](https://leetcode.com/problems/height-checker/) | Easy | [HeightChecker.java](src/arrays_and_hashing/easy/HeightChecker.java) |
| 1055 | [Shortest Way to Form String](https://leetcode.com/problems/shortest-way-to-form-string/) 🔒 | Medium | [ShortestWayFormString.java](src/arrays_and_hashing/medium/ShortestWayFormString.java) |
| 1056 | [Confusing Number](https://leetcode.com/problems/confusing-number/) 🔒 | Easy | [ConfusingNumber.java](src/arrays_and_hashing/easy/ConfusingNumber.java) |
| 1165 | [Single-Row Keyboard](https://leetcode.com/problems/single-row-keyboard/) 🔒 | Easy | [SingleRowKeyboard.java](src/arrays_and_hashing/easy/SingleRowKeyboard.java) |
| 1189 | [Maximum Number of Balloons](https://leetcode.com/problems/maximum-number-of-balloons/) | Easy | [MaximumNumberOfBalloons.java](src/arrays_and_hashing/easy/MaximumNumberOfBalloons.java) |
| 1198 | [Find Smallest Common Element in All Rows](https://leetcode.com/problems/find-smallest-common-element-in-all-rows/) 🔒 | Medium | [FindSmallestCommonElement.java](src/arrays_and_hashing/medium/FindSmallestCommonElement.java) |
| 1299 | [Replace Elements with Greatest Element on Right Side](https://leetcode.com/problems/replace-elements-with-greatest-element-on-right-side/) | Easy | [ReplaceWithGreatestElementOnRightSide.java](src/arrays_and_hashing/easy/ReplaceWithGreatestElementOnRightSide.java) |
| 1426 | [Counting Elements](https://leetcode.com/problems/counting-elements/) 🔒 | Easy | [CountingElements.java](src/arrays_and_hashing/easy/CountingElements.java) |
| 1427 | [Perform String Shifts](https://leetcode.com/problems/perform-string-shifts/) 🔒 | Easy | [PerformStringShifts.java](src/arrays_and_hashing/easy/PerformStringShifts.java) |
| 1429 | [First Unique Number](https://leetcode.com/problems/first-unique-number/) 🔒 | Medium | [FirstUnique.java](src/arrays_and_hashing/medium/FirstUnique.java) |
| 1800 | [Maximum Ascending Subarray Sum](https://leetcode.com/problems/maximum-ascending-subarray-sum/) | Easy | [MaximumAscendingSubarraySum.java](src/arrays_and_hashing/easy/MaximumAscendingSubarraySum.java) |
| 2053 | [Kth Distinct String in an Array](https://leetcode.com/problems/kth-distinct-string-in-an-array/) | Easy | [KthDistinctStringinanArray.java](src/arrays_and_hashing/easy/KthDistinctStringinanArray.java) |
| 2486 | [Append Characters to String to Make Subsequence](https://leetcode.com/problems/append-characters-to-string-to-make-subsequence/) | Medium | [AppendCharactersToStringToMakeSubsequence.java](src/arrays_and_hashing/medium/AppendCharactersToStringToMakeSubsequence.java) |
| 2678 | [Number of Senior Citizens](https://leetcode.com/problems/number-of-senior-citizens/) | Easy | [NumberOfSeniorCitizens.java](src/arrays_and_hashing/easy/NumberOfSeniorCitizens.java) |
| 2965 | [Find Missing and Repeated Values](https://leetcode.com/problems/find-missing-and-repeated-values/) | Easy | [FindMissingandRepeatedValues.java](src/arrays_and_hashing/easy/FindMissingandRepeatedValues.java) |
| 3110 | [Score of a String](https://leetcode.com/problems/score-of-a-string/) | Easy | [ScoreOfAString.java](src/arrays_and_hashing/easy/ScoreOfAString.java) |
| 3442 | [Maximum Difference Between Even and Odd Frequency I](https://leetcode.com/problems/maximum-difference-between-even-and-odd-frequency-i/) | Easy | [MaximumDifferenceBetweenEvenOddFrequency.java](src/arrays_and_hashing/easy/MaximumDifferenceBetweenEvenOddFrequency.java) |

## Algorithm and data structure notes

These files implement common techniques from scratch. They are practice, not LeetCode problems.

| Topic | File | Contents |
|---|---|---|
| Sorting | [InsertionSort.java](src/arrays_and_hashing/easy/InsertionSort.java) | Insertion sort and merge sort |
| Sorting | [QuickSort.java](src/arrays_and_hashing/easy/QuickSort.java) | Quick sort with last-element pivot |
| Heap | [Heap.java](src/arrays_and_hashing/easy/Heap.java) | Array-based min-heap with `push` and `pop` |
| Kadane's algorithm | [KadanesAlgorithm.java](src/arrays_and_hashing/easy/KadanesAlgorithm.java) | Maximum subarray sum: brute force, Kadane's, and returning the subarray bounds |
| Sliding window | [SlidingWindow.java](src/arrays_and_hashing/easy/SlidingWindow.java) | Duplicates within distance `k`, longest and shortest subarray patterns |
| Practice | [Solution.java](src/arrays_and_hashing/Solution.java) | Coding-assessment style exercise |
| Practice | [HashImplementation.java](src/arrays_and_hashing/HashImplementation.java) | Placeholder (empty) |

## Adding a new problem

1. Create a class named after the problem in `src/arrays_and_hashing/easy/` or `src/arrays_and_hashing/medium/`, with the matching `package` line at the top.
2. Optionally add a `main` method with the problem's example input, to run it locally.
3. Add a row to the **Problems** table above, keeping it sorted by problem number, and update the counts at the top.
