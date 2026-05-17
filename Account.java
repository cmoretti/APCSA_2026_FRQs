/*
  Build as: javac Account.java;
  Run as: java -ea Account
*/
import java.util.ArrayList;

public class Account
{
    private static ArrayList<String> inUse = new ArrayList<String>();; // only for testing
    private String username;
    /**
     * Creates a username based on the parameter requestedName. If the
     * username is unavailable, appends successive integers, beginning
     * with 1, to requestedName until an available username is found,
     * as described in part (a).
     */
    public Account(String requestedName)
    {
        int i = 1;
        String newRequest = requestedName;
        while(!isAvailable(newRequest)) {
                newRequest = requestedName + i;
                i++;
        }
        username = newRequest;
        inUse.add(newRequest); // only for testing, not part of solution
    }

    /**
     * Returns true if the parameter str is an available username;
     * returns false otherwise.
     */
    public static boolean isAvailable(String str)
    {
        return !inUse.contains(str);
    }

    /**
     * Returns a shortened version of username with each hyphen ("-")
     * and the character before it removed, as described in part (b)
     * Preconditions: username does not start or end with a hyphen.
     * username does not contain consecutive hyphens.
     * username.length() >= 2
     * Postcondition: username is unchanged.
     */
    public String getShortenedName()
    {
        int h;
        String shortname = "";
        String chunk = username;
        while((h = chunk.indexOf('-')) != -1) {
            shortname += chunk.substring(0, h-1);
            chunk = chunk.substring(h+1);
        }
        shortname += chunk;
        return shortname;
    }

    public static void main(String[] args) {
        Account SammyB = new Account("SammyB");
        assert SammyB.getShortenedName().equals("SammyB");
        Account SammyB1 = new Account("SammyB");
        assert SammyB1.getShortenedName().equals("SammyB1");
        Account SammyB2 = new Account("SammyB");
        assert SammyB2.getShortenedName().equals("SammyB2");
        Account SammyB3 = new Account("SammyB");
        assert SammyB3.getShortenedName().equals("SammyB3");
        Account aml = new Account("Amy-Marie-Lin");
        assert aml.getShortenedName().equals("AmMariLin") : aml.username + " " + aml.getShortenedName();
        Account xyz = new Account("x-y-z");
        assert xyz.getShortenedName().equals("z") : xyz.username + " " + xyz.getShortenedName();
    }

}
