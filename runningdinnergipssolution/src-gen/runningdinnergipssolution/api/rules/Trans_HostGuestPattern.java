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
import runningdinnergipssolution.api.matches.Trans_HostGuestMatch;
import runningdinnergipssolution.api.RunningdinnergipssolutionAPI;
import runningdinnermetamodel.Course;
import runningdinnermetamodel.Team;
import runningdinnermetamodel.Way;

/**
 * The pattern [org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@64cf1ec8 (name: c), org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@20d135a5 (name: h2), org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@4b8e4018 (name: t), org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@197f8add (name: w)] which does the following:
 * : Host bei Starter (t) -> Gast bei h2 (Reise von eigener Küche t zu Host h2)
 */
@SuppressWarnings("unused")
public class Trans_HostGuestPattern extends GraphTransformationPattern<Trans_HostGuestMatch, Trans_HostGuestPattern> {
	private static String patternName = "trans_HostGuest";

	/**
	 * Creates a new pattern trans_HostGuest().
	 * 
	 * @param api
	 *            the API the pattern belongs to
	 * @param interpreter
	 *            the interpreter
	 */
	
	public Trans_HostGuestPattern(final RunningdinnergipssolutionAPI api, final GraphTransformationInterpreter interpreter) {
		super(api, interpreter, patternName);
	}

	@Override
	public Trans_HostGuestMatch convertMatch(final IMatch match) {
		return new Trans_HostGuestMatch(this, match);
	}

	@Override
	protected List<String> getParameterNames() {
		List<String> names = new ArrayList<String>();
		names.add("c");
		names.add("h2");
		names.add("t");
		names.add("w");
		return names;
	}

	/**
	 * Binds the node c to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_HostGuestPattern bindC(final Course object) {
		parameters.put("c", Objects.requireNonNull(object, "c must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node c to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_HostGuestPattern unbindC() {
		parameters.remove("c");
		return this;
	}

	/**
	 * Binds the node h2 to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_HostGuestPattern bindH2(final Team object) {
		parameters.put("h2", Objects.requireNonNull(object, "h2 must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node h2 to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_HostGuestPattern unbindH2() {
		parameters.remove("h2");
		return this;
	}

	/**
	 * Binds the node t to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_HostGuestPattern bindT(final Team object) {
		parameters.put("t", Objects.requireNonNull(object, "t must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node t to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_HostGuestPattern unbindT() {
		parameters.remove("t");
		return this;
	}

	/**
	 * Binds the node w to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_HostGuestPattern bindW(final Way object) {
		parameters.put("w", Objects.requireNonNull(object, "w must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node w to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_HostGuestPattern unbindW() {
		parameters.remove("w");
		return this;
	}
	
	@Override
	public String toString() {
		String s = "pattern " + patternName + " {" + java.lang.System.lineSeparator();
		s += "	c --> " + parameters.get("c") + java.lang.System.lineSeparator();
		s += "	h2 --> " + parameters.get("h2") + java.lang.System.lineSeparator();
		s += "	t --> " + parameters.get("t") + java.lang.System.lineSeparator();
		s += "	w --> " + parameters.get("w") + java.lang.System.lineSeparator();
		s += "}";
		return s;
	}
}
