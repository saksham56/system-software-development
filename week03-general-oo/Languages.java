public class Languages extends Social {
    public Languages() {
        this(null, null);
    }

    public Languages(String tutor, String room) {
        super("Languages", "Speaking and writing other languages", tutor, room);
    }

    @Override
    public int getCredit() {
        return 80;
    }
}
