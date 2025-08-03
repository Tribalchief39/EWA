import java.util.*;

class SupportQueue {

    
    LinkedList<String> queue = new LinkedList<>();

    
    void addCustomer(String name) {
        queue.add(name);
        System.out.println("-------------------------------------");
        System.out.println("| " + name + " has been added to the support queue.");
        System.out.println("-------------------------------------");
    }

    
    String serveCustomer() {
        if (!queue.isEmpty()) {
            String served = queue.poll();
            System.out.println("-------------------------------------");
            System.out.println("| Serving customer: " + served);
            System.out.println("-------------------------------------");
            return served;
        } else {
            System.out.println("-------------------------------------");
            System.out.println("| No customers to serve.");
            System.out.println("-------------------------------------");
            return null;
        }
    }

    
    String peekNextCustomer() {
        if (!queue.isEmpty()) {
            String next = queue.peek();
            System.out.println("-------------------------------------");
            System.out.println("| Next customer in line: " + next);
            System.out.println("-------------------------------------");
            return next;
        } else {
            System.out.println("-------------------------------------");
            System.out.println("| Queue is empty.");
            System.out.println("-------------------------------------");
            return null;
        }
    }

    
    void printQueue() {
        System.out.println("-------------------------------------");
        System.out.println("| Current Support Queue:");
        for (String name : queue) {
            System.out.println("| " + name);
        }
        if (queue.isEmpty()) {
            System.out.println("| (No customers in queue)");
        }
        System.out.println("-------------------------------------");
    }

    
    void reAddCustomerToEnd(String name) {
        queue.addLast(name);
        System.out.println("-------------------------------------");
        System.out.println("| " + name + " has been re-added at the end.");
        System.out.println("-------------------------------------");
    }

    
    void prioritizeCustomer(String name) {
        if (queue.remove(name)) {
            queue.addFirst(name);
            System.out.println("-------------------------------------");
            System.out.println("| " + name + " has been prioritized to the front.");
            System.out.println("-------------------------------------");
        } else {
            System.out.println("-------------------------------------");
            System.out.println("| " + name + " not found in queue.");
            System.out.println("-------------------------------------");
        }
    }

    
    public static void main(String[] args) {

        System.out.println("***** WELCOME TO ONLINE SUPPORT QUEUE *****");

        SupportQueue support = new SupportQueue();

    
        support.addCustomer("Ansh");
        support.addCustomer("Megha");
        support.addCustomer("Gurnoor");
        support.addCustomer("Palak");
        support.addCustomer("Aryan Gola");
        support.addCustomer("Abhishek");

        
        support.printQueue();

        support.serveCustomer();
        support.serveCustomer();

        support.printQueue();

        support.peekNextCustomer();

        support.reAddCustomerToEnd("Megha");

        support.printQueue();

        support.prioritizeCustomer("Ansh");

        support.printQueue();
    }
}
