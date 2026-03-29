package packOne;


import java.awt.event.ActionListener;


public class ItemBalon implements GameItem {

	private ActionListener listener;

    // MODIFICARE: Constructorul primește referința la PanelImagineFull
    @SuppressWarnings("unused")
	public ItemBalon(PanelImagineFull mainPanel) {
        // Definim ce se întâmplă când dai click pe bombă
        this.listener = e -> {
            System.out.println("Acțiune ItemBalon: Plutesti .");
            
            // 1. Imediat: Punem imaginea de explozie
            mainPanel.setImage("/packOne/balon.gif");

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
        return "/packOne/Frame_3.png"; // Asigură-te că această iconiță există
    }

    @Override
    public String getDescription() { 
        return "Bannana"; 
    }

    @Override
    public int getId() { 
        return 3; 
    }

    @Override
    public void performAction() {
        System.out.println("S-a generat un item: balon");
    }

    @Override
    public ActionListener getActionListener() {
        return listener;
    }
}