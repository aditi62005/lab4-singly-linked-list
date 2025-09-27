import java.util.Scanner;
public class PlaylistManager {
    public static void main(String[] args) {
        Playlist p = new Playlist();
        Scanner s = new Scanner(System.in);
        boolean run = true;
        while (run) {
            System.out.println("1)add 2)remove 3)play 4)show 5)quit");
            String c = s.nextLine().trim();
            switch (c) {
                case "1":
                    System.out.print("title: ");
                    String t = s.nextLine();
                    System.out.print("artist: ");
                    String a = s.nextLine();
                    p.add(new Song(t, a));
                    break;
                case "2":
                    System.out.print("title to remove: ");
                    String r = s.nextLine();
                    p.remove(r);
                    break;
                case "3":
                    p.playNext();
                    break;
                case "4":
                    p.display();
                    break;
                case "5":
                    run = false;
                    break;
            }
        }
        s.close();
    }
}

class Song {
    private String t;
    private String a;
    public Song(String t, String a) { this.t = t; this.a = a; }
    public String getTitle() { return t; }
    public String toString() { return "\"" + t + "\" by " + a; }
}

class Playlist {
    static class Node {
        Song v;
        Node next;
        Node(Song v) { this.v = v; }
    }

    private Node head;
    private Node tail;
    private Node cur;
    private int size;

    public Playlist() { head = tail = cur = null; size = 0; }

    public void add(Song song) {
        Node x = new Node(song);
        if (head == null) { head = tail = cur = x; }
        else { tail.next = x; tail = x; }
        size++;
    }

    public void remove(String title) {
        if (head == null) return;
        if (head.v.getTitle().equals(title)) {
            if (cur == head) cur = head.next;
            head = head.next;
            if (head == null) tail = null;
            size--;
            return;
        }
        Node p = head;
        while (p.next != null) {
            if (p.next.v.getTitle().equals(title)) {
                if (cur == p.next) cur = (p.next.next != null ? p.next.next : head);
                if (p.next == tail) tail = p;
                p.next = p.next.next;
                size--;
                return;
            }
            p = p.next;
        }
    }

    public void playNext() {
        if (head == null) { System.out.println("Playlist empty"); return; }
        if (cur == null) cur = head;
        System.out.println("Now playing: " + cur.v);
        cur = (cur.next != null ? cur.next : head);
    }

    public void display() {
        Node p = head;
        int i = 1;
        while (p != null) {
            System.out.println(i + ". " + p.v);
            p = p.next;
            i++;
        }
    }

    public int size() { return size; }
}
