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
import runningdinnergipssolution.api.matches.Trans_GuestHostMatch;
import runningdinnergipssolution.api.RunningdinnergipssolutionAPI;
import runningdinnermetamodel.Course;
import runningdinnermetamodel.Team;
import runningdinnermetamodel.Way;

/**
 * The pattern [org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@6747608a (name: ct), org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@1a6056ef (name: h1), org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@43134125 (name: t), org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@4101d430 (name: w)] which does the following:
 * : Gast bei h1 -> Host bei Main (t) (Reise von Host h1 nach Hause t)
 */
@SuppressWarnings("unused")
public class Trans_GuestHostPattern extends GraphTransformationPattern<Trans_GuestHostMatch, Trans_GuestHostPattern> {
	private static String patternName = "trans_GuestHost";

	/**
	 * Creates a new pattern trans_GuestHost().
	 * 
	 * @param api
	 *            the API the pattern belongs to
	 * @param interpreter
	 *            the interpreter
	 */
	
	public Trans_GuestHostPattern(final RunningdinnergipssolutionAPI api, final GraphTransformationInterpreter interpreter) {
		super(api, interpreter, patternName);
	}

	@Override
	public Trans_GuestHostMatch convertMatch(final IMatch match) {
		return new Trans_GuestHostMatch(this, match);
	}

	@Override
	protected List<String> getParameterNames() {
		List<String> names = new ArrayList<String>();
		names.add("ct");
		names.add("h1");
		names.add("t");
		names.add("w");
		return names;
	}

	/**
	 * Binds the node ct to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_GuestHostPattern bindCt(final Course object) {
		parameters.put("ct", Objects.requireNonNull(object, "ct must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node ct to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_GuestHostPattern unbindCt() {
		parameters.remove("ct");
		return this;
	}

	/**
	 * Binds the node h1 to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_GuestHostPattern bindH1(final Team object) {
		parameters.put("h1", Objects.requireNonNull(object, "h1 must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node h1 to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_GuestHostPattern unbindH1() {
		parameters.remove("h1");
		return this;
	}

	/**
	 * Binds the node t to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_GuestHostPattern bindT(final Team object) {
		parameters.put("t", Objects.requireNonNull(object, "t must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node t to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_GuestHostPattern unbindT() {
		parameters.remove("t");
		return this;
	}

	/**
	 * Binds the node w to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_GuestHostPattern bindW(final Way object) {
		parameters.put("w", Objects.requireNonNull(object, "w must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node w to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_GuestHostPattern unbindW() {
		parameters.remove("w");
		return this;
	}
	
	@Override
	public String toString() {
		String s = "pattern " + patternName + " {" + java.lang.System.lineSeparator();
		s += "	ct --> " + parameters.get("ct") + java.lang.System.lineSeparator();
		s += "	h1 --> " + parameters.get("h1") + java.lang.System.lineSeparator();
		s += "	t --> " + parameters.get("t") + java.lang.System.lineSeparator();
		s += "	w --> " + parameters.get("w") + java.lang.System.lineSeparator();
		s += "}";
		return s;
	}
}
