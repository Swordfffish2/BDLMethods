package bdataList;

/**
 * Name: Jerry Ren Directory ID: skyc1ty University ID: 123456789 Discussion:
 * 0201
 *
 * I pledge on my honor that I have not given or received any unauthorized
 * assistance on this assignment.
 *
 * This class provides recursive static methods that operate on BDataList
 * objects. No loops or arrays are used in any method.
 */
public class BDLMethods {

	/**
	 * Returns the index of the numOcc'th occurrence of elt in the given list, or -1
	 * if the element does not appear that many times.
	 *
	 * @param list   the BDataList to search
	 * @param elt    the element to look for
	 * @param numOcc which occurrence to find
	 * @return the index of that occurrence, or -1 if not found
	 * @throws IllegalArgumentException if list or elt is null
	 */
	public static <T> int indexOfNth(BDataList<T> list, T elt, int numOcc) {
		if (list == null || elt == null)
			throw new IllegalArgumentException("parameter is null");

		if (numOcc < 1) {
			return -1;
		} else {
			return indexOfNthHelper(0, numOcc, list, elt);
		}
	}

	/**
	 * A recursive helper method that searches for the numOcc'th occurrence of a
	 * given element in the list starting from a specific index.
	 *
	 * @param index  current index being checked
	 * @param numOcc how many more occurrences to skip before returning
	 * @param list   the BDataList to search
	 * @param elt    the element to find
	 * @return the index of the numOcc'th occurrence of elt, or -1 if not found
	 */
	private static <T> int indexOfNthHelper(int index, int numOcc, BDataList<T> list, T elt) {
		// Base case: reached end of list without finding enough occurrences
		if (index >= list.size())
			return -1;

		if (list.get(index).equals(elt) && numOcc == 1) {
			return index;
			// If current element matches but it's not yet the desired occurrence,
			// move to next index and decrease remaining count
		} else if (list.get(index).equals(elt)) {
			return indexOfNthHelper(index + 1, numOcc - 1, list, elt);
		} else {
			return indexOfNthHelper(index + 1, numOcc, list, elt);
		}
	}

	/**
	 * Returns a new BDataList that contains all elements of the given list except
	 * for the first num occurrences of elt. The relative order of the remaining
	 * elements is preserved. A helper method is used to build the result
	 * recursively, and the original list is never modified.
	 *
	 * @param list the original list
	 * @param elt  the element to remove
	 * @param num  the number of occurrences of elt to remove
	 * @return a new BDataList omitting up to num occurrences of elt
	 * @throws IllegalArgumentException if list or elt is null
	 */
	public static <T> BDataList<T> removeNumTimes(BDataList<T> list, T elt, int num) {
		if (list == null || elt == null)
			throw new IllegalArgumentException("parameter is null");

		return removeNumTimesHelper(new BDataList<T>(), list, elt, num, 0);

	}

	/**
	 * Recursively traverses the list one element at a time, skipping up to num
	 * matching occurrences of elt and appending all other elements to the
	 * accumulator list lxy. When the end of the list is reached, the accumulator
	 * list is returned.
	 *
	 * @param lxy   accumulator list collecting retained elements
	 * @param list  original list being processed
	 * @param elt   element to remove
	 * @param num   remaining number of elt occurrences to skip
	 * @param index current index position in the original list
	 * @return the accumulator list containing all kept elements
	 */
	private static <T> BDataList<T> removeNumTimesHelper(BDataList<T> lxy, BDataList<T> list, T elt, int num,
			int index) {
		// Base case: reached end of the list, return accumulated result
		if (index >= list.size())
			return lxy;

		// If this element matches and we still need to remove occurrences, skip it
		if (list.get(index).equals(elt) && num > 0) {
			return removeNumTimesHelper(lxy, list, elt, num - 1, index + 1);
			// Otherwise, keep the element and continue recursion
		} else {
			lxy.append(list.get(index));
			return removeNumTimesHelper(lxy, list, elt, num, index + 1);
		}
	}

	/**
	 * Returns true if every element of list1 appears in list2 in the same order.
	 * Elements of list2 may include additional values before, between, or after
	 * those that match list1. Neither list is modified.
	 *
	 * @param list1 the sequence to check
	 * @param list2 the sequence to search within
	 * @return true if list1 is a subsequence of list2; false otherwise
	 * @throws IllegalArgumentException if either list1 or list2 is null
	 */
	public static <T> boolean allFoundIn(BDataList<T> list1, BDataList<T> list2) {
		if (list1 == null || list2 == null)
			throw new IllegalArgumentException("parameter is null");

		return allFoundInHelper(list1, list2, 0, 0);
	}

	/**
	 * A recursive helper that checks whether the remaining elements of list1 can be
	 * found in list2 in the same order. When list1 is fully matched, the method
	 * returns true; if list2 is exhausted first, it returns false.
	 *
	 * @param list1  the sequence to verify
	 * @param list2  the sequence to search within
	 * @param index1 current index in list1
	 * @param index2 current index in list2
	 * @return true if list1[index1:] is a subsequence of list2[index2:], else false
	 */
	private static <T> boolean allFoundInHelper(BDataList<T> list1, BDataList<T> list2, int index1, int index2) {
		// Base case: all elements in list1 have been matched
		if (index1 >= list1.size())
			return true;

		// Base case: list2 finished before all list1 elements were found
		if (index2 >= list2.size())
			return false;

		// If current elements match, advance both indices
		if (list1.get(index1).equals(list2.get(index2))) {
			return allFoundInHelper(list1, list2, index1 + 1, index2 + 1);
			// Otherwise, move forward in list2 to search for a match
		} else {
			return allFoundInHelper(list1, list2, index1, index2 + 1);
		}
	}
}
