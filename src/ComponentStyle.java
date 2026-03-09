
import fr.tp.inf112.projects.canvas.model.*;

public class ComponentStyle implements Style {
    private final Color backgroundColor;
    private final Stroke stroke;

    public ComponentStyle(Color backgroundColor, Stroke stroke) {
        this.backgroundColor = backgroundColor;
        this.stroke = stroke;
    }

    @Override 
    public Color getBackgroundColor() { 
    	return backgroundColor; 
    	}
    @Override 
    public Stroke getStroke() { 
    	return stroke; 
    	}
}