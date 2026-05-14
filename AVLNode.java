public class AVLNode<K extends Comparable <K>,T> {
    public K key;              
    public T data;
    public int balanceFactor;          // Balance is (+1, 0, -1)
    public AVLNode<K,T> left, right, parent;

    public AVLNode(K key, T data) {
        this.key = key;
        this.data = data;
        this.balanceFactor = 0;
        this.left = null;
        this.right = null;
    }

    public AVLNode(K key, T data, AVLNode<K,T> l, AVLNode<K,T> r) {
        this.key = key;
        this.data = data;
        this.balanceFactor = 0;
        this.left = l;
        this.right = r;
    }
    
    public String toString() {
        return "AVLNode{key =" + key + ", data =" + data + ", balance gactor =" + balanceFactor + "}";
    }

// ========== Setters & Getters ========== 
	public void setKey(K key) {
		this.key = key;
	}

	public void setData(T data) {
		this.data = data;
	}

	public void setBalanceFactor(int balanceFactor) {
		this.balanceFactor = balanceFactor;
	}

	public void setLeft(AVLNode<K,T> left) {
		this.left = left;
	}

	public void setRight(AVLNode<K,T> right) {
		this.right = right;
	}

	public void setParent(AVLNode<K,T> parent) {
		this.parent = parent;
	}

	public K getKey() {
		return key;
	}

	public T getData() {
		return data;
	}

	public int getBalanceFactor() {
		return balanceFactor;
	}

	public AVLNode<K,T> getLeft() {
		return left;
	}

	public AVLNode<K,T> getRight() {
		return right;
	}

	public AVLNode<K,T> getParent() {
		return parent;
	}
    
}

