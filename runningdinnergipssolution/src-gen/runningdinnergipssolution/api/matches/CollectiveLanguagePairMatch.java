package runningdinnergipssolution.api.matches;

import org.emoflon.ibex.common.operational.IMatch;
import org.emoflon.ibex.gt.api.GraphTransformationMatch;
import runningdinnergipssolution.api.rules.CollectiveLanguagePairPattern;
import runningdinnermetamodel.Language;
import runningdinnermetamodel.Team;

/**
 * A match for the pattern <code>collectiveLanguagePair()</code>.
 */
public class CollectiveLanguagePairMatch extends GraphTransformationMatch<CollectiveLanguagePairMatch, CollectiveLanguagePairPattern> {
	private Team varH;
	private Language varL;
	private Team varT;

	/**
	 * Creates a new match for the pattern <code>collectiveLanguagePair()</code>.
	 * 
	 * @param pattern
	 *            the pattern
	 * @param match
	 *            the untyped match
	 */
	public CollectiveLanguagePairMatch(final CollectiveLanguagePairPattern pattern, final IMatch match) {
		super(pattern, match);
		varH = (Team) match.get("h");
		varL = (Language) match.get("l");
		varT = (Team) match.get("t");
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
	 * Returns the l.
	 *
	 * @return the l
	 */
	public Language getL() {
		return varL;
	}

	/**
	 * Returns the t.
	 *
	 * @return the t
	 */
	public Team getT() {
		return varT;
	}

	@Override
	public String toString() {
		String s = "match {" + java.lang.System.lineSeparator();
		s += "	h --> " + varH + java.lang.System.lineSeparator();
		s += "	l --> " + varL + java.lang.System.lineSeparator();
		s += "	t --> " + varT + java.lang.System.lineSeparator();
		s += "} for " + getPattern();
		return s;
	}
}
