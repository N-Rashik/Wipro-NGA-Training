package com.wipro3;
import java.util.PriorityQueue;

class Patient implements Comparable<Patient> {
    String name;
    String condition;
    int priority;

    public Patient(String name, String condition, int priority) {
        this.name = name;
        this.condition = condition;
        this.priority = priority;
    }

    @Override
    public int compareTo(Patient other) {
        // Lower priority number means higher urgency
        return Integer.compare(this.priority, other.priority);
    }

    @Override
    public String toString() {
        return name + " - " + condition + " - Priority " + priority;
    }
}

public class PriorityQueueExample {
    public static void main(String[] args) {
        PriorityQueue<Patient> queue = new PriorityQueue<>();

        queue.add(new Patient("rashik", "Fever", 3));
        queue.add(new Patient("gowshik", "Stomach Infection", 1));
        queue.add(new Patient("sanjay", "Heart Attack", 1));

        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
    }
}
