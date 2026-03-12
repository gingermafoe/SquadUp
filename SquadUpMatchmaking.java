import java.util.*;

// ============================================================
//  SquadUp — Gamer Matchmaking System
//  Demonstrates: Linked Lists, Stacks, Queues, Hash Tables,
//                Priority Queues, Sorting & Searching (CO1–CO6)
// ============================================================

// ─── CO2: Abstract Data Type — Gamer (Singly Linked List Node) ───────────────
class Gamer {
    String username;
    String game;
    String rank;
    int skillScore;   // used for matchmaking priority
    boolean online;
    Gamer next;       // linked list pointer

    public Gamer(String username, String game, String rank, int skillScore, boolean online) {
        this.username   = username;
        this.game       = game;
        this.rank       = rank;
        this.skillScore = skillScore;
        this.online     = online;
        this.next       = null;
    }

    @Override
    public String toString() {
        return String.format("%-15s | %-12s | %-10s | Score: %3d | %s",
                username, game, rank, skillScore, online ? "🟢 Online" : "⚫ Offline");
    }
}

// ─── CO2: Singly Linked List — Gamer Registry ────────────────────────────────
class GamerLinkedList {
    Gamer head;
    int size;

    public GamerLinkedList() { head = null; size = 0; }

    // Insert at end
    public void insert(Gamer g) {
        if (head == null) { head = g; }
        else {
            Gamer cur = head;
            while (cur.next != null) cur = cur.next;
            cur.next = g;
        }
        size++;
    }

    // Delete by username
    public boolean delete(String username) {
        if (head == null) return false;
        if (head.username.equalsIgnoreCase(username)) { head = head.next; size--; return true; }
        Gamer cur = head;
        while (cur.next != null) {
            if (cur.next.username.equalsIgnoreCase(username)) {
                cur.next = cur.next.next;
                size--;
                return true;
            }
            cur = cur.next;
        }
        return false;
    }

    // CO1: Linear Search
    public Gamer linearSearch(String username) {
        Gamer cur = head;
        while (cur != null) {
            if (cur.username.equalsIgnoreCase(username)) return cur;
            cur = cur.next;
        }
        return null;
    }

    // Traverse / display
    public void display() {
        if (head == null) { System.out.println("  (no gamers registered)"); return; }
        Gamer cur = head;
        int i = 1;
        while (cur != null) {
            System.out.println("  " + i++ + ". " + cur);
            cur = cur.next;
        }
    }

    // Convert to array (needed for sorting & binary search)
    public Gamer[] toArray() {
        Gamer[] arr = new Gamer[size];
        Gamer cur = head; int i = 0;
        while (cur != null) { arr[i++] = cur; cur = cur.next; }
        return arr;
    }
}

// ─── CO1: Sorting — Merge Sort on Gamer[] by skillScore ──────────────────────
class MergeSort {
    public static void sort(Gamer[] arr, int l, int r) {
        if (l >= r) return;
        int m = (l + r) / 2;
        sort(arr, l, m);
        sort(arr, m + 1, r);
        merge(arr, l, m, r);
    }

    private static void merge(Gamer[] arr, int l, int m, int r) {
        int n1 = m - l + 1, n2 = r - m;
        Gamer[] L = new Gamer[n1], R = new Gamer[n2];
        System.arraycopy(arr, l, L, 0, n1);
        System.arraycopy(arr, m + 1, R, 0, n2);
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2)
            arr[k++] = (L[i].skillScore <= R[j].skillScore) ? L[i++] : R[j++];
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }
}

// ─── CO1: Binary Search on sorted Gamer[] by skillScore ──────────────────────
class BinarySearch {
    public static int search(Gamer[] arr, int target) {
        int lo = 0, hi = arr.length - 1;
        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            if (arr[mid].skillScore == target) return mid;
            else if (arr[mid].skillScore < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }
}

// ─── CO3: Stack — Match History (Last In, First Out) ─────────────────────────
class MatchHistoryStack {
    private String[] stack;
    private int top;
    private static final int CAPACITY = 20;

    public MatchHistoryStack() { stack = new String[CAPACITY]; top = -1; }

    public void push(String match) {
        if (top == CAPACITY - 1) { System.out.println("  History full!"); return; }
        stack[++top] = match;
    }

    public String pop() {
        if (top == -1) { System.out.println("  No match history."); return null; }
        return stack[top--];
    }

    public String peek() { return top == -1 ? null : stack[top]; }
    public boolean isEmpty() { return top == -1; }

    public void display() {
        if (top == -1) { System.out.println("  (empty)"); return; }
        System.out.println("  Recent matches (newest first):");
        for (int i = top; i >= 0; i--)
            System.out.println("    [" + (top - i + 1) + "] " + stack[i]);
    }
}

// ─── CO3: Queue — Matchmaking Queue (First In, First Out) ────────────────────
class MatchmakingQueue {
    private LinkedList<Gamer> queue = new LinkedList<>();

    public void enqueue(Gamer g) { queue.addLast(g); }
    public Gamer dequeue()       { return queue.isEmpty() ? null : queue.removeFirst(); }
    public boolean isEmpty()     { return queue.isEmpty(); }
    public int size()            { return queue.size(); }

    public void display() {
        if (queue.isEmpty()) { System.out.println("  Queue is empty."); return; }
        System.out.println("  Players in queue (" + queue.size() + "):");
        int i = 1;
        for (Gamer g : queue) System.out.println("    " + i++ + ". " + g);
    }

    // Match two players from front of queue
    public String[] matchPair() {
        if (queue.size() < 2) return null;
        return new String[]{ queue.removeFirst().username, queue.removeFirst().username };
    }
}

// ─── CO3: Priority Queue — Squad Priority (higher skill = higher priority) ───
class SquadPriorityQueue {
    // Max-heap via Java PriorityQueue with reversed comparator
    private PriorityQueue<Gamer> pq =
            new PriorityQueue<>((a, b) -> b.skillScore - a.skillScore);

    public void add(Gamer g)  { pq.offer(g); }
    public Gamer poll()       { return pq.poll(); }
    public boolean isEmpty()  { return pq.isEmpty(); }
    public int size()         { return pq.size(); }

    public void display() {
        if (pq.isEmpty()) { System.out.println("  (empty)"); return; }
        List<Gamer> tmp = new ArrayList<>(pq);
        tmp.sort((a, b) -> b.skillScore - a.skillScore);
        System.out.println("  Squad candidates (by skill):");
        int i = 1;
        for (Gamer g : tmp) System.out.println("    " + i++ + ". " + g);
    }
}

// ─── CO4: Hash Table — Game Lobby (game → list of players) ───────────────────
class GameLobbyHashTable {
    // Using Java HashMap (hash table with chaining internally)
    private HashMap<String, List<Gamer>> table = new HashMap<>();

    public void addToLobby(Gamer g) {
        table.computeIfAbsent(g.game.toLowerCase(), k -> new ArrayList<>()).add(g);
    }

    public List<Gamer> getLobby(String game) {
        return table.getOrDefault(game.toLowerCase(), new ArrayList<>());
    }

    public void displayAll() {
        if (table.isEmpty()) { System.out.println("  (no lobbies)"); return; }
        for (Map.Entry<String, List<Gamer>> entry : table.entrySet()) {
            System.out.println("  🎮 " + entry.getKey().toUpperCase() + " Lobby (" + entry.getValue().size() + " players):");
            for (Gamer g : entry.getValue())
                System.out.println("      • " + g.username + " [" + g.rank + "] Score:" + g.skillScore);
        }
    }

    public void displayLobby(String game) {
        List<Gamer> players = getLobby(game);
        if (players.isEmpty()) { System.out.println("  No players in " + game + " lobby."); return; }
        System.out.println("  " + game.toUpperCase() + " Lobby:");
        for (Gamer g : players)
            System.out.println("    • " + g);
    }
}

// ─── CO5: Practical Application — Chat Message (Circular Queue) ──────────────
class ChatCircularQueue {
    private String[] buffer;
    private int front, rear, count, capacity;

    public ChatCircularQueue(int capacity) {
        this.capacity = capacity;
        buffer = new String[capacity];
        front = rear = count = 0;
    }

    public void sendMessage(String from, String msg) {
        if (count == capacity) {
            front = (front + 1) % capacity; // overwrite oldest
            count--;
        }
        buffer[rear] = "[" + from + "]: " + msg;
        rear = (rear + 1) % capacity;
        count++;
    }

    public void display() {
        if (count == 0) { System.out.println("  (no messages)"); return; }
        System.out.println("  Chat history (last " + count + " messages):");
        int idx = front;
        for (int i = 0; i < count; i++) {
            System.out.println("    " + buffer[idx]);
            idx = (idx + 1) % capacity;
        }
    }
}

// ─── CO6: Main Driver — SquadUp Console Application ──────────────────────────
public class SquadUpMatchmaking {

    static GamerLinkedList    registry    = new GamerLinkedList();
    static MatchHistoryStack  history     = new MatchHistoryStack();
    static MatchmakingQueue   queue       = new MatchmakingQueue();
    static SquadPriorityQueue squadPQ     = new SquadPriorityQueue();
    static GameLobbyHashTable lobbyTable  = new GameLobbyHashTable();
    static ChatCircularQueue  chat        = new ChatCircularQueue(10);
    static Scanner            sc          = new Scanner(System.in);

    public static void main(String[] args) {
        seedData();
        System.out.println("\n  ╔══════════════════════════════════════╗");
        System.out.println("  ║   SQUADUP — Gamer Matchmaking CLI    ║");
        System.out.println("  ╚══════════════════════════════════════╝");

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("  Choose option: ");
            String choice = sc.nextLine().trim();
            System.out.println();
            switch (choice) {
                case "1"  -> registerGamer();
                case "2"  -> deleteGamer();
                case "3"  -> searchGamers();
                case "4"  -> displayAllGamers();
                case "5"  -> sortAndDisplay();
                case "6"  -> joinMatchmakingQueue();
                case "7"  -> runMatchmaking();
                case "8"  -> viewMatchHistory();
                case "9"  -> squadPriorityQueue();
                case "10" -> gameLobby();
                case "11" -> chatSimulator();
                case "0"  -> { System.out.println("  GG WP! Logging out... 👋\n"); running = false; }
                default   -> System.out.println("  ⚠  Invalid option. Try again.\n");
            }
        }
    }

    // ── Menu ──────────────────────────────────────────────────────────────────
    static void printMenu() {
        System.out.println("  ┌─────────────────────────────────────┐");
        System.out.println("  │            MAIN MENU                │");
        System.out.println("  ├─────────────────────────────────────┤");
        System.out.println("  │  1.  Register Gamer (Linked List)   │");
        System.out.println("  │  2.  Remove Gamer                   │");
        System.out.println("  │  3.  Search Gamer (Linear/Binary)   │");
        System.out.println("  │  4.  Display All Gamers             │");
        System.out.println("  │  5.  Sort by Skill (Merge Sort)     │");
        System.out.println("  │  6.  Join Matchmaking Queue         │");
        System.out.println("  │  7.  Run Matchmaking (Queue)        │");
        System.out.println("  │  8.  Match History (Stack)          │");
        System.out.println("  │  9.  Squad Priority Queue           │");
        System.out.println("  │  10. Game Lobby (Hash Table)        │");
        System.out.println("  │  11. Chat Simulator (Circular Q)   │");
        System.out.println("  │  0.  Exit                           │");
        System.out.println("  └─────────────────────────────────────┘");
    }

    // ── 1. Register ───────────────────────────────────────────────────────────
    static void registerGamer() {
        System.out.println("  ── Register New Gamer ──");
        System.out.print("  Username   : "); String name  = sc.nextLine().trim();
        System.out.print("  Game       : "); String game  = sc.nextLine().trim();
        System.out.print("  Rank       : "); String rank  = sc.nextLine().trim();
        System.out.print("  Skill (0-100): "); int score  = Integer.parseInt(sc.nextLine().trim());
        System.out.print("  Online? (y/n): "); boolean on = sc.nextLine().trim().equalsIgnoreCase("y");

        Gamer g = new Gamer(name, game, rank, score, on);
        registry.insert(g);
        lobbyTable.addToLobby(g);
        System.out.println("  ✅ " + name + " registered!\n");
    }

    // ── 2. Delete ─────────────────────────────────────────────────────────────
    static void deleteGamer() {
        System.out.print("  Enter username to remove: ");
        String name = sc.nextLine().trim();
        System.out.println(registry.delete(name) ? "  ✅ Removed." : "  ❌ Not found.");
        System.out.println();
    }

    // ── 3. Search ─────────────────────────────────────────────────────────────
    static void searchGamers() {
        System.out.println("  ── Search ──");
        System.out.println("  1. Linear Search (by username)");
        System.out.println("  2. Binary Search (by skill score)");
        System.out.print("  Choose: ");
        String c = sc.nextLine().trim();

        if (c.equals("1")) {
            System.out.print("  Enter username: ");
            String name = sc.nextLine().trim();
            Gamer found = registry.linearSearch(name);
            System.out.println(found != null ? "  Found → " + found : "  ❌ Not found.");
        } else if (c.equals("2")) {
            System.out.print("  Enter skill score to find: ");
            int score = Integer.parseInt(sc.nextLine().trim());
            Gamer[] arr = registry.toArray();
            MergeSort.sort(arr, 0, arr.length - 1);
            int idx = BinarySearch.search(arr, score);
            System.out.println(idx != -1 ? "  Found → " + arr[idx] : "  ❌ No gamer with that exact score.");
        }
        System.out.println();
    }

    // ── 4. Display ────────────────────────────────────────────────────────────
    static void displayAllGamers() {
        System.out.println("  ── All Registered Gamers ──");
        registry.display();
        System.out.println();
    }

    // ── 5. Sort ───────────────────────────────────────────────────────────────
    static void sortAndDisplay() {
        Gamer[] arr = registry.toArray();
        if (arr.length == 0) { System.out.println("  No gamers to sort.\n"); return; }
        MergeSort.sort(arr, 0, arr.length - 1);
        System.out.println("  ── Gamers Sorted by Skill (Merge Sort) ──");
        for (int i = 0; i < arr.length; i++)
            System.out.println("  " + (i + 1) + ". " + arr[i]);
        System.out.println();
    }

    // ── 6. Join Queue ─────────────────────────────────────────────────────────
    static void joinMatchmakingQueue() {
        System.out.print("  Enter username to add to queue: ");
        String name = sc.nextLine().trim();
        Gamer g = registry.linearSearch(name);
        if (g == null) { System.out.println("  ❌ Gamer not found. Register first.\n"); return; }
        queue.enqueue(g);
        squadPQ.add(g);
        System.out.println("  ✅ " + name + " joined the matchmaking queue!\n");
        queue.display();
        System.out.println();
    }

    // ── 7. Matchmaking ────────────────────────────────────────────────────────
    static void runMatchmaking() {
        System.out.println("  ── Running Matchmaking ──");
        if (queue.size() < 2) { System.out.println("  Need at least 2 players in queue.\n"); return; }
        String[] pair = queue.matchPair();
        String matchLog = pair[0] + " ⚔  " + pair[1] + " [" + new Date() + "]";
        history.push(matchLog);
        System.out.println("  🎮 MATCH FOUND: " + matchLog);
        System.out.println("  Remaining in queue: " + queue.size() + "\n");
    }

    // ── 8. History Stack ──────────────────────────────────────────────────────
    static void viewMatchHistory() {
        System.out.println("  ── Match History (Stack) ──");
        history.display();
        System.out.println();
        System.out.print("  Pop last match? (y/n): ");
        if (sc.nextLine().trim().equalsIgnoreCase("y")) {
            String m = history.pop();
            if (m != null) System.out.println("  Popped: " + m);
        }
        System.out.println();
    }

    // ── 9. Priority Queue ─────────────────────────────────────────────────────
    static void squadPriorityQueue() {
        System.out.println("  ── Squad Priority Queue (Max-Heap by Skill) ──");
        squadPQ.display();
        System.out.println();
        System.out.print("  Pick top player from squad? (y/n): ");
        if (sc.nextLine().trim().equalsIgnoreCase("y")) {
            Gamer top = squadPQ.poll();
            if (top != null) System.out.println("  🏆 Top pick: " + top);
        }
        System.out.println();
    }

    // ── 10. Hash Table Lobby ──────────────────────────────────────────────────
    static void gameLobby() {
        System.out.println("  ── Game Lobby (Hash Table) ──");
        System.out.println("  1. Show all lobbies");
        System.out.println("  2. Search lobby by game");
        System.out.print("  Choose: ");
        String c = sc.nextLine().trim();
        if (c.equals("1")) { lobbyTable.displayAll(); }
        else if (c.equals("2")) {
            System.out.print("  Game name: ");
            lobbyTable.displayLobby(sc.nextLine().trim());
        }
        System.out.println();
    }

    // ── 11. Chat Circular Queue ───────────────────────────────────────────────
    static void chatSimulator() {
        System.out.println("  ── Chat Simulator (Circular Queue) ──");
        System.out.println("  Current chat:");
        chat.display();
        System.out.println();
        System.out.print("  Your username: ");
        String user = sc.nextLine().trim();
        System.out.print("  Message: ");
        String msg = sc.nextLine().trim();
        chat.sendMessage(user, msg);
        System.out.println("  ✅ Sent!");
        System.out.println();
        chat.display();
        System.out.println();
    }

    // ── Seed Demo Data ────────────────────────────────────────────────────────
    static void seedData() {
        String[][] data = {
            {"NightXero",  "Valorant",  "Diamond III", "82", "true"},
            {"VortexXD",   "Apex",      "Platinum",    "71", "true"},
            {"ShadowKill", "CS2",       "Platinum",    "68", "false"},
            {"ArcticAce",  "Overwatch", "Gold",        "55", "true"},
            {"LunarRift",  "Valorant",  "Gold",        "50", "false"},
            {"PhantomMove","R6",        "Diamond",     "78", "true"},
        };
        for (String[] d : data) {
            Gamer g = new Gamer(d[0], d[1], d[2], Integer.parseInt(d[3]), Boolean.parseBoolean(d[4]));
            registry.insert(g);
            lobbyTable.addToLobby(g);
        }
        // Pre-load some chat messages
        chat.sendMessage("NightXero",  "yo bro you online rn?");
        chat.sendMessage("ZeroXSnipe", "yeah what's up");
        chat.sendMessage("NightXero",  "wanna queue Valorant?");
        chat.sendMessage("ZeroXSnipe", "LFG 🔥 I can play Sova");
        // Pre-load match history
        history.push("NightXero ⚔  VortexXD [Demo Match]");
        history.push("ShadowKill ⚔  PhantomMove [Demo Match]");
    }
}