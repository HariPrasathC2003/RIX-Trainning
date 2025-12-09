package com.meetingroom;

import java.util.*;

abstract class MeetingRoom {
    private String roomid;
    private String organizername;
    private int durationHr;
    private double baserate;
    
    public String getRoomid() { return roomid; }
    public void setRoomid(String roomid) { this.roomid = roomid; }
    public String getOrganizername() { return organizername; }
    public void setOrganizername(String organizername) { this.organizername = organizername; }
    public int getDurationHr() { return durationHr; }
    public void setDurationHr(int durationHr) { this.durationHr = durationHr; }
    public double getBaserate() { return baserate; }
    public void setBaserate(double baserate) { this.baserate = baserate; }

    public MeetingRoom(String roomid, String organizername, int durationHr, double baserate) {
        this.roomid = roomid;
        this.organizername = organizername;
        this.durationHr = durationHr;
        this.baserate = baserate;
    }

    abstract double calculateCost();
    abstract void displayDetails();
}

// Small Room
class SmallRoom extends MeetingRoom {
    private int maxCapacity;

    public SmallRoom(String roomid, String organizername, int durationHr, double baserate, int maxc) {
        super(roomid, organizername, durationHr, baserate);
        this.maxCapacity = maxc;
    }

    @Override
    double calculateCost() {
        return getDurationHr() * getBaserate();
    }

    @Override
    void displayDetails() {
        System.out.println("\nSmall Booking Room:");
        System.out.println("ID: " + getRoomid());
        System.out.println("Organizer: " + getOrganizername());
        System.out.println("Max Capacity: " + maxCapacity);
        System.out.println("Total Cost: " + calculateCost());
    }
}

// Medium Room
class MediumRoom extends MeetingRoom {
    private boolean hasProjector;

    public MediumRoom(String roomid, String organizername, int durationHr, double baserate, boolean hasProjector) {
        super(roomid, organizername, durationHr, baserate);
        this.hasProjector = hasProjector;
    }

    @Override
    double calculateCost() {
        return getDurationHr() * getBaserate() + (hasProjector ? 200 : 0);
    }

    @Override
    void displayDetails() {
        System.out.println("\nMedium Booking Room:");
        System.out.println("ID: " + getRoomid());
        System.out.println("Organizer: " + getOrganizername());
        System.out.println("Has Projector: " + hasProjector);
        System.out.println("Total Cost: " + calculateCost());
    }
}

// Large Room
class LargeRoom extends MeetingRoom {
    private boolean hasVideoCon;
    private boolean cateringInc;

    public LargeRoom(String roomid, String organizername, int durationHr, double baserate, boolean hasVideoCon, boolean cateringInc) {
        super(roomid, organizername, durationHr, baserate);
        this.hasVideoCon = hasVideoCon;
        this.cateringInc = cateringInc;
    }

    @Override
    double calculateCost() {
        double total = getDurationHr() * getBaserate();
        if (hasVideoCon) total += 500;
        if (cateringInc) total += 1000;
        return total;
    }

    @Override
    void displayDetails() {
        System.out.println("\nLarge Booking Room:");
        System.out.println("ID: " + getRoomid());
        System.out.println("Organizer: " + getOrganizername());
        System.out.println("Video Conference: " + hasVideoCon);
        System.out.println("Catering Included: " + cateringInc);
        System.out.println("Total Cost: " + calculateCost());
    }
}

class MeetingManagementSystem {
    private List<MeetingRoom> rooms = new ArrayList<>();

    public void add(MeetingRoom room) {
        rooms.add(room);
        System.out.println("Booking Added Successfully!");
    }

    public void display() {
        if (rooms.isEmpty()) {
            System.out.println("No Bookings Available.");
            return;
        }
        for (MeetingRoom room : rooms) {
            room.displayDetails();
        }
    }

    public void search(String id) {
        for (MeetingRoom room : rooms) {
            if (room.getRoomid().equals(id)) {
                room.displayDetails();
                return;
            }
        }
        System.out.println("Booking not found!");
    }

    public void update(String id, Scanner sc) {
        for (MeetingRoom room : rooms) {
            if (room.getRoomid().equals(id)) {
                System.out.print("Enter new Organizer Name: ");
                room.setOrganizername(sc.next());
                System.out.print("Enter new Duration (hours): ");
                room.setDurationHr(sc.nextInt());
                System.out.print("Enter new Base Rate: ");
                room.setBaserate(sc.nextDouble());
                System.out.println("Booking Updated Successfully!");
                return;
            }
        }
        System.out.println("Booking not found!");
    }

    public void delete(String id) {

Iterator<MeetingRoom> itr = rooms.iterator();
    while (itr.hasNext()) {
        MeetingRoom room = itr.next();
        if (room.getRoomid().equals(id)) {
            itr.remove(); // Safe removal
            System.out.println("Deleted Successfully");
            return;
        }
    }
    System.out.println("Booking not found!");

    }
}

