public class RedBlackTree {
	/*** Tree Constructor ***/
	private Node root;
	private final Node NIL;
	public RedBlackTree() {
		NIL = new Node();
		NIL.isRed = false;
		NIL.parent = NIL;
		NIL.right = NIL;
		NIL.left = NIL;
		root = NIL;
	}

	/*** Root getter & setter ***/
	private Node getRoot() {
		return root;
	}
	private void setRoot(Node root) {
		this.root = root;
		this.root.isRed = false;
	}

	/*** Main implementation ***/
	private void rotateLeft(Node x) {
		Node y = x.right;
		x.right = y.left;
		
		if (y.left != NIL) {
			y.left.parent = x;
		}
		y.parent = x.parent;
		
		// check if x is the root or a left/right subtree respectively
		if (x.parent == NIL) {
			setRoot(y);		
		}
		else if (x.parent.left == x) {
			x.parent.left = y;
		}
		else {
			x.parent.right = y;
		}
		y.left = x;
		x.parent = y;
	}	

	private void rotateRight(Node x) {
                Node y = x.left;
                x.left = y.right;

                if (y.right != NIL) {
                        y.right.parent = x;
                }
                y.parent = x.parent;

                // check if x is the root or a left/right subtree respectively
                if (x.parent == NIL) {
                        setRoot(y);
                }
                else if (x.parent.left == x) {
                        x.parent.left = y;
                }
                else {
                        x.parent.right = y;
                }
                y.right = x;
                x.parent = y;
        }


	private Node search(Node root, Integer y) {
		// entire tree parsed, nothing found. return empty node
		if (root == NIL) {
			return root;
		}

		// right, left recursion. otherwise, x has been found
		if (y > root.data)
			return search(root.right, y);
		else if (y < root.data) 
			return search(root.left, y);
		else
			return root;
	}


	private void delete(Integer x) {
		// short circuit if integer does not exist in tree
		Node foundNode = search(root, x);
		if (foundNode == NIL) {
			return;
		}	

		// case1: has a right child
		if (foundNode.hasRightChild()) {
			// replace foundNode with its successor (found from leftmost node in the right subtree)
			Node successor = findMin(foundNode.right);
			foundNode.data = successor.data;

			// case 1: there was no left subtree
			if (successor == foundNode.right) {
				if (successor.hasRightChild()) {
					successor.right.parent = successor.parent;
				}
			}
			// case 2: there was a left subtree
			else {
				// case 1: successor has a right child
				if (successor.hasRightChild()) {
					successor.right.parent = successor.parent;
					successor.parent.left = successor.right;
				}
				// case 2: successor has no children
				else {
					successor.parent.left = NIL;
				}
			}	
		}
		
		// case2: has a left child
		else if (foundNode.hasLeftChild()) {
                        // replace foundNode with its predecessor (found from rightmost node in the left subtree)
                        Node predecessor = findMax(foundNode.left);
                        foundNode.data = predecessor.data;

                        // case 1: there was no right subtree
                        if (predecessor == foundNode.left) {
                        	if (predecessor.hasLeftChild()) {
                                        predecessor.left.parent = predecessor.parent;
                                }
                        }

                        // case 2: there was a right subtree
                        else {
                                // case 1: predecessor has a left child
                                if (predecessor.hasLeftChild()) {
                                        predecessor.left.parent = predecessor.parent;
                                        predecessor.parent.right = predecessor.left;
                                }
                                // case 2: successor has no children
                                else {
                                        predecessor.parent.right = NIL;
                		}
			}
                }

		// default case: foundNode has no children
		else {
                        if (foundNode == root) {
                                root = NIL;
                        }
                        else if (foundNode == foundNode.parent.left) {
                                foundNode.parent.left = NIL;
                        }
                        else {
                                foundNode.parent.right = NIL;
                        }
                }
		// rebalance function starting on foundNode
	} // end delete()







	private Node findMin(Node currNode) {
		if (currNode == null) {
			return null;
		}

		while (currNode.hasLeftChild()) {
				currNode = currNode.left;
		}
		return currNode;
	}
	private Node findMax(Node currNode) {
                if (currNode == null) {
			return null;
		}

		while (currNode.hasRightChild()) {
                        currNode = currNode.right;
                }
                return currNode;
        }



	private class Node {
		Integer data;
		boolean isRed = true;
		Node parent;
		Node right;
		Node left;
		

		/*** Node constructor ***/
		public Node() { 
			this(null, NIL, NIL, NIL); 
		}
		public Node(Integer data) { 
			this(data, NIL, NIL, NIL); 
		}
		public Node(Integer data, Node parent) { 
			this(data, parent, NIL, NIL); 
		}
		public Node(Integer data, Node parent, Node right, Node left) {
			this.data = data;
			this.parent = parent;
			this.right = right;
			this.left = left;
		}

		/*** Getters ***/
		public Integer getData() { 
			return data; 
		}
		public Node getParent() { 
			return parent; 
		}
		public Node getRight() { 
			return right; 
		}
		public Node getLeft() { 
			return left; 
		}

		/*** Setters ***/
		public void setData (int data) { 
			this.data = data; 
		}
		public void setParent (Node parent) { 
			this.parent = parent; 
		}
		public void setRight (Node right) { 
			this.right = right; 
		}
		public void setLeft (Node left) { 
			this.left = left; 
		}

		/*** Checks ***/
		public boolean hasRightChild () {
			return right != null; 
		}
		public boolean hasLeftChild () { 
			return left != null; 
		}
		public boolean hasParent () { 
			return parent != null; 
		}
	}

}
