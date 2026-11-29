package runningdinnergipssolution.api.matches;

import org.emoflon.ibex.common.operational.IMatch;
import org.emoflon.ibex.gt.api.GraphTransformationMatch;
import runningdinnergipssolution.api.rules.CourseIsMainRule;
import runningdinnermetamodel.Course;

/**
 * A match for the rule <code>courseIsMain()</code>.
 */
public class CourseIsMainMatch extends GraphTransformationMatch<CourseIsMainMatch, CourseIsMainRule> {
	private Course varC;

	/**
	 * Creates a new match for the rule <code>courseIsMain()</code>.
	 * 
	 * @param pattern
	 *            the pattern
	 * @param match
	 *            the untyped match
	 */
	public CourseIsMainMatch(final CourseIsMainRule pattern, final IMatch match) {
		super(pattern, match);
		varC = (Course) match.get("c");
	}

	/**
	 * Returns the c.
	 *
	 * @return the c
	 */
	public Course getC() {
		return varC;
	}

	@Override
	public String toString() {
		String s = "match {" + java.lang.System.lineSeparator();
		s += "	c --> " + varC + java.lang.System.lineSeparator();
		s += "} for " + getPattern();
		return s;
	}
}
