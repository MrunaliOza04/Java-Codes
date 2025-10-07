package Multithreading.Thread_Prob9;
/*Ticket Booking System 🎟️
Imagine we have only 1 movie ticket left.
Two people (threads) try to book it at the same time.
Without synchronization → both threads may think the ticket is available → result: double booking (wrong).
With synchronization → only one thread gets the ticket → result: correct booking. */
public class Synchronization  {
    int ticket =1;

    public synchronized void ticketCounter(String person){
        if (ticket>0){
            System.out.println(person+ " Booked the ticket");
            ticket--;
        }else {
            System.out.println(person+ " could NOT book the ticket. Sold out!");
        }
    }

    public static void main(String[] args) {
        Synchronization s = new Synchronization();
        Thread person1 = new Thread(() -> s.ticketCounter("Mrunali"));
        Thread person2 = new Thread(() -> s.ticketCounter("Prathmesh"));

        person1.start();
        person2.start();
    }

}
