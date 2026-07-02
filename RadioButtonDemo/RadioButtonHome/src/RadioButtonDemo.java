import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

public class RadioButtonDemo extends JFrame implements ActionListener {
    
    // Radio buttons for each pet
    private JRadioButton birdButton;
    private JRadioButton catButton;
    private JRadioButton dogButton;
    private JRadioButton rabbitButton;
    private JRadioButton pigButton;
    
    // Button group to ensure only one selection
    private ButtonGroup petGroup;
    
    // Label to display the selected pet image
    private JLabel imageLabel;
    
    // Panel for radio buttons
    private JPanel radioPanel;
    
    // Panel for image
    private JPanel imagePanel;
    
    public RadioButtonDemo() {
        // Set up the frame
        setTitle("RadioButtonDemo");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen
        setLayout(new BorderLayout());
        
        // Create radio buttons
        birdButton = new JRadioButton("Bird");
        catButton = new JRadioButton("Cat");
        dogButton = new JRadioButton("Dog");
        rabbitButton = new JRadioButton("Rabbit");
        pigButton = new JRadioButton("Pig");
        
        // Add action listeners
        birdButton.addActionListener(this);
        catButton.addActionListener(this);
        dogButton.addActionListener(this);
        rabbitButton.addActionListener(this);
        pigButton.addActionListener(this);
        
        // Group the radio buttons (only one can be selected)
        petGroup = new ButtonGroup();
        petGroup.add(birdButton);
        petGroup.add(catButton);
        petGroup.add(dogButton);
        petGroup.add(rabbitButton);
        petGroup.add(pigButton);
        
        // Create panel for radio buttons (left side)
        radioPanel = new JPanel();
        radioPanel.setLayout(new GridLayout(5, 1));
        radioPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        radioPanel.add(birdButton);
        radioPanel.add(catButton);
        radioPanel.add(dogButton);
        radioPanel.add(rabbitButton);
        radioPanel.add(pigButton);
        
        // Create panel for image (right side)
        imagePanel = new JPanel();
        imagePanel.setLayout(new BorderLayout());
        imagePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Initialize image label with default text
        imageLabel = new JLabel("Select a pet to display", SwingConstants.CENTER);
        imageLabel.setFont(new Font("Arial", Font.BOLD, 16));
        imagePanel.add(imageLabel, BorderLayout.CENTER);
        
        // Add panels to frame
        add(radioPanel, BorderLayout.WEST);
        add(imagePanel, BorderLayout.CENTER);
        
        // Select Pig by default (as shown in screenshot)
        pigButton.setSelected(true);
        displayPet("Pig");
    }
    
        // Method to display pet image from the images folder
    private void displayPet(String pet) {
        try {
            // Build the image file path
            String imagePath = "src/images/" + pet.toLowerCase() + ".png";
            File imageFile = new File(imagePath);
            
            // Check if file exists
            if (!imageFile.exists()) {
                // Try without "src/" prefix
                imagePath = "images/" + pet.toLowerCase() + ".png";
                imageFile = new File(imagePath);
            }
            
            if (imageFile.exists()) {
                // Load and scale the image
                ImageIcon originalIcon = new ImageIcon(imagePath);
                Image originalImage = originalIcon.getImage();
                
                // Scale to fit nicely in the panel (250x250)
                Image scaledImage = originalImage.getScaledInstance(250, 250, Image.SCALE_SMOOTH);
                ImageIcon scaledIcon = new ImageIcon(scaledImage);
                
                // Set the image on the label
                imageLabel.setIcon(scaledIcon);
                imageLabel.setText(""); // Clear any text
                
            } else {
                // Fallback: show text if image not found
                showFallbackText(pet);
            }
            
        } catch (Exception e) {
            // If any error occurs, show fallback text
            showFallbackText(pet);
        }
    }
    
    // Fallback method when image is not found
    private void showFallbackText(String pet) {
        String emoji = "";
        switch (pet) {
            case "Bird": emoji = "🐦"; break;
            case "Cat": emoji = "🐱"; break;
            case "Dog": emoji = "🐕"; break;
            case "Rabbit": emoji = "🐰"; break;
            case "Pig": emoji = "🐷"; break;
            default: emoji = "❓";
        }
        
        imageLabel.setIcon(null);
        imageLabel.setText("<html><center><h1 style='font-size:40px;'>" + emoji + "</h1><p>" + pet + "</p></center></html>");
    }
    
    // Action listener for radio button clicks
    @Override
    public void actionPerformed(ActionEvent e) {
        String selectedPet = "";
        
        if (birdButton.isSelected()) {
            selectedPet = "Bird";
        } else if (catButton.isSelected()) {
            selectedPet = "Cat";
        } else if (dogButton.isSelected()) {
            selectedPet = "Dog";
        } else if (rabbitButton.isSelected()) {
            selectedPet = "Rabbit";
        } else if (pigButton.isSelected()) {
            selectedPet = "Pig";
        }
        
        // Display the selected pet
        displayPet(selectedPet);
        
        // Show message box with selection (as required by assignment)
        JOptionPane.showMessageDialog(
            this,
            "You selected: " + selectedPet,
            "Pet Selection",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
    
    public static void main(String[] args) {
        // Run on Event Dispatch Thread for thread safety
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                RadioButtonDemo demo = new RadioButtonDemo();
                demo.setVisible(true);
            }
        });
    }
}
