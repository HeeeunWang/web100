public class UploadedFile {
    private final String storedName;
    private final String originalName;
    private final String title;
    private final long size;

    public UploadedFile(String storedName, String originalName, String title, long size) {
        this.storedName = storedName;
        this.originalName = originalName;
        this.title = title;
        this.size = size;
    }

    public String getStoredName() { return this.storedName; }
    public String getOriginalName() { return this.originalName; }
    public String getTitle() { return this.title; }
    public long getSize() { return this.size; }
}
