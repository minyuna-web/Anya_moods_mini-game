package packOne;

import java.awt.event.ActionListener;

public interface GameItem {
    String getIconPath();
    String getDescription();
    int getId();

    // doar anunță ce item s-a creat
    void performAction();

    // returnează listener-ul intern al itemului
    ActionListener getActionListener();
}