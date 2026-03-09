
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import fr.tp.inf112.projects.canvas.model.*;
import fr.tp.inf112.projects.canvas.model.impl.*;

public class FileCanvasPersistenceManager extends AbstractCanvasPersistenceManager{

	public FileCanvasPersistenceManager(CanvasChooser chooser) {
		super(chooser);
	}

	@Override
	public Canvas read(String canvasId) throws IOException {
        if (canvasId == null || canvasId.isEmpty()) {
            throw new IOException("Canvas ID is null or empty. Cannot read model.");
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(canvasId))) {
            Canvas canvas = (Canvas) in.readObject();
            canvas.setId(canvasId); // Restore ID manually
            return canvas;
        } catch (ClassNotFoundException e) {
            throw new IOException("Failed to deserialize canvas object: " + e.getMessage(), e);
        }
    }

	@Override
	public void persist(Canvas canvasModel) throws IOException {
        String id = canvasModel.getId();
        if (id == null || id.isEmpty()) {
            throw new IOException("Canvas ID is null or empty. Cannot persist model.");
        }

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(id))) {
            out.writeObject(canvasModel);
        }
    }

	@Override
	public boolean delete(Canvas canvasModel) throws IOException {
        String id = canvasModel.getId();
        if (id == null || id.isEmpty()) {
            throw new IOException("Canvas ID is null or empty. Cannot delete model.");
        }

        File file = new File(id);
        return file.exists() && file.delete();
    }
}
