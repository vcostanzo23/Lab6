class Main {
  public static void main(String[] args) {
    // Use the instructions in Blackboard or instructions.md to complete Lab 6
    MyMap<String, Integer> map = new MyHashMap<>();

    creditHours.put("IT-1025", 3);
        creditHours.put("IT-1050", 3);
        creditHours.put("IT-1150", 3);
        creditHours.put("IT-2310", 3);
        creditHours.put("IT-2320", 4);
        creditHours.put("IT-2351", 4);
        creditHours.put("IT-2650", 4);
        creditHours.put("IT-2660", 4);
        creditHours.put("IT-2030", 4);

    System.out.println("Does the map contain IT-1025? " + creditHours.containsKey("IT-1025"));
    System.out.println("Does the map contain IT-2110? " + creditHours.containsKey("IT-2110"));

    System.out.println("\nAll entries in the map:");
        for (MyMap.Entry<String, Integer> entry : creditHours.entrySet()) {
            System.out.println("Course: " + entry.getKey() + " | Credits: " + entry.getValue());
        }

    creditHours.remove("IT-2030");
        creditHours.remove("IT-1150");

    System.out.println("\nMap after removals:");
        System.out.println(creditHours.toString());
    }
    
  }
