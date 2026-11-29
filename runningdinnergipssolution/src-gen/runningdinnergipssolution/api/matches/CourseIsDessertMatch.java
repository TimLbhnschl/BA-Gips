package runningdinnergipssolution.api.matches;

import org.emoflon.ibex.common.operational.IMatch;
import org.emoflon.ibex.gt.api.GraphTransformationMatch;
import runningdinnergipssolution.api.rules.CourseIsDessertRule;
import runningdinnermetamodel.Course;

/**
 * A match for the rule <code>courseIsDessert()</code>.
 */
public class CourseIsDessertMatch extends GraphTransformationMatch<CourseIsDessertMatch, CourseIsDessertRule> {
	private Course varC;

	/**
	 * Creates a new match for the rule <code>courseIsDessert()</code>.
	 * 
	 * @param pattern
	 *            the pattern
	 * @param match
	 *            the untyped match
	 */
	public CourseIsDessertMatch(final CourseIsDessertRule pattern, final IMatch match) {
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
