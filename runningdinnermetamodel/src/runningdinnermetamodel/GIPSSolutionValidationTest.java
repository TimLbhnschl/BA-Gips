package runningdinnermetamodel;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


public class GIPSSolutionValidationTest {


    static Map<String, Integer> mappingSearch = new HashMap<>();
    static Map<String, String> mappingCourses = new HashMap<>();

    public static void main(String[] args) throws IOException {
		String folder = args[0];
		
        String pathTeams = "./resources/" + folder + "/teamsGIPSSolution.csv";
        String pathCourses = "./resources/" + folder + "/coursesGIPSSolution.csv";
    	
        final List<String> linesTeams = new ArrayList<>();
        for (String l : Files.readAllLines(Paths.get(pathTeams), StandardCharsets.UTF_8)) {
            if (!l.isBlank())
                linesTeams.add(l);
        }

        final String[] header = linesTeams.get(0).split(";", -1);
        for (int i = 0; i < header.length; i++) {
            mappingSearch.put(header[i].trim(), i);
        }
        linesTeams.remove(0);

        final List<String> linesCourses = new ArrayList<>();
        for (String l : Files.readAllLines(Paths.get(pathCourses), StandardCharsets.UTF_8)) {
            if (!l.isBlank())
                linesCourses.add(l);
        }
        
        for (int i = 1; i < linesCourses.size(); i++) {
            final String[] course = linesCourses.get(i).split(";", -1);
            mappingCourses.put(course[0].trim(), course[1].trim());
        }
        List<Team> teams = new ArrayList<>();
        for (String line : linesTeams) {
            teams.add(parseTeam(line.split(";", -1)));
        }

        if (!hasCorrectRoleDistribution(teams)) {
            System.out.println("GIPS Solution not valid!");
            return;
        }
        boolean valid = hasEqualNumberOfMeals();

        Map<String, List<Team>> hostsByCourse = new HashMap<>();
        Map<String, List<Team>> guestsByCourse = new HashMap<>();
        for (String course : mappingCourses.keySet()) {
            hostsByCourse.put(course, new ArrayList<>());
            guestsByCourse.put(course, new ArrayList<>());
        }
        for (Team team : teams) {
            for (String course : team.hostCourses()) {
                hostsByCourse.get(course).add(team);
            }
            for (String course : team.guestCourses()) {
                guestsByCourse.get(course).add(team);
            }
        }

        if (!hasCorrectCourseStructure(hostsByCourse, guestsByCourse)) {
            System.out.println("GIPS Solution not valid!");
            return;
        }
        if (!eachPairMeetsAtMostOnce(hostsByCourse, guestsByCourse)) {
            valid = false;
        }
        if (!hasThreeDifferentMeals(teams)) {
            valid = false;
        }
        if (!hasCommonLanguage(hostsByCourse, guestsByCourse)) {
            valid = false;
        }
        if (!hasNoEnvironmentalAllergyConflicts(hostsByCourse, guestsByCourse)) {
            valid = false;
        }

        if (valid) {
            System.out.println("GIPS Solution valid!");
        } else {
            System.out.println("GIPS Solution not valid!");
        }
    }

    private static Team parseTeam(String[] fields) {
        return new Team(
                get(fields, "Name"),
                parseValues(get(fields, "Language")),
                parseValues(get(fields, "Environment")),
                parseValues(get(fields, "EnvironmentalAllergies")),
                parseReferences(get(fields, "hosts")),
                parseReferences(get(fields, "isGuestAt")));
    }

    private static List<String> parseReferences(String value) {
        if (value.isBlank()) {
            return List.of();
        }
        List<String> references = new ArrayList<>();
        for (String reference : value.split(",")) {
            if (!reference.isBlank()) {
                references.add(reference.trim());
            }
        }
        return references;
    }

    private static Set<String> parseValues(String value) {
        Set<String> values = new HashSet<>();
        for (String item : value.split(",")) {
            if (!item.isBlank()) {
                values.add(item.trim().toLowerCase());
            }
        }
        return values;
    }

    private static boolean hasCorrectRoleDistribution(List<Team> teams) {
        boolean valid = true;
        for (Team team : teams) {
            if (team.hostCourses().size() != 1 || team.guestCourses().size() != 2) {
                System.out.printf("HC1: %s has %d host assignment(s) and %d guest assignment(s).%n",
                        team.name(), team.hostCourses().size(), team.guestCourses().size());
                valid = false;
            }
            for (String course : team.hostCourses()) {
                if (!mappingCourses.containsKey(course)) {
                    System.out.printf("HC1: %s hosts unknown course %s.%n", team.name(), course);
                    valid = false;
                }
            }
            for (String course : team.guestCourses()) {
                if (!mappingCourses.containsKey(course)) {
                    System.out.printf("HC1: %s visits unknown course %s as a guest.%n", team.name(), course);
                    valid = false;
                }
            }
        }
        return valid;
    }

    private static boolean hasCorrectCourseStructure(Map<String, List<Team>> hostsByCourse, Map<String, List<Team>> guestsByCourse) {
        boolean valid = true;
        for (String course : mappingCourses.keySet()) {
            List<Team> hosts = hostsByCourse.get(course);
            List<Team> guests = guestsByCourse.get(course);
            if (hosts == null || guests == null) {
                System.out.printf("HC3: %s is missing its course assignment lists.%n", course);
                valid = false;
                continue;
            }
            Set<String> participants = new HashSet<>();
            for (Team team : hosts) {
                participants.add(team.name());
            }
            for (Team team : guests) {
                participants.add(team.name());
            }
            if (hosts.size() != 1) {
                System.out.printf("HC3: %s must have exactly one host, but has %d.%n", course, hosts.size());
                valid = false;
            }
            if (guests.size() != 2) {
                System.out.printf("HC3: %s must have exactly two guests, but has %d.%n", course, guests.size());
                valid = false;
            }
            if (participants.size() != 3) {
                System.out.printf("HC3: %s has %d host(s), %d guest(s), and %d distinct team(s).%n",
                        course, hosts.size(), guests.size(), participants.size());
                valid = false;
            }
        }
        return valid;
    }

    private static boolean eachPairMeetsAtMostOnce(Map<String, List<Team>> hostsByCourse, Map<String, List<Team>> guestsByCourse) {
        boolean valid = true;
        Map<String, String> courseByPair = new HashMap<>();
        for (String course : mappingCourses.keySet()) {
            List<Team> participants = new ArrayList<>(hostsByCourse.get(course));
            participants.addAll(guestsByCourse.get(course));
            Set<String> pairsInCourse = new HashSet<>();
            for (int i = 0; i < participants.size(); i++) {
                for (int j = i + 1; j < participants.size(); j++) {
                    String first = participants.get(i).name();
                    String second = participants.get(j).name();
                    if (first.equals(second)) {
                        continue;
                    }
                    String pair = first.compareTo(second) < 0
                            ? first + "|" + second
                            : second + "|" + first;
                    if (pairsInCourse.add(pair)) {
                        String previousCourse = courseByPair.putIfAbsent(pair, course);
                        if (previousCourse != null) {
                            System.out.printf("HC2: %s and %s meet in both %s and %s.%n",
                                    first, second, previousCourse, course);
                            valid = false;
                        }
                    }
                }
            }
        }
        return valid;
    }

    private static boolean hasThreeDifferentMeals(List<Team> teams) {
        boolean valid = true;
        Set<String> requiredMeals = Set.of("starter", "main", "dessert");
        for (Team team : teams) {
            List<String> meals = new ArrayList<>();
            for (String course : team.hostCourses()) {
                meals.add(mappingCourses.get(course).toLowerCase());
            }
            for (String course : team.guestCourses()) {
                meals.add(mappingCourses.get(course).toLowerCase());
            }
            if (meals.size() != 3 || !new HashSet<>(meals).equals(requiredMeals)) {
                System.out.printf("HC5: %s does not attend exactly one Starter, Main, and Dessert (meals: %s).%n",
                        team.name(), meals);
                valid = false;
            }
        }
        return valid;
    }

    private static boolean hasCommonLanguage(Map<String, List<Team>> hostsByCourse, Map<String, List<Team>> guestsByCourse) {
        boolean valid = true;
        for (String course : mappingCourses.keySet()) {
            List<Team> participants = new ArrayList<>(hostsByCourse.get(course));
            participants.addAll(guestsByCourse.get(course));
            Set<String> commonLanguages = null;
            for (Team team : participants) {
                if (commonLanguages == null) {
                    commonLanguages = new HashSet<>(team.languages());
                } else {
                    commonLanguages.retainAll(team.languages());
                }
            }
            if (commonLanguages == null || commonLanguages.isEmpty()) {
                System.out.printf("HC6: %s has no language shared by all participating teams.%n", course);
                valid = false;
            }
        }
        return valid;
    }

    private static boolean hasNoEnvironmentalAllergyConflicts(Map<String, List<Team>> hostsByCourse, Map<String, List<Team>> guestsByCourse) {
        boolean valid = true;
        for (String course : mappingCourses.keySet()) {
            List<Team> hosts = hostsByCourse.get(course);
            Team host = hosts.get(0);
            for (Team guest : guestsByCourse.get(course)) {
                Set<String> conflicts = new HashSet<>(host.environment());
                conflicts.retainAll(guest.environmentalAllergies());
                if (!conflicts.isEmpty()) {
                    System.out.printf("HC8: %s hosts %s despite guest %s being allergic to %s.%n",
                            host.name(), course, guest.name(), conflicts);
                    valid = false;
                }
            }
        }
        return valid;
    }

    private static boolean hasEqualNumberOfMeals() {
        int mealStarterCount = 0;
        int mealMainCount = 0;
        int mealDessertCount = 0;

        for (String course : mappingCourses.values()) {
            switch (course) {
                case "Starter":
                    mealStarterCount++;
                    break;
                case "Main":
                    mealMainCount++;
                    break;
                case "Dessert":
                    mealDessertCount++;
                    break;
                default:
                    break;
            }
        }
        if (mealStarterCount != mealMainCount || mealStarterCount != mealDessertCount || mealMainCount != mealDessertCount) {
            System.out.println("Number of meals is not equal: Starter: " + mealStarterCount + ", Main: " + mealMainCount + ", Dessert: " + mealDessertCount);
            return false;
        }
        return true;
    }


    private static String get(String[] f, String name) {
        Integer index = mappingSearch.get(name);
        return (index == null || index >= f.length) ? "" : f[index].trim();
	}

    private record Team(
            String name,
            Set<String> languages,
            Set<String> environment,
            Set<String> environmentalAllergies,
            List<String> hostCourses,
            List<String> guestCourses) {
    }
}