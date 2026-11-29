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
import runningdinnergipssolution.api.matches.CollectiveLanguagePairMatch;
import runningdinnergipssolution.api.RunningdinnergipssolutionAPI;
import runningdinnermetamodel.Language;
import runningdinnermetamodel.Team;

/**
 * The pattern [org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@6bfef2e9 (name: h), org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@2634b78b (name: l), org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@4943b8a3 (name: t)] which does the following:
 * If this pattern is not self-explaining, you really should add some comment in the specification.
 */
@SuppressWarnings("unused")
public class CollectiveLanguagePairPattern extends GraphTransformationPattern<CollectiveLanguagePairMatch, CollectiveLanguagePairPattern> {
	private static String patternName = "collectiveLanguagePair";

	/**
	 * Creates a new pattern collectiveLanguagePair().
	 * 
	 * @param api
	 *            the API the pattern belongs to
	 * @param interpreter
	 *            the interpreter
	 */
	
	public CollectiveLanguagePairPattern(final RunningdinnergipssolutionAPI api, final GraphTransformationInterpreter interpreter) {
		super(api, interpreter, patternName);
	}

	@Override
	public CollectiveLanguagePairMatch convertMatch(final IMatch match) {
		return new CollectiveLanguagePairMatch(this, match);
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
	public CollectiveLanguagePairPattern bindH(final Team object) {
		parameters.put("h", Objects.requireNonNull(object, "h must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node h to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public CollectiveLanguagePairPattern unbindH() {
		parameters.remove("h");
		return this;
	}

	/**
	 * Binds the node l to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public CollectiveLanguagePairPattern bindL(final Language object) {
		parameters.put("l", Objects.requireNonNull(object, "l must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node l to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public CollectiveLanguagePairPattern unbindL() {
		parameters.remove("l");
		return this;
	}

	/**
	 * Binds the node t to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public CollectiveLanguagePairPattern bindT(final Team object) {
		parameters.put("t", Objects.requireNonNull(object, "t must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node t to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public CollectiveLanguagePairPattern unbindT() {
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
