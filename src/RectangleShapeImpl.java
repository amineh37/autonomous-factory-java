
import fr.tp.inf112.projects.canvas.model.*;

public class RectangleShapeImpl implements RectangleShape {
    private final int width;
    private final int height;
    private Position position;

    public RectangleShapeImpl(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    public RectangleShapeImpl(int width, int height, Position position) {
        this.width = width;
        this.height = height;
        this.position = position;
    }

    public int getWidth() { 
    	return width; 
    	}
    public int getHeight() { 
    	return height; 
    	}
    
    public boolean overlays(Position pos) {
        int px = pos.getX();
        int py = pos.getY();
        int x = position.getX();
        int y = position.getY();
        
        return (px >= x) && (px <= x + this.width) &&
               (py >= y) && (py <= y + this.height);
    }


}