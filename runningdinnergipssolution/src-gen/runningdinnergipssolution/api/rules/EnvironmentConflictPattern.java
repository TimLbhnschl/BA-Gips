package runningdinnergipssolution.api.rules;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import org.emoflon.ibex.common.operational.IMatch;
import org.emoflon.ibex.gt.api.GraphTransformationPattern;
import org.emoflon.ibex.gt.engine.GraphTransformationInterpreter;
import runningdinnergipssolution.api.matches.EnvironmentConflictMatch;
import runningdinnergipssolution.api.RunningdinnergipssolutionAPI;
import runningdinnermetamodel.CriticalAllergie;
import runningdinnermetamodel.Team;

/**
 * The pattern [org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@5e29dfc3 (name: ca), org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@3c9fd5dd (name: h), org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@58536e86 (name: t)] which does the following:
 * Die Annahme ist das das durch andere Constraints impliziert wirdnumber of starter == number of Main == Number of Dessertconstraint {mappings.courseStarterAssignment->sum(element.value) ==mappings.courseMainAssignment->sum(element.value)&mappings.courseStarterAssignment->sum(element.value) ==mappings.courseDessertAssignment->sum(element.value)}
 */
@SuppressWarnings("unused")
public class EnvironmentConflictPattern extends GraphTransformationPattern<EnvironmentConflictMatch, EnvironmentConflictPattern> {
	private static String patternName = "environmentConflict";

	/**
	 * Creates a new pattern environmentConflict().
	 * 
	 * @param api
	 *            the API the pattern belongs to
	 * @param interpreter
	 *            the interpreter
	 */
	
	public EnvironmentConflictPattern(final RunningdinnergipssolutionAPI api, final GraphTransformationInterpreter interpreter) {
		super(api, interpreter, patternName);
	}

	@Override
	public EnvironmentConflictMatch convertMatch(final IMatch match) {
		return new EnvironmentConflictMatch(this, match);
	}

	@Override
	protected List<String> getParameterNames() {
		List<String> names = new ArrayList<String>();
		names.add("ca");
		names.add("h");
		names.add("t");
		return names;
	}

	/**
	 * Binds the node ca to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public EnvironmentConflictPattern bindCa(final CriticalAllergie object) {
		parameters.put("ca", Objects.requireNonNull(object, "ca must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node ca to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public EnvironmentConflictPattern unbindCa() {
		parameters.remove("ca");
		return this;
	}

	/**
	 * Binds the node h to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public EnvironmentConflictPattern bindH(final Team object) {
		parameters.put("h", Objects.requireNonNull(object, "h must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node h to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public EnvironmentConflictPattern unbindH() {
		parameters.remove("h");
		return this;
	}

	/**
	 * Binds the node t to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public EnvironmentConflictPattern bindT(final Team object) {
		parameters.put("t", Objects.requireNonNull(object, "t must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node t to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public EnvironmentConflictPattern unbindT() {
		parameters.remove("t");
		return this;
	}
	
	@Override
	public String toString() {
		String s = "pattern " + patternName + " {" + java.lang.System.lineSeparator();
		s += "	ca --> " + parameters.get("ca") + java.lang.System.lineSeparator();
		s += "	h --> " + parameters.get("h") + java.lang.System.lineSeparator();
		s += "	t --> " + parameters.get("t") + java.lang.System.lineSeparator();
		s += "}";
		return s;
	}
}
