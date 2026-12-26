# LeetCode Problems

My Java solutions to LeetCode problems, plus a few notes on core algorithms and data structures I wrote while practicing.

**84 problems solved:** 42 Easy · 42 Medium

## Project structure

```
src/
├── arrays/                # array traversal and in-place updates
├── hashing/               # hash maps, hash sets and counting
├── two_pointers/
├── sliding_window/
├── prefix_sum/
├── strings/
├── intervals/
├── heap/                  # priority queues and top-k problems
├── design/                # data structure design problems
├── sorting/
├── greedy/
├── backtracking/
├── graphs/                # grid and graph traversal (DFS/BFS), shortest paths, minimum spanning trees, topological sort
├── trees/                 # tree-based data structures (union-find)
└── dynamic_programming/
```

Each file holds the solution to one problem (except `Subset.java`, which solves both Subsets and Subsets II), and the class is named after the problem. Problems are grouped by the main technique the solution uses, and each folder is a Java package of the same name.

## Problems

🔒 marks a LeetCode Premium problem.

| # | Problem | Difficulty | Topic | Solution |
|---:|---|:---:|---|---|
| 1 | [Two Sum](https://leetcode.com/problems/two-sum/) | Easy | Hashing | [TwoSum.java](src/hashing/TwoSum.java) |
| 3 | [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Medium | Sliding window | [LongestSubstringWithoutRepeatingCharacters.java](src/sliding_window/LongestSubstringWithoutRepeatingCharacters.java) |
| 11 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Medium | Two pointers | [ContainerWithMostWater.java](src/two_pointers/ContainerWithMostWater.java) |
| 14 | [Longest Common Prefix](https://leetcode.com/problems/longest-common-prefix/) | Easy | Strings | [LongestCommonPrefix.java](src/strings/LongestCommonPrefix.java) |
| 27 | [Remove Element](https://leetcode.com/problems/remove-element/) | Easy | Two pointers | [RemoveElement.java](src/two_pointers/RemoveElement.java) |
| 45 | [Jump Game II](https://leetcode.com/problems/jump-game-ii/) | Medium | Greedy | [JumpGameII.java](src/greedy/JumpGameII.java) |
| 49 | [Group Anagrams](https://leetcode.com/problems/group-anagrams/) | Medium | Hashing | [GroupAnagrams.java](src/hashing/GroupAnagrams.java) |
| 55 | [Jump Game](https://leetcode.com/problems/jump-game/) | Medium | Greedy | [JumpGame.java](src/greedy/JumpGame.java) |
| 57 | [Insert Interval](https://leetcode.com/problems/insert-interval/) | Medium | Intervals | [InsertInterval.java](src/intervals/InsertInterval.java) |
| 66 | [Plus One](https://leetcode.com/problems/plus-one/) | Easy | Arrays | [PlusOne.java](src/arrays/PlusOne.java) |
| 78 | [Subsets](https://leetcode.com/problems/subsets/) | Medium | Backtracking | [Subset.java](src/backtracking/Subset.java) |
| 90 | [Subsets II](https://leetcode.com/problems/subsets-ii/) | Medium | Backtracking | [Subset.java](src/backtracking/Subset.java) |
| 118 | [Pascal's Triangle](https://leetcode.com/problems/pascals-triangle/) | Easy | Arrays | [PascalTriangle.java](src/arrays/PascalTriangle.java) |
| 125 | [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Easy | Two pointers | [ValidPalindrome.java](src/two_pointers/ValidPalindrome.java) |
| 128 | [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | Medium | Hashing | [LongestConsecutiveSequence.java](src/hashing/LongestConsecutiveSequence.java) |
| 130 | [Surrounded Regions](https://leetcode.com/problems/surrounded-regions/) | Medium | Graphs | [SurroundedRegions.java](src/graphs/SurroundedRegions.java) |
| 133 | [Clone Graph](https://leetcode.com/problems/clone-graph/) | Medium | Graphs | [CloneGraph.java](src/graphs/CloneGraph.java) |
| 134 | [Gas Station](https://leetcode.com/problems/gas-station/) | Medium | Greedy | [GasStation.java](src/greedy/GasStation.java) |
| 152 | [Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/) | Medium | Dynamic programming | [MaxProductSubarray.java](src/dynamic_programming/MaxProductSubarray.java) |
| 161 | [One Edit Distance](https://leetcode.com/problems/one-edit-distance/) 🔒 | Medium | Strings | [OneEditDistance.java](src/strings/OneEditDistance.java) |
| 169 | [Majority Element](https://leetcode.com/problems/majority-element/) | Easy | Hashing | [MajorityElement.java](src/hashing/MajorityElement.java) |
| 186 | [Reverse Words in a String II](https://leetcode.com/problems/reverse-words-in-a-string-ii/) 🔒 | Medium | Two pointers | [ReverseWordsStringII.java](src/two_pointers/ReverseWordsStringII.java) |
| 189 | [Rotate Array](https://leetcode.com/problems/rotate-array/) | Medium | Arrays | [RotateArray.java](src/arrays/RotateArray.java) |
| 200 | [Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | Graphs | [NumberOfIslands.java](src/graphs/NumberOfIslands.java) |
| 205 | [Isomorphic Strings](https://leetcode.com/problems/isomorphic-strings/) | Easy | Hashing | [IsomorphicStrings.java](src/hashing/IsomorphicStrings.java) |
| 207 | [Course Schedule](https://leetcode.com/problems/course-schedule/) | Medium | Graphs | [CourseSchedule.java](src/graphs/CourseSchedule.java) |
| 209 | [Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/) | Medium | Sliding window | [MinimumSizeSubarraySum.java](src/sliding_window/MinimumSizeSubarraySum.java) |
| 217 | [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | Easy | Hashing | [ContainsDuplicates.java](src/hashing/ContainsDuplicates.java) |
| 232 | [Implement Queue using Stacks](https://leetcode.com/problems/implement-queue-using-stacks/) | Easy | Design | [MyQueue.java](src/design/MyQueue.java) |
| 242 | [Valid Anagram](https://leetcode.com/problems/valid-anagram/) | Easy | Hashing | [ValidAnagram.java](src/hashing/ValidAnagram.java) |
| 249 | [Group Shifted Strings](https://leetcode.com/problems/group-shifted-strings/) 🔒 | Medium | Hashing | [GroupShiftedStrings.java](src/hashing/GroupShiftedStrings.java) |
| 266 | [Palindrome Permutation](https://leetcode.com/problems/palindrome-permutation/) 🔒 | Easy | Hashing | [PalindromePermutation.java](src/hashing/PalindromePermutation.java) |
| 290 | [Word Pattern](https://leetcode.com/problems/word-pattern/) | Easy | Hashing | [WordPattern.java](src/hashing/WordPattern.java) |
| 303 | [Range Sum Query - Immutable](https://leetcode.com/problems/range-sum-query-immutable/) | Easy | Prefix sum | [NumArray.java](src/prefix_sum/NumArray.java) |
| 346 | [Moving Average from Data Stream](https://leetcode.com/problems/moving-average-from-data-stream/) 🔒 | Easy | Design | [MovingAverage.java](src/design/MovingAverage.java) |
| 347 | [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | Medium | Heap | [TopKFrequentElements.java](src/heap/TopKFrequentElements.java) |
| 350 | [Intersection of Two Arrays II](https://leetcode.com/problems/intersection-of-two-arrays-ii/) | Easy | Hashing | [IntersectionOfTwoArraysII.java](src/hashing/IntersectionOfTwoArraysII.java) |
| 359 | [Logger Rate Limiter](https://leetcode.com/problems/logger-rate-limiter/) 🔒 | Easy | Design | [Logger.java](src/design/Logger.java) |
| 392 | [Is Subsequence](https://leetcode.com/problems/is-subsequence/) | Easy | Two pointers | [IsSubsequence.java](src/two_pointers/IsSubsequence.java) |
| 417 | [Pacific Atlantic Water Flow](https://leetcode.com/problems/pacific-atlantic-water-flow/) | Medium | Graphs | [PacificAtlanticWaterFlow.java](src/graphs/PacificAtlanticWaterFlow.java) |
| 451 | [Sort Characters By Frequency](https://leetcode.com/problems/sort-characters-by-frequency/) | Medium | Heap | [SortCharactersByFrequency.java](src/heap/SortCharactersByFrequency.java) |
| 452 | [Minimum Number of Arrows to Burst Balloons](https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/) | Medium | Greedy | [MinimumNumberOfArrowsToBurstBalloons.java](src/greedy/MinimumNumberOfArrowsToBurstBalloons.java) |
| 485 | [Max Consecutive Ones](https://leetcode.com/problems/max-consecutive-ones/) | Easy | Arrays | [MaxConsecutiveOnes.java](src/arrays/MaxConsecutiveOnes.java) |
| 531 | [Lonely Pixel I](https://leetcode.com/problems/lonely-pixel-i/) 🔒 | Medium | Arrays | [LonelyPixelOne.java](src/arrays/LonelyPixelOne.java) |
| 542 | [01 Matrix](https://leetcode.com/problems/01-matrix/) | Medium | Graphs | [_01Matrix.java](src/graphs/_01Matrix.java) |
| 604 | [Design Compressed String Iterator](https://leetcode.com/problems/design-compressed-string-iterator/) 🔒 | Easy | Design | [StringIterator.java](src/design/StringIterator.java) |
| 605 | [Can Place Flowers](https://leetcode.com/problems/can-place-flowers/) | Easy | Arrays | [CanPlaceFlowers.java](src/arrays/CanPlaceFlowers.java) |
| 624 | [Maximum Distance in Arrays](https://leetcode.com/problems/maximum-distance-in-arrays/) | Medium | Arrays | [MaximumDistanceArrays.java](src/arrays/MaximumDistanceArrays.java) |
| 643 | [Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/) | Easy | Sliding window | [MaximumAverageSubArrI.java](src/sliding_window/MaximumAverageSubArrI.java) |
| 695 | [Max Area of Island](https://leetcode.com/problems/max-area-of-island/) | Medium | Graphs | [MaxAreaOfIsland.java](src/graphs/MaxAreaOfIsland.java) |
| 705 | [Design HashSet](https://leetcode.com/problems/design-hashset/) | Easy | Design | [DesignHashset.java](src/design/DesignHashset.java) |
| 706 | [Design HashMap](https://leetcode.com/problems/design-hashmap/) | Easy | Design | [MyHashMap.java](src/design/MyHashMap.java) |
| 724 | [Find Pivot Index](https://leetcode.com/problems/find-pivot-index/) | Easy | Prefix sum | [FindPivotIndex.java](src/prefix_sum/FindPivotIndex.java) |
| 733 | [Flood Fill](https://leetcode.com/problems/flood-fill/) | Easy | Graphs | [FloodFill.java](src/graphs/FloodFill.java) |
| 734 | [Sentence Similarity](https://leetcode.com/problems/sentence-similarity/) 🔒 | Easy | Hashing | [SentenceSimilarity.java](src/hashing/SentenceSimilarity.java) |
| 743 | [Network Delay Time](https://leetcode.com/problems/network-delay-time/) | Medium | Graphs | [NetworkDelayTime.java](src/graphs/NetworkDelayTime.java) |
| 763 | [Partition Labels](https://leetcode.com/problems/partition-labels/) | Medium | Greedy | [PartitionLabels.java](src/greedy/PartitionLabels.java) |
| 881 | [Boats to Save People](https://leetcode.com/problems/boats-to-save-people/) | Medium | Greedy | [BoatsToSavePeople.java](src/greedy/BoatsToSavePeople.java) |
| 929 | [Unique Email Addresses](https://leetcode.com/problems/unique-email-addresses/) | Easy | Hashing | [UniqueEmailAddresses.java](src/hashing/UniqueEmailAddresses.java) |
| 973 | [K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/) | Medium | Heap | [KClosestPointToOrigin.java](src/heap/KClosestPointToOrigin.java) |
| 986 | [Interval List Intersections](https://leetcode.com/problems/interval-list-intersections/) | Medium | Intervals | [IntervalListIntersections.java](src/intervals/IntervalListIntersections.java) |
| 994 | [Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) | Medium | Graphs | [RottingOranges.java](src/graphs/RottingOranges.java) |
| 1051 | [Height Checker](https://leetcode.com/problems/height-checker/) | Easy | Sorting | [HeightChecker.java](src/sorting/HeightChecker.java) |
| 1055 | [Shortest Way to Form String](https://leetcode.com/problems/shortest-way-to-form-string/) 🔒 | Medium | Two pointers | [ShortestWayFormString.java](src/two_pointers/ShortestWayFormString.java) |
| 1056 | [Confusing Number](https://leetcode.com/problems/confusing-number/) 🔒 | Easy | Hashing | [ConfusingNumber.java](src/hashing/ConfusingNumber.java) |
| 1091 | [Shortest Path in Binary Matrix](https://leetcode.com/problems/shortest-path-in-binary-matrix/) | Medium | Graphs | [ShortestPathInBinaryMatrix.java](src/graphs/ShortestPathInBinaryMatrix.java) |
| 1165 | [Single-Row Keyboard](https://leetcode.com/problems/single-row-keyboard/) 🔒 | Easy | Hashing | [SingleRowKeyboard.java](src/hashing/SingleRowKeyboard.java) |
| 1189 | [Maximum Number of Balloons](https://leetcode.com/problems/maximum-number-of-balloons/) | Easy | Hashing | [MaximumNumberOfBalloons.java](src/hashing/MaximumNumberOfBalloons.java) |
| 1198 | [Find Smallest Common Element in All Rows](https://leetcode.com/problems/find-smallest-common-element-in-all-rows/) 🔒 | Medium | Hashing | [FindSmallestCommonElement.java](src/hashing/FindSmallestCommonElement.java) |
| 1299 | [Replace Elements with Greatest Element on Right Side](https://leetcode.com/problems/replace-elements-with-greatest-element-on-right-side/) | Easy | Arrays | [ReplaceWithGreatestElementOnRightSide.java](src/arrays/ReplaceWithGreatestElementOnRightSide.java) |
| 1338 | [Reduce Array Size to The Half](https://leetcode.com/problems/reduce-array-size-to-the-half/) | Medium | Greedy | [ReduceArraySizeToTheHalf.java](src/greedy/ReduceArraySizeToTheHalf.java) |
| 1426 | [Counting Elements](https://leetcode.com/problems/counting-elements/) 🔒 | Easy | Hashing | [CountingElements.java](src/hashing/CountingElements.java) |
| 1427 | [Perform String Shifts](https://leetcode.com/problems/perform-string-shifts/) 🔒 | Easy | Strings | [PerformStringShifts.java](src/strings/PerformStringShifts.java) |
| 1429 | [First Unique Number](https://leetcode.com/problems/first-unique-number/) 🔒 | Medium | Design | [FirstUnique.java](src/design/FirstUnique.java) |
| 1514 | [Path with Maximum Probability](https://leetcode.com/problems/path-with-maximum-probability/) | Medium | Graphs | [PathWithMaximumProbability.java](src/graphs/PathWithMaximumProbability.java) |
| 1584 | [Min Cost to Connect All Points](https://leetcode.com/problems/min-cost-to-connect-all-points/) | Medium | Graphs | [MinCostToConnectAllPoints.java](src/graphs/MinCostToConnectAllPoints.java) |
| 1800 | [Maximum Ascending Subarray Sum](https://leetcode.com/problems/maximum-ascending-subarray-sum/) | Easy | Arrays | [MaximumAscendingSubarraySum.java](src/arrays/MaximumAscendingSubarraySum.java) |
| 1971 | [Find if Path Exists in Graph](https://leetcode.com/problems/find-if-path-exists-in-graph/) | Easy | Graphs | [FindIfPathExistsInGraph.java](src/graphs/FindIfPathExistsInGraph.java) |
| 2053 | [Kth Distinct String in an Array](https://leetcode.com/problems/kth-distinct-string-in-an-array/) | Easy | Hashing | [KthDistinctStringinanArray.java](src/hashing/KthDistinctStringinanArray.java) |
| 2486 | [Append Characters to String to Make Subsequence](https://leetcode.com/problems/append-characters-to-string-to-make-subsequence/) | Medium | Two pointers | [AppendCharactersToStringToMakeSubsequence.java](src/two_pointers/AppendCharactersToStringToMakeSubsequence.java) |
| 2678 | [Number of Senior Citizens](https://leetcode.com/problems/number-of-senior-citizens/) | Easy | Strings | [NumberOfSeniorCitizens.java](src/strings/NumberOfSeniorCitizens.java) |
| 2965 | [Find Missing and Repeated Values](https://leetcode.com/problems/find-missing-and-repeated-values/) | Easy | Hashing | [FindMissingandRepeatedValues.java](src/hashing/FindMissingandRepeatedValues.java) |
| 3110 | [Score of a String](https://leetcode.com/problems/score-of-a-string/) | Easy | Strings | [ScoreOfAString.java](src/strings/ScoreOfAString.java) |
| 3442 | [Maximum Difference Between Even and Odd Frequency I](https://leetcode.com/problems/maximum-difference-between-even-and-odd-frequency-i/) | Easy | Hashing | [MaximumDifferenceBetweenEvenOddFrequency.java](src/hashing/MaximumDifferenceBetweenEvenOddFrequency.java) |

## Algorithm and data structure notes

These files implement common techniques from scratch. They are practice, not LeetCode problems.

| Topic | File | Contents |
|---|---|---|
| Sorting | [InsertionSort.java](src/sorting/InsertionSort.java) | Insertion sort and merge sort |
| Sorting | [QuickSort.java](src/sorting/QuickSort.java) | Quick sort with last-element pivot |
| Heap | [Heap.java](src/heap/Heap.java) | Array-based min-heap with `push` and `pop` |
| Kadane's algorithm | [KadanesAlgorithm.java](src/dynamic_programming/KadanesAlgorithm.java) | Maximum subarray sum: brute force, Kadane's, and returning the subarray bounds |
| Dijkstra's algorithm | [Dijkstra.java](src/graphs/Dijkstra.java) | Shortest paths from a source in a weighted directed graph, using a min-heap |
| Prim's algorithm | [Prim.java](src/graphs/Prim.java) | Minimum spanning tree cost of a weighted undirected graph, using a min-heap |
| Kruskal's algorithm | [Kruskal.java](src/graphs/Kruskal.java) | Minimum spanning tree edges of a weighted undirected graph, using a min-heap and union-find |
| Topological sort | [TopologicalSort.java](src/graphs/TopologicalSort.java) | Topological ordering of a DAG, with DFS and with Kahn's algorithm |
| Union-find | [UnionFind.java](src/trees/UnionFind.java) | Disjoint set union with path compression and union by rank |
| Sliding window | [SlidingWindow.java](src/sliding_window/SlidingWindow.java) | Duplicates within distance `k`, longest and shortest subarray patterns |

## Adding a new problem

1. Create a class named after the problem in the `src/` folder for its topic, with the matching `package` line at the top (for example `package hashing;`). Add a new topic folder if none fits.
2. Optionally add a `main` method with the problem's example input, to run it locally.
3. Add a row to the **Problems** table above, keeping it sorted by problem number, and update the counts at the top.
