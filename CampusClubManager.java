import java.util.ArrayList;
import java.util.List;


class Member {
    private final int id;
    private final String name;
    private final String department;

    public Member(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }

    
    public String getRole() {
        return "Member";
    }

    public String getResponsibilities() {
        return "Attend club meetings and take part in events";
    }

   
    public boolean canApproveEvents() { return false; }
    public boolean canManageFunds() { return false; }
    public boolean canAssignTasks() { return false; }

    // Role-specific extra information shown in the summary
    public String getExtraInfo() {
        return "-";
    }
}


class President extends Member {
    private final String term;
    private int eventsApproved = 0;

    public President(int id, String name, String department, String term) {
        super(id, name, department);
        this.term = term;
    }

    public void approveEvent(String eventName) {
        eventsApproved++;
        System.out.println("[President] " + getName() + " approved event: " + eventName);
    }

    @Override
    public String getRole() { return "President"; }

    @Override
    public String getResponsibilities() {
        return "Lead the club, approve events, and assign tasks to members";
    }

    @Override
    public boolean canApproveEvents() { return true; }

    @Override
    public boolean canAssignTasks() { return true; }

    @Override
    public String getExtraInfo() {
        return "Term: " + term + ", Events approved: " + eventsApproved;
    }
}


class Treasurer extends Member {
    private double balance;

    public Treasurer(int id, String name, String department, double openingBalance) {
        super(id, name, department);
        this.balance = openingBalance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("[Treasurer] Deposit must be a positive amount.");
            return;
        }
        balance += amount;
        System.out.println("[Treasurer] " + getName() + " deposited Rs. " + amount);
    }

    public void spend(double amount, String purpose) {
        if (amount <= 0 || amount > balance) {
            System.out.println("[Treasurer] Cannot spend Rs. " + amount + " on " + purpose
                    + " (balance: Rs. " + balance + ")");
            return;
        }
        balance -= amount;
        System.out.println("[Treasurer] " + getName() + " spent Rs. " + amount + " on " + purpose);
    }

    public double getBalance() { return balance; }

    @Override
    public String getRole() { return "Treasurer"; }

    @Override
    public String getResponsibilities() {
        return "Manage the club budget, record income and expenses";
    }

    @Override
    public boolean canManageFunds() { return true; }

    @Override
    public String getExtraInfo() {
        return "Balance: Rs. " + balance;
    }
}


class Volunteer extends Member {
    private int hoursLogged = 0;

    public Volunteer(int id, String name, String department) {
        super(id, name, department);
    }

    public void logHours(int hours) {
        if (hours <= 0) {
            System.out.println("[Volunteer] Hours must be positive.");
            return;
        }
        hoursLogged += hours;
        System.out.println("[Volunteer] " + getName() + " logged " + hours + " hour(s)");
    }

    public int getHoursLogged() { return hoursLogged; }

    @Override
    public String getRole() { return "Volunteer"; }

    @Override
    public String getResponsibilities() {
        return "Help set up and run events, and log volunteering hours";
    }

    @Override
    public String getExtraInfo() {
        return "Hours logged: " + hoursLogged;
    }
}


public class CampusClubManager {

    public static void main(String[] args) {
        
        President president = new President(1, "Aarav Sharma", "AI&ML", "2026-27");
        Treasurer treasurer = new Treasurer(2, "Neha Patil", "Computer Engg", 15000);
        Volunteer volunteer1 = new Volunteer(3, "Rohan Mehta", "IT");
        Volunteer volunteer2 = new Volunteer(4, "Sana Khan", "AI&ML");
        Member member = new Member(5, "Kabir Joshi", "Mechanical");

        
        List<Member> members = new ArrayList<>();
        members.add(president);
        members.add(treasurer);
        members.add(volunteer1);
        members.add(volunteer2);
        members.add(member);

        
        System.out.println("=== Club Activity ===");
        president.approveEvent("Hackathon 2026");
        treasurer.deposit(5000);
        treasurer.spend(8000, "hackathon prizes");
        treasurer.spend(50000, "sound system");
        volunteer1.logHours(4);
        volunteer2.logHours(6);
        volunteer1.logHours(2);

        
        System.out.println();
        System.out.println("=== Campus Club Member Summary ===");
        System.out.printf("%-4s %-15s %-15s %-10s%n", "ID", "Name", "Department", "Role");
        System.out.println("-".repeat(48));
        for (Member m : members) {
            System.out.printf("%-4d %-15s %-15s %-10s%n",
                    m.getId(), m.getName(), m.getDepartment(), m.getRole());
        }

        
        System.out.println();
        System.out.println("=== Roles and Permissions ===");
        for (Member m : members) {
            System.out.println(m.getName() + " (" + m.getRole() + ")");
            System.out.println("  Responsibilities : " + m.getResponsibilities());
            System.out.println("  Approve events   : " + (m.canApproveEvents() ? "Yes" : "No"));
            System.out.println("  Manage funds     : " + (m.canManageFunds() ? "Yes" : "No"));
            System.out.println("  Assign tasks     : " + (m.canAssignTasks() ? "Yes" : "No"));
            System.out.println("  Details          : " + m.getExtraInfo());
            System.out.println();
        }
    }
}