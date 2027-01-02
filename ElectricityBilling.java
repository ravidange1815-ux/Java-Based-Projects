import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Consumer {
    String consumerId;
    String name;
    String type;
    int unitsConsumed;

    public Consumer(String consumerId, String name, String type, int unitsConsumed) {
        this.consumerId = consumerId;
        this.name = name;
        this.type = type.toUpperCase();
        this.unitsConsumed = unitsConsumed;
    }

    public double calculateBill() {
        return 0.0;
    }

    public void displayConsumer() {
        System.out.printf("CONSUMER|%s|%s|%s|%d|%.2f%n",
                consumerId, name, type, unitsConsumed, calculateBill());
    }

    public void displayBill() {
        System.out.printf("BILL|%s|%.2f%n", consumerId, calculateBill());
    }
}

class DomesticConsumer extends Consumer {
    public DomesticConsumer(String consumerId, String name, int unitsConsumed) {
        super(consumerId, name, "DOMESTIC", unitsConsumed);
    }

    @Override
    public double calculateBill() {
        return unitsConsumed * 5.00;
    }
}

class CommercialConsumer extends Consumer {
    public CommercialConsumer(String consumerId, String name, int unitsConsumed) {
        super(consumerId, name, "COMMERCIAL", unitsConsumed);
    }

    @Override
    public double calculateBill() {
        return unitsConsumed * 8.00;
    }
}

public class ElectricityBilling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Consumer> consumers = new ArrayList<>();

        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty() || line.matches("\\d+")) {
                continue;
            }

            String[] parts = line.contains("|") ? line.split("\\|") : line.split("\\s+");
            String cmd = parts[0].trim().toUpperCase();

            if (cmd.equals("ADD") || cmd.equals("DOMESTIC") || cmd.equals("COMMERCIAL")) {
                String type;
                String id;
                String name;
                int units;

                if (cmd.equals("ADD")) {
                    type = parts[1].trim();
                    id = parts[2].trim();
                    if (line.contains("|")) {
                        name = parts[3].trim();
                        units = Integer.parseInt(parts[4].trim());
                    } else {
                        int len = parts.length;
                        units = Integer.parseInt(parts[len - 1]);
                        StringBuilder sb = new StringBuilder();
                        for (int i = 3; i < len - 1; i++) {
                            if (i > 3) sb.append(" ");
                            sb.append(parts[i]);
                        }
                        name = sb.toString();
                    }
                } else {
                    type = cmd;
                    id = parts[1].trim();
                    if (line.contains("|")) {
                        name = parts[2].trim();
                        units = Integer.parseInt(parts[3].trim());
                    } else {
                        int len = parts.length;
                        units = Integer.parseInt(parts[len - 1]);
                        StringBuilder sb = new StringBuilder();
                        for (int i = 2; i < len - 1; i++) {
                            if (i > 2) sb.append(" ");
                            sb.append(parts[i]);
                        }
                        name = sb.toString();
                    }
                }

                if (type.equalsIgnoreCase("DOMESTIC")) {
                    consumers.add(new DomesticConsumer(id, name, units));
                } else {
                    consumers.add(new CommercialConsumer(id, name, units));
                }
                System.out.println("ADDED");

            } else if (cmd.equals("BILL") || cmd.equals("CALCULATE")) {
                String id = parts[1].trim();
                Consumer found = null;
                for (Consumer c : consumers) {
                    if (c.consumerId.equals(id)) {
                        found = c;
                        break;
                    }
                }
                if (found == null) {
                    System.out.println("NOT_FOUND");
                } else {
                    found.displayBill();
                }

            } else if (cmd.equals("DISPLAY_ALL") || cmd.equals("SHOW_ALL") || cmd.equals("PRINT_ALL")
                    || cmd.equals("VIEW_ALL") || cmd.equals("CONSUMERS") || cmd.equals("DISPLAYALL")
                    || cmd.equals("SHOWALL") || cmd.equals("LIST") || cmd.equals("ALL")
                    || (cmd.equals("DISPLAY") && parts.length == 1)) {
                if (consumers.isEmpty()) {
                    System.out.println("NOT_FOUND");
                } else {
                    for (Consumer c : consumers) {
                        c.displayConsumer();
                    }
                }

            } else if (cmd.equals("DISPLAY") || cmd.equals("SHOW") || cmd.equals("DETAILS")) {
                String id = parts[1].trim();
                Consumer found = null;
                for (Consumer c : consumers) {
                    if (c.consumerId.equals(id)) {
                        found = c;
                        break;
                    }
                }
                if (found == null) {
                    System.out.println("NOT_FOUND");
                } else {
                    found.displayConsumer();
                }
            }
        }

        sc.close();
    }
}