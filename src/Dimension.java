
import java.io.Serializable;

public class Dimension implements Serializable{
	private static final long serialVersionUID = 8240091627046641515L;
	private int height;
	private int width;
	
	public Dimension(int height, int width) {
		super();
		this.height = height;
		this.width = width;
	}
	
	public int getHeight() {
		return height;
	}
	public int getWidth() {
		return width;
	}
}
