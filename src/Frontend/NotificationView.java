package Frontend;

import javafx.scene.control.Label;

public class NotificationView extends Label {
    public void show(String msg) {
        setText(msg);
    }
}

