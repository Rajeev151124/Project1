package in.healthica.wrapr;

public class Attachment {
    private String content;
    private String dataType;
    private String title = "Attachment";
    
    public Attachment(String content, String dataType) {
        this.content = content;
        this.dataType = dataType;
    }
    
    public Attachment(String content, String dataType, String title) {
        this.content = content;
        this.dataType = dataType;
        this.title = title;
    }
    
    public Attachment() {}

    // Getters and Setters
    public String getTitle() {
        return content;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getDataType() {
        return dataType;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }
}
