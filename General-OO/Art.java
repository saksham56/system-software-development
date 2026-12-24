public class Art extends Subject {
    public Art() {
        this(null, null);
    }

    public Art(String tutor, String room) {
        super("Art", "Drawing, painting and design", tutor, room);
    }

    @Override
    public int getCredit() {
        return 60;
    }
}
