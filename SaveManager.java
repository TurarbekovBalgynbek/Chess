package chess;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class SaveManager {

    public void save(GameController controller, File file)
            throws IOException {

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(file))) {

            output.writeObject(controller.getBoard());
            output.writeObject(
                    new ArrayList<>(controller.getMoveHistory()));
            output.writeObject(controller.getUndoStackCopy());
        }
    }

    @SuppressWarnings("unchecked")
    public void load(GameController controller, File file)
            throws IOException, ClassNotFoundException {

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new FileInputStream(file))) {

            Object boardObject = input.readObject();
            Object historyObject = input.readObject();
            Object undoObject = input.readObject();

            if (!(boardObject instanceof Board)
                    || !(historyObject instanceof ArrayList)
                    || !(undoObject instanceof Stack)) {
                throw new IOException("Invalid save file.");
            }

            List<String> history =
                    (List<String>) historyObject;

            Stack<Board> undo =
                    (Stack<Board>) undoObject;

            controller.restore(
                    (Board) boardObject, history, undo);
        }
    }
}
