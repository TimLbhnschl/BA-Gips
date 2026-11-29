package runningdinnergipssolution.api.matches;

import org.emoflon.ibex.common.operational.IMatch;
import org.emoflon.ibex.gt.api.GraphTransformationMatch;
import runningdinnergipssolution.api.rules.TeamIsGuestAtDessertRule;
import runningdinnermetamodel.Course;
import runningdinnermetamodel.Team;
import runningdinnermetamodel.Way;

/**
 * A match for the rule <code>teamIsGuestAtDessert()</code>.
 */
public class TeamIsGuestAtDessertMatch extends GraphTransformationMatch<TeamIsGuestAtDessertMatch, TeamIsGuestAtDessertRule> {
	private Course varC;
	private Team varH;
	private Team varT;
	private Way varW;

	/**
	 * Creates a new match for the rule <code>teamIsGuestAtDessert()</code>.
	 * 
	 * @param pattern
	 *            the pattern
	 * @param match
	 *            the untyped match
	 */
	public TeamIsGuestAtDessertMatch(final TeamIsGuestAtDessertRule pattern, final IMatch match) {
		super(pattern, match);
		varC = (Course) match.get("c");
		varH = (Team) match.get("h");
		varT = (Team) match.get("t");
		varW = (Way) match.get("w");
	}

	/**
	 * Returns the c.
	 *
	 * @return the c
	 */
	public Course getC() {
		return varC;
	}

	/**
	 * Returns the h.
	 *
	 * @return the h
	 */
	public Team getH() {
		return varH;
	}

	/**
	 * Returns the t.
	 *
	 * @return the t
	 */
	public Team getT() {
		return varT;
	}

	/**
	 * Returns the w.
	 *
	 * @return the w
	 */
	public Way getW() {
		return varW;
	}

	@Override
	public String toString() {
		String s = "match {" + java.lang.System.lineSeparator();
		s += "	c --> " + varC + java.lang.System.lineSeparator();
		s += "	h --> " + varH + java.lang.System.lineSeparator();
		s += "	t --> " + varT + java.lang.System.lineSeparator();
		s += "	w --> " + varW + java.lang.System.lineSeparator();
		s += "} for " + getPattern();
		return s;
	}
}
