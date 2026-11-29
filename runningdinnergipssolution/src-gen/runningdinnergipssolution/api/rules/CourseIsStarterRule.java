package runningdinnergipssolution.api.rules;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import org.emoflon.ibex.common.operational.IMatch;
import org.emoflon.ibex.gt.api.GraphTransformationRule;
import org.emoflon.ibex.gt.arithmetic.Probability;
import org.emoflon.ibex.gt.engine.GraphTransformationInterpreter;
import runningdinnergipssolution.api.matches.CourseIsStarterMatch;
import runningdinnergipssolution.api.RunningdinnergipssolutionAPI;
import runningdinnermetamodel.Course;

/**
 * The rule <code>courseIsStarter()</code> which does the following:
 * rule assignTeamToGroup {t : Team {++ -group -> p}p : Group}mapping teamToGroupAssignment to assignTeamToGroup;Every Team is in exactly one groupconstraint with Team {mappings.teamToGroupAssignment->filter(element.nodes.t == context)->sum(element.value) == 1}
 */
@SuppressWarnings("unused")
public class CourseIsStarterRule extends GraphTransformationRule<CourseIsStarterMatch, CourseIsStarterRule> {
	private static String patternName = "courseIsStarter";

	/**
	 * Creates a new rule courseIsStarter().
	 * 
	 * @param api
	 *            the API the rule belongs to
	 * @param interpreter
	 *            the interpreter
	 */
	 
	/**
	 * The probability that the rule will be applied; if the rule has no probability,
	 * then the Optional will be empty
	 */

	public CourseIsStarterRule(final RunningdinnergipssolutionAPI api, final GraphTransformationInterpreter interpreter) {
		super(api, interpreter, patternName, Optional.empty());
	}

	@Override
	public CourseIsStarterMatch convertMatch(final IMatch match) {
		return new CourseIsStarterMatch(this, match);
	}

	@Override
	protected List<String> getParameterNames() {
		List<String> names = new ArrayList<String>();
		names.add("c");
		return names;
	}

	/**
	 * Binds the node c to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public CourseIsStarterRule bindC(final Course object) {
		parameters.put("c", Objects.requireNonNull(object, "c must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node c to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public CourseIsStarterRule unbindC() {
		parameters.remove("c");
		return this;
	}
	@Override
	public String toString() {
		String s = "rule " + patternName + " {" + java.lang.System.lineSeparator();
		s += "	c --> " + parameters.get("c") + java.lang.System.lineSeparator();
		s += "}";
		return s;
	}
}
