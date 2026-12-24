public class Driver {
    public static void main(String[] args) {
        EmailStore store = new EmailStore();
        System.out.println("add a@test.com -> " + store.addEmail("a@test.com"));
        System.out.println("add b@test.com -> " + store.addEmail("b@test.com"));
        System.out.println("add a@test.com again -> " + store.addEmail("a@test.com"));
        System.out.println("has b@test.com? " + store.hasEmail("b@test.com"));
        System.out.println("has z@test.com? " + store.hasEmail("z@test.com"));
        store.displayEmails();

        System.out.println();
        WordCounter wc = new WordCounter();
        wc.addSentence("This sentence has the word has in it twice");
        wc.outputResults();
    }
}
