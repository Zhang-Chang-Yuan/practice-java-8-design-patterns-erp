package erp.visitor.p3;

/** 附注。 */
public class NotePart implements DocumentPart {
    private final String note;

    public NotePart(String note) {
        this.note = note == null ? "" : note;
    }

    public void accept(DocumentVisitor v) {
        v.visit(this);
    }

    public String title() {
        return "附注";
    }

    public String getNote() {
        return note;
    }
}
