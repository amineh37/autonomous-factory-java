
import java.io.Serializable;
import fr.tp.inf112.projects.canvas.model.*;

public abstract class Component implements Figure, Serializable {
	private static final long serialVersionUID = 6815940985450873935L;
	private Position position;
	private Dimension dimension;
	private final String name;
	private Factory factory;
	
	public Component(Position position, Dimension dimension, String name) {
		this.position = position;
		this.dimension = dimension;
		this.name = name;
		this.factory = null;
	}

	public Component(Position position, Dimension dimension, String name, Factory factory) {
		this.position = position;
		this.dimension = dimension;
		this.name = name;
		this.factory = factory;
	}
	
	public Factory getFactory() {
		return this.factory;
	}

	public Position getPosition() {
		return position;
	}

	public void setPosition(Position position) {
		this.position = position;
	}
	
	public void notifyFactory() {
        if (factory != null) {
            factory.notifyObservers();
        }
    }

	public Dimension getDimension() {
		return dimension;
	}

	public String getName() {
		return name;
	}
	
	public void setFactory(Factory factory) {
        this.factory = factory;
    }
	
	public int getxCoordinate() {
		return position.getX();
	}
	
	public int getyCoordinate() {
		return position.getY();
	}
	
	public void behave() {
	}
	
	public boolean overlays(Position p) {
	    int x = getPosition().getX();
	    int y = getPosition().getY();
	    int width = getDimension().getWidth();
	    int height = getDimension().getHeight();

	    return p.getX() >= x && p.getX() < x + width &&
	           p.getY() >= y && p.getY() < y + height;
	}

}
