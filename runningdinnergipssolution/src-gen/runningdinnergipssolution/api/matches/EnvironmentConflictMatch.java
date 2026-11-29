package runningdinnergipssolution.api.matches;

import org.emoflon.ibex.common.operational.IMatch;
import org.emoflon.ibex.gt.api.GraphTransformationMatch;
import runningdinnergipssolution.api.rules.EnvironmentConflictPattern;
import runningdinnermetamodel.CriticalAllergie;
import runningdinnermetamodel.Team;

/**
 * A match for the pattern <code>environmentConflict()</code>.
 */
public class EnvironmentConflictMatch extends GraphTransformationMatch<EnvironmentConflictMatch, EnvironmentConflictPattern> {
	private CriticalAllergie varCa;
	private Team varH;
	private Team varT;

	/**
	 * Creates a new match for the pattern <code>environmentConflict()</code>.
	 * 
	 * @param pattern
	 *            the pattern
	 * @param match
	 *            the untyped match
	 */
	public EnvironmentConflictMatch(final EnvironmentConflictPattern pattern, final IMatch match) {
		super(pattern, match);
		varCa = (CriticalAllergie) match.get("ca");
		varH = (Team) match.get("h");
		varT = (Team) match.get("t");
	}

	/**
	 * Returns the ca.
	 *
	 * @return the ca
	 */
	public CriticalAllergie getCa() {
		return varCa;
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

	@Override
	public String toString() {
		String s = "match {" + java.lang.System.lineSeparator();
		s += "	ca --> " + varCa + java.lang.System.lineSeparator();
		s += "	h --> " + varH + java.lang.System.lineSeparator();
		s += "	t --> " + varT + java.lang.System.lineSeparator();
		s += "} for " + getPattern();
		return s;
	}
}
