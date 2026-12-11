package runningdinnermetamodel;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.Collections;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.emoflon.smartemf.persistence.SmartEMFResourceFactoryImpl;

public class CsvToModel {

	Root model = null;
	HashMap<String, CriticalAllergie> CriticalAllergies;
	HashMap<String, Language> Languages;

	public void convertCsvToModel(final String pathTeams, final String pathDistanceMatrix, final String pathDistanzeToParty, final String ageMultiplier, final String distanzeMultiplier) {
		try {

			this.model = RunningdinnermetamodelFactory.eINSTANCE.createRoot();
			this.CriticalAllergies = new HashMap<String, CriticalAllergie>();
			this.Languages = new HashMap<String, Language>();
			// reading csv Teams
			final List<String> lines = new ArrayList<>();
			for (String l : Files.readAllLines(Paths.get(pathTeams), StandardCharsets.UTF_8)) {
				if (!l.isBlank())
					lines.add(l);
			}
			//reading csv distanceToParty
			final List<String> distanceToParty = new ArrayList<>();
			for (String l : Files.readAllLines(Paths.get(pathDistanzeToParty), StandardCharsets.UTF_8)) {
				if (!l.isBlank())
					distanceToParty.add(l.trim());
			}

			final String[] header = lines.get(0).split(";", -1);
			final Map<String, Integer> mapping = new HashMap<>();
			for (int i = 0; i < header.length; i++) {
				mapping.put(header[i].trim(), i);
			}

			// Number of teams
			final int size = lines.size() - 1;

			if (size % 3 != 0) {
				throw new IOException("Team Anzahl muss durch 3 teilbar sein!");
			}
			// Number of groups with size 12
			int size12 = (size % 9) / 3;
			// Number of groups with size 9
			int size9 = (size - size12 * 12) / 9;

			if (size9 < 0) {
				throw new IOException("Teamanzahl " + size + " lässt sich nicht in 9er/12er-Gruppen aufteilen!");
			}
			Double[] allAges = new Double[size];
			for (int i = 1; i <= size; i++) {
				final String[] team = lines.get(i).split(";", -1);
				// Name;Language;EatingHabit;Environment;EnvironmentalAllergies;FoodAllergies
				final Course c = RunningdinnermetamodelFactory.eINSTANCE.createCourse();
				c.setName(i);

				final Team t = RunningdinnermetamodelFactory.eINSTANCE.createTeam();
				// String name = get(team, mapping, "Name");
				t.setName(i);

				int age = Integer.parseInt(get(team, mapping, "Age"));
				t.setAge(age);
				allAges[i-1] = Double.valueOf(age);

				
				String language = get(team, mapping, "Language");
				String[] allLanguages = language.split(",");
				for(String singleLanguage: allLanguages) {					
					if(!singleLanguage.isBlank()) {
						createLanguage(singleLanguage);
						t.getSpeaks().add(Languages.get(singleLanguage));						
						//t.setLanguage(Languages.get(sing:leLanguage));
					}
				}

				String eatingHabit = get(team, mapping, "EatingHabit");
				t.setEatingHabit(parseEnum(EatingHabit.class, eatingHabit));

				String environment = get(team, mapping, "Environment");
				String[] allEnvironments = environment.split(",");
				for(String singleEnvironment : allEnvironments) {
					if (!singleEnvironment.isBlank()) {
						createCriticalAllergie(singleEnvironment);
						t.getHasCriticalAllergiesAtHome().add(CriticalAllergies.get(singleEnvironment));
					}					
				}

				String environmentalAllergies = get(team, mapping, "EnvironmentalAllergies");
				String[] allEnvironmentAllergies = environmentalAllergies.split(",");
				for(String singleEnvironmentAllergie : allEnvironmentAllergies) {
					if (!singleEnvironmentAllergie.isBlank()) {
						createCriticalAllergie(singleEnvironmentAllergie);
						t.getIsAllergicToCriticalAllergie().add(CriticalAllergies.get(singleEnvironmentAllergie));
					}
				}
				String foodAllergies = get(team, mapping, "FoodAllergies");
				if (!foodAllergies.isBlank()) {
					t.setFoodAllergies(foodAllergies);
					// t.getFoodAllergies().add(foodAllergies);
				}

				t.setDistanceToParty(Double.parseDouble(distanceToParty.get(i-1)));
				t.setHosts(c);
				model.getTeams().add(t);
				model.getCourse().add(c);

			}

			for (int i = 1; i <= size9; i++) {
				final Group g = RunningdinnermetamodelFactory.eINSTANCE.createGroup();
				String name = "group9_" + i;
				g.setName(name);
				g.setSize(9);

				model.getGroups().add(g);

			}

			for (int i = 1; i <= size12; i++) {
				final Group g = RunningdinnermetamodelFactory.eINSTANCE.createGroup();
				String name = "group12_" + i;
				g.setName(name);
				g.setSize(12);

				model.getGroups().add(g);

			}
			final List<String> linesDistance = new ArrayList<>();
			for (String l : Files.readAllLines(Paths.get(pathDistanceMatrix), StandardCharsets.UTF_8)) {
				if (!l.isBlank())
					linesDistance.add(l.replace("\uFEFF", "").trim());
			}

			int sizeDistance = linesDistance.size();
			Double[][] distanceMatrix = new Double[sizeDistance][sizeDistance];
			int x = 0;
			for (String cordsString : linesDistance) {
				String[] allCords = cordsString.split(",");
				int y = 0;
				for (String cord : allCords) {
					distanceMatrix[x][y] = Double.parseDouble(cord);
					y++;
				}
				x++;
			}

			final Team[] teamsList = new Team[size];
			for (Team team : model.getTeams()) {
				int Index = team.getName() - 1;
				teamsList[Index] = team;
			}
			for (int i = 0; i < sizeDistance; i++) {
				Team Team1 = teamsList[i];
				for (int j = 0; j < sizeDistance; j++) {
					if (i != j && distanceMatrix[i][j] != Double.NaN) {
						Team Team2 = teamsList[j];
						Way way = RunningdinnermetamodelFactory.eINSTANCE.createWay();
						way.setDestination(Team2);
						way.setDistance(distanceMatrix[i][j]);
						Team1.getWay().add(way);
					}
				}
			}
			//setting multipliers
			
			this.model.setAgeMultiplier(Double.parseDouble(ageMultiplier));
			this.model.setDistanzeMultiplier(Double.parseDouble(distanzeMultiplier));
			
			double sumDistance = 0;
			for (int i=0; i<size; i++) {
				for (int j=0; j<i; j++) {
					sumDistance += distanceMatrix[i][j]; 
				}
			}
			double avgDistance = sumDistance / (size * (size - 1) / 2.0);
			this.model.setAvgDistance(avgDistance <= 0 ? 1 : avgDistance);
			System.out.println("Average Distance:" + avgDistance);
			
			double sumAgeDifference = 0;
			for (int i=0; i<size; i++) {
				for (int j=0; j<i; j++) {
					sumAgeDifference += Math.pow(Math.abs(allAges[i] - allAges[j]) / ((allAges[i] + allAges[j])/2.0), 2.0); 
				}
			}
			double avgAgeDifference = sumAgeDifference / (size * (size - 1) / 2.0);
			this.model.setAvgAgeDifference(avgAgeDifference <= 0 ? 1 : avgAgeDifference);			
			System.out.println("Average Age Difference:" + avgAgeDifference);
			
			
		} catch (final Exception e) {
			throw new RuntimeException("Fehler beim Aufbau des Modells", e);
		}
	}

	private static String get(String[] f, Map<String, Integer> col, String name) {
		Integer index = col.get(name);
		return (index == null || index >= f.length) ? "" : f[index].trim();
	}

	// AI helped with this one
	private static <E extends Enum<E>> E parseEnum(final Class<E> type, final String s) {
		for (E e : type.getEnumConstants()) {
			if (e.name().equalsIgnoreCase(s))
				return e;
		}
		throw new IllegalArgumentException("Unbekannter Wert '" + s + "' für " + type.getSimpleName());
	}

	public void save(final String path) throws IOException {
		// Thats AI
		ResourceSet rs = new ResourceSetImpl();
		rs.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new SmartEMFResourceFactoryImpl("../"));
		rs.getPackageRegistry().put(RunningdinnermetamodelPackage.eNS_URI, RunningdinnermetamodelPackage.eINSTANCE);

		Resource res = rs.createResource(URI.createFileURI(path));
		res.getContents().add(model);
		res.save(null);
		// Thats AI

	}
	
	public void createCriticalAllergie(String criticalAllergieName) {
		if(!CriticalAllergies.containsKey(criticalAllergieName)) {
			CriticalAllergie criticalAllergie = RunningdinnermetamodelFactory.eINSTANCE.createCriticalAllergie();
			criticalAllergie.setName(criticalAllergieName);
			CriticalAllergies.put(criticalAllergieName, criticalAllergie);
			model.getCriticalAllergies().add(criticalAllergie);
			
		}
	}
	
	public void createLanguage(String LanguageName) {
		if(!Languages.containsKey(LanguageName)) {
			Language language= RunningdinnermetamodelFactory.eINSTANCE.createLanguage();
			language.setName(LanguageName);
			Languages.put(LanguageName, language);
			model.getLanguages().add(language);
			
		}
	}

	public static void main(String[] args) throws IOException {
		String folder = args[0];
		String ageMultiplier = args[1];
		String distanzeMultiplier = args[2];
		System.out.println(folder);
		CsvToModel converter = new CsvToModel();
		String inputTeams = "./resources/" + folder + "/inputCsvTeams.csv";
		String inputWays = "./resources/" + folder + "/inputCsvWayMatrix.csv";
		String pathDistanzeToParty = "./resources/" + folder + "/distanceToParty.csv";
		String output = "./resources/" + folder + "/model-in.xmi";
		converter.convertCsvToModel(inputTeams, inputWays, pathDistanzeToParty, ageMultiplier, distanzeMultiplier);
		converter.save(output);
	}
}
