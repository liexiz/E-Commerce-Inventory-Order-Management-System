
public class PQNode <T>{
	public T data;
	public float priority;
	public PQNode<T> next;
	
	public PQNode() {
	next = null;
	}
	
	public PQNode(T e, float p) {
	data = e;
	priority = p;
	}
	
	public float getPriority () {
		return priority;
	}
}
