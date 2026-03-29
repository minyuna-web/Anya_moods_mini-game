package packOne;

import java.awt.event.ActionListener;


public class ItemBomba implements GameItem {

	private ActionListener listener;

    // MODIFICARE: Constructorul primește referința la PanelImagineFull
    @SuppressWarnings("unused")
	public ItemBomba(PanelImagineFull mainPanel) {
        // Definim ce se întâmplă când dai click pe bombă
        this.listener = e -> {
            System.out.println("Acțiune ItemBomba: 💣 Boom! Imagine schimbată.");
            
            // 1. Imediat: Punem imaginea de explozie
            mainPanel.setImage("/packOne/explosion.gif");

            // 2. Programăm revenirea după 5 secunde (5000 milisecunde)
            javax.swing.Timer timer = new javax.swing.Timer(3000, evt -> {
                System.out.println("Au trecut 5 secunde. Revenim la normal.");
                mainPanel.setImage("/packOne/animatie_2.gif");
            });

            timer.setRepeats(false); // Important: Să se execute o singură dată, nu la infinit
            timer.start();
        };
    }

    @Override
    public String getIconPath() { 
        return "/packOne/Frame_1.png"; // Asigură-te că această iconiță există
    }

    @Override
    public String getDescription() { 
        return "Bombă - Atenție, explodează!"; 
    }

    @Override
    public int getId() { 
        return 1; 
    }

    @Override
    public void performAction() {
        System.out.println("S-a generat un item: Bombă");
    }

    @Override
    public ActionListener getActionListener() {
        return listener;
    }
}