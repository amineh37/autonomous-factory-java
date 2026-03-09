
import fr.tp.inf112.projects.canvas.controller.*;
import fr.tp.inf112.projects.canvas.model.*;

public class SimulatorController implements CanvasViewerController{
		private Factory factoryModel;
		private FileCanvasPersistenceManager persistenceManager;
		
		public SimulatorController(Factory factory) {
			this.factoryModel = factory;
		}
		
		public SimulatorController(Factory factory, FileCanvasPersistenceManager manager) {
			this.factoryModel = factory;
			this.persistenceManager = manager;
		}
		
		public FileCanvasPersistenceManager getPersistenceManager() {
			return persistenceManager;
		}

		public void setPersistenceManager(FileCanvasPersistenceManager persistenceManager) {
			this.persistenceManager = persistenceManager;
		}

		
		
		@Override
		public Canvas getCanvas() {
			return this.factoryModel;
		}
		
		@Override
	    public void setCanvas(Canvas canvas) {
	        this.factoryModel = (Factory) canvas;
	        ((Factory) canvas).notifyObservers();
	    }
		@Override
	    public void startAnimation() {
			factoryModel.startSimulation();
	    	while (factoryModel.isSimulationStarted()) {
	    			factoryModel.behave();
	    			try {
	    				Thread.sleep( 200 );
	    			}
	    			catch (InterruptedException ex) {
	    				ex.printStackTrace();
	    			}
	    	}
	    }

	    @Override
	    public synchronized void stopAnimation() {
	        factoryModel.stopSimulation();
	    }

	    @Override
	    public boolean isAnimationRunning() {
	        return factoryModel.isSimulationStarted();
	    }

		@Override
		public boolean addObserver(Observer observer) {
			return factoryModel.addObserver(observer);
		}

		@Override
		public boolean removeObserver(Observer observer) {
			return factoryModel.removeObserver(observer);
		}
		
		public void setFactory(Factory factory) {
	        this.factoryModel = factory;
	    }
}
