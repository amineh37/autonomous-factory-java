
import fr.tp.inf112.projects.canvas.model.*;
import fr.tp.inf112.projects.canvas.model.impl.*;

public class ChargingStation extends Component{
	private static final long serialVersionUID = -5028466971175628955L;

	public ChargingStation(Position position, Dimension dimension, String name) {
		super(position, dimension, name);
	}
	
	public Shape getShape() {
		return new RectangleShapeImpl(getDimension().getWidth(), getDimension().getHeight(), getPosition());
	}
	
	public Style getStyle() {
		return new ComponentStyle(RGBColor.YELLOW,
			new BasicStroke(1.5f, RGBColor.DARK_GRAY));
	}
	
	@Override
	public String toString() {
	    return String.format(
	        "ChargingStation [Name: %s, Position: (%d, %d), Dimension: (%d x %d)]",
	        getName(),
	        getPosition().getX(),
	        getPosition().getY(),
	        getDimension().getWidth(),
	        getDimension().getHeight()
	    );
	}

}
