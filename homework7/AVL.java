import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Your implementation of an AVL Tree.
 *
 * @author YOUR NAME HERE
 * @userid YOUR USER ID HERE (i.e. gburdell3)
 * @GTID YOUR GT ID HERE (i.e. 900000000)
 * @version 1.0
 */
public class AVL<T extends Comparable<? super T>> {
    // DO NOT ADD OR MODIFY INSTANCE VARIABLES.
    private AVLNode<T> root;
    private int size;

    /**
     * A no-argument constructor that should initialize an empty AVL.
     *
     * Since instance variables are initialized to their default values, there
     * is no need to do anything for this constructor.
     */
    public AVL() {
        // DO NOT IMPLEMENT THIS CONSTRUCTOR!
    }

    /**
     * Initializes the AVL tree with the data in the Collection. The data
     * should be added in the same order it appears in the Collection.
     *
     * @throws IllegalArgumentException if data or any element in data is null
     * @param data the data to add to the tree
     */
    public AVL(Collection<T> data) {
        if (data == null) {
            throw new IllegalArgumentException("Data cannot be null");
        }
        for (T datum: data) {
            if (datum == null) {
                throw new IllegalArgumentException("Data cannot be null");
            }
            add(datum);
        }
    }

    /**
     * Adds the data to the AVL. Start by adding it as a leaf like in a regular
     * BST and then rotate the tree as needed.
     *
     * If the data is already in the tree, then nothing should be done (the
     * duplicate shouldn't get added, and size should not be incremented).
     *
     * Remember to recalculate heights and balance factors going up the tree,
     * rebalancing if necessary.
     *
     * @throws java.lang.IllegalArgumentException if the data is null
     * @param data the data to be added
     */
    public void add(T data) {
        if (data == null) {
            throw new IllegalArgumentException("Data cannot be null");
        }
        if (size == 0) {
            root = new AVLNode<>(data);
            size++;
            return;
        }
        root = addHelper(root, data);
    }

    /**
     * Helper method for the add method
     * @param curr current node to be dealt with
     * @param data the data to add
     * @return pointer reinforcement
     */
    private AVLNode<T> addHelper(AVLNode<T> curr, T data) {
        if (curr == null) {
            size++;
            return new AVLNode<>(data);
        }
        if (data.compareTo(curr.getData()) < 0) {
            curr.setLeft(addHelper(curr.getLeft(), data));
        } else if (data.compareTo(curr.getData()) > 0) {
            curr.setRight(addHelper(curr.getRight(), data));
        }
        return update(curr);
    }

    /**
     * Method to update the balance factor and height of a node
     * @param curr current node to be dealt with
     * @return pointer reinforcement
     */
    private AVLNode<T> update(AVLNode<T> curr) {
        if (curr.getRight() == null && curr.getLeft() == null) {
            curr.setHeight(0);
            curr.setBalanceFactor(0);
        } else if (curr.getRight() == null) {
            curr.setHeight(curr.getLeft().getHeight() + 1);
            curr.setBalanceFactor(curr.getLeft().getHeight() + 1);
        } else if (curr.getLeft() == null) {
            curr.setHeight(curr.getRight().getHeight() + 1);
            curr.setBalanceFactor(-1 - curr.getRight().getHeight());
        } else {
            curr.setBalanceFactor(curr.getLeft().getHeight() - curr.getRight().getHeight());
            if (curr.getLeft().getHeight() < curr.getRight().getHeight()) {
                curr.setHeight(curr.getRight().getHeight() + 1);
            } else {
                curr.setHeight(curr.getLeft().getHeight() + 1);
            }
        }
        if (curr.getBalanceFactor() == 2) {
            if (curr.getLeft().getBalanceFactor() == -1 && curr.getBalanceFactor() == 2) {
                curr.setLeft(rotateLeft(curr.getLeft()));
            }
            curr = rotateRight(curr);
        } else if (curr.getBalanceFactor() == -2) {
            if (curr.getRight().getBalanceFactor() == 1 && curr.getBalanceFactor() == -2) {
                curr.setRight(rotateRight(curr.getRight()));
            }
            curr = rotateLeft(curr);
        }
        return curr;
    }

    /**
     * Method to left rotate
     * @param curr node to be rotated
     * @return the new root of the subtree
     */
    private AVLNode<T> rotateLeft(AVLNode<T> curr) {
        AVLNode<T> newRoot = curr.getRight();
        curr.setRight(newRoot.getLeft());
        newRoot.setLeft(curr);
        curr = update(curr);
        newRoot = update(newRoot);
        return newRoot;
    }

    /**
     * Method to right rotate
     * @param curr node to be rotated
     * @return the new root of the subtree
     */
    private AVLNode<T> rotateRight(AVLNode<T> curr) {
        AVLNode<T> newRoot = curr.getLeft();
        curr.setLeft(newRoot.getRight());
        newRoot.setRight(curr);
        curr = update(curr);
        newRoot = update(newRoot);
        return newRoot;
    }

    /**
     * Removes the data from the tree. There are 3 cases to consider:
     *
     * 1: the data is a leaf. In this case, simply remove it.
     * 2: the data has one child. In this case, simply replace it with its
     * child.
     * 3: the data has 2 children. Use the successor to replace the data,
     * not the predecessor. As a reminder, rotations can occur after removing
     * the successor node.
     *
     * Remember to recalculate heights going up the tree, rebalancing if
     * necessary.
     *
     * @throws IllegalArgumentException if the data is null
     * @throws java.util.NoSuchElementException if the data is not found
     * @param data the data to remove from the tree.
     * @return the data removed from the tree. Do not return the same data
     * that was passed in.  Return the data that was stored in the tree.
     */
    public T remove(T data) {
        if (data == null) {
            throw new IllegalArgumentException("Data cannot be null");
        }
        AVLNode<T> dummy = new AVLNode<T>(null);
        root = removeHelper(root, data, dummy);
        return dummy.getData();
    }

    /**
     * Helper method for the remove method
     * @param curr current node to be dealt with
     * @param data the data to remove
     * @param dummy a node to store the removed data
     * @return pointer reinforcement
     */
    private AVLNode<T> removeHelper(AVLNode<T> curr, T data, AVLNode<T> dummy) {
        if (curr == null) {
            throw new NoSuchElementException("Data is not in tree");
        }
        if (data.compareTo(curr.getData()) < 0) {
            curr.setLeft(removeHelper(curr.getLeft(), data, dummy));
        } else if (data.compareTo(curr.getData()) > 0) {
            curr.setRight(removeHelper(curr.getRight(), data, dummy));
        } else if (data.compareTo(curr.getData()) == 0) {
            size--;
            dummy.setData(curr.getData());
            if (curr.getRight() == null && curr.getLeft() == null) {
                return null;
            } else if (curr.getRight() == null || curr.getLeft() == null) {
                if (curr.getLeft() != null) {
                    curr.setData(curr.getLeft().getData());
                    curr.setLeft(null);
                } else {
                    curr.setData(curr.getRight().getData());
                    curr.setRight(null);
                }
            } else {
                AVLNode<T> dummy2 = new AVLNode<>(null);
                curr.setRight(removeSuccessor(curr.getRight(), dummy2));
                curr.setData(dummy2.getData());
            }
        }
        return update(curr);
    }

    /**
     * Given a node, this method removes its successor node
     * @param curr current node to be dealt with
     * @param dummy node to store successor data
     * @return pointer reinforcement
     */
    private AVLNode<T> removeSuccessor(AVLNode<T> curr, AVLNode<T> dummy) {
        if (curr.getLeft() != null) {
            curr.setLeft(removeSuccessor(curr.getLeft(), dummy));
            curr = update(curr);
        } else {
            dummy.setData(curr.getData());
            return curr.getRight();
        }
        return curr;
    }

    /**
     * Returns the data in the tree matching the parameter passed in (think
     * carefully: should you use value equality or reference equality?).
     *
     * @throws IllegalArgumentException if the data is null
     * @throws java.util.NoSuchElementException if the data is not found
     * @param data the data to search for in the tree.
     * @return the data in the tree equal to the parameter. Do not return the
     * same data that was passed in.  Return the data that was stored in the
     * tree.
     */
    public T get(T data) {
        if (data == null) {
            throw new IllegalArgumentException("Data cannot be null");
        }
        return getHelper(root, data).getData();
    }

    /**
     * Helper method for get method
     * @param curr current node to be worked with
     * @param data data to be found
     * @return the node with the data, if found
     */
    private AVLNode<T> getHelper(AVLNode<T> curr, T data) {
        if (curr == null) {
            throw new NoSuchElementException("Element is not in tree");
        }
        if (data.compareTo(curr.getData()) < 0) {
            return getHelper(curr.getLeft(), data);
        } else if (data.compareTo(curr.getData()) > 0) {
            return getHelper(curr.getRight(), data);
        } else if (data.compareTo(curr.getData()) == 0) {
            return curr;
        }
        return null;
    }

    /**
     * Returns whether or not data equivalent to the given parameter is
     * contained within the tree. The same type of equality should be used as
     * in the get method.
     *
     * @throws IllegalArgumentException if the data is null
     * @param data the data to search for in the tree.
     * @return whether or not the parameter is contained within the tree.
     */
    public boolean contains(T data) {
        if (data == null) {
            throw new IllegalArgumentException("Data cannot be null");
        }
        return (containsHelper(root, data) != null);
    }

    /**
     * Helper method for contains method
     * @param curr current node to be worked with
     * @param data data to be found
     * @return the node with the data, if found
     */
    private AVLNode<T> containsHelper(AVLNode<T> curr, T data) {
        if (curr == null) {
            return null;
        } else if (data.compareTo(curr.getData()) < 0) {
            return containsHelper(curr.getLeft(), data);
        } else if (data.compareTo(curr.getData()) > 0) {
            return containsHelper(curr.getRight(), data);
        }
        return curr;
    }

    /**
     * The predecessor is the largest node that is smaller than the current data.
     *
     * This method should retrieve (but not remove) the predecessor of the data
     * passed in. There are 2 cases to consider:
     * 1: The left subtree is non-empty. In this case, the predecessor is the
     * rightmost node of the left subtree.
     * 2: The left subtree is empty. In this case, the predecessor is the lowest
     * ancestor of the node containing data whose right child is also
     * an ancestor of data.
     *
     * This should NOT be used in the remove method.
     *
     * Ex:
     * Given the following AVL composed of Integers
     *     76
     *   /    \
     * 34      90
     *  \    /
     *  40  81
     * predecessor(76) should return 40
     * predecessor(81) should return 76
     *
     * @param data the data to find the predecessor of
     * @return the predecessor of data. If there is no smaller data than the
     * one given, return null.
     * @throws java.lang.IllegalArgumentException if the data is null
     * @throws java.util.NoSuchElementException   if the data is not in the tree
     */
    public T predecessor(T data) {
        if (data == null) {
            throw new IllegalArgumentException("Data cannot be null");
        }
        AVLNode<T> dummyNode = new AVLNode<>(null);
        return predecessorHelper(root, data, dummyNode).getData();
    }

    /**
     * Helper method for the predecessor method
     * @param curr current node to be dealt with
     * @param data the data that needs its predecessor found
     * @param dummy node to store the predecessor
     * @return pointer reinforcement
     */
    private AVLNode<T> predecessorHelper(AVLNode<T> curr, T data, AVLNode<T> dummy) {
        if (curr == null) {
            throw new NoSuchElementException("Data is not in tree");
        }
        if (data.compareTo(curr.getData()) < 0) {
            return predecessorHelper(curr.getLeft(), data, dummy);
        } else if (data.compareTo(curr.getData()) > 0) {
            dummy.setData(curr.getData());
            return predecessorHelper(curr.getRight(), data, dummy);
        } else if (data.compareTo(curr.getData()) == 0) {
            if (curr.getLeft() != null) {
                return predecessorCaseOne(curr.getLeft());
            } else {
                return dummy;
            }
        }
        return dummy;
    }

    /**
     * Helper for the predecessor case where the left child is not null
     * @param curr current node to be dealt with
     * @return pointer reinforcement
     */
    private AVLNode<T> predecessorCaseOne(AVLNode<T> curr) {
        if (curr.getRight() != null) {
            return predecessorCaseOne(curr.getRight());
        } else {
            return curr;
        }
    }

    /**
     * Finds and retrieves the k-smallest elements from the AVL in sorted order,
     * least to greatest.
     *
     * In most cases, this method will not need to traverse the entire tree to
     * function properly, so you should only traverse the branches of the tree
     * necessary to get the data and only do so once. Failure to do so will
     * result in an efficiency penalty.
     *
     * Ex:
     * Given the following AVL composed of Integers
     *              50
     *            /    \
     *         25      75
     *        /  \     / \
     *      13   37  70  80
     *    /  \    \      \
     *   12  15    40    85
     *  /
     * 10
     * kSmallest(0) should return the list []
     * kSmallest(5) should return the list [10, 12, 13, 15, 25].
     * kSmallest(3) should return the list [10, 12, 13].
     *
     * @param k the number of smallest elements to return
     * @return sorted list consisting of the k smallest elements
     * @throws java.lang.IllegalArgumentException if k < 0 or k > n, the number
     *                                            of data in the AVL
     */
    public List<T> kSmallest(int k) {
        if (k < 0 || k > size) {
            throw new IllegalArgumentException("Invalid amount");
        }
        List<T> list = new ArrayList<>(k);
        smallestHelper(root, k, list);
        return list;
    }

    /**
     * Helper method for kSmallest method
     * @param curr current node to be dealt with
     * @param k required number of elements to be recorded
     * @param list list to store the recorded data
     */
    private void smallestHelper(AVLNode<T> curr, int k, List<T> list) {
        if (curr != null && list.size() < k) {
            smallestHelper(curr.getLeft(), k, list);
            if (list.size() < k) {
                list.add(curr.getData());
            }
            smallestHelper(curr.getRight(), k, list);
        }
    }

    /**
     * Clears the tree.
     */
    public void clear() {
        root = null;
        size = 0;
    }

    /**
     * Returns the height of the root of the tree.
     *
     * Since this is an AVL, this method does not need to traverse the tree
     * and should be O(1)
     *
     * @return the height of the root of the tree, -1 if the tree is empty
     */
    public int height() {
        if (size == 0) {
            return -1;
        } else {
            return root.getHeight();
        }
    }

    /**
     * Returns the size of the AVL tree.
     *
     * For grading purposes only. You shouldn't need to use this method since
     * you have direct access to the variable.
     *
     * @return number of items in the AVL tree
     */
    public int size() {
        // DO NOT MODIFY THIS METHOD
        return size;
    }

    /**
     * Returns the root of the AVL tree.
     *
     * For grading purposes only. You shouldn't need to use this method since
     * you have direct access to the variable.
     *
     * @return the root of the AVL tree
     */
    public AVLNode<T> getRoot() {
        // DO NOT MODIFY THIS METHOD!
        return root;
    }
}