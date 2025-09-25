import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Solution {

    static class Student {
        private final int id;
        private final String name;
        private final double cgpa;

        public Student(int id, String name, double cgpa) {
            this.id = id;
            this.name = name;
            this.cgpa = cgpa;
        }

        public int getID() {
            return id;
        }

        public String getName() {
            return name;
        }

        public double getCGPA() {
            return cgpa;
        }
    }

    static class Priorities {
        public List<Student> getStudentsList(List<String> events) {
            PriorityQueue<Student> queue = new PriorityQueue<>((a, b) -> {
                if (Double.compare(b.getCGPA(), a.getCGPA()) != 0) {
                    return Double.compare(b.getCGPA(), a.getCGPA());
                } else if (!a.getName().equals(b.getName())) {
                    return a.getName().compareTo(b.getName());
                } else {
                    return Integer.compare(a.getID(), b.getID());
                }
            });
            for (String event : events) {
                if (event.startsWith("ENTER")) {
                    String[] parts = event.split("\\s+");
                    String name = parts[1];
                    double cgpa = Double.parseDouble(parts[2]);
                    int id = Integer.parseInt(parts[3]);
                    queue.add(new Student(id, name, cgpa));
                } else if (event.equals("SERVED")) {
                    queue.poll();
                }
            }
            List<Student> remaining = new ArrayList<>();
            while (!queue.isEmpty()) {
                remaining.add(queue.poll());
            }
            return remaining;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalEvents = Integer.parseInt(sc.nextLine());
        List<String> events = new ArrayList<>();
        for (int i = 0; i < totalEvents; i++) {
            events.add(sc.nextLine());
        }
        Priorities p = new Priorities();
        List<Student> students = p.getStudentsList(events);

        if (students.isEmpty()) {
            System.out.println("EMPTY");
        } else {
            for (Student st : students) {
                System.out.println(st.getName());
            }
        }
        sc.close();
    }
}
