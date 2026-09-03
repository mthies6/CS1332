import java.util.ArrayList;
import java.util.NoSuchElementException;

/**
 * Your implementation of a MaxHeap.
 *
 * @author Mackenzie Thies
 * @version 1.0
 * @userid mthies6
 * @GTID 903678669
 *
 * Collaborators: LIST ALL COLLABORATORS YOU WORKED WITH HERE
 *
 * Resources: LIST ALL NON-COURSE RESOURCES YOU CONSULTED HERE
 */
public class MaxHeap<T extends Comparable<? super T>> {

    /*
     * The initial capacity of the MaxHeap when created with the default
     * constructor.
     *
     * DO NOT MODIFY THIS VARIABLE!
     */
    public static final int INITIAL_CAPACITY = 13;

    /*
     * Do not add new instance variables or modify existing ones.
     */
    private T[] backingArray;
    private int size;

    /**
     * Constructs a new MaxHeap.
     *
     * The backing array should have an initial capacity of INITIAL_CAPACITY.
     */
    public MaxHeap() {
        size = 0;
        backingArray = (T[]) new Comparable[INITIAL_CAPACITY];
    }

    /**
     * Creates a properly ordered heap from a set of initial values.
     *
     * You must use the BuildHeap algorithm that was taught in lecture! Simply
     * adding the data one by one using the add method will not get any credit.
     * As a reminder, this is the algorithm that involves building the heap
     * from the bottom up by repeated use of downHeap operations.
     *
     * Before doing the algorithm, first copy over the data from the
     * ArrayList to the backingArray (leaving index 0 of the backingArray
     * empty). The data in the backingArray should be in the same order as it
     * appears in the passed in ArrayList before you start the BuildHeap
     * algorithm.
     *
     * The backingArray should have capacity 2n + 1 where n is the
     * number of data in the passed in ArrayList (not INITIAL_CAPACITY).
     * Index 0 should remain empty, indices 1 to n should contain the data in
     * proper order, and the rest of the indices should be empty.
     *
     * Consider how to most efficiently determine if the list contains null data.
     * 
     * @param data a list of data to initialize the heap with
     * @throws java.lang.IllegalArgumentException if data or any element in data
     *                                            is null
     */
    public MaxHeap(ArrayList<T> data) {
        if (data == null) {
            throw new IllegalArgumentException("Input cannot be null");
        }
        backingArray = (T[]) new Comparable[2 * data.size() + 1];
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i) == null) {
                throw new IllegalArgumentException("Input cannot be null");
            }
            backingArray[i + 1] = data.get(i);
            size++;
        }
        int index = size / 2;
        while (index >= 1) {
            heapify(index);
            index--;
        }
    }

    /**
     * Helper method to heapify a subtree
     * @param index index to start heapifying
     */
    private void heapify(int index) {
        int leftChild = (index * 2);
        int rightChild = (index * 2) + 1;
        if (backingArray[leftChild] == null) {
            return;
        } else if (backingArray[rightChild] == null) {
            if (backingArray[leftChild].compareTo(backingArray[index]) < 0) {
                return;
            } else {
                switchData(index, leftChild);
            }
        } else {
            if (backingArray[leftChild].compareTo(backingArray[index]) > 0
                    && backingArray[rightChild].compareTo(backingArray[index]) > 0) {
                int largerKid = -1;
                if (backingArray[leftChild].compareTo(backingArray[rightChild]) < 0) {
                    largerKid = rightChild;
                } else {
                    largerKid = leftChild;
                }
                switchData(index, largerKid);
            } else if (backingArray[leftChild].compareTo(backingArray[index]) > 0) {
                switchData(index, leftChild);
            } else if (backingArray[rightChild].compareTo(backingArray[index]) > 0) {
                switchData(index, rightChild);
            }
        }
    }

    /**
     * Helper method to switch the data of two elements
     * @param parentIndex index of the parent element to be switched down
     * @param kidIndex index of the child element to be switched up
     */
    private void switchData(int parentIndex, int kidIndex) {
        T kidData = backingArray[kidIndex];
        backingArray[kidIndex] = backingArray[parentIndex];
        backingArray[parentIndex] = kidData;
        heapify(kidIndex);
    }

    /**
     * Adds the data to the heap.
     *
     * If sufficient space is not available in the backing array (the backing
     * array is full except for index 0), resize it to double the current
     * length.
     *
     * @param data the data to add
     * @throws java.lang.IllegalArgumentException if data is null
     */
    public void add(T data) {
        if (data == null) {
            throw new IllegalArgumentException("Data passed in is null");
        }
        if (size + 1 == backingArray.length) {
            T[] resizeArray = (T[]) new Comparable[backingArray.length * 2];
            for (int i = 1; i < backingArray.length; i++) {
                resizeArray[i] = backingArray[i];
            }
            backingArray = resizeArray;
        }
        int index = size + 1;
        backingArray[index] = data;
        int parentIndex = index / 2;
        while (parentIndex >= 1 && backingArray[index].compareTo(backingArray[parentIndex]) > 0) {
            T kidData = backingArray[index];
            backingArray[index] = backingArray[parentIndex];
            backingArray[parentIndex] = kidData;
            index = parentIndex;
            parentIndex = index / 2;
        }
        size++;
    }

    /**
     * Removes and returns the root of the heap.
     *
     * Do not shrink the backing array.
     *
     * Replace any unused spots in the array with null.
     *
     * @return the data that was removed
     * @throws java.util.NoSuchElementException if the heap is empty
     */
    public T remove() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap cannot be empty");
        }
        int index = size;
        T removedData = backingArray[1];
        backingArray[1] = backingArray[index];
        backingArray[index] = null;
        index = 1;
        heapify(index);
        size--;
        return removedData;
    }

    /**
     * Returns the maximum element in the heap.
     *
     * @return the maximum element
     * @throws java.util.NoSuchElementException if the heap is empty
     */
    public T getMax() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap cannot be empty");
        } else {
            return backingArray[1];
        }
    }

    /**
     * Returns whether or not the heap is empty.
     *
     * @return true if empty, false otherwise
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Clears the heap.
     *
     * Resets the backing array to a new array of the initial capacity and
     * resets the size.
     */
    public void clear() {
        size = 0;
        backingArray = (T[]) new Comparable[INITIAL_CAPACITY];
    }

    /**
     * Returns the backing array of the heap.
     *
     * For grading purposes only. You shouldn't need to use this method since
     * you have direct access to the variable.
     *
     * @return the backing array of the list
     */
    public T[] getBackingArray() {
        // DO NOT MODIFY THIS METHOD!
        return backingArray;
    }

    /**
     * Returns the size of the heap.
     *
     * For grading purposes only. You shouldn't need to use this method since
     * you have direct access to the variable.
     *
     * @return the size of the list
     */
    public int size() {
        // DO NOT MODIFY THIS METHOD!
        return size;
    }
}
