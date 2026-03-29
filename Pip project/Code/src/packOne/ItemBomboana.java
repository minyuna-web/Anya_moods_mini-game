package packOne;

import java.awt.event.ActionListener;
public class ItemBomboana implements GameItem {

	private ActionListener listener;

    // MODIFICARE: Constructorul primește referința la PanelImagineFull
    @SuppressWarnings("unused")
	public ItemBomboana(PanelImagineFull mainPanel) {
        // Definim ce se întâmplă când dai click pe bombă
        this.listener = e -> {
            System.out.println("Acțiune ItemBomboana: Mananca .");
            
            // 1. Imediat: Punem imaginea de explozie
            mainPanel.setImage("/packOne/bomboana.gif");

            // 2. Programăm revenirea după 5 secunde (5000 milisecunde)
            javax.swing.Timer timer = new javax.swing.Timer(5000, evt -> {
                mainPanel.setImage("/packOne/animatie_2.gif");
            });

            timer.setRepeats(false); // Important: Să se execute o singură dată, nu la infinit
            timer.start();
        };
    }

    @Override
    public String getIconPath() { 
        return "/packOne/Frame_2.png"; // Asigură-te că această iconiță există
    }

    @Override
    public String getDescription() { 
        return "Carte"; 
    }

    @Override
    public int getId() { 
        return 2; 
    }

    @Override
    public void performAction() {
        System.out.println("S-a generat un item: carte");
    }

    @Override
    public ActionListener getActionListener() {
        return listener;
    }

}


