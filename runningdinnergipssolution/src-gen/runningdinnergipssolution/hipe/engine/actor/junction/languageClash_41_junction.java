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

public class languageClash_41_junction extends GenericJunctionActor{
	private Map<Object, Collection<HMatch>> team_1_AttrMap = HiPEMultiUtil.createMap();
	
	@Override
	protected void initializePorts(Map<String, ActorRef> name2actor, JunctionNode node) {
		constraints.add(this::check_constraint_8);
		
		ports = new LinkedList<>();
		ports.add(new PortJunctionLeft(node.getPorts().getPort().get(0), getSelf(), name2actor.get("languageClash_40_nacjunction"), this::returnTrue , 0  , false ));
	}
	
	@Override
	protected void registerMatchForAttributeChanges(HMatch match) {
		Object[] matchObjects = match.getNodes();
		Collection<HMatch> team_0_Matches = team_1_AttrMap.get(matchObjects[0]);
		if(team_0_Matches == null) {
			team_0_Matches = new LinkedList<>();
			team_1_AttrMap.put(matchObjects[0], team_0_Matches);
		}
		
		team_0_Matches.add(match);
		
		Collection<HMatch> team_1_Matches = team_1_AttrMap.get(matchObjects[1]);
		if(team_1_Matches == null) {
			team_1_Matches = new LinkedList<>();
			team_1_AttrMap.put(matchObjects[1], team_1_Matches);
		}
		
		team_1_Matches.add(match);
		
		Collection<HMatch> team_2_Matches = team_1_AttrMap.get(matchObjects[2]);
		if(team_2_Matches == null) {
			team_2_Matches = new LinkedList<>();
			team_1_AttrMap.put(matchObjects[2], team_2_Matches);
		}
		
		team_2_Matches.add(match);
		
	}
	
	@Override
	protected void deregisterMatchForAttributeChanges(Set<HMatch> matches, HMatch match) {
		Object[] matchObjects = match.getNodes();
		Collection<HMatch> matches_0 = team_1_AttrMap.get(matchObjects[0]);
		if(matches_0 != null) {
			matches_0.remove(match);
		}
		Collection<HMatch> matches_1 = team_1_AttrMap.get(matchObjects[1]);
		if(matches_1 != null) {
			matches_1.remove(match);
		}
		Collection<HMatch> matches_2 = team_1_AttrMap.get(matchObjects[2]);
		if(matches_2 != null) {
			matches_2.remove(match);
		}
	}
	
	@Override
	protected void changeAttribute(AttributeChanged<HMatch> message) {
		for(Port<?> port : ports) {
			message.initialMessage.increment();
			port.forwardMessage(message);
		}
		Object obj = message.node;
		if(obj instanceof runningdinnermetamodel.Team) {
			if(team_1_AttrMap.containsKey(obj)) {
				for(HMatch attr_match : team_1_AttrMap.get(obj)) {
					for(int i=0; i<ports.size(); i++) {
						Port<HMatch> port = ports.get(i);
						HMatch match = attr_match;
												
						if(match.isConstraintSatisfied(i)) {
							if(!constraints.get(i).apply(match, i))
								port.sendRemove(message.initialMessage, match);
						}
						else {
							if(constraints.get(i).apply(match, i))
								port.sendAdd(message.initialMessage, match);
						}
					}
				}
			}
		}
		
		message.initialMessage.decrement();
	}
	
	public boolean check_constraint_8(HMatch match, int index) {
		runningdinnermetamodel.Team h = (runningdinnermetamodel.Team) match.getNodes()[1];
		runningdinnermetamodel.Team t2 = (runningdinnermetamodel.Team) match.getNodes()[2];
		runningdinnermetamodel.Team t1 = (runningdinnermetamodel.Team) match.getNodes()[0];
		boolean predicate = !h.equals(t1) && !t1.equals(t2) && t1.getName()<t2.getName();
		match.setConstraintSatisfied(index, predicate);
		return predicate;
	}
	
}

