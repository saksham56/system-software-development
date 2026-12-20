public abstract class Subject implements Delivery {
    private final String name;

    private final String description;

    private String tutor;

    private String room;

    public Subject(String name, String description) {
        this(name, description, null, null);
    }

    public Subject(String name, String description, String tutor, String room) {
        this.name = name;
        this.description = description;
        this.tutor = tutor;
        this.room = room;
    }

    public abstract int getCredit();

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String getTutor() throws NoTutorException {
        if (tutor == null || tutor.isEmpty()) {
            throw new NoTutorException("No tutor set for " + name);
        }
        return tutor;
    }

    @Override
    public void setTutor(String tutor) {
        this.tutor = tutor;
    }

    @Override
    public String getRoom() throws NoRoomException {
        if (room == null || room.isEmpty()) {
            throw new NoRoomException("No room set for " + name);
        }
        return room;
    }

    @Override
    public void setRoom(String room) {
        this.room = room;
    }
}
