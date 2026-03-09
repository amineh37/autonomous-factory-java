import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;

import fr.tp.inf112.projects.canvas.controller.*;
import fr.tp.inf112.projects.canvas.model.*;
import fr.tp.inf112.projects.canvas.model.impl.*;

public class Factory implements Canvas, Observable, Serializable{
	private static final long serialVersionUID = 6079226509944571594L;
	private final String name;
	private final int width;
	private final int height;
	private ArrayList<Component> components;
	private transient ArrayList<Observer> observers; 
	private transient  boolean simulationStarted = false;
	private transient boolean notifyingObservers = false;
	private String id;
	
	public Factory(String name,int width, int height, ArrayList<Component> components) {
		this.name = name;
		this.components = components;
		this.width = width;
		this.height = height;
	}
	
	public Factory(String name,int width, int height) {
		this.name = name;
		this.components = new ArrayList<Component>();
		this.width = width;
		this.height = height;
	}
	
	public Collection<Figure> getFigures() {
		return new ArrayList<Figure>(components);
	}

	public String getName() {
		return name;
	}

	public int getWidth() {
		return width;
	}

	public int getHeight() {
		return height;
	}

	public ArrayList<Component> getComponents() {
		return components;
	}
	
	public Style getStyle() {
	    return new ComponentStyle(RGBColor.WHITE,
	        new BasicStroke(3.0f, RGBColor.BLUE));
	}
	
	@Override
	public String toString() {
	    return String.format(
	        "Factory [Name: %s, Dimension: (%d x %d)]",
	        getName(),
	        getWidth(),
	        getHeight()
	    );
	}

	
	public void behave() {
		for (Component component : components) {
	        component.behave();
	    }
		notifyObservers();
	}

	@Override
	public String getId() {
		return id;
	}

	@Override
	public void setId(String id) {
		this.id = id;
	}

	@Override
	public boolean addObserver(Observer observer) {
	    if (observers == null) {
	        observers = new ArrayList<>();
	    }
	    for (Observer obs : observers) {
	        if (obs == observer) {
	            return false;
	        }
	    } 
	    observers.add(observer);
	    return true;
	}

	@Override
	public boolean removeObserver(Observer observer) {
		if (observers == null) {
	        observers = new ArrayList<>();
	    }
		for (Observer obs : observers) {
			if (obs == observer) {
				observers.remove(obs);
				return true;
			}
		};
		return false;
	}
	
	public void notifyObservers() {
	    if (notifyingObservers) {
	        return;  
	    }
	    notifyingObservers = true;
	    try {
	        if (observers != null) {
	            for (Observer observer : observers) {
	                observer.modelChanged();
	            }
	        }
	    } finally {
	        notifyingObservers = false;
	    }
	}
	
	public void startSimulation() {
		simulationStarted = true;
		this.notifyObservers();
	}
	
	public void stopSimulation() {
		simulationStarted = false;
		this.notifyObservers();
	}
	
	public boolean isSimulationStarted() {
		this.notifyObservers();
		return simulationStarted;
	}
	
	public boolean isBlocked(Position p) {
	    for (Component component : components) {
	        if (component.overlays(p)) {
	            return true;
	        }
	    }
	    return false;
	}

	
	public boolean areAllRobotsDone() {
	    for (Component component : components) {
	        if (component instanceof Robot) {
	            Robot robot = (Robot) component;
	            if (!robot.isVisitListEmpty()) {
	                return false;
	            }
	        }
	    }
	    return true;
	}

	
}
