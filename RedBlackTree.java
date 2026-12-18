public class RedBlackTree {
	/*** Construct tree with empty NIL node ***/
	private Node root;
	private final Node NIL;
	public RedBlackTree() {
		NIL = new Node();

		// Node instantiation does not assign NIL values, must re-assign
		NIL.data = null;
		NIL.isRed = false;
		NIL.parent = NIL;
		NIL.right = NIL;
		NIL.left = NIL;
		
		// set the root as the empty NIL node
		root = NIL;
	}

	/* Public methods for main (will be added to interface) */
	// search() returns a Node object to allow reuse across functions
	public boolean contains(Integer y) {
                return search(y) != NIL;
        }
	
	public void remove(Integer x) {
		delete(x);
	}
	
	public void add(Integer x) {
		insert(x);
	}






	private Node search(Integer y) {
		// short-circuit if invalid parameter
		if (y == null) {
			return NIL;
		}
	
		Node currNode = this.root;

		while (currNode != NIL) {
			if (currNode.data < y) 
				currNode = currNode.right;
			else if (currNode.data > y) 
				currNode = currNode.left;
			else
				return currNode;				
		}
		return NIL;
	}

	private void delete(Integer x) {
		// short circuit if integer does not exist in tree
		Node foundNode = search(x);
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
				foundNode.right = successor.right;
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
		// rebalanceTree(foundNode)
	} // end delete()
	
	private void insert(Integer x) {
		// short-circuit if invalid parameter OR it already exists in the tree (no duplicates allowed)
		if (x == null || search(x) != NIL) {
			return;
		}

		// empty tree
		if (this.root == NIL) {
			this.root = new Node(x);
			this.root.isRed = false;
			return;
		}

		Node currNode = this.root;

		while (true) {
			if (x > currNode.data) {
				if (!currNode.hasRightChild()) {
					Node newNode = new Node(x, currNode);
					currNode.right = newNode;
					insertBalance(currNode);
					break;
				}
				currNode = currNode.right;
			}
			else {
				if (!currNode.hasLeftChild()) {
					Node newNode = new Node(x, currNode);
					currNode.left = newNode;
					insertBalance(currNode);
					break;
				}
				currNode = currNode.left;
			}
		}
	}




	private void insertBalance(Node insertedNode) {
		Node parent = insertedNode.parent;

		// short-circuit if no red-red property is violated
		if (!parent.isRed) {
			return;
		}

		Node grandparent = parent.parent;

		// case 1: parent is a left child (the uncle is a right child)
		if (parent == grandparent.left) {
			Node uncle = grandparent.right;

			// case 1: uncle is red... simply recolor siblings & grandparent
			if (uncle.isRed) {
				grandparent.isRed = true;
				parent.isRed = false;
				uncle.isRed = false;
				insertBalance(grandparent);
			}

			// case 2: uncle is black
			else {
				// ???
				if (insertedNode == parent.right) {
					rotateLeft(parent);
					parent = insertedNode;
				}

				parent.isRed = false;
				grandparent.isRed = true;
				rotateRight(grandparent);
				
			}
		}

		// case 2: parent is a right child (the uncle is a left child)
		else {
			Node uncle = grandparent.left;
			
			// case 1: uncle is red... simply recolor siblings & grandparent
			if (uncle.isRed) {
				grandparent.isRed = true;
				parent.isRed = false;
				uncle.isRed = false;
				insertBalance(grandparent);
			}
			
			// case 2: uncle is black
			else { 
				// ???
				if(insertedNode == parent.left) {
					rotateRight(parent);
					parent = insertedNode;
				}
				
				parent.isRed = false;
				grandparent.isRed = true;
				rotateLeft(grandparent);
			}

			root.isRed = false;
		}







		/*
		 * case 1: insertedNode's parent is red (adjacent red violated)
		 * 	case 1: parent is a left child
		 * 		case 1: uncle is red
		 * 			grandparent = red
		 * 			parent & uncle = black
		 * 			re-balance on grandparent
		 * 		case 2: uncle is black
		 * 			case 1: insertedNode is a right child
		 * 				rotate left
		 * 				parent = black
		 * 				grandparent = red
		 * 				right rotate grandparent
		 * 	case 2: parent is a right child
		 * 		case 1: uncle is red
		 * 			grandparent = red
		 * 			parent & uncle = black
		 * 			re-balance on grandparent in case
		 * 		case 2: uncle is black
		 * 			case 1: insertedNode is a left child
		 * 				rotate right
		 * 				parent = black
		 * 				grandparent = red
		 * 				rotate left grandparent
		 * 	root = black
		 * case 2: insertedNode's parent is black (height violated)
		 *
		 *
		 *
		 *
		 *
		 *
		 *
		 * /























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
			this.root = y;	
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
                        this.root = y;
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

		/*** Quick checks for readability ***/
		public boolean isRed() {
			return isRed == true;
		}
                public boolean hasParent () {
                        return parent != null;
                }
		public boolean hasRightChild () {
			return right != null; 
		}
		public boolean hasLeftChild () { 
			return left != null; 
		}	
	}
}
