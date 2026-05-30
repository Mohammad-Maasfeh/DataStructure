

import java.io.Serializable;

public class Tree<E> implements Serializable {
	private Node1<E> root;

	public Node1<E> getRoot() {
		return root;
	}

	public void setRoot(Node1<E> root) {
		this.root = root;
	}

	public E search(int k) {
		Node1<E> current = root;
		while (current != null && current.getKey() != k) {
			if (k < current.getKey())
				current = current.getLeftChild();
			else
				current = current.getRightChild();
		}
		return (current != null) ? current.getData() : null;
	}

	public void insert(int k, E e) {
		Node1<E> newNode = new Node1<>(k, e);
		if (root == null) {
			root = newNode;
			return;
		}

		Node1<E> current = root;
		Node1<E> parent;
		while (true) {
			parent = current;
			if (k < current.getKey()) {
				current = current.getLeftChild();
				if (current == null) {
					parent.setLeftChild(newNode);
					return;
				}
			} else {
				current = current.getRightChild();
				if (current == null) {
					parent.setRightChild(newNode);
					return;
				}
			}
		}
	}

	public boolean delete(int k) {
		Node1<E> current = root;
		Node1<E> parent = root;
		boolean isLeftChild = true;

		while (current != null && current.getKey() != k) {
			parent = current;
			if (k < current.getKey()) {
				isLeftChild = true;
				current = current.getLeftChild();
			} else {
				isLeftChild = false;
				current = current.getRightChild();
			}
		}

		if (current == null)
			return false;

		// Case 1: No children
		if (current.getLeftChild() == null && current.getRightChild() == null) {
			if (current == root)
				root = null;
			else if (isLeftChild)
				parent.setLeftChild(null);
			else
				parent.setRightChild(null);
		}
		// Case 2: One child (left)
		else if (current.getRightChild() == null) {
			if (current == root)
				root = current.getLeftChild();
			else if (isLeftChild)
				parent.setLeftChild(current.getLeftChild());
			else
				parent.setRightChild(current.getLeftChild());
		}
		// Case 2: One child (right)
		else if (current.getLeftChild() == null) {
			if (current == root)
				root = current.getRightChild();
			else if (isLeftChild)
				parent.setLeftChild(current.getRightChild());
			else
				parent.setRightChild(current.getRightChild());
		}
		// Case 3: Two children
		else {
			Node1<E> successor = getSuccessor(current);
			if (current == root)
				root = successor;
			else if (isLeftChild)
				parent.setLeftChild(successor);
			else
				parent.setRightChild(successor);
			successor.setLeftChild(current.getLeftChild());
		}

		return true;
	}

	private Node1<E> getSuccessor(Node1<E> delNode) {
		Node1<E> successorParent = delNode;
		Node1<E> successor = delNode;
		Node1<E> current = delNode.getRightChild();

		while (current != null) {
			successorParent = successor;
			successor = current;
			current = current.getLeftChild();
		}

		if (successor != delNode.getRightChild()) {
			successorParent.setLeftChild(successor.getRightChild());
			successor.setRightChild(delNode.getRightChild());
		}

		return successor;
	}

	public void traverse(int traverseType) {
		switch (traverseType) {
		case 1:
			preorder(root);
			break;
		case 2:
			inorder(root);
			break;
		case 3:
			postorder(root);
			break;
		}
	}

	private void preorder(Node1<E> n) {
		if (n == null)
			return;
		n.display();
		preorder(n.getLeftChild());
		preorder(n.getRightChild());
	}

	private void inorder(Node1<E> n) {
		if (n == null)
			return;
		inorder(n.getLeftChild());
		n.display();
		inorder(n.getRightChild());
	}

	private void postorder(Node1<E> n) {
		if (n == null)
			return;
		postorder(n.getLeftChild());
		postorder(n.getRightChild());
		n.display();
	}
	
	public int countOneChild() {
		return helpCountOneChild(root);
	}
	private int  helpCountOneChild(Node1<E> n) {
		if(n==null) {
			return 0;
		}else {
			if(n.getRightChild()==null && n.getLeftChild()!=null) {
				return 1 + helpCountOneChild(n.getLeftChild());
			}
			if(n.getRightChild()!=null && n.getLeftChild()==null) {
				return 1 + helpCountOneChild(n.getRightChild());
			}
			else {
				return helpCountOneChild(n.getLeftChild()) + helpCountOneChild(n.getRightChild());
			}
		}
		
		
	}
	
	
	
	
	
	
}





