package runningdinnergipssolution.api.rules;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import org.emoflon.ibex.common.operational.IMatch;
import org.emoflon.ibex.gt.api.GraphTransformationPattern;
import org.emoflon.ibex.gt.engine.GraphTransformationInterpreter;
import runningdinnergipssolution.api.matches.CollectiveLanguagethMatch;
import runningdinnergipssolution.api.RunningdinnergipssolutionAPI;
import runningdinnermetamodel.Language;
import runningdinnermetamodel.Team;

/**
 * The pattern [org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@7c98a9ec (name: h), org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@41fc23ad (name: l), org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@2d423c01 (name: t)] which does the following:
 * pattern collectiveLanguagePair {t:Team{-speaks -> l}h:Team{-speaks -> l}l : Language}
 */
@SuppressWarnings("unused")
public class CollectiveLanguagethPattern extends GraphTransformationPattern<CollectiveLanguagethMatch, CollectiveLanguagethPattern> {
	private static String patternName = "collectiveLanguageth";

	/**
	 * Creates a new pattern collectiveLanguageth().
	 * 
	 * @param api
	 *            the API the pattern belongs to
	 * @param interpreter
	 *            the interpreter
	 */
	
	public CollectiveLanguagethPattern(final RunningdinnergipssolutionAPI api, final GraphTransformationInterpreter interpreter) {
		super(api, interpreter, patternName);
	}

	@Override
	public CollectiveLanguagethMatch convertMatch(final IMatch match) {
		return new CollectiveLanguagethMatch(this, match);
	}

	@Override
	protected List<String> getParameterNames() {
		List<String> names = new ArrayList<String>();
		names.add("h");
		names.add("l");
		names.add("t");
		return names;
	}

	/**
	 * Binds the node h to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public CollectiveLanguagethPattern bindH(final Team object) {
		parameters.put("h", Objects.requireNonNull(object, "h must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node h to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public CollectiveLanguagethPattern unbindH() {
		parameters.remove("h");
		return this;
	}

	/**
	 * Binds the node l to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public CollectiveLanguagethPattern bindL(final Language object) {
		parameters.put("l", Objects.requireNonNull(object, "l must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node l to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public CollectiveLanguagethPattern unbindL() {
		parameters.remove("l");
		return this;
	}

	/**
	 * Binds the node t to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public CollectiveLanguagethPattern bindT(final Team object) {
		parameters.put("t", Objects.requireNonNull(object, "t must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node t to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public CollectiveLanguagethPattern unbindT() {
		parameters.remove("t");
		return this;
	}
	
	@Override
	public String toString() {
		String s = "pattern " + patternName + " {" + java.lang.System.lineSeparator();
		s += "	h --> " + parameters.get("h") + java.lang.System.lineSeparator();
		s += "	l --> " + parameters.get("l") + java.lang.System.lineSeparator();
		s += "	t --> " + parameters.get("t") + java.lang.System.lineSeparator();
		s += "}";
		return s;
	}
}
