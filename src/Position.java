
import java.io.Serializable;

public class Position implements Serializable{
	private static final long serialVersionUID = 1159019356808934833L;
	private int x;
	private int y;
	
	public Position(int x, int y) {
		this.x = x;
		this.y = y;
	}
	
	public int getX() {
		return x;
	}
	public void setX(int x) {
		this.x = x;
	}

	public void setY(int y) {
		this.y = y;
	}

	public int getY() {
		return y;
	}
	
	@Override
	public String toString() {
	    return "Position{" +
	            "x=" + x +
	            ", y=" + y +
	            '}';
	}
}
