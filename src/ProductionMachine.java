
import fr.tp.inf112.projects.canvas.model.Shape;
import fr.tp.inf112.projects.canvas.model.Style;
import fr.tp.inf112.projects.canvas.model.impl.RGBColor;

public class ProductionMachine extends Component{
	private static final long serialVersionUID = 2078956723763286707L;

	public ProductionMachine( Position position, Dimension dimension, String name) {
		super(position, dimension, name);
	}
	
	public Shape getShape() {
		return new RectangleShapeImpl(getDimension().getWidth(), getDimension().getHeight(), getPosition());
	}
	
	public Style getStyle() {
	    return new ComponentStyle(new RGBColor(183, 65, 14),
	        new BasicStroke(3.0f, RGBColor.BLACK));
	}

	@Override
	public String toString() {
	    return String.format(
	        "ProductionMachine [Name: %s, Position: (%d, %d), Dimension: (%d x %d)]",
	        getName(),
	        getPosition().getX(),
	        getPosition().getY(),
	        getDimension().getWidth(),
	        getDimension().getHeight()
	    );
	}

}
