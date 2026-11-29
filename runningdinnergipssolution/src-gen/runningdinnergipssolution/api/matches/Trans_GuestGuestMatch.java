package runningdinnergipssolution.api.matches;

import org.emoflon.ibex.common.operational.IMatch;
import org.emoflon.ibex.gt.api.GraphTransformationMatch;
import runningdinnergipssolution.api.rules.Trans_GuestGuestPattern;
import runningdinnermetamodel.Team;
import runningdinnermetamodel.Way;

/**
 * A match for the pattern <code>trans_GuestGuest()</code>.
 */
public class Trans_GuestGuestMatch extends GraphTransformationMatch<Trans_GuestGuestMatch, Trans_GuestGuestPattern> {
	private Team varH1;
	private Team varH2;
	private Team varT;
	private Way varW;

	/**
	 * Creates a new match for the pattern <code>trans_GuestGuest()</code>.
	 * 
	 * @param pattern
	 *            the pattern
	 * @param match
	 *            the untyped match
	 */
	public Trans_GuestGuestMatch(final Trans_GuestGuestPattern pattern, final IMatch match) {
		super(pattern, match);
		varH1 = (Team) match.get("h1");
		varH2 = (Team) match.get("h2");
		varT = (Team) match.get("t");
		varW = (Way) match.get("w");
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
		s += "	h1 --> " + varH1 + java.lang.System.lineSeparator();
		s += "	h2 --> " + varH2 + java.lang.System.lineSeparator();
		s += "	t --> " + varT + java.lang.System.lineSeparator();
		s += "	w --> " + varW + java.lang.System.lineSeparator();
		s += "} for " + getPattern();
		return s;
	}
}
