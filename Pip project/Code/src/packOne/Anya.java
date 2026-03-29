package packOne;

import java.awt.*;
import java.awt.event.*;
import java.net.URL;
import java.util.Random;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/* ============================================================
 *  CLASA PRINCIPALĂ (UI)
 * ============================================================ */
public class Anya extends JFrame {
	private PanelImagineFull panelImagineFull;
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private int[] currentItemIds = {-1, -1, -1};

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new Anya().setVisible(true));
    }

    public Anya() {
        setTitle("Anya - Factory cu Listener");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 360, 640);
        setResizable(false);

        contentPane = new JPanel(new BorderLayout());
        setContentPane(contentPane);

        // --- AICI ERA GREȘEALA ---
        // GRESIT: packOne.PanelImagineFull panelImagineFull = new ... (Asta crea o variabilă nouă locală)
        
        // CORECT: Atribuim variabilei globale (this.panelImagineFull)
        panelImagineFull = new PanelImagineFull("/packOne/animatie_2.gif");
        
        contentPane.add(
                panelImagineFull,
                BorderLayout.CENTER
        );
        panelImagineFull.setLayout(null);

        // Zona jos - meniul cu 3 butoane
        PanelImagineFull panelJos = new PanelImagineFull("/packOne/Frame_7.png");
        panelJos.setPreferredSize(new Dimension(360, 120));
        panelJos.setLayout(new GridLayout(1, 3, 20, 20));
        panelJos.setBorder(new EmptyBorder(15, 15, 15, 15));

        for (int i = 0; i < 3; i++) {
            // Acum, când createButton -> aplicaItemUnic este apelat, 
            // panelImagineFull NU mai este null.
            panelJos.add(createButton(i));
        }

        contentPane.add(panelJos, BorderLayout.SOUTH);
    }

    private JButton createButton(int index) {

        JButton btn = new JButton();
        btn.setPreferredSize(new Dimension(100, 100));
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);

        btn.putClientProperty("slot", index);
        btn.putClientProperty("item", null);

        // Generăm inițial un item
        aplicaItemUnic(btn, index);

        return btn;
    }

    @SuppressWarnings("unused")
	private void aplicaItemUnic(JButton btn, int slot) {

        GameItem item;
        boolean valid;

        do {
            valid = true;
            item = ItemFactory.createRandomItem(this.panelImagineFull);

            if (currentItemIds[slot] == item.getId())
                valid = false;

            for (int i = 0; i < currentItemIds.length && valid; i++) {
                if (i != slot && currentItemIds[i] == item.getId())
                    valid = false;
            }

        } while (!valid);

        currentItemIds[slot] = item.getId();

        // salvăm itemul pe buton
        btn.putClientProperty("item", item);

        // anunțăm crearea itemului
        item.performAction();

        // setăm iconița
        URL url = getClass().getResource(item.getIconPath());
        if (url != null) {
            Image img = new ImageIcon(url).getImage()
                    .getScaledInstance(70, 70, Image.SCALE_SMOOTH);
            btn.setIcon(new ImageIcon(img));
            btn.setToolTipText(item.getDescription());
        }

        // eliminăm listenerii vechi
        for (ActionListener al : btn.getActionListeners()) {
            btn.removeActionListener(al);
        }

        // adăugăm listener-ul intern al itemului
        btn.addActionListener(item.getActionListener());

        // adăugăm listener pentru a genera un nou item după folosire
        btn.addActionListener(e -> aplicaItemUnic(btn, slot));
    }
}

/* ============================================================
 * PANEL CU IMAGINE FULL
 * ============================================================ */
class PanelImagineFull extends JPanel {

    private static final long serialVersionUID = 1L;
    private Image image;

    public PanelImagineFull(String path) {
        // MODIFICARE: Folosim metoda setImage și în constructor pentru a evita duplicarea codului
        setImage(path);
    }

    // MODIFICARE: Metoda care permite schimbarea imaginii din exterior (ex: din ItemBomba)
    public void setImage(String path) {
        URL url = getClass().getResource(path);
        if (url != null) {
            this.image = new ImageIcon(url).getImage();
            this.repaint(); // FOARTE IMPORTANT: Forțează redesenarea panoului cu noua imagine
        } else {
            System.err.println("Imaginea nu a fost găsită: " + path);
        }
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (image != null) {
            g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
        }
    }
}



/* ============================================================
 * SIMPLE FACTORY
 * ============================================================ */
class ItemFactory {

    private static final Random random = new Random();

    // MODIFICARE: Adăugăm parametrul 'mainPanel'
    public static GameItem createRandomItem(PanelImagineFull mainPanel) {
        int type = random.nextInt(6) + 1;

        switch (type) {
            case 1: 
                // MODIFICARE: Transmitem panoul către constructorul bombei
                return new ItemBomba(mainPanel); 
                
            case 2: return new ItemBomboana(mainPanel);
            case 3: return new ItemBalon(mainPanel);
            case 4: return new ItemCarte(mainPanel);
            case 5: return new ItemBanana(mainPanel);
            case 6: return new ItemInima(mainPanel); 
            default: throw new IllegalStateException("Tip necunoscut: " + type);
        }
    }
    
}


class AnimationState {

    private static boolean animationRunning = false;

    public static boolean isRunning() {
        return animationRunning;
    }

    public static void lock() {
        animationRunning = true;
    }

    public static void unlock() {
        animationRunning = false;
    }
}

