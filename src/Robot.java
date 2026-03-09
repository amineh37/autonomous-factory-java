import java.io.Serializable;
import java.util.ArrayList;
import fr.tp.inf112.projects.canvas.model.*;
import fr.tp.inf112.projects.canvas.model.impl.RGBColor;

public class Robot extends Component implements  Serializable{
	private static final long serialVersionUID = 4928693716176097700L;
	private int speed ;
	private ArrayList<Component> visitList;
	private int currentTargetIndex = 0;
	
	public Robot(Position position, Dimension dimension, String name, int speed) {
		super(position, dimension, name);
		this.speed = speed;
		this.visitList = new ArrayList<Component>();
	}

	
	public Robot(Position position, Dimension dimension, String name, Factory factory, int speed) {
		super(position, dimension, name, factory);
		this.speed = speed;
	}

	@Override
	public String toString() {
	    return String.format(
	        "Robot [Name: %s, Position: (%d, %d), Dimension: (%d x %d), Speed: %d]",
	        getName(),
	        getPosition().getX(),
	        getPosition().getY(),
	        getDimension().getWidth(),
	        getDimension().getHeight(),
	        speed
	    );
	}


	public double getSpeed() {
		return speed;
	}

	public void setSpeed(int speed) {
		this.speed = speed;
	}
	
	@Override
	public Shape getShape() {
		return new OvalShapeImpl(getDimension().getWidth(),getDimension().getHeight());
	}
	
	public Style getStyle() {
	    return new ComponentStyle(RGBColor.GREEN,
	        new BasicStroke(2.0f, RGBColor.BLACK));
	}
	
	@Override
	public void behave() {
		if (visitList.isEmpty()) {
		    if (getFactory().areAllRobotsDone()) {
		        getFactory().stopSimulation();
		    }
		    return;
	    }
		Component target = visitList.get(currentTargetIndex);
		if (hasReached(target)) {
		    visitList.remove(currentTargetIndex);
		    if (visitList.isEmpty()) {
		    	if (getFactory().areAllRobotsDone()) {
			        getFactory().stopSimulation();
			    }
		        return;
		    }
		}
		if (!visitList.isEmpty()) {
		    target = visitList.get(currentTargetIndex);
		    move(target);
			}	
		}
	
	private boolean hasReached(Component target) {
	    Position currentPos = getPosition();
	    Position targetPos = target.getPosition();

	    int dx = currentPos.getX() - targetPos.getX();
	    int dy = currentPos.getY() - targetPos.getY();
	    double distance = Math.sqrt(dx*dx + dy*dy);

	    return distance <= speed;
	}
	
	private void move(Component target) {
        Position targetPos = target.getPosition();
        Position currentPos = getPosition();
        
        int dx = targetPos.getX() - currentPos.getX();
        int dy = targetPos.getY() - currentPos.getY();
        double distance = Math.sqrt(dx*dx + dy*dy);
        
        if (distance > 0) {
            double ratio = speed / distance;
            int newX = currentPos.getX() + (int)(dx * ratio);
            int newY = currentPos.getY() + (int)(dy * ratio);
            setPosition(new Position(newX, newY));
            notifyFactory();
        }
    }
	
	
	public void setVisitList(ArrayList<Component> components) {
        this.visitList = components;
        this.currentTargetIndex = 0;
    }
	
	public boolean isVisitListEmpty() {
	    return visitList == null || visitList.isEmpty();
	}


}