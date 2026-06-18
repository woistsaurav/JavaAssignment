interface Searchable {
    void search(String k);
}

class EBook implements Searchable {
    @Override
    public void search(String k) {
        System.out.println("Searching digital index for keyword: '" + k + "'");
    }
}

class PhysicalBook implements Searchable {
    @Override
    public void search(String k) {
        System.out.println("Searching physical shelves for keyword: '" + k + "'");
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        // Brief Explanation: Two completely structurally unrelated classes implement the same Searchable contract in their own way.
        // Remarks: Demonstrates contractual interface separation where multiple classes fulfill a shared behavior name uniquely.
        Searchable ebook = new EBook();
        Searchable pbook = new PhysicalBook();

        ebook.search("Java");
        pbook.search("Algorithms");
    }
}