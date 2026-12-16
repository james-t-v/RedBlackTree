public class RedBlackTree {
	/*** Tree Constructor ***/
	private Node root;
	public RedBlackTree() {
		root = null;
	}

	/*** Root getter & setter ***/
	private Node getRoot() {
		return root;
	}
	private void setRoot(Node root) {
		this.root = root;
	}




	



	/*** Main implementation ***/
	private void rotateLeft(Node x) {
		Node y = x.getRightChild();
		x.setRightChild(y.getLeftChild());
		
		if (y.getLeftChild() == null) {
			y.getLeftChild().setParent(x);
		}
		y.setParent(x.getParent());
		
		// check if x is the root or a left/right subtree respectively
		if (x.getParent() == null) {
			setRoot(y);		
		}
		else if (x.getParent().getLeftChild() == x) {
			x.getParent().setLeftChild(y);
		}
		else {
			x.getParent().setRightChild(y);
		}
		y.setLeftChild(x);
		x.setParent(y);
	}	

	private void rotateRight(Node x) {
                Node y = x.getLeftChild();
                x.setLeftChild(y.getRightChild());

                if (y.getRightChild() != null) {
			y.getRightChild().setParent(x);
		}
                y.setParent(x.getParent());

                // check if x is the root or a left/right subtree respectively
                if (x.getParent() == null) {
                        setRoot(y);
                }
                else if (x.getParent().getLeftChild() == x) {
                        x.getParent().setLeftChild(y);
                }
                else {
                        x.getParent().setRightChild(y);
                }
                y.setRightChild(x);
                x.setParent(y);
        }















	private class Node {
		Integer data;
		Node parent;
		Node right;
		Node left;

		/*** Node constructor ***/
		public Node() { 
			this(null, null, null, null); 
		}
		public Node(Integer data) { 
			this(data, null, null, null); 
		}
		public Node(Integer data, Node parent) { 
			this(data, parent, null, null); 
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
