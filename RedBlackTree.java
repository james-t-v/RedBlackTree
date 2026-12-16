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
