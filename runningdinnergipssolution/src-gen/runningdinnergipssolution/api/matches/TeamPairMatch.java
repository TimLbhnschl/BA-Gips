package runningdinnergipssolution.api.matches;

import org.emoflon.ibex.common.operational.IMatch;
import org.emoflon.ibex.gt.api.GraphTransformationMatch;
import runningdinnergipssolution.api.rules.TeamPairPattern;
import runningdinnermetamodel.Team;

/**
 * A match for the pattern <code>teamPair()</code>.
 */
public class TeamPairMatch extends GraphTransformationMatch<TeamPairMatch, TeamPairPattern> {
	private Team varT1;
	private Team varT2;

	/**
	 * Creates a new match for the pattern <code>teamPair()</code>.
	 * 
	 * @param pattern
	 *            the pattern
	 * @param match
	 *            the untyped match
	 */
	public TeamPairMatch(final TeamPairPattern pattern, final IMatch match) {
		super(pattern, match);
		varT1 = (Team) match.get("t1");
		varT2 = (Team) match.get("t2");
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
		s += "	t1 --> " + varT1 + java.lang.System.lineSeparator();
		s += "	t2 --> " + varT2 + java.lang.System.lineSeparator();
		s += "} for " + getPattern();
		return s;
	}
}
