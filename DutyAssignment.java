package invigilation;

import java.io.Serializable;

public class DutyAssignment implements Serializable {
    private int id;
    private String invigilatorName;
    private String examDate;
    private String roomNumber;
    private String session;

    public DutyAssignment(int id, String invigilatorName, String examDate, String roomNumber, String session) {
        this.id = id;
        this.invigilatorName = invigilatorName;
        this.examDate = examDate;
        this.roomNumber = roomNumber;
        this.session = session;
    }

    public int getId() { return id; }
    public String getInvigilatorName() { return invigilatorName; }
    public String getExamDate() { return examDate; }
    public String getRoomNumber() { return roomNumber; }
    public String getSession() { return session; }

    @Override
    public String toString() {
        return String.format("[%d] %s | Date: %s | Room: %s | Session: %s",
                id, invigilatorName, examDate, roomNumber, session);
    }
}