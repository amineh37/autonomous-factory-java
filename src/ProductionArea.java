
import fr.tp.inf112.projects.canvas.model.*;
import fr.tp.inf112.projects.canvas.model.impl.*;

public class ProductionArea extends Component{
	private static final long serialVersionUID = -3796105707404845900L;

	public ProductionArea(Position position, Dimension dimension, String name) {
		super(position, dimension, name);
	}
	
	public Shape getShape() {
		return new RectangleShapeImpl(getDimension().getWidth(), getDimension().getHeight(), getPosition());
	}
	
	public Style getStyle() {
	    return new ComponentStyle(RGBColor.LIGHT_GRAY,
	        new BasicStroke(2.0f, RGBColor.BLACK));
	}
	
	@Override
	public String toString() {
	    return String.format(
	        "ProductionArea [Name: %s, Position: (%d, %d), Dimension: (%d x %d)]",
	        getName(),
	        getPosition().getX(),
	        getPosition().getY(),
	        getDimension().getWidth(),
	        getDimension().getHeight()
	    );
	}

}
