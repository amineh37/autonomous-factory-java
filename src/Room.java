
import fr.tp.inf112.projects.canvas.model.*;
import fr.tp.inf112.projects.canvas.model.impl.*;

public class Room extends Component{
	private static final long serialVersionUID = 2079151258424814441L;

	public Room(Position position, Dimension dimension, String name) {
		super(position, dimension, name);
	}
	
	public Shape getShape() {
		return new RectangleShapeImpl(getDimension().getWidth(), getDimension().getHeight(), getPosition());
	}
	
	public Style getStyle() {
	    return new ComponentStyle(RGBColor.CYAN,
	        new BasicStroke(3.0f, RGBColor.DARK_GRAY));
	}
	
	@Override
	public String toString() {
	    return String.format(
	        "Room [Name: %s, Position: (%d, %d), Dimension: (%d x %d)]",
	        getName(),
	        getPosition().getX(),
	        getPosition().getY(),
	        getDimension().getWidth(),
	        getDimension().getHeight()
	    );
	}
	
	@Override
	public boolean overlays(Position pos) {
	    Position roomPos = getPosition();
	    Dimension dim = getDimension();

	    int x = pos.getX();
	    int y = pos.getY();

	    int left = roomPos.getX();
	    int right = left + dim.getWidth();
	    int top = roomPos.getY();
	    int bottom = top + dim.getHeight();

	    int wallThickness = 1; // or 2, depending on your unit

	    // Check if pos is on the boundary (walls)
	    boolean onLeftWall = (x >= left && x <= left + wallThickness) && (y >= top && y <= bottom);
	    boolean onRightWall = (x >= right - wallThickness && x <= right) && (y >= top && y <= bottom);
	    boolean onTopWall = (y >= top && y <= top + wallThickness) && (x >= left && x <= right);
	    boolean onBottomWall = (y >= bottom - wallThickness && y <= bottom) && (x >= left && x <= right);

	    return onLeftWall || onRightWall || onTopWall || onBottomWall;
	}


	
}
