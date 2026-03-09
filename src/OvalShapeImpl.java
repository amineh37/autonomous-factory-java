
import fr.tp.inf112.projects.canvas.model.*;

public class OvalShapeImpl implements OvalShape {
    private final int width;
    private final int height;

    public OvalShapeImpl(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int getWidth() { 
    	return width; 
    	}
    public int getHeight() { 
    	return height; 
    	}
}