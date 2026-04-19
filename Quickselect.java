This question can be solved using quickselect. Quickselect is commonly used to solve "Kth Smallest" problems. In this question, we're asked to find the Kth largest element in an array. Therefore, when performing quickselect, we need to find the (n-k)-th smallest element, which is equivalent to finding the kth largest element.

How Does Quickselect Work?
Quickselect works identical to quicksort in that we:

Pick a pivot
Partition the data into two where:
Numbers less than the pivot go to the left
Numbers greater than the pivot go to the right
However, instead of recursing into both sides as in Quicksort, quickselect only recurs into one side; whichever one would have our kth largest element.
The main thing to note here is that our pivot at any given partition will always end up at the correct index. Therefore, we just need to check:

If our pivot is at our "kth largest" index, return the number at that index.
If our pivot comes before the "kth largest" index, perform quickselect on the right partition.
If our pivot comes after the "kth largest" index, perform quickselect on the left partition.
Performing quickselect only on one partition reduces our average-case complexity from O(nlogn) to O(n).

Note: quickselect (and quicksort) have a worst-case of O(n^2). This would occur whenever a pivot we choose is an extreme; the smallest or largest element.
In practice, however, quickselect and quicksort are incredibly fast algorithms and the worst-case occurrence is quite unnoticeable on large sets of data.

public int findKthLargest(int[] nums, int k) {
	return quickSelect(nums, 0, nums.length-1, nums.length-k);
}

private int quickSelect(int[] nums, int left, int right, int k) {
	if (left == right) return nums[left];

	int pIndex = new Random().nextInt(right - left + 1) + left;
	pIndex = partition(nums, left, right, pIndex);

	if (pIndex == k) return nums[k];
	else if (pIndex < k) return quickSelect(nums, pIndex+1, right, k);
	return quickSelect(nums, left, pIndex-1, k);
}

private int partition(int[] nums, int left, int right, int pIndex) {
	int pivot = nums[pIndex];
	swap(nums, pIndex, right);
	pIndex = left;

	for (int i=left; i<=right; i++) 
		if (nums[i] <= pivot) 
			swap(nums, i, pIndex++);

	return pIndex - 1;
}

private void swap(int[] nums, int x, int y) {
	int temp = nums[x];
	nums[x] = nums[y];
	nums[y] = temp;
}
