package hust.soict.computerscience.aims.screen.manager;

import hust.soict.computerscience.aims.exception.PlayerException;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Playable;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

public class MediaStore extends JPanel {
    private Media media;

    public MediaStore(Media media) {
        this.media = media;
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel title = new JLabel(media.getTitle());
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 15));
        title.setAlignmentX(CENTER_ALIGNMENT);

        JLabel cost = new JLabel("" + media.getCost() + " $");
        cost.setAlignmentX(CENTER_ALIGNMENT);

        JPanel container = new JPanel();
        container.setLayout(new FlowLayout(FlowLayout.CENTER));

        if (media instanceof Playable) {
            JButton playButton = new JButton("Play");
            playButton.addActionListener(new PlayButtonListener());
            container.add(playButton);
        }

        this.add(Box.createVerticalGlue());
        this.add(title);
        this.add(cost);
        this.add(Box.createVerticalGlue());
        this.add(container);

        this.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }

    private class PlayButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                ((Playable) media).play();

                JDialog playDialog = new JDialog();
                playDialog.setTitle("Playing Media");
                playDialog.setSize(400, 220);
                playDialog.setLocationRelativeTo(null);
                playDialog.setModal(true);
                playDialog.setLayout(new BorderLayout(10, 10));

                JLabel headerLabel = new JLabel("Now Playing: " + media.getTitle(), SwingConstants.CENTER);
                headerLabel.setFont(new Font(headerLabel.getFont().getName(), Font.BOLD, 16));
                playDialog.add(headerLabel, BorderLayout.NORTH);

                StringBuilder info = new StringBuilder();
                if (media instanceof DigitalVideoDisc) {
                    DigitalVideoDisc dvd = (DigitalVideoDisc) media;
                    info.append("Playing DVD: ").append(dvd.getTitle()).append("\n");
                    info.append("DVD length: ").append(dvd.getLength()).append("\n");
                } else if (media instanceof CompactDisc) {
                    CompactDisc cd = (CompactDisc) media;
                    info.append("Playing CD: ").append(cd.getTitle()).append("\n");
                    info.append("Artist: ").append(cd.getArtist()).append("\n");
                    info.append("CD length: ").append(cd.getLength()).append("\n");
                } else {
                    info.append(media.toString());
                }

                JTextArea textArea = new JTextArea(info.toString());
                textArea.setEditable(false);
                textArea.setLineWrap(true);
                textArea.setWrapStyleWord(true);
                playDialog.add(new JScrollPane(textArea), BorderLayout.CENTER);

                JButton closeButton = new JButton("Close");
                closeButton.addActionListener(ev -> playDialog.dispose());
                JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
                btnPanel.add(closeButton);
                playDialog.add(btnPanel, BorderLayout.SOUTH);

                playDialog.setVisible(true);
            } catch (PlayerException ex) {
                System.err.println(ex.getMessage());
                System.err.println(ex.toString());
                ex.printStackTrace();
                JOptionPane.showMessageDialog(
                        null,
                        ex.getMessage(),
                        "Illegal Media Length",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
}