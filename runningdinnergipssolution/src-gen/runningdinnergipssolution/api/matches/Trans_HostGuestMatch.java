package runningdinnergipssolution.api.matches;

import org.emoflon.ibex.common.operational.IMatch;
import org.emoflon.ibex.gt.api.GraphTransformationMatch;
import runningdinnergipssolution.api.rules.Trans_HostGuestPattern;
import runningdinnermetamodel.Course;
import runningdinnermetamodel.Team;
import runningdinnermetamodel.Way;

/**
 * A match for the pattern <code>trans_HostGuest()</code>.
 */
public class Trans_HostGuestMatch extends GraphTransformationMatch<Trans_HostGuestMatch, Trans_HostGuestPattern> {
	private Course varC;
	private Team varH2;
	private Team varT;
	private Way varW;

	/**
	 * Creates a new match for the pattern <code>trans_HostGuest()</code>.
	 * 
	 * @param pattern
	 *            the pattern
	 * @param match
	 *            the untyped match
	 */
	public Trans_HostGuestMatch(final Trans_HostGuestPattern pattern, final IMatch match) {
		super(pattern, match);
		varC = (Course) match.get("c");
		varH2 = (Team) match.get("h2");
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
	 * Returns the h2.
	 *
	 * @return the h2
	 */
	public Team getH2() {
		return varH2;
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
		s += "	h2 --> " + varH2 + java.lang.System.lineSeparator();
		s += "	t --> " + varT + java.lang.System.lineSeparator();
		s += "	w --> " + varW + java.lang.System.lineSeparator();
		s += "} for " + getPattern();
		return s;
	}
}
