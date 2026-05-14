
public class PQElement <T>{
	public T data;
	public float p;
	
	public PQElement(T e, float pr){
		data=e;
		p=pr;
	}

	public float getP () {
		return p;
	}
}
