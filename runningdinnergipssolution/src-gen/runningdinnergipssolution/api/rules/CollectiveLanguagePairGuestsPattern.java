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
import runningdinnergipssolution.api.matches.CollectiveLanguagePairGuestsMatch;
import runningdinnergipssolution.api.RunningdinnergipssolutionAPI;
import runningdinnermetamodel.Language;
import runningdinnermetamodel.Team;

/**
 * The pattern [org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@1fc47215 (name: l), org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@7f958049 (name: t1), org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@2280f9fa (name: t2)] which does the following:
 * ALright nochmal verbessert. Jetzt wird nur noch auf die zwei gast Teams geprüft. Das ganze funktioniert, dawir in GuestAt schon prüfen, ob Guest und Host die gleiche Sprache sprechen und da wir nur zwei Sprachenim anmeldeformular anbieten, wird so schon sichergestellt, dass alle Teams an einem gang die gleiche sprache sprechenich glaube hier kann man auch das pattern collectiveLanguageth benutzen, man muss dann nur drauf achten das h != h in unserem kontext
 */
@SuppressWarnings("unused")
public class CollectiveLanguagePairGuestsPattern extends GraphTransformationPattern<CollectiveLanguagePairGuestsMatch, CollectiveLanguagePairGuestsPattern> {
	private static String patternName = "collectiveLanguagePairGuests";

	/**
	 * Creates a new pattern collectiveLanguagePairGuests().
	 * 
	 * @param api
	 *            the API the pattern belongs to
	 * @param interpreter
	 *            the interpreter
	 */
	
	public CollectiveLanguagePairGuestsPattern(final RunningdinnergipssolutionAPI api, final GraphTransformationInterpreter interpreter) {
		super(api, interpreter, patternName);
	}

	@Override
	public CollectiveLanguagePairGuestsMatch convertMatch(final IMatch match) {
		return new CollectiveLanguagePairGuestsMatch(this, match);
	}

	@Override
	protected List<String> getParameterNames() {
		List<String> names = new ArrayList<String>();
		names.add("l");
		names.add("t1");
		names.add("t2");
		return names;
	}

	/**
	 * Binds the node l to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public CollectiveLanguagePairGuestsPattern bindL(final Language object) {
		parameters.put("l", Objects.requireNonNull(object, "l must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node l to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public CollectiveLanguagePairGuestsPattern unbindL() {
		parameters.remove("l");
		return this;
	}

	/**
	 * Binds the node t1 to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public CollectiveLanguagePairGuestsPattern bindT1(final Team object) {
		parameters.put("t1", Objects.requireNonNull(object, "t1 must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node t1 to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public CollectiveLanguagePairGuestsPattern unbindT1() {
		parameters.remove("t1");
		return this;
	}

	/**
	 * Binds the node t2 to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public CollectiveLanguagePairGuestsPattern bindT2(final Team object) {
		parameters.put("t2", Objects.requireNonNull(object, "t2 must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node t2 to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public CollectiveLanguagePairGuestsPattern unbindT2() {
		parameters.remove("t2");
		return this;
	}
	
	@Override
	public String toString() {
		String s = "pattern " + patternName + " {" + java.lang.System.lineSeparator();
		s += "	l --> " + parameters.get("l") + java.lang.System.lineSeparator();
		s += "	t1 --> " + parameters.get("t1") + java.lang.System.lineSeparator();
		s += "	t2 --> " + parameters.get("t2") + java.lang.System.lineSeparator();
		s += "}";
		return s;
	}
}
