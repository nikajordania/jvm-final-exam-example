package task_1;

public class DocumentaryMovie extends Movie {

    private String subject;

    public DocumentaryMovie() {
        System.out.println("DocumentaryMovie initialized");
    }

    public boolean isEducational() {
        return subject != null && subject.length() > 3;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
