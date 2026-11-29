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
import runningdinnergipssolution.api.matches.Trans_GuestGuestMatch;
import runningdinnergipssolution.api.RunningdinnergipssolutionAPI;
import runningdinnermetamodel.Team;
import runningdinnermetamodel.Way;

/**
 * The pattern [org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@2a531e4d (name: h1), org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@36a6c854 (name: h2), org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@3b3f923f (name: t), org.emoflon.ibex.patternmodel.IBeXPatternModel.impl.IBeXNodeImpl@63289e52 (name: w)] which does the following:
 * mapping guestMeetingStarter to teamPairAtCourse;mapping guestMeetingMain to teamPairAtCourse;mapping guestMeetingDessert to teamPairAtCourse;constraint with teamPairAtCourse {mappings.guestAtStarter->filter(element.nodes.t == context.nodes.t1 & element.nodes.c == context.nodes.c)->sum(element.value)+mappings.guestAtStarter->filter(element.nodes.t == context.nodes.t2 & element.nodes.c == context.nodes.c)->sum(element.value)<= 1 +mappings.guestMeetingStarter->filter(element.nodes.t1 == context.nodes.t1 & element.nodes.t2 == context.nodes.t2 & element.nodes.c == context.nodes.c)->sum(element.value)}constraint with teamPairAtCourse {mappings.guestAtMain->filter(element.nodes.t == context.nodes.t1 & element.nodes.c == context.nodes.c)->sum(element.value)+mappings.guestAtMain->filter(element.nodes.t == context.nodes.t2 & element.nodes.c == context.nodes.c)->sum(element.value)<= 1 +mappings.guestMeetingMain->filter(element.nodes.t1 == context.nodes.t1 & element.nodes.t2 == context.nodes.t2 & element.nodes.c == context.nodes.c)->sum(element.value)}constraint with teamPairAtCourse {mappings.guestAtDessert->filter(element.nodes.t == context.nodes.t1 & element.nodes.c == context.nodes.c)->sum(element.value)+mappings.guestAtDessert->filter(element.nodes.t == context.nodes.t2 & element.nodes.c == context.nodes.c)->sum(element.value)<= 1 +mappings.guestMeetingDessert->filter(element.nodes.t1 == context.nodes.t1 & element.nodes.t2 == context.nodes.t2 & element.nodes.c == context.nodes.c)->sum(element.value)}4. Das globale Haupt-Constraint: Summe ALLER Begegnungen über alle 3 Gänge <= 1constraint with teamPair {A) Host-Guest Begegnungen (Vorspeise, Hauptspeise, Dessert)mappings.guestAtStarter->filter(element.nodes.t == context.nodes.t1 & element.nodes.h == context.nodes.t2 |element.nodes.t == context.nodes.t2 & element.nodes.h == context.nodes.t1)->sum(element.value) +mappings.guestAtMain->filter(element.nodes.t == context.nodes.t1 & element.nodes.h == context.nodes.t2 |element.nodes.t == context.nodes.t2 & element.nodes.h == context.nodes.t1)->sum(element.value) +mappings.guestAtDessert->filter(element.nodes.t == context.nodes.t1 & element.nodes.h == context.nodes.t2 |element.nodes.t == context.nodes.t2 & element.nodes.h == context.nodes.t1)->sum(element.value) +B) Guest-Guest Begegnungen (Vorspeise, Hauptspeise, Dessert)mappings.guestMeetingStarter->filter(element.nodes.t1 == context.nodes.t1 & element.nodes.t2 == context.nodes.t2)->sum(element.value) +mappings.guestMeetingMain->filter(element.nodes.t1 == context.nodes.t1 & element.nodes.t2 == context.nodes.t2)->sum(element.value) +mappings.guestMeetingDessert->filter(element.nodes.t1 == context.nodes.t1 & element.nodes.t2 == context.nodes.t2)->sum(element.value)<= 1}Neue Weg Funktion: Gast bei h1 -> Gast bei h2 (Reise von Host h1 zu Host h2)
 */
@SuppressWarnings("unused")
public class Trans_GuestGuestPattern extends GraphTransformationPattern<Trans_GuestGuestMatch, Trans_GuestGuestPattern> {
	private static String patternName = "trans_GuestGuest";

	/**
	 * Creates a new pattern trans_GuestGuest().
	 * 
	 * @param api
	 *            the API the pattern belongs to
	 * @param interpreter
	 *            the interpreter
	 */
	
	public Trans_GuestGuestPattern(final RunningdinnergipssolutionAPI api, final GraphTransformationInterpreter interpreter) {
		super(api, interpreter, patternName);
	}

	@Override
	public Trans_GuestGuestMatch convertMatch(final IMatch match) {
		return new Trans_GuestGuestMatch(this, match);
	}

	@Override
	protected List<String> getParameterNames() {
		List<String> names = new ArrayList<String>();
		names.add("h1");
		names.add("h2");
		names.add("t");
		names.add("w");
		return names;
	}

	/**
	 * Binds the node h1 to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_GuestGuestPattern bindH1(final Team object) {
		parameters.put("h1", Objects.requireNonNull(object, "h1 must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node h1 to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_GuestGuestPattern unbindH1() {
		parameters.remove("h1");
		return this;
	}

	/**
	 * Binds the node h2 to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_GuestGuestPattern bindH2(final Team object) {
		parameters.put("h2", Objects.requireNonNull(object, "h2 must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node h2 to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_GuestGuestPattern unbindH2() {
		parameters.remove("h2");
		return this;
	}

	/**
	 * Binds the node t to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_GuestGuestPattern bindT(final Team object) {
		parameters.put("t", Objects.requireNonNull(object, "t must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node t to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_GuestGuestPattern unbindT() {
		parameters.remove("t");
		return this;
	}

	/**
	 * Binds the node w to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_GuestGuestPattern bindW(final Way object) {
		parameters.put("w", Objects.requireNonNull(object, "w must not be null!"));
		return this;
	}
	
	/**
	 * Unbinds the node w to the given object.
	 *
	 * @param object
	 *            the object to set
	 */
	public Trans_GuestGuestPattern unbindW() {
		parameters.remove("w");
		return this;
	}
	
	@Override
	public String toString() {
		String s = "pattern " + patternName + " {" + java.lang.System.lineSeparator();
		s += "	h1 --> " + parameters.get("h1") + java.lang.System.lineSeparator();
		s += "	h2 --> " + parameters.get("h2") + java.lang.System.lineSeparator();
		s += "	t --> " + parameters.get("t") + java.lang.System.lineSeparator();
		s += "	w --> " + parameters.get("w") + java.lang.System.lineSeparator();
		s += "}";
		return s;
	}
}
