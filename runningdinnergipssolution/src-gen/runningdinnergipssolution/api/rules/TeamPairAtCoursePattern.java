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
import runningdinnergipssolution.api.matches.TeamPairAtCourseMatch;
import runningdinnergipssolution.api.RunningdinnergipssolutionAPI;
import runningdinnermetamodel.Course;
import runningdinnermetamodel.Team;

/**
 * The pattern [org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@699514a4 (name: c), org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@6c29d0a2 (name: t1), org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@582967f6 (name: t2)] which does the following:
 * 2. Muster für Tisch-Begegnungen an einem konkreten Kurs
 */
@SuppressWarnings("unused")
public class TeamPairAtCoursePattern extends GraphTransformationPattern<TeamPairAtCourseMatch, TeamPairAtCoursePattern> {
	private static String patternName = "teamPairAtCourse";

	/**
	 * Creates a new pattern teamPairAtCourse().
	 * 
	 * @param api
	 *            the API the pattern belongs to
	 * @param interpreter
	 *            the interpreter
	 */
	
	public TeamPairAtCoursePattern(final RunningdinnergipssolutionAPI api, final GraphTransformationInterpreter interpreter) {
		super(api, interpreter, patternName);
	}

	@Override
	public TeamPairAtCourseMatch convertMatch(final IMatch match) {
		return new TeamPairAtCourseMatch(this, match);
	}

	@Override
	protected List<String> getParameterNames() {
		List<String> names = new ArrayList<String>();
		names.add("c");
		names.add("t1");
		names.add("t2");
		return names;
	}

	/**
	 * Binds the node c to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public TeamPairAtCoursePattern bindC(final Course object) {
		parameters.put("c", Objects.requireNonNull(object, "c must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node c to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public TeamPairAtCoursePattern unbindC() {
		parameters.remove("c");
		return this;
	}

	/**
	 * Binds the node t1 to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public TeamPairAtCoursePattern bindT1(final Team object) {
		parameters.put("t1", Objects.requireNonNull(object, "t1 must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node t1 to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public TeamPairAtCoursePattern unbindT1() {
		parameters.remove("t1");
		return this;
	}

	/**
	 * Binds the node t2 to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public TeamPairAtCoursePattern bindT2(final Team object) {
		parameters.put("t2", Objects.requireNonNull(object, "t2 must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node t2 to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public TeamPairAtCoursePattern unbindT2() {
		parameters.remove("t2");
		return this;
	}
	
	@Override
	public String toString() {
		String s = "pattern " + patternName + " {" + java.lang.System.lineSeparator();
		s += "	c --> " + parameters.get("c") + java.lang.System.lineSeparator();
		s += "	t1 --> " + parameters.get("t1") + java.lang.System.lineSeparator();
		s += "	t2 --> " + parameters.get("t2") + java.lang.System.lineSeparator();
		s += "}";
		return s;
	}
}
