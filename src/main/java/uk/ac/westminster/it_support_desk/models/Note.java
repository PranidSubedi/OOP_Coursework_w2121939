package uk.ac.westminster.it_support_desk.models;

public class Note {
    private Long noteId;
    private String content;
    private String author;
    private Long supportRequestId;

    public Note(Long noteId, String content, String author, Long supportRequestId) {
        this.noteId = noteId;
        this.content = content;
        this.author = author;
        this.supportRequestId = supportRequestId;
    }

    public Note() {}

    public Long getNoteId() {
        return noteId;
    }

    public void setNoteId(Long noteId) {
        this.noteId = noteId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Long getSupportRequestId() {
        return supportRequestId;
    }

    public void setSupportRequestId(Long supportRequestId) {
        this.supportRequestId = supportRequestId;
    }
}
