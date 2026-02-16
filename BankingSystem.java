import java.util.*;

// ENUMS
enum ActionType {
    DEPOSIT, WITHDRAW, TRANSFER, LOGIN, LOGOUT;

//    Converts user input string to enum value
    public static ActionType from(String s) {
        return valueOf(s.toUpperCase());
    }
}

// MODEL class
class LogEntry {
    private final int id;
    private final String account;
    private final ActionType action;

    public LogEntry(int id, String account, ActionType action) {
        this.id = id;
        this.account = account;
        this.action = action;
    }

    public String getAccount() {
        return account;
    }

//    String representation of log
    @Override
    public String toString() {
        return "ID=" + id + ", Acc=" + account + ", Action=" + action;
    }
}

// INTERFACE -> Defines contract for log operations
interface LogService {
    void add(String acc, ActionType action);
    List<LogEntry> byAccount(String acc);
    List<LogEntry> recent(int n);
}

// SERVICE implementation
class LogManager implements LogService {
    private int counter = 1;
    private final Map<String, List<LogEntry>> map = new HashMap<>();
    private final Deque<LogEntry> deque = new ArrayDeque<>();

    public void add(String acc, ActionType action) {
        LogEntry log = new LogEntry(counter++, acc, action);
        map.computeIfAbsent(acc, k -> new ArrayList<>()).add(log);
        deque.addFirst(log); // latest at front
        System.out.println("Log added!");
    }

    public List<LogEntry> byAccount(String acc) {
        return map.getOrDefault(acc, new ArrayList<>());
    }

    public List<LogEntry> recent(int n) {
        List<LogEntry> res = new ArrayList<>();
        int count = 0;
        for (LogEntry l : deque) {
            if (count++ == n) break;
            res.add(l);
        }
        return res;
    }
}

// DRIVER class
public class BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LogService service = new LogManager();
        while (true) {
            System.out.println("\n1. Add");
            System.out.println("2. By Account");
            System.out.println("3. Recent");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();
            if (ch == 1) {
                System.out.print("Account: ");
                String acc = sc.nextLine();
                System.out.print("Action: ");
                String actionInput = sc.nextLine();
                ActionType action = ActionType.from(actionInput);
                service.add(acc, action);
            }
            else if (ch == 2) {
                System.out.print("Account: ");
                String acc = sc.nextLine();
                List<LogEntry> logs = service.byAccount(acc);
                if (logs.isEmpty()) {
                    System.out.println("No logs found.");
                }
                else {
                    for (LogEntry log : logs) {
                        System.out.println(log);
                    }
                }
            }
            else if (ch == 3) {
                System.out.print("N: ");
                int n = sc.nextInt();
                List<LogEntry> recentLogs = service.recent(n);
                if (recentLogs.isEmpty()) {
                    System.out.println("No logs available.");
                }
                else {
                    for (LogEntry log : recentLogs) {
                        System.out.println(log);
                    }
                }
            }
            else if (ch == 4) {
                System.out.println("Exiting...");
                break;
            }
            else {
                System.out.println("Invalid choice!");
            }
        }
    }
}
