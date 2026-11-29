package runningdinnergipssolution.api.matches;

import org.emoflon.ibex.common.operational.IMatch;
import org.emoflon.ibex.gt.api.GraphTransformationMatch;
import runningdinnergipssolution.api.rules.CollectiveLanguagePairGuestsPattern;
import runningdinnermetamodel.Language;
import runningdinnermetamodel.Team;

/**
 * A match for the pattern <code>collectiveLanguagePairGuests()</code>.
 */
public class CollectiveLanguagePairGuestsMatch extends GraphTransformationMatch<CollectiveLanguagePairGuestsMatch, CollectiveLanguagePairGuestsPattern> {
	private Language varL;
	private Team varT1;
	private Team varT2;

	/**
	 * Creates a new match for the pattern <code>collectiveLanguagePairGuests()</code>.
	 * 
	 * @param pattern
	 *            the pattern
	 * @param match
	 *            the untyped match
	 */
	public CollectiveLanguagePairGuestsMatch(final CollectiveLanguagePairGuestsPattern pattern, final IMatch match) {
		super(pattern, match);
		varL = (Language) match.get("l");
		varT1 = (Team) match.get("t1");
		varT2 = (Team) match.get("t2");
	}

	/**
	 * Returns the l.
	 *
	 * @return the l
	 */
	public Language getL() {
		return varL;
	}

	/**
	 * Returns the t1.
	 *
	 * @return the t1
	 */
	public Team getT1() {
		return varT1;
	}

	/**
	 * Returns the t2.
	 *
	 * @return the t2
	 */
	public Team getT2() {
		return varT2;
	}

	@Override
	public String toString() {
		String s = "match {" + java.lang.System.lineSeparator();
		s += "	l --> " + varL + java.lang.System.lineSeparator();
		s += "	t1 --> " + varT1 + java.lang.System.lineSeparator();
		s += "	t2 --> " + varT2 + java.lang.System.lineSeparator();
		s += "} for " + getPattern();
		return s;
	}
}
