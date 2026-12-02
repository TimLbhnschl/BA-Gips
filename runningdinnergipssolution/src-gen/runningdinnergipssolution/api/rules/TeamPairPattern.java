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
import runningdinnergipssolution.api.matches.TeamPairMatch;
import runningdinnergipssolution.api.RunningdinnergipssolutionAPI;
import runningdinnermetamodel.Team;

/**
 * The pattern [org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@41742c65 (name: t1), org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@2a9ceecf (name: t2)] which does the following:
 * 1. Alle eindeutigen Team-Paare definieren (ohne Symmetrie/Selbsttreffen)
 */
@SuppressWarnings("unused")
public class TeamPairPattern extends GraphTransformationPattern<TeamPairMatch, TeamPairPattern> {
	private static String patternName = "teamPair";

	/**
	 * Creates a new pattern teamPair().
	 * 
	 * @param api
	 *            the API the pattern belongs to
	 * @param interpreter
	 *            the interpreter
	 */
	
	public TeamPairPattern(final RunningdinnergipssolutionAPI api, final GraphTransformationInterpreter interpreter) {
		super(api, interpreter, patternName);
	}

	@Override
	public TeamPairMatch convertMatch(final IMatch match) {
		return new TeamPairMatch(this, match);
	}

	@Override
	protected List<String> getParameterNames() {
		List<String> names = new ArrayList<String>();
		names.add("t1");
		names.add("t2");
		return names;
	}

	/**
	 * Binds the node t1 to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public TeamPairPattern bindT1(final Team object) {
		parameters.put("t1", Objects.requireNonNull(object, "t1 must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node t1 to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public TeamPairPattern unbindT1() {
		parameters.remove("t1");
		return this;
	}

	/**
	 * Binds the node t2 to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public TeamPairPattern bindT2(final Team object) {
		parameters.put("t2", Objects.requireNonNull(object, "t2 must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node t2 to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public TeamPairPattern unbindT2() {
		parameters.remove("t2");
		return this;
	}
	
	@Override
	public String toString() {
		String s = "pattern " + patternName + " {" + java.lang.System.lineSeparator();
		s += "	t1 --> " + parameters.get("t1") + java.lang.System.lineSeparator();
		s += "	t2 --> " + parameters.get("t2") + java.lang.System.lineSeparator();
		s += "}";
		return s;
	}
}
