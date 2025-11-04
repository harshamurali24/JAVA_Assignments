import java.util.ArrayList;
import java.util.Collections;

public class HarshaM_22MIY0043 {
    public static void main(String[] args) {
        // a) Create five elements on university names and another five on school names
        ArrayList<String> universities = new ArrayList<>();
        universities.add("Srm");
        universities.add("Sriram");
        universities.add("VIT");
        universities.add("Jain");
        universities.add("Christ");

        ArrayList<String> schools = new ArrayList<>();
        schools.add("Seshas");
        schools.add("Holy angels");
        schools.add("Holy cross");
        schools.add("Emerald valley");
        schools.add("Cluny");

        // b) Add all the ten elements into one list
        ArrayList<String> institutions = new ArrayList<>();
        institutions.addAll(universities);
        institutions.addAll(schools);

        System.out.println("List after adding all elements: " + institutions);

        // c) Remove first occurrence of ‘vit’ element
        institutions.remove("VIT");

        System.out.println("List after removing 'vit': " + institutions);

        // d) Reverse the list
        Collections.reverse(institutions);

        System.out.println("List after reversing: " + institutions);

        // e) Search for ‘International School’ in list
        boolean containsInternationalSchool = institutions.contains("International School");
        System.out.println("Contains 'International School': " + containsInternationalSchool);

        // f) Retrieve the fifth index element
        String fifthElement = institutions.get(5);
        System.out.println("Fifth index element: " + fifthElement);

        // g) Change all the elements to lower case
        for (int i = 0; i < institutions.size(); i++) {
            institutions.set(i, institutions.get(i).toLowerCase());
        }

        System.out.println("Final list: " + institutions);
    }
}
