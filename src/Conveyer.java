
import fr.tp.inf112.projects.canvas.model.*;
import fr.tp.inf112.projects.canvas.model.impl.*;

public class Conveyer extends Component{
	private static final long serialVersionUID = -3991391835093747909L;

	public Conveyer(Position position, Dimension dimension, String name) {
		super(position, dimension, name);
	}
	
	@Override
	public Shape getShape() {
		return new RectangleShapeImpl(getDimension().getWidth(), getDimension().getHeight(), getPosition());
	}
	
	@Override
	public Style getStyle() {
	    return new ComponentStyle(RGBColor.LIGHT_GRAY,
	        new BasicStroke(1.5f, RGBColor.BLACK));
	}
	
	@Override
	public String toString() {
	    return String.format(
	        "Conveyer [Name: %s, Position: (%d, %d), Dimension: (%d x %d)]",
	        getName(),
	        getPosition().getX(),
	        getPosition().getY(),
	        getDimension().getWidth(),
	        getDimension().getHeight()
	    );
	}

}
