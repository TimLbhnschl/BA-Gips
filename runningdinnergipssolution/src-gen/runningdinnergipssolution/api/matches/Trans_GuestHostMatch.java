package runningdinnergipssolution.api.matches;

import org.emoflon.ibex.common.operational.IMatch;
import org.emoflon.ibex.gt.api.GraphTransformationMatch;
import runningdinnergipssolution.api.rules.Trans_GuestHostPattern;
import runningdinnermetamodel.Course;
import runningdinnermetamodel.Team;
import runningdinnermetamodel.Way;

/**
 * A match for the pattern <code>trans_GuestHost()</code>.
 */
public class Trans_GuestHostMatch extends GraphTransformationMatch<Trans_GuestHostMatch, Trans_GuestHostPattern> {
	private Course varCt;
	private Team varH1;
	private Team varT;
	private Way varW;

	/**
	 * Creates a new match for the pattern <code>trans_GuestHost()</code>.
	 * 
	 * @param pattern
	 *            the pattern
	 * @param match
	 *            the untyped match
	 */
	public Trans_GuestHostMatch(final Trans_GuestHostPattern pattern, final IMatch match) {
		super(pattern, match);
		varCt = (Course) match.get("ct");
		varH1 = (Team) match.get("h1");
		varT = (Team) match.get("t");
		varW = (Way) match.get("w");
	}

	/**
	 * Returns the ct.
	 *
	 * @return the ct
	 */
	public Course getCt() {
		return varCt;
	}

	/**
	 * Returns the h1.
	 *
	 * @return the h1
	 */
	public Team getH1() {
		return varH1;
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
		s += "	ct --> " + varCt + java.lang.System.lineSeparator();
		s += "	h1 --> " + varH1 + java.lang.System.lineSeparator();
		s += "	t --> " + varT + java.lang.System.lineSeparator();
		s += "	w --> " + varW + java.lang.System.lineSeparator();
		s += "} for " + getPattern();
		return s;
	}
}
