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
import runningdinnergipssolution.api.matches.LanguageClash2Match;
import runningdinnergipssolution.api.RunningdinnergipssolutionAPI;
import runningdinnermetamodel.Team;

/**
 * The pattern [org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@58d3f205 (name: h), org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@6dfa71c9 (name: t)] which does the following:
 * If this pattern is not self-explaining, you really should add some comment in the specification.
 */
@SuppressWarnings("unused")
public class LanguageClash2Pattern extends GraphTransformationPattern<LanguageClash2Match, LanguageClash2Pattern> {
	private static String patternName = "languageClash2";

	/**
	 * Creates a new pattern languageClash2().
	 * 
	 * @param api
	 *            the API the pattern belongs to
	 * @param interpreter
	 *            the interpreter
	 */
	
	public LanguageClash2Pattern(final RunningdinnergipssolutionAPI api, final GraphTransformationInterpreter interpreter) {
		super(api, interpreter, patternName);
	}

	@Override
	public LanguageClash2Match convertMatch(final IMatch match) {
		return new LanguageClash2Match(this, match);
	}

	@Override
	protected List<String> getParameterNames() {
		List<String> names = new ArrayList<String>();
		names.add("h");
		names.add("t");
		return names;
	}

	/**
	 * Binds the node h to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public LanguageClash2Pattern bindH(final Team object) {
		parameters.put("h", Objects.requireNonNull(object, "h must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node h to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public LanguageClash2Pattern unbindH() {
		parameters.remove("h");
		return this;
	}

	/**
	 * Binds the node t to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public LanguageClash2Pattern bindT(final Team object) {
		parameters.put("t", Objects.requireNonNull(object, "t must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node t to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public LanguageClash2Pattern unbindT() {
		parameters.remove("t");
		return this;
	}
	
	@Override
	public String toString() {
		String s = "pattern " + patternName + " {" + java.lang.System.lineSeparator();
		s += "	h --> " + parameters.get("h") + java.lang.System.lineSeparator();
		s += "	t --> " + parameters.get("t") + java.lang.System.lineSeparator();
		s += "}";
		return s;
	}
}
