package runningdinnergipssolution.api.matches;

import org.emoflon.ibex.common.operational.IMatch;
import org.emoflon.ibex.gt.api.GraphTransformationMatch;
import runningdinnergipssolution.api.rules.LanguageClash2Pattern;
import runningdinnermetamodel.Team;

/**
 * A match for the pattern <code>languageClash2()</code>.
 */
public class LanguageClash2Match extends GraphTransformationMatch<LanguageClash2Match, LanguageClash2Pattern> {
	private Team varH;
	private Team varT;

	/**
	 * Creates a new match for the pattern <code>languageClash2()</code>.
	 * 
	 * @param pattern
	 *            the pattern
	 * @param match
	 *            the untyped match
	 */
	public LanguageClash2Match(final LanguageClash2Pattern pattern, final IMatch match) {
		super(pattern, match);
		varH = (Team) match.get("h");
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
		s += "	t --> " + varT + java.lang.System.lineSeparator();
		s += "} for " + getPattern();
		return s;
	}
}
