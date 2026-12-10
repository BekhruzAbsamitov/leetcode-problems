package arrays_and_hashing.easy;

import java.util.HashSet;
import java.util.Set;

public class UniqueEmailAddresses {

    public static void main(String[] args) {
        System.out.println(numUniqueEmails(new String[]{"test.email+alex@neetcode.com", "test.e.mail+bob.cathy@neetcode.com", "testemail+david@nee.tcode.com"}));
    }

    public static int numUniqueEmails(String[] emails) {
        Set<String> set = new HashSet<>();
        for (String email : emails) {
            int atInx = email.indexOf('@');
            String domain = email.substring(atInx);
            email = email.substring(0, atInx).replace(".", "");
            int plusIdx = email.indexOf("+");
            String unique = plusIdx != -1 ? email.substring(0, plusIdx) : email;
            set.add(unique.concat(domain));
        }

        return set.size();
    }
}
