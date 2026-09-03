import java.util.NoSuchElementException;

/**
 * Your implementation of a CircularSinglyLinkedList without a tail pointer.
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
public class CircularSinglyLinkedList<T> {

    /*
     * Do not add new instance variables or modify existing ones.
     */
    private CircularSinglyLinkedListNode<T> head;
    private int size;

    /*
     * Do not add a constructor.
     */

    /**
     * Adds the data to the specified index.
     *
     * Must be O(1) for indices 0 and size and O(n) for all other cases.
     *
     * @param index the index at which to add the new data
     * @param data  the data to add at the specified index
     * @throws IndexOutOfBoundsException if index < 0 or index > size
     * @throws IllegalArgumentException  if data is null
     */
    public void addAtIndex(int index, T data) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException();
        }
        if (data == null) {
            throw new IllegalArgumentException();
        }
        if (index == 0) {
            addToFront(data);
        } else if (index == size) {
            addToBack(data);
        } else {
            int count = 0;
            CircularSinglyLinkedListNode<T> current = head;
            while (count < size) {
                if (count == index - 1) {
                    CircularSinglyLinkedListNode<T> newNode = new CircularSinglyLinkedListNode<>(data);
                    newNode.setNext(current.getNext());
                    current.setNext(newNode);
                }
                current = current.getNext();
                count++;
            }
            size++;
        }
    }

    /**
     * Adds the data to the front of the list.
     *
     * Must be O(1).
     *
     * @param data the data to add to the front of the list
     * @throws IllegalArgumentException if data is null
     */
    public void addToFront(T data) {
        if (data == null) {
            throw new IllegalArgumentException();
        }
        if (size == 0) {
            head = new CircularSinglyLinkedListNode<>(data);
            head.setNext(head);
        } else {
            CircularSinglyLinkedListNode<T> newNode = new CircularSinglyLinkedListNode<>(data);
            newNode.setNext(head.getNext());
            head.setNext(newNode);
            T newData = newNode.getData();
            T headData = head.getData();
            head.setData(newData);
            newNode.setData(headData);
        }
        size++;
    }

    /**
     * Adds the data to the back of the list.
     *
     * Must be O(1).
     *
     * @param data the data to add to the back of the list
     * @throws IllegalArgumentException if data is null
     */
    public void addToBack(T data) {
        if (data == null) {
            throw new IllegalArgumentException();
        }
        if (size == 0) {
            head = new CircularSinglyLinkedListNode<>(data);
            head.setNext(head);
        } else {
            CircularSinglyLinkedListNode<T> newNode = new CircularSinglyLinkedListNode<>(data);
            T newData = newNode.getData();
            T headData = head.getData();
            head.setData(newData);
            newNode.setData(headData);
            newNode.setNext(head.getNext());
            head.setNext(newNode);
            head = head.getNext();
        }
        size++;
    }

    /**
     * Removes and returns the data at the specified index.
     *
     * Must be O(1) for index 0 and O(n) for all other cases.
     *
     * @param index the index of the data to remove
     * @return the data formerly located at the specified index
     * @throws IndexOutOfBoundsException if index < 0 or index >= size
     */
    public T removeAtIndex(int index) {
        T removed = null;
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        if (index == 0) {
            removed = removeFromFront();
        } else {
            int count = 0;
            CircularSinglyLinkedListNode<T> current = head;
            while (count < index - 1) {
                current = current.getNext();
                count++;
            }
            removed = current.getNext().getData();
            current.setNext(current.getNext().getNext());
            size--;
        }
        return removed;
    }

    /**
     * Removes and returns the first data of the list.
     *
     * Must be O(1).
     *
     * @return the data formerly located at the front of the list
     * @throws NoSuchElementException if the list is empty
     */
    public T removeFromFront() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        T headData = head.getData();
        CircularSinglyLinkedListNode<T> secondNode = head.getNext();
        head.setData(secondNode.getData());
        head.setNext(secondNode.getNext());
        size--;
        return headData;
    }

    /**
     * Removes and returns the last data of the list.
     *
     * Must be O(n).
     *
     * @return the data formerly located at the back of the list
     * @throws NoSuchElementException if the list is empty
     */
    public T removeFromBack() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        CircularSinglyLinkedListNode<T> current = head;
        int count = 0;
        while (count < size - 2) {
            current = current.getNext();
            count++;
        }
        CircularSinglyLinkedListNode<T> removed = current.getNext();
        current.setNext(head);
        size--;
        return removed.getData();
    }

    /**
     * Returns the data at the specified index.
     *
     * Should be O(1) for index 0 and O(n) for all other cases.
     *
     * @param index the index of the data to get
     * @return the data stored at the index in the list
     * @throws IndexOutOfBoundsException if index < 0 or index >= size
     */
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        int count = -1;
        CircularSinglyLinkedListNode<T> current = head;
        while (count < size) {
            if (count == index - 1) {
                break;
            }
            current = current.getNext();
            count++;
        }
        return current.getData();
    }

    /**
     * Returns whether or not the list is empty.
     *
     * Must be O(1).
     *
     * @return true if empty, false otherwise
     */
    public boolean isEmpty() {
        return head == null;
    }

    /**
     * Clears the list.
     *
     * Clears all data and resets the size.
     *
     * Must be O(1).
     */
    public void clear() {
        head = null;
        size = 0;
    }

    /**
     * Removes and returns the last copy of the given data from the list.
     *
     * Do not return the same data that was passed in. Return the data that
     * was stored in the list.
     *
     * Must be O(n).
     *
     * @param data the data to be removed from the list
     * @return the data that was removed
     * @throws IllegalArgumentException if data is null
     * @throws NoSuchElementException   if data is not found
     */
    public T removeLastOccurrence(T data) {
        if (data == null) {
            throw new IllegalArgumentException("Illegal Argument");
        }
        int count = 0;
        int targetIndex = -1;
        CircularSinglyLinkedListNode<T> current = head;
        while (count < size) {
            if (current.getData().equals(data)) {
                targetIndex = count;
            }
            current = current.getNext();
            count++;
        }
        if (targetIndex == -1) {
            throw new NoSuchElementException("No Such Element Exists");
        }
        return removeAtIndex(targetIndex);
    }

    /**
     * Returns an array representation of the linked list.
     *
     * Must be O(n) for all cases.
     *
     * @return the array of length size holding all of the data (not the
     * nodes) in the list in the same order
     */
    public T[] toArray() {
        T[] arr = (T[]) new Object[size];
        CircularSinglyLinkedListNode<T> current = head;
        int count = 0;
        while (count < size) {
            arr[count] = current.getData();
            current = current.getNext();
            count++;
        }
        return arr;
    }

    /**
     * Returns the head node of the list.
     *
     * For grading purposes only. You shouldn't need to use this method since
     * you have direct access to the variable.
     *
     * @return the node at the head of the list
     */
    public CircularSinglyLinkedListNode<T> getHead() {
        // DO NOT MODIFY!
        return head;
    }

    /**
     * Returns the size of the list.
     *
     * For grading purposes only. You shouldn't need to use this method since
     * you have direct access to the variable.
     *
     * @return the size of the list
     */
    public int size() {
        // DO NOT MODIFY!
        return size;
    }
}
