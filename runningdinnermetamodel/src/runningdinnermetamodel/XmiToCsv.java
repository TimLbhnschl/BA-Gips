package runningdinnermetamodel;


import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

public class XmiToCsv {

    public static void main(String[] args) {
        try {
        	    String folder = args[0];
        	    
            Path xmiPath = Path.of("./resources/" + folder + "/model-out.xmi");
            Document document = loadXmi(xmiPath);
            Solution solution = extractSolution(document);

            System.out.println("Teams: " + solution.teams().size());
            System.out.println("Gruppen: " + solution.groups().size());
            System.out.println("Kurse: " + solution.courses().size());

            exportTeamsXmiToCsv(solution, Path.of("./resources/" + folder + "/teamsGIPSSolution.csv"));
            exportCoursesXmiToCsv(solution, Path.of("./resources/" + folder + "/coursesGIPSSolution.csv"));
            System.out.println("Erfolgreich!");
        } catch (ParserConfigurationException | SAXException | IOException ex) {
            System.getLogger(XmiToCsv.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    private static Document loadXmi(Path xmiPath)
            throws ParserConfigurationException, SAXException, IOException {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        return builder.parse(xmiPath.toFile());
    }

    private static Solution extractSolution(Document document) {
        return new Solution(
                getElements(document, "teams"),
                getElements(document, "groups"),
                getElements(document, "Course"),
                getElements(document, "Languages"),
                getElements(document, "criticalAllergies"));
    }

    private static List<Element> getElements(Document document, String tagName) {
        NodeList nodes = document.getElementsByTagName(tagName);
        List<Element> elements = new ArrayList<>();
        for (int i = 0; i < nodes.getLength(); i++) {
            elements.add((Element) nodes.item(i));
        }
        return elements;
    }

    private static void exportTeamsXmiToCsv(Solution solution, Path csvPath) throws IOException {
        try (var writer = Files.newBufferedWriter(csvPath, StandardCharsets.UTF_8)) {
            writer.write("Name;Language;EatingHabit;Environment;EnvironmentalAllergies;FoodAllergies;hosts;mealType;isGuestAt;group");
            writer.newLine();

            for (Element team : solution.teams()) {
                String teamId = team.getAttribute("name");
                String teamName = "Team" + (teamId.length() == 1 ? "0" : "") + teamId;
                writer.write(String.join(";",
                        teamName,
                        resolveNames(team.getAttribute("speaks"), "//@Languages.", solution.languages(), "Name"),
                        team.getAttribute("eatingHabit"),
                        resolveNames(team.getAttribute("hasCriticalAllergiesAtHome"), "//@criticalAllergies.",
                                solution.criticalAllergies(), "Name"),
                        resolveNames(team.getAttribute("isAllergicToCriticalAllergie"), "//@criticalAllergies.",
                                solution.criticalAllergies(), "Name"),
                        team.getAttribute("foodAllergies"),
                        resolveCourseNames(team.getAttribute("hosts"), solution.courses()),
                        resolveMealTypes(team.getAttribute("hosts"), solution.courses()),
                        resolveCourseNames(team.getAttribute("isGuestAt"), solution.courses()),
                        resolveGroupName(team.getAttribute("group"), solution.groups())));
                writer.newLine();
            }
        }
    }

    private static void exportCoursesXmiToCsv(Solution solution, Path csvPath) throws IOException {
        try (var writer = Files.newBufferedWriter(csvPath, StandardCharsets.UTF_8)) {
            writer.write("Name;Meal");
            writer.newLine();

            for (Element course : solution.courses()) {
                writer.write(String.join(";",
                        formatCourseName(course),
                        course.getAttribute("meal")));
                writer.newLine();
            }
        }
    }

    private static String resolveCourseNames(String references, List<Element> courses) {
        if (references.isBlank()) {
            return "";
        }

        List<String> courseNames = new ArrayList<>();
        for (String reference : references.trim().split("\\s+")) {
            int index = parseReferenceIndex(reference, "//@Course.", courses.size());
            courseNames.add(formatCourseName(courses.get(index)));
        }
        return String.join(",", courseNames);
    }

    private static String resolveMealTypes(String references, List<Element> courses) {
        if (references.isBlank()) {
            return "";
        }

        List<String> mealTypes = new ArrayList<>();
        for (String reference : references.trim().split("\\s+")) {
            int index = parseReferenceIndex(reference, "//@Course.", courses.size());
            mealTypes.add(courses.get(index).getAttribute("meal"));
        }
        return String.join(",", mealTypes);
    }

    private static String resolveGroupName(String reference, List<Element> groups) {
        if (reference.isBlank()) {
            return "";
        }

        int index = parseReferenceIndex(reference.trim(), "//@groups.", groups.size());
        return groups.get(index).getAttribute("name");
    }

    private static String resolveNames(String references, String prefix, List<Element> elements,
            String nameAttribute) {
        if (references.isBlank()) {
            return "";
        }

        List<String> names = new ArrayList<>();
        for (String reference : references.trim().split("\\s+")) {
            int index = parseReferenceIndex(reference, prefix, elements.size());
            names.add(elements.get(index).getAttribute(nameAttribute));
        }
        return String.join(",", names);
    }

    private static int parseReferenceIndex(String reference, String prefix, int size) {
        if (!reference.startsWith(prefix)) {
            throw new IllegalArgumentException("Unexpected XMI reference: " + reference);
        }
        int index = Integer.parseInt(reference.substring(prefix.length()));
        if (index < 0 || index >= size) {
            throw new IllegalArgumentException("XMI reference index is outside the element list: " + reference);
        }
        return index;
    }

    private static String formatCourseName(Element course) {
        String name = course.getAttribute("name");
        return "Course" + (name.length() == 1 ? "0" : "") + name;
    }

    private record Solution(List<Element> teams, List<Element> groups, List<Element> courses, List<Element> languages,
            List<Element> criticalAllergies) {
    }
}