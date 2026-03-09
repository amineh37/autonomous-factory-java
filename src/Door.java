

import fr.tp.inf112.projects.canvas.model.Shape;
import fr.tp.inf112.projects.canvas.model.Style;
import fr.tp.inf112.projects.canvas.model.impl.RGBColor;

public class Door extends Component{
	private static final long serialVersionUID = 5330979902466001777L;

	public Door(Position position, Dimension dimension, String name) {
		super(position, dimension, name);
	}
	
	public Shape getShape() {
		return new RectangleShapeImpl(getDimension().getWidth(), getDimension().getHeight(), getPosition());
	}
	
	public Style getStyle() {
	    return new ComponentStyle(RGBColor.ORANGE,
	        new BasicStroke(2.0f, RGBColor.BLACK));
	}

	@Override
	public String toString() {
	    return String.format(
	        "Door [Name: %s, Position: (%d, %d), Dimension: (%d x %d)]",
	        getName(),
	        getPosition().getX(),
	        getPosition().getY(),
	        getDimension().getWidth(),
	        getDimension().getHeight()
	    );
	}

	@Override
	public boolean overlays(Position pos) {
	    // Door is always open, so it never blocks the path
	    return false;
	}
	
}
