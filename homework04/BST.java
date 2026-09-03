import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Queue;

/**
 * Your implementation of a BST.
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
public class BST<T extends Comparable<? super T>> {

    /*
     * Do not add new instance variables or modify existing ones.
     */
    private BSTNode<T> root;
    private int size;

    /**
     * Constructs a new BST.
     *
     * This constructor should initialize an empty BST.
     *
     * Since instance variables are initialized to their default values, there
     * is no need to do anything for this constructor.
     */
    public BST() {
        // DO NOT IMPLEMENT THIS CONSTRUCTOR!
    }

    /**
     * Constructs a new BST.
     *
     * This constructor should initialize the BST with the data in the
     * Collection. The data should be added in the same order it is in the
     * Collection.
     *
     * Hint: Not all Collections are indexable like Lists, so a regular for loop
     * will not work here. However, all Collections are Iterable, so what type
     * of loop would work?
     *
     * @param data the data to add
     * @throws java.lang.IllegalArgumentException if data or any element in data
     *                                            is null
     */
    public BST(Collection<T> data) {
        if (data == null) {
            throw new IllegalArgumentException("Must not be null");
        }
        for (T item : data) {
            if (item == null) {
                throw new IllegalArgumentException("Must not be null");
            }
            add(item);
        }
    }

    /**
     * Adds the data to the tree.
     *
     * This must be done recursively.
     *
     * The data becomes a leaf in the tree.
     *
     * Traverse the tree to find the appropriate location. If the data is
     * already in the tree, then nothing should be done (the duplicate
     * shouldn't get added, and size should not be incremented).
     *
     * Must be O(log n) for best and average cases and O(n) for worst case.
     *
     * @param data the data to add
     * @throws java.lang.IllegalArgumentException if data is null
     */
    public void add(T data) {
        if (data == null) {
            throw new IllegalArgumentException("Must not be null");
        }
        root = addHelper(root, data);
    }

    /**
     * Finds if data already exists and, if not, adds a new node
     * @param curr current node to be processed
     * @param data the data to add
     * @return correctly placed node
     */
    private BSTNode<T> addHelper(BSTNode<T> curr, T data) {
        if (curr == null) {
            size++;
            return new BSTNode<T>(data);
        } else if (data.compareTo(curr.getData()) < 0) {
            curr.setLeft(addHelper(curr.getLeft(), data));
        }  else if (data.compareTo(curr.getData()) > 0) {
            curr.setRight(addHelper(curr.getRight(), data));
        }
        return curr;
    }

    /**
     * Removes and returns the data from the tree matching the given parameter.
     *
     * This must be done recursively.
     *
     * There are 3 cases to consider:
     * 1: The node containing the data is a leaf (no children). In this case,
     * simply remove it.
     * 2: The node containing the data has one child. In this case, simply
     * replace it with its child.
     * 3: The node containing the data has 2 children. Use the successor to
     * replace the data. You MUST use recursion to find and remove the
     * successor (you will likely need an additional helper method to
     * handle this case efficiently).
     *
     * Do not return the same data that was passed in. Return the data that
     * was stored in the tree.
     *
     * Hint: Should you use value equality or reference equality?
     *
     * Must be O(log n) for best and average cases and O(n) for worst case.
     *
     * @param data the data to remove
     * @return the data that was removed
     * @throws java.lang.IllegalArgumentException if data is null
     * @throws java.util.NoSuchElementException   if the data is not in the tree
     */
    public T remove(T data) {
        if (data == null) {
            throw new IllegalArgumentException("Must not be null");
        }
        BSTNode<T> dummy = new BSTNode<T>(null);
        root = removeHelper(root, data, dummy);
        return dummy.getData();
    }

    /**
     * Finds if data exists and, if so, removes the node
     * @param curr current node to be processed
     * @param data the data to remove
     * @param dummy a dummy variable for the removed data
     * @return correctly placed node
     */
    private BSTNode<T> removeHelper(BSTNode<T> curr, T data, BSTNode<T> dummy) {
        if (curr == null) {
            throw new NoSuchElementException("Element is not in tree");
        } else if (data.compareTo(curr.getData()) < 0) {
            curr.setLeft(removeHelper(curr.getLeft(), data, dummy));
        } else if (data.compareTo(curr.getData()) > 0) {
            curr.setRight(removeHelper(curr.getRight(), data, dummy));
        } else {
            dummy.setData(curr.getData());
            size--;
            if (curr.getLeft() == null) {
                if (curr.getRight() == null) {
                    return null;
                } else {
                    return curr.getRight();
                }
            } else if (curr.getRight() == null) {
                return curr.getLeft();
            } else {
                BSTNode<T> otherDummy = new BSTNode<>(null);
                curr.setRight(sucessorHelper(curr.getRight(), otherDummy));
                curr.setData(otherDummy.getData());
            }
        }
        return curr;
    }

    /**
     * Switches a node to its successor
     * @param curr current node to be processed
     * @param dummy dummy variable for the removed data
     * @return correctly placed node
     */
    private BSTNode<T> sucessorHelper(BSTNode<T> curr, BSTNode<T> dummy) {
        if (curr.getLeft() == null) {
            dummy.setData(curr.getData());
            return curr.getRight();
        } else {
            curr.setLeft(sucessorHelper(curr.getLeft(), dummy));
        }
        return curr;
    }

    /**
     * Returns the data from the tree matching the given parameter.
     *
     * This must be done recursively.
     *
     * Do not return the same data that was passed in. Return the data that
     * was stored in the tree.
     *
     * Hint: Should you use value equality or reference equality?
     *
     * Must be O(log n) for best and average cases and O(n) for worst case.
     *
     * @param data the data to search for
     * @return the data in the tree equal to the parameter
     * @throws java.lang.IllegalArgumentException if data is null
     * @throws java.util.NoSuchElementException   if the data is not in the tree
     */
    public T get(T data) {
        if (data == null) {
            throw new IllegalArgumentException("Must not be null");
        }
        BSTNode<T> dummy = new BSTNode<>(null);
        getHelper(root, data, dummy).getData();
        return dummy.getData();
    }

    /**
     * Traverses to find data
     * @param curr current data to be processed
     * @param data data to be found
     * @param dummy dummy variable to store data
     * @return correctly placed node
     */
    private BSTNode<T> getHelper(BSTNode<T> curr, T data, BSTNode<T> dummy) {
        if (curr == null) {
            throw new NoSuchElementException("Element is not in tree");
        } else if (data.compareTo(curr.getData()) < 0) {
            curr.setLeft(getHelper(curr.getLeft(), data, dummy));
        }  else if (data.compareTo(curr.getData()) > 0) {
            curr.setRight(getHelper(curr.getRight(), data, dummy));
        }  else if (data.compareTo(curr.getData()) == 0) {
            dummy.setData(curr.getData());
        }
        return curr;
    }

    /**
     * Returns whether or not data matching the given parameter is contained
     * within the tree.
     *
     * This must be done recursively.
     *
     * Hint: Should you use value equality or reference equality?
     *
     * Must be O(log n) for best and average cases and O(n) for worst case.
     *
     * @param data the data to search for
     * @return true if the parameter is contained within the tree, false
     * otherwise
     * @throws java.lang.IllegalArgumentException if data is null
     */
    public boolean contains(T data) {
        if (data == null) {
            throw new IllegalArgumentException("Must not be null");
        }
        return containsHelper(root, data);
    }

    /**
     * Traverses through the tree
     * @param curr current node to be processed
     * @param data data to be found
     * @return if the data is found
     */
    private boolean containsHelper(BSTNode<T> curr, T data) {
        if (curr == null) {
            return false;
        }
        if (data.compareTo(curr.getData()) < 0) {
            return containsHelper(curr.getLeft(), data);
        } else if (data.compareTo(curr.getData()) > 0) {
            return containsHelper(curr.getRight(), data);
        } else if (data.compareTo(curr.getData()) == 0) {
            return true;
        }
        return false;
    }

    /**
     * Generate a pre-order traversal of the tree.
     *
     * This must be done recursively.
     *
     * Must be O(n).
     *
     * @return the pre-order traversal of the tree
     */
    public List<T> preorder() {
        List<T> list = new ArrayList<>();
        preorderHelper(root, list);
        return list;
    }

    /**
     * Traverses the tree by preorder
     * @param node current node to be processed
     * @param list place to store data values
     */
    private void preorderHelper(BSTNode<T> node, List<T> list) {
        if (node != null) {
            list.add(node.getData());
            preorderHelper(node.getLeft(), list);
            preorderHelper(node.getRight(), list);
        }
    }

    /**
     * Generate an in-order traversal of the tree.
     *
     * This must be done recursively.
     *
     * Must be O(n).
     *
     * @return the in-order traversal of the tree
     */
    public List<T> inorder() {
        List<T> list = new ArrayList<>();
        inorderHelper(root, list);
        return list;
    }

    /**
     * Traverses the tree by inorder
     * @param node current node to be processed
     * @param list place to store data values
     */
    private void inorderHelper(BSTNode<T> node, List<T> list) {
        if (node != null) {
            inorderHelper(node.getLeft(), list);
            list.add(node.getData());
            inorderHelper(node.getRight(), list);
        }
    }

    /**
     * Generate a post-order traversal of the tree.
     *
     * This must be done recursively.
     *
     * Must be O(n).
     *
     * @return the post-order traversal of the tree
     */
    public List<T> postorder() {
        List<T> list = new ArrayList<>();
        postorderHelper(root, list);
        return list;
    }

    /**
     * Traverses the tree by postorder
     * @param node current node to be processed
     * @param list place to store data values
     */
    private void postorderHelper(BSTNode<T> node, List<T> list) {
        if (node != null) {
            postorderHelper(node.getLeft(), list);
            postorderHelper(node.getRight(), list);
            list.add(node.getData());
        }
    }

    /**
     * Generate a level-order traversal of the tree.
     *
     * This does not need to be done recursively.
     *
     * Hint: You will need to use a queue of nodes. Think about what initial
     * node you should add to the queue and what loop / loop conditions you
     * should use.
     *
     * Must be O(n).
     *
     * @return the level-order traversal of the tree
     */
    public List<T> levelorder() {
        Queue<BSTNode<T>> q = new LinkedList<>();
        q.add(root);
        List<T> list = new ArrayList<>();
        while (q.size() != 0) {
            BSTNode<T> curr = q.remove();
            if (curr != null) {
                list.add(curr.getData());
                if (curr.getLeft() != null) {
                    q.add(curr.getLeft());
                }
                if (curr.getRight() != null) {
                    q.add(curr.getRight());
                }
            }
        }
        return list;
    }

    /**
     * Returns the height of the root of the tree.
     *
     * This must be done recursively.
     *
     * A node's height is defined as max(left.height, right.height) + 1. A
     * leaf node has a height of 0 and a null child has a height of -1.
     *
     * Must be O(n).
     *
     * @return the height of the root of the tree, -1 if the tree is empty
     */
    public int height() {
        if (size == 0 && root == null) {
            return -1;
        } else {
            return heightHelper(root);
        }
    }

    /**
     * Traverses from roots up to find height
     * @param curr current node to be processed
     * @return height of current node
     */
    private int heightHelper(BSTNode<T> curr) {
        if (curr == null) {
            return -1;
        } else {
            int leftHeight = heightHelper(curr.getLeft()) + 1;
            int rightHeight = heightHelper(curr.getRight()) + 1;
            if (leftHeight > rightHeight) {
                return leftHeight;
            } else {
                return rightHeight;
            }
        }
    }

    /**
     * Clears the tree.
     *
     * Clears all data and resets the size.
     *
     * Must be O(1).
     */
    public void clear() {
        root = null;
        size = 0;
    }

    /**
     * Finds the path between two elements in the tree, specifically the path
     * from data1 to data2, inclusive of both.
     *
     * To do this, you must first find the deepest common ancestor of both data
     * and add it to the list. Then traverse to data1 while adding its ancestors
     * to the front of the list. Finally, traverse to data2 while adding its
     * ancestors to the back of the list. Please note that there is no
     * relationship between the data parameters in that they may not belong
     * to the same branch. You will most likely have to split off and
     * traverse the tree for each piece of data.
     * *
     * You may only use 1 list instance to complete this method. Think about
     * what type of list to use since you will have to add to the front and
     * back of the list.
     *
     * This method only need to traverse to the deepest common ancestor once.
     * From that node, go to each data in one traversal each. Failure to do
     * so will result in a penalty.
     *
     * If both data1 and data2 are equal and in the tree, the list should be
     * of size 1 and contain the element from the tree equal to data1 and data2.
     *
     * Ex:
     * Given the following BST composed of Integers
     *              50
     *          /        \
     *        25         75
     *      /    \
     *     12    37
     *    /  \    \
     *   11   15   40
     *  /
     * 10
     * findPathBetween(10, 40) should return the list [10, 11, 12, 25, 37, 40]
     * findPathBetween(50, 37) should return the list [50, 25, 37]
     * findPathBetween(75, 75) should return the list [75]
     *
     * Must be O(log n) for a balanced tree and O(n) for worst case.
     *
     * @param data1 the data to start the path from
     * @param data2 the data to end the path on
     * @return the unique path between the two elements
     * @throws java.lang.IllegalArgumentException if either data1 or data2 is
     *                                            null
     * @throws java.util.NoSuchElementException   if data1 or data2 is not in
     *                                            the tree
     */
    public List<T> findPathBetween(T data1, T data2) {
        if (data1 == null || data2 == null) {
            throw new IllegalArgumentException("Must not be null");
        }
        BSTNode<T> commonAncestor = ancestorHelper(root, data1, data2);
        List<T> list = new ArrayList<>();
        pathHelperD1(list, commonAncestor, data1);
        pathHelperD2(list, commonAncestor, data2);
        list.remove(commonAncestor.getData());
        return list;
    }

    /**
     * Finds the deepest common ancestor of the two data points
     * @param curr current node to be processed
     * @param data1 one of the data points to be found
     * @param data2 other data point to be connected to
     * @param ancestor common ancestor node
     * @return the correct common ancestor node
     */
    private BSTNode<T> ancestorHelper(BSTNode<T> curr, T data1, T data2) {

        if (curr == null) {
            return null;
        } else if ((data1.compareTo(curr.getData()) < 0 && data2.compareTo(curr.getData()) > 0)
                || (data2.compareTo(curr.getData()) < 0 && data1.compareTo(curr.getData()) > 0)
                || data1.compareTo(curr.getData()) == 0 || data2.compareTo(curr.getData()) == 0) {
            return curr;
        }  else if (data1.compareTo(curr.getData()) > 0 && data2.compareTo(curr.getData()) > 0) {
            return ancestorHelper(curr.getRight(), data1, data2);
        }  else if (data1.compareTo(curr.getData()) < 0 && data2.compareTo(curr.getData()) < 0) {
            return ancestorHelper(curr.getLeft(), data1, data2);
        }
        return curr;
    }

    /**
     * Finds the first data of the pair
     * @param list list to store the path
     * @param curr current node to be processed
     * @param data1 data to be found
     * @return correct node placement
     */
    private BSTNode<T> pathHelperD1(List<T> list, BSTNode<T> curr, T data1) {
        if (curr == null) {
            throw new NoSuchElementException("Element is not in tree");
        }
        if (data1.compareTo(curr.getData()) < 0) {
            pathHelperD1(list, curr.getLeft(), data1);
            list.add(curr.getData());
        }  else if (data1.compareTo(curr.getData()) > 0) {
            if (curr.getRight() != null) {
                pathHelperD1(list, curr.getRight(), data1);
            }
            list.add(curr.getData());
        }  else if (data1.compareTo(curr.getData()) == 0) {
            list.add(curr.getData());
        }
        return curr;
    }

    /**
     * Finds path to the second data of the pair
     * @param list list to store the path
     * @param curr current node to be processed
     * @param data2 data to be found
     * @return correct node placement
     */
    private BSTNode<T> pathHelperD2(List<T> list, BSTNode<T> curr, T data2) {
        if (curr == null) {
            throw new NoSuchElementException("Element is not in tree");
        } else if (data2.compareTo(curr.getData()) < 0) {
            list.add(curr.getData());
            pathHelperD2(list, curr.getLeft(), data2);
        } else if (data2.compareTo(curr.getData()) > 0) {
            list.add(curr.getData());
            pathHelperD2(list, curr.getRight(), data2);
        } else if (data2.compareTo(curr.getData()) == 0) {
            list.add(curr.getData());
        }
        return curr;
    }


    /**
     * Returns the root of the tree.
     *
     * For grading purposes only. You shouldn't need to use this method since
     * you have direct access to the variable.
     *
     * @return the root of the tree
     */
    public BSTNode<T> getRoot() {
        // DO NOT MODIFY THIS METHOD!
        return root;
    }

    /**
     * Returns the size of the tree.
     *
     * For grading purposes only. You shouldn't need to use this method since
     * you have direct access to the variable.
     *
     * @return the size of the tree
     */
    public int size() {
        // DO NOT MODIFY THIS METHOD!
        return size;
    }
}
