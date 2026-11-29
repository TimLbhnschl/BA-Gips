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
import runningdinnergipssolution.api.matches.TeamIsGuestAtMainMatch;
import runningdinnergipssolution.api.RunningdinnergipssolutionAPI;
import runningdinnermetamodel.Course;
import runningdinnermetamodel.Team;
import runningdinnermetamodel.Way;

/**
 * The rule <code>teamIsGuestAtMain()</code> which does the following:
 * If this rule is not self-explaining, you really should add some comment in the specification.
 */
@SuppressWarnings("unused")
public class TeamIsGuestAtMainRule extends GraphTransformationRule<TeamIsGuestAtMainMatch, TeamIsGuestAtMainRule> {
	private static String patternName = "teamIsGuestAtMain";

	/**
	 * Creates a new rule teamIsGuestAtMain().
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

	public TeamIsGuestAtMainRule(final RunningdinnergipssolutionAPI api, final GraphTransformationInterpreter interpreter) {
		super(api, interpreter, patternName, Optional.empty());
	}

	@Override
	public TeamIsGuestAtMainMatch convertMatch(final IMatch match) {
		return new TeamIsGuestAtMainMatch(this, match);
	}

	@Override
	protected List<String> getParameterNames() {
		List<String> names = new ArrayList<String>();
		names.add("c");
		names.add("h");
		names.add("t");
		names.add("w");
		return names;
	}

	/**
	 * Binds the node c to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public TeamIsGuestAtMainRule bindC(final Course object) {
		parameters.put("c", Objects.requireNonNull(object, "c must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node c to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public TeamIsGuestAtMainRule unbindC() {
		parameters.remove("c");
		return this;
	}

	/**
	 * Binds the node h to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public TeamIsGuestAtMainRule bindH(final Team object) {
		parameters.put("h", Objects.requireNonNull(object, "h must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node h to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public TeamIsGuestAtMainRule unbindH() {
		parameters.remove("h");
		return this;
	}

	/**
	 * Binds the node t to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public TeamIsGuestAtMainRule bindT(final Team object) {
		parameters.put("t", Objects.requireNonNull(object, "t must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node t to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public TeamIsGuestAtMainRule unbindT() {
		parameters.remove("t");
		return this;
	}

	/**
	 * Binds the node w to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public TeamIsGuestAtMainRule bindW(final Way object) {
		parameters.put("w", Objects.requireNonNull(object, "w must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node w to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public TeamIsGuestAtMainRule unbindW() {
		parameters.remove("w");
		return this;
	}
	@Override
	public String toString() {
		String s = "rule " + patternName + " {" + java.lang.System.lineSeparator();
		s += "	c --> " + parameters.get("c") + java.lang.System.lineSeparator();
		s += "	h --> " + parameters.get("h") + java.lang.System.lineSeparator();
		s += "	t --> " + parameters.get("t") + java.lang.System.lineSeparator();
		s += "	w --> " + parameters.get("w") + java.lang.System.lineSeparator();
		s += "}";
		return s;
	}
}
