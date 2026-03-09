
import java.util.Set;
import fr.tp.inf112.projects.canvas.model.*;

public class PolygonShapeImpl implements PolygonShape{
	private final Set<Point> points;
	
	public PolygonShapeImpl(Set<Point> points) {
		this.points = points; 
	}

	public Set<Point> getPoints() {
		return points;
	}
}
