import java.util.ArrayList;
import java.util.Arrays;
import java.util.logging.Logger;

import fr.tp.inf112.projects.canvas.view.*;

public class SimulatorApplication {
    private static final Logger LOGGER = Logger.getLogger(SimulatorApplication.class.getName());

    public static void main(String[] args) {
    	
        LOGGER.info("Starting the robot simulator ");
        LOGGER.config("With parameters " + Arrays.toString(args) + ".");

        ArrayList<Component> components = new ArrayList<>();

        Dimension roomSize = new Dimension(120, 120);

        Room room1 = new Room(new Position(50, 50), roomSize, "Room 1");
        Room room2 = new Room(new Position(200, 50), roomSize, "Room 2");
        Room room3 = new Room(new Position(50, 200), roomSize, "Room 3");
        Room room4 = new Room(new Position(200, 200), roomSize, "Room 4");

        components.add(room1);
        components.add(room2);
        components.add(room3);
        components.add(room4);

        Door door1 = new Door(new Position(50 + 120 - 2, 50 + 60 - 10 - 30), new Dimension(20, 2), "Door 1");
        Door door2 = new Door(new Position(200 + 60 - 10, 50 + 120 - 2), new Dimension(2, 20), "Door 2");
        Door door3 = new Door(new Position(50 + 60 - 10 - 20, 200), new Dimension(2, 20), "Door 3");
        Door door4 = new Door(new Position(200, 200 + 60 - 10), new Dimension(20, 2), "Door 4");

        components.add(door1);
        components.add(door2);
        components.add(door3);
        components.add(door4);

        ProductionArea area1 = new ProductionArea(new Position(65, 65), new Dimension(50, 50), "Production Area 1");
        ProductionArea area2 = new ProductionArea(new Position(215, 65), new Dimension(50, 50), "Production Area 2");
        ProductionArea area3 = new ProductionArea(new Position(65, 215), new Dimension(50, 50), "Production Area 3");

        components.add(area1);
        components.add(area2);
        components.add(area3);

        ProductionMachine machine1 = new ProductionMachine(new Position(75, 75), new Dimension(20, 20), "Machine 1");
        ProductionMachine machine2 = new ProductionMachine(new Position(225, 75), new Dimension(20, 20), "Machine 2");
        ProductionMachine machine3 = new ProductionMachine(new Position(75, 225), new Dimension(20, 20), "Machine 3");

        components.add(machine1);
        components.add(machine2);
        components.add(machine3);

        ChargingStation charging1 = new ChargingStation(new Position(220, 220), new Dimension(15, 15), "Charging Station 1");
        components.add(charging1);

        Conveyer conveyer1 = new Conveyer(new Position(280, 135), new Dimension(100, 30), "Conveyer 1");
        components.add(conveyer1);

        Robot robotAlpha = new Robot(new Position(90, 90), new Dimension(10, 10), "Robot Alpha", 5);
        Robot robotBeta = new Robot(new Position(240, 90), new Dimension(10, 10), "Robot Beta", 5);
        Robot robotGamma = new Robot(new Position(90, 240), new Dimension(10, 10), "Robot Gamma", 6);

        ArrayList<Component> visitListAlpha = new ArrayList<>();
        visitListAlpha.add(machine1);
        visitListAlpha.add(machine2);
        visitListAlpha.add(charging1);
        robotAlpha.setVisitList(visitListAlpha);

        ArrayList<Component> visitListBeta = new ArrayList<>();
        visitListBeta.add(area2);
        visitListBeta.add(conveyer1);
        visitListBeta.add(charging1);
        robotBeta.setVisitList(visitListBeta);

        ArrayList<Component> visitListGamma = new ArrayList<>();
        visitListGamma.add(area1);
        visitListGamma.add(machine3);
        visitListGamma.add(charging1);
        robotGamma.setVisitList(visitListGamma);

        components.add(robotAlpha);
        components.add(robotBeta);
        components.add(robotGamma);

        Factory factory = new Factory(" Factory", 400, 350, components);
        robotAlpha.setFactory(factory);
        robotBeta.setFactory(factory);
        robotGamma.setFactory(factory);

        SimulatorController controller = new SimulatorController(factory);
        FileCanvasChooser chooser = new FileCanvasChooser("png", "frfe");
        FileCanvasPersistenceManager persistenceManager = new FileCanvasPersistenceManager(chooser);
        controller.setPersistenceManager(persistenceManager);

        CanvasViewer viewer = new CanvasViewer(controller);
        controller.addObserver(viewer);

        viewer.setSize(1000, 800);
        viewer.setTitle("Factory Simulation");
        viewer.setVisible(true);
        controller.startAnimation();
    }
}
