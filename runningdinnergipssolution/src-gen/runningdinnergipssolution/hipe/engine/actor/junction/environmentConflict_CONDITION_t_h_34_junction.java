package runningdinnergipssolution.hipe.engine.actor.junction;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import java.util.Set;

import akka.actor.AbstractActor;
import akka.actor.ActorRef;

import hipe.engine.actor.Port;
import hipe.engine.util.HiPESet;
import hipe.engine.match.EdgeMatch;
import hipe.engine.match.HMatch;
import hipe.engine.actor.junction.PortJunction;
import hipe.engine.actor.junction.PortJunctionLeft;
import hipe.engine.actor.junction.PortJunctionRight;
import hipe.engine.message.input.AttributeChanged;
import hipe.engine.util.HiPEMultiUtil;

import hipe.generic.match.GenericJunctionMatch;
import hipe.generic.actor.junction.GenericJunctionActor;

import hipe.network.JunctionNode;

public class environmentConflict_CONDITION_t_h_34_junction extends GenericJunctionActor{
	
	@Override
	protected void initializePorts(Map<String, ActorRef> name2actor, JunctionNode node) {
		constraints.add(this::check_constraint_6);
		constraints.add(this::check_constraint_13);
		constraints.add(this::check_constraint_15);
		constraints.add(this::check_constraint_17);
		
		ports = new LinkedList<>();
		ports.add(new PortJunction(node.getPorts().getPort().get(0), getSelf(), name2actor.get("environmentConflict_CONDITION_t_h_production"), this::returnTrue , 0  , false ));
		ports.add(new PortJunctionRight(node.getPorts().getPort().get(1), getSelf(), name2actor.get("teamIsGuestAtDessert_51_nacjunction"), this::returnTrue , 1  , false ));
		ports.add(new PortJunctionRight(node.getPorts().getPort().get(2), getSelf(), name2actor.get("teamIsGuestAtMain_62_nacjunction"), this::returnTrue , 2  , false ));
		ports.add(new PortJunctionRight(node.getPorts().getPort().get(3), getSelf(), name2actor.get("teamIsGuestAtStarter_73_nacjunction"), this::returnTrue , 3  , false ));
	}
	
	@Override
	protected void registerMatchForAttributeChanges(HMatch match) {
	}
	
	@Override
	protected void deregisterMatchForAttributeChanges(Set<HMatch> matches, HMatch match) {
	}
	
	@Override
	protected void changeAttribute(AttributeChanged<HMatch> message) {
		for(Port<?> port : ports) {
			message.initialMessage.increment();
			port.forwardMessage(message);
		}
		
		message.initialMessage.decrement();
	}
	
	public boolean check_constraint_6(HMatch match, int index) {
		runningdinnermetamodel.Team h = (runningdinnermetamodel.Team) match.getNodes()[0];
		runningdinnermetamodel.Team t = (runningdinnermetamodel.Team) match.getNodes()[2];
		boolean predicate = !h.equals(t);
		match.setConstraintSatisfied(index, predicate);
		return predicate;
	}
	
	public boolean check_constraint_13(HMatch match, int index) {
		runningdinnermetamodel.Team h = (runningdinnermetamodel.Team) match.getNodes()[0];
		runningdinnermetamodel.Team t = (runningdinnermetamodel.Team) match.getNodes()[2];
		boolean predicate = !h.equals(t);
		match.setConstraintSatisfied(index, predicate);
		return predicate;
	}
	
	public boolean check_constraint_15(HMatch match, int index) {
		runningdinnermetamodel.Team h = (runningdinnermetamodel.Team) match.getNodes()[0];
		runningdinnermetamodel.Team t = (runningdinnermetamodel.Team) match.getNodes()[2];
		boolean predicate = !h.equals(t);
		match.setConstraintSatisfied(index, predicate);
		return predicate;
	}
	
	public boolean check_constraint_17(HMatch match, int index) {
		runningdinnermetamodel.Team h = (runningdinnermetamodel.Team) match.getNodes()[0];
		runningdinnermetamodel.Team t = (runningdinnermetamodel.Team) match.getNodes()[2];
		boolean predicate = !h.equals(t);
		match.setConstraintSatisfied(index, predicate);
		return predicate;
	}
	
}

