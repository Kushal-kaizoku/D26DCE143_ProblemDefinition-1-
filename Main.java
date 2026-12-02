package club.app;

import club.model.BasicMembership;
import club.model.Freezable;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;

public class Main {

    public static void main(String[] args) throws Exception {

        Membership[] members = new Membership[4];

        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi", 1);
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("Karan", 12);

        for (int i = 0; i < members.length; i++) {
            System.out.println("Created: " + members[i].receipt());
        }

        try {
            BasicMembership tina = new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        String[] names = {"Meera", "Meera", "Karan", "Asha"};
        int[] days = {20, 15, 30, 10};

        for (int i = 0; i < names.length; i++) {

            for (int j = 0; j < members.length; j++) {

                if (members[j].getName().equals(names[i])) {

                    if (members[j] instanceof Freezable){  
                        Freezable f = (Freezable) members[j];
                        
                        f.freeze(days[j]);
                        f.freeze(days[i]);

                        System.out.println(
                            names[i] + ": frozen "
                            + f.getFrozenDays() + " day(s)"
                        );

                    } else {

                        System.out.println(
                            names[i] + ": freezing not available for "
                            + members[j].type()
                        );
                    }
                }
            }
        }

        double total = 0;

        for (int i = 0; i < members.length; i++) {
            total = total + members[i].totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());

        System.out.println("Total fees: Rs. " + String.format("%.2f", total));
    }    
}