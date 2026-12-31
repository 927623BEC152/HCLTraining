
class TextBox {

    // Private variables
    private String text;
    private String font;
    private int fontSize;
    private String textColor;
    private String border;
    private String backgroundColor;

    // Constructor
    public TextBox(String text, String font, int fontSize,
                   String textColor, String border,
                   String backgroundColor) {

        this.text = text;
        this.font = font;
        this.fontSize = fontSize;
        this.textColor = textColor;
        this.border = border;
        this.backgroundColor = backgroundColor;
    }

    // Getters and Setters
    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getFont() {
        return font;
    }

    public void setFont(String font) {
        this.font = font;
    }

    public int getFontSize() {
        return fontSize;
    }

    public void setFontSize(int fontSize) {
        this.fontSize = fontSize;
    }

    public String getTextColor() {
        return textColor;
    }

    public void setTextColor(String textColor) {
        this.textColor = textColor;
    }

    public String getBorder() {
        return border;
    }

    public void setBorder(String border) {
        this.border = border;
    }

    public String getBackgroundColor() {
        return backgroundColor;
    }

    public void setBackgroundColor(String backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    // Display method
    public void display() {
        System.out.println("Text: " + text);
        System.out.println("Font: " + font);
        System.out.println("Font Size: " + fontSize);
        System.out.println("Text Color: " + textColor);
        System.out.println("Border: " + border);
        System.out.println("Background Color: " + backgroundColor);
    }
}

public class Mainn {
    public static void main(String[] args) {

        // Creating object
        TextBox box = new TextBox(
            "Hello World",
            "Arial",
            16,
            "Black",
            "Solid",
            "White"
        );

        System.out.println("TextBox Details:");
        box.display();

    }
}
