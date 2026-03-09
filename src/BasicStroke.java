
import fr.tp.inf112.projects.canvas.model.*;

public class BasicStroke implements Stroke {
    private final Color color;
    private final float thickness;
    private final float[] dashPattern;

    public BasicStroke(float thickness, Color color) {
        this(thickness, color, null);
    }

    public BasicStroke(float thickness, Color color, float[] dashPattern) {
        this.thickness = thickness;
        this.color = color;
        this.dashPattern = dashPattern;
    }

    @Override 
    public Color getColor() { 
    	return color; 
    	}
    @Override 
    public float getThickness() { 
    	return thickness; 
    	}
    @Override 
    public float[] getDashPattern() { 
    	return dashPattern; 
    	}
}
