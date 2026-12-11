package runningdinnergipssolution.api;

import java.util.function.Supplier;
import java.util.HashMap;
import java.util.Map;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.emoflon.ibex.common.operational.IContextPatternInterpreter;
import org.emoflon.ibex.gt.api.GraphTransformationAPI;
import org.emoflon.ibex.gt.api.GraphTransformationPattern;
import org.emoflon.ibex.gt.api.GraphTransformationRule;
import runningdinnergipssolution.api.rules.CollectiveLanguagePairGuestsPattern;
import runningdinnergipssolution.api.rules.CollectiveLanguagethPattern;
import runningdinnergipssolution.api.rules.CourseIsDessertRule;
import runningdinnergipssolution.api.rules.CourseIsMainRule;
import runningdinnergipssolution.api.rules.CourseIsStarterRule;
import runningdinnergipssolution.api.rules.EnvironmentConflictPattern;
import runningdinnergipssolution.api.rules.LanguageClash2Pattern;
import runningdinnergipssolution.api.rules.LanguageClashPattern;
import runningdinnergipssolution.api.rules.TeamIsGuestAtDessertRule;
import runningdinnergipssolution.api.rules.TeamIsGuestAtMainRule;
import runningdinnergipssolution.api.rules.TeamIsGuestAtStarterRule;
import runningdinnergipssolution.api.rules.TeamPairAtCoursePattern;
import runningdinnergipssolution.api.rules.TeamPairPattern;
import runningdinnergipssolution.api.rules.Trans_GuestGuestPattern;
import runningdinnergipssolution.api.rules.Trans_GuestHostPattern;
import runningdinnergipssolution.api.rules.Trans_HostGuestPattern;

/**
 * The RunningdinnergipssolutionAPI with 6 rules and 19 patterns.
 */
public class RunningdinnergipssolutionAPI extends GraphTransformationAPI {
	
	public static String patternPath = "runningdinnergipssolution/src-gen/runningdinnergipssolution/api/ibex-patterns.xmi";

	/**
	 * Creates a new RunningdinnergipssolutionAPI.
	 *
	 * @param engine
	 *            the engine to use for queries and transformations
	 * @param model
	 *            the resource set containing the model file
	 * @param workspacePath
	 *            the path to the workspace which is concatenated with the project
	 *            relative path to the patterns
	 */
	public RunningdinnergipssolutionAPI(final IContextPatternInterpreter engine, final ResourceSet model, final String workspacePath) {
		super(engine, model);
		URI uri = URI.createFileURI(workspacePath + patternPath);
		interpreter.loadPatternSet(uri);
		patternMap = initiatePatternMap();
		gillespieMap = initiateGillespieMap();
	}
	
	/**
	 * Creates a new RunningdinnergipssolutionAPI.
	 *
	 * @param engine
	 *			  the engine to use for queries and transformations.
	 * @param model
	 *            the resource set containing the model file.
	 * @param patternPath
	 *            the path to the IBeX pattern XMI file to load.
	 */
	public RunningdinnergipssolutionAPI(final IContextPatternInterpreter engine, final ResourceSet model, final URI patternPath) {
		super(engine, model);
		interpreter.loadPatternSet(patternPath);
		patternMap = initiatePatternMap();
		gillespieMap = initiateGillespieMap();
	}

	/**
	 * Creates a new RunningdinnergipssolutionAPI.
	 *
	 * @param engine
	 *            the engine to use for queries and transformations
	 * @param model
	 *            the resource set containing the model file
	 * @param defaultResource
	 *            the default resource
	 * @param workspacePath
	 *            the path to the workspace which is concatenated with the project
	 *            relative path to the patterns
	 */
	public RunningdinnergipssolutionAPI(final IContextPatternInterpreter engine, final ResourceSet model, final Resource defaultResource,
			final String workspacePath) {
		super(engine, model, defaultResource);
		URI uri = URI.createFileURI(workspacePath + patternPath);
		interpreter.loadPatternSet(uri);
		patternMap = initiatePatternMap();
		gillespieMap = initiateGillespieMap();
	}
	
	@Override
	protected Map<String, Supplier<? extends GraphTransformationPattern<?,?>>> initiatePatternMap(){
		Map<String, Supplier<? extends GraphTransformationPattern<?,?>>> map = new HashMap<>();
		map.put("courseIsDessert", () -> courseIsDessert());
		map.put("courseIsMain", () -> courseIsMain());
		map.put("courseIsStarter", () -> courseIsStarter());
		map.put("teamIsGuestAtDessert", () -> teamIsGuestAtDessert());
		map.put("teamIsGuestAtMain", () -> teamIsGuestAtMain());
		map.put("teamIsGuestAtStarter", () -> teamIsGuestAtStarter());
		map.put("collectiveLanguagePairGuests", () -> collectiveLanguagePairGuests());
		map.put("collectiveLanguageth", () -> collectiveLanguageth());
		map.put("environmentConflict", () -> environmentConflict());
		map.put("languageClash", () -> languageClash());
		map.put("languageClash2", () -> languageClash2());
		map.put("teamPair", () -> teamPair());
		map.put("teamPairAtCourse", () -> teamPairAtCourse());
		map.put("trans_GuestGuest", () -> trans_GuestGuest());
		map.put("trans_GuestHost", () -> trans_GuestHost());
		map.put("trans_HostGuest", () -> trans_HostGuest());
		return map;
	}
	
	@Override
	protected Map<GraphTransformationRule<?,?>, double[]> initiateGillespieMap(){
		Map<GraphTransformationRule<?,?>, double[]> map = 
			new HashMap<>();
		return map;
	}
					
	/**
	* Creates a new instance of the rule <code>courseIsDessert()</code> which does the following:
	* If this rule is not self-explaining, you really should add some comment in the specification.
	*
	* @return the new instance of the rule»
	*/
	public synchronized CourseIsDessertRule courseIsDessert() {
		try{
			CourseIsDessertRule rule = (CourseIsDessertRule) interpreter.getRegisteredGraphTransformationPattern("courseIsDessert");
			return rule;
		} catch(Exception e) {
			return new CourseIsDessertRule(this, interpreter);
		}
	}
	/**
	* Creates a new instance of the rule <code>courseIsMain()</code> which does the following:
	* If this rule is not self-explaining, you really should add some comment in the specification.
	*
	* @return the new instance of the rule»
	*/
	public synchronized CourseIsMainRule courseIsMain() {
		try{
			CourseIsMainRule rule = (CourseIsMainRule) interpreter.getRegisteredGraphTransformationPattern("courseIsMain");
			return rule;
		} catch(Exception e) {
			return new CourseIsMainRule(this, interpreter);
		}
	}
	/**
	* Creates a new instance of the rule <code>courseIsStarter()</code> which does the following:
	* rule assignTeamToGroup {t : Team {++ -group -> p}p : Group}mapping teamToGroupAssignment to assignTeamToGroup;Every Team is in exactly one groupconstraint with Team {mappings.teamToGroupAssignment->filter(element.nodes.t == context)->sum(element.value) == 1}
	*
	* @return the new instance of the rule»
	*/
	public synchronized CourseIsStarterRule courseIsStarter() {
		try{
			CourseIsStarterRule rule = (CourseIsStarterRule) interpreter.getRegisteredGraphTransformationPattern("courseIsStarter");
			return rule;
		} catch(Exception e) {
			return new CourseIsStarterRule(this, interpreter);
		}
	}
	/**
	* Creates a new instance of the rule <code>teamIsGuestAtDessert()</code> which does the following:
	* If this rule is not self-explaining, you really should add some comment in the specification.
	*
	* @return the new instance of the rule»
	*/
	public synchronized TeamIsGuestAtDessertRule teamIsGuestAtDessert() {
		try{
			TeamIsGuestAtDessertRule rule = (TeamIsGuestAtDessertRule) interpreter.getRegisteredGraphTransformationPattern("teamIsGuestAtDessert");
			return rule;
		} catch(Exception e) {
			return new TeamIsGuestAtDessertRule(this, interpreter);
		}
	}
	/**
	* Creates a new instance of the rule <code>teamIsGuestAtMain()</code> which does the following:
	* If this rule is not self-explaining, you really should add some comment in the specification.
	*
	* @return the new instance of the rule»
	*/
	public synchronized TeamIsGuestAtMainRule teamIsGuestAtMain() {
		try{
			TeamIsGuestAtMainRule rule = (TeamIsGuestAtMainRule) interpreter.getRegisteredGraphTransformationPattern("teamIsGuestAtMain");
			return rule;
		} catch(Exception e) {
			return new TeamIsGuestAtMainRule(this, interpreter);
		}
	}
	/**
	* Creates a new instance of the rule <code>teamIsGuestAtStarter()</code> which does the following:
	* If this rule is not self-explaining, you really should add some comment in the specification.
	*
	* @return the new instance of the rule»
	*/
	public synchronized TeamIsGuestAtStarterRule teamIsGuestAtStarter() {
		try{
			TeamIsGuestAtStarterRule rule = (TeamIsGuestAtStarterRule) interpreter.getRegisteredGraphTransformationPattern("teamIsGuestAtStarter");
			return rule;
		} catch(Exception e) {
			return new TeamIsGuestAtStarterRule(this, interpreter);
		}
	}
	/**
	* Creates a new instance of the pattern <code>collectiveLanguagePairGuests()</code> which does the following:
	* ALright nochmal verbessert. Jetzt wird nur noch auf die zwei gast Teams geprüft. Das ganze funktioniert, dawir in GuestAt schon prüfen, ob Guest und Host die gleiche Sprache sprechen und da wir nur zwei Sprachenim anmeldeformular anbieten, wird so schon sichergestellt, dass alle Teams an einem gang die gleiche sprache sprechenich glaube hier kann man auch das pattern collectiveLanguageth benutzen, man muss dann nur drauf achten das h != h in unserem kontext
	*
	* @return the new instance of the pattern»
	*/
	public synchronized CollectiveLanguagePairGuestsPattern collectiveLanguagePairGuests() {
		try{
			CollectiveLanguagePairGuestsPattern pattern = (CollectiveLanguagePairGuestsPattern) interpreter.getRegisteredGraphTransformationPattern("collectiveLanguagePairGuests");
			return pattern;
		} catch(Exception e) {
			return new CollectiveLanguagePairGuestsPattern(this, interpreter);
		}
	}
	/**
	* Creates a new instance of the pattern <code>collectiveLanguageth()</code> which does the following:
	* pattern collectiveLanguagePair {t:Team{-speaks -> l}h:Team{-speaks -> l}l : Language}
	*
	* @return the new instance of the pattern»
	*/
	public synchronized CollectiveLanguagethPattern collectiveLanguageth() {
		try{
			CollectiveLanguagethPattern pattern = (CollectiveLanguagethPattern) interpreter.getRegisteredGraphTransformationPattern("collectiveLanguageth");
			return pattern;
		} catch(Exception e) {
			return new CollectiveLanguagethPattern(this, interpreter);
		}
	}
	/**
	* Creates a new instance of the pattern <code>environmentConflict()</code> which does the following:
	* Die Annahme ist das das durch andere Constraints impliziert wirdnumber of starter == number of Main == Number of Dessertconstraint {mappings.courseStarterAssignment->sum(element.value) ==mappings.courseMainAssignment->sum(element.value)&mappings.courseStarterAssignment->sum(element.value) ==mappings.courseDessertAssignment->sum(element.value)}
	*
	* @return the new instance of the pattern»
	*/
	public synchronized EnvironmentConflictPattern environmentConflict() {
		try{
			EnvironmentConflictPattern pattern = (EnvironmentConflictPattern) interpreter.getRegisteredGraphTransformationPattern("environmentConflict");
			return pattern;
		} catch(Exception e) {
			return new EnvironmentConflictPattern(this, interpreter);
		}
	}
	/**
	* Creates a new instance of the pattern <code>languageClash()</code> which does the following:
	* If this pattern is not self-explaining, you really should add some comment in the specification.
	*
	* @return the new instance of the pattern»
	*/
	public synchronized LanguageClashPattern languageClash() {
		try{
			LanguageClashPattern pattern = (LanguageClashPattern) interpreter.getRegisteredGraphTransformationPattern("languageClash");
			return pattern;
		} catch(Exception e) {
			return new LanguageClashPattern(this, interpreter);
		}
	}
	/**
	* Creates a new instance of the pattern <code>languageClash2()</code> which does the following:
	* If this pattern is not self-explaining, you really should add some comment in the specification.
	*
	* @return the new instance of the pattern»
	*/
	public synchronized LanguageClash2Pattern languageClash2() {
		try{
			LanguageClash2Pattern pattern = (LanguageClash2Pattern) interpreter.getRegisteredGraphTransformationPattern("languageClash2");
			return pattern;
		} catch(Exception e) {
			return new LanguageClash2Pattern(this, interpreter);
		}
	}
	/**
	* Creates a new instance of the pattern <code>teamPair()</code> which does the following:
	* 1. Alle eindeutigen Team-Paare definieren (ohne Symmetrie/Selbsttreffen)
	*
	* @return the new instance of the pattern»
	*/
	public synchronized TeamPairPattern teamPair() {
		try{
			TeamPairPattern pattern = (TeamPairPattern) interpreter.getRegisteredGraphTransformationPattern("teamPair");
			return pattern;
		} catch(Exception e) {
			return new TeamPairPattern(this, interpreter);
		}
	}
	/**
	* Creates a new instance of the pattern <code>teamPairAtCourse()</code> which does the following:
	* 2. Muster für Tisch-Begegnungen an einem konkreten Kurs
	*
	* @return the new instance of the pattern»
	*/
	public synchronized TeamPairAtCoursePattern teamPairAtCourse() {
		try{
			TeamPairAtCoursePattern pattern = (TeamPairAtCoursePattern) interpreter.getRegisteredGraphTransformationPattern("teamPairAtCourse");
			return pattern;
		} catch(Exception e) {
			return new TeamPairAtCoursePattern(this, interpreter);
		}
	}
	/**
	* Creates a new instance of the pattern <code>trans_GuestGuest()</code> which does the following:
	* mapping guestMeetingStarter to teamPairAtCourse;mapping guestMeetingMain to teamPairAtCourse;mapping guestMeetingDessert to teamPairAtCourse;constraint with teamPairAtCourse {mappings.guestAtStarter->filter(element.nodes.t == context.nodes.t1 & element.nodes.c == context.nodes.c)->sum(element.value)+mappings.guestAtStarter->filter(element.nodes.t == context.nodes.t2 & element.nodes.c == context.nodes.c)->sum(element.value)<= 1 +mappings.guestMeetingStarter->filter(element.nodes.t1 == context.nodes.t1 & element.nodes.t2 == context.nodes.t2 & element.nodes.c == context.nodes.c)->sum(element.value)}constraint with teamPairAtCourse {mappings.guestAtMain->filter(element.nodes.t == context.nodes.t1 & element.nodes.c == context.nodes.c)->sum(element.value)+mappings.guestAtMain->filter(element.nodes.t == context.nodes.t2 & element.nodes.c == context.nodes.c)->sum(element.value)<= 1 +mappings.guestMeetingMain->filter(element.nodes.t1 == context.nodes.t1 & element.nodes.t2 == context.nodes.t2 & element.nodes.c == context.nodes.c)->sum(element.value)}constraint with teamPairAtCourse {mappings.guestAtDessert->filter(element.nodes.t == context.nodes.t1 & element.nodes.c == context.nodes.c)->sum(element.value)+mappings.guestAtDessert->filter(element.nodes.t == context.nodes.t2 & element.nodes.c == context.nodes.c)->sum(element.value)<= 1 +mappings.guestMeetingDessert->filter(element.nodes.t1 == context.nodes.t1 & element.nodes.t2 == context.nodes.t2 & element.nodes.c == context.nodes.c)->sum(element.value)}4. Das globale Haupt-Constraint: Summe ALLER Begegnungen über alle 3 Gänge <= 1constraint with teamPair {A) Host-Guest Begegnungen (Vorspeise, Hauptspeise, Dessert)mappings.guestAtStarter->filter(element.nodes.t == context.nodes.t1 & element.nodes.h == context.nodes.t2 |element.nodes.t == context.nodes.t2 & element.nodes.h == context.nodes.t1)->sum(element.value) +mappings.guestAtMain->filter(element.nodes.t == context.nodes.t1 & element.nodes.h == context.nodes.t2 |element.nodes.t == context.nodes.t2 & element.nodes.h == context.nodes.t1)->sum(element.value) +mappings.guestAtDessert->filter(element.nodes.t == context.nodes.t1 & element.nodes.h == context.nodes.t2 |element.nodes.t == context.nodes.t2 & element.nodes.h == context.nodes.t1)->sum(element.value) +B) Guest-Guest Begegnungen (Vorspeise, Hauptspeise, Dessert)mappings.guestMeetingStarter->filter(element.nodes.t1 == context.nodes.t1 & element.nodes.t2 == context.nodes.t2)->sum(element.value) +mappings.guestMeetingMain->filter(element.nodes.t1 == context.nodes.t1 & element.nodes.t2 == context.nodes.t2)->sum(element.value) +mappings.guestMeetingDessert->filter(element.nodes.t1 == context.nodes.t1 & element.nodes.t2 == context.nodes.t2)->sum(element.value)<= 1}Neue Weg Funktion: Gast bei h1 -> Gast bei h2 (Reise von Host h1 zu Host h2)
	*
	* @return the new instance of the pattern»
	*/
	public synchronized Trans_GuestGuestPattern trans_GuestGuest() {
		try{
			Trans_GuestGuestPattern pattern = (Trans_GuestGuestPattern) interpreter.getRegisteredGraphTransformationPattern("trans_GuestGuest");
			return pattern;
		} catch(Exception e) {
			return new Trans_GuestGuestPattern(this, interpreter);
		}
	}
	/**
	* Creates a new instance of the pattern <code>trans_GuestHost()</code> which does the following:
	* : Gast bei h1 -> Host bei Main (t) (Reise von Host h1 nach Hause t)
	*
	* @return the new instance of the pattern»
	*/
	public synchronized Trans_GuestHostPattern trans_GuestHost() {
		try{
			Trans_GuestHostPattern pattern = (Trans_GuestHostPattern) interpreter.getRegisteredGraphTransformationPattern("trans_GuestHost");
			return pattern;
		} catch(Exception e) {
			return new Trans_GuestHostPattern(this, interpreter);
		}
	}
	/**
	* Creates a new instance of the pattern <code>trans_HostGuest()</code> which does the following:
	* : Host bei Starter (t) -> Gast bei h2 (Reise von eigener Küche t zu Host h2)
	*
	* @return the new instance of the pattern»
	*/
	public synchronized Trans_HostGuestPattern trans_HostGuest() {
		try{
			Trans_HostGuestPattern pattern = (Trans_HostGuestPattern) interpreter.getRegisteredGraphTransformationPattern("trans_HostGuest");
			return pattern;
		} catch(Exception e) {
			return new Trans_HostGuestPattern(this, interpreter);
		}
	}
}
