package runningdinnergipssolution.hipe.engine;

import akka.actor.ActorRef;
import akka.actor.Props;

import runningdinnergipssolution.hipe.engine.actor.NotificationActor;
import runningdinnergipssolution.hipe.engine.actor.DispatchActor;
import runningdinnergipssolution.hipe.engine.actor.junction.collectiveLanguagePairGuests_1_junction;
import runningdinnergipssolution.hipe.engine.actor.junction.collectiveLanguagePairGuests_CONDITION_t1_t2_7_junction;
import runningdinnergipssolution.hipe.engine.actor.junction.collectiveLanguageth_13_junction;
import runningdinnergipssolution.hipe.engine.actor.junction.collectiveLanguageth_CONDITION_t_h_19_junction;
import runningdinnergipssolution.hipe.engine.actor.junction.environmentConflict_28_junction;
import runningdinnergipssolution.hipe.engine.actor.junction.environmentConflict_CONDITION_t_h_34_junction;
import runningdinnergipssolution.hipe.engine.actor.junction.languageClash_43_junction;
import runningdinnergipssolution.hipe.engine.actor.junction.languageClash_41_junction;
import runningdinnergipssolution.hipe.engine.actor.junction.languageClash2_47_junction;
import runningdinnergipssolution.hipe.engine.actor.junction.teamIsGuestAtDessert_52_junction;
import runningdinnergipssolution.hipe.engine.actor.junction.teamIsGuestAtMain_63_junction;
import runningdinnergipssolution.hipe.engine.actor.junction.teamIsGuestAtStarter_74_junction;
import runningdinnergipssolution.hipe.engine.actor.junction.teamPair_83_junction;
import runningdinnergipssolution.hipe.engine.actor.junction.teamPairAtCourse_86_junction;
import runningdinnergipssolution.hipe.engine.actor.junction.trans_GuestGuest_93_junction;
import runningdinnergipssolution.hipe.engine.actor.junction.trans_GuestGuest_91_junction;
import runningdinnergipssolution.hipe.engine.actor.junction.trans_GuestHost_99_junction;
import runningdinnergipssolution.hipe.engine.actor.junction.trans_HostGuest_110_junction;

import hipe.engine.IHiPEEngine;
import hipe.engine.message.InitGenReferenceActor;

import hipe.generic.actor.GenericObjectActor;
import hipe.generic.actor.GenericReferenceActor;
import hipe.generic.actor.GenericProductionActor;
import hipe.generic.actor.junction.*;

import hipe.network.*;

public class HiPEEngine extends IHiPEEngine{
	
	public HiPEEngine(HiPENetwork network) {
		super(network);
	}
	
	public HiPEEngine() {
		super();
	}
	
	@Override
	public String getClassLocation() {
		return getClass().getProtectionDomain().getCodeSource().getLocation().getPath().toString();
	}
	
	@Override
	public String getPackageName() {
		return getClass().getPackageName();
	}
	
	@Override
	protected ActorRef getDispatchActor() {
		return system.actorOf(
			Props.create(DispatchActor.class, () -> new DispatchActor(name2actor, incUtil)),
			"DispatchActor");
	}
	
	@Override
	protected ActorRef getNotificationActor(boolean cascadingNotifications) {
		return system.actorOf(
			Props.create(NotificationActor.class, () -> new NotificationActor(dispatcher, incUtil, cascadingNotifications)), 
			"NotificationActor");
	}
	
	@Override
	public void createProductionNodes() {
		classes.put("collectiveLanguagePairGuests_production", GenericProductionActor.class);
		productionNodes2pattern.put("collectiveLanguagePairGuests_production", "collectiveLanguagePairGuests");
		classes.put("collectiveLanguagePairGuests_CONDITION_t1_t2_production", GenericProductionActor.class);
		productionNodes2pattern.put("collectiveLanguagePairGuests_CONDITION_t1_t2_production", "collectiveLanguagePairGuests_CONDITION_t1_t2");
		classes.put("collectiveLanguageth_production", GenericProductionActor.class);
		productionNodes2pattern.put("collectiveLanguageth_production", "collectiveLanguageth");
		classes.put("collectiveLanguageth_CONDITION_t_h_production", GenericProductionActor.class);
		productionNodes2pattern.put("collectiveLanguageth_CONDITION_t_h_production", "collectiveLanguageth_CONDITION_t_h");
		classes.put("courseIsDessert_production", GenericProductionActor.class);
		productionNodes2pattern.put("courseIsDessert_production", "courseIsDessert");
		classes.put("courseIsMain_production", GenericProductionActor.class);
		productionNodes2pattern.put("courseIsMain_production", "courseIsMain");
		classes.put("courseIsStarter_production", GenericProductionActor.class);
		productionNodes2pattern.put("courseIsStarter_production", "courseIsStarter");
		classes.put("environmentConflict_production", GenericProductionActor.class);
		productionNodes2pattern.put("environmentConflict_production", "environmentConflict");
		classes.put("environmentConflict_CONDITION_t_h_production", GenericProductionActor.class);
		productionNodes2pattern.put("environmentConflict_CONDITION_t_h_production", "environmentConflict_CONDITION_t_h");
		classes.put("languageClash_production", GenericProductionActor.class);
		productionNodes2pattern.put("languageClash_production", "languageClash");
		classes.put("languageClash2_production", GenericProductionActor.class);
		productionNodes2pattern.put("languageClash2_production", "languageClash2");
		classes.put("teamIsGuestAtDessert_production", GenericProductionActor.class);
		productionNodes2pattern.put("teamIsGuestAtDessert_production", "teamIsGuestAtDessert");
		classes.put("teamIsGuestAtMain_production", GenericProductionActor.class);
		productionNodes2pattern.put("teamIsGuestAtMain_production", "teamIsGuestAtMain");
		classes.put("teamIsGuestAtStarter_production", GenericProductionActor.class);
		productionNodes2pattern.put("teamIsGuestAtStarter_production", "teamIsGuestAtStarter");
		classes.put("teamPair_production", GenericProductionActor.class);
		productionNodes2pattern.put("teamPair_production", "teamPair");
		classes.put("teamPairAtCourse_production", GenericProductionActor.class);
		productionNodes2pattern.put("teamPairAtCourse_production", "teamPairAtCourse");
		classes.put("trans_GuestGuest_production", GenericProductionActor.class);
		productionNodes2pattern.put("trans_GuestGuest_production", "trans_GuestGuest");
		classes.put("trans_GuestHost_production", GenericProductionActor.class);
		productionNodes2pattern.put("trans_GuestHost_production", "trans_GuestHost");
		classes.put("trans_HostGuest_production", GenericProductionActor.class);
		productionNodes2pattern.put("trans_HostGuest_production", "trans_HostGuest");
		
	}
	
	@Override
	public void createJunctionNodes() {
		classes.put("collectiveLanguagePairGuests_1_junction", collectiveLanguagePairGuests_1_junction.class);
		classes.put("collectiveLanguagePairGuests_CONDITION_t1_t2_7_junction", collectiveLanguagePairGuests_CONDITION_t1_t2_7_junction.class);
		classes.put("collectiveLanguageth_13_junction", collectiveLanguageth_13_junction.class);
		classes.put("collectiveLanguageth_CONDITION_t_h_19_junction", collectiveLanguageth_CONDITION_t_h_19_junction.class);
		classes.put("environmentConflict_28_junction", environmentConflict_28_junction.class);
		classes.put("environmentConflict_CONDITION_t_h_34_junction", environmentConflict_CONDITION_t_h_34_junction.class);
		classes.put("languageClash_43_junction", languageClash_43_junction.class);
		classes.put("languageClash_41_junction", languageClash_41_junction.class);
		classes.put("languageClash_40_nacjunction", GenericNACJunctionActor.class);
		classes.put("languageClash2_47_junction", languageClash2_47_junction.class);
		classes.put("languageClash2_46_nacjunction", GenericNACJunctionActor.class);
		classes.put("teamIsGuestAtDessert_54_junction", GenericJunctionActor.class);
		classes.put("teamIsGuestAtDessert_52_junction", teamIsGuestAtDessert_52_junction.class);
		classes.put("teamIsGuestAtDessert_51_nacjunction", GenericNACJunctionActor.class);
		classes.put("teamIsGuestAtDessert_50_nacjunction", GenericNACJunctionActor.class);
		classes.put("teamIsGuestAtMain_65_junction", GenericJunctionActor.class);
		classes.put("teamIsGuestAtMain_63_junction", teamIsGuestAtMain_63_junction.class);
		classes.put("teamIsGuestAtMain_62_nacjunction", GenericNACJunctionActor.class);
		classes.put("teamIsGuestAtMain_61_nacjunction", GenericNACJunctionActor.class);
		classes.put("teamIsGuestAtStarter_76_junction", GenericJunctionActor.class);
		classes.put("teamIsGuestAtStarter_74_junction", teamIsGuestAtStarter_74_junction.class);
		classes.put("teamIsGuestAtStarter_73_nacjunction", GenericNACJunctionActor.class);
		classes.put("teamIsGuestAtStarter_72_nacjunction", GenericNACJunctionActor.class);
		classes.put("teamPair_83_junction", teamPair_83_junction.class);
		classes.put("teamPairAtCourse_88_junction", GenericJunctionActor.class);
		classes.put("teamPairAtCourse_86_junction", teamPairAtCourse_86_junction.class);
		classes.put("trans_GuestGuest_93_junction", trans_GuestGuest_93_junction.class);
		classes.put("trans_GuestGuest_91_junction", trans_GuestGuest_91_junction.class);
		classes.put("trans_GuestHost_101_junction", GenericJunctionActor.class);
		classes.put("trans_GuestHost_99_junction", trans_GuestHost_99_junction.class);
		classes.put("trans_HostGuest_110_junction", trans_HostGuest_110_junction.class);
		classes.put("trans_HostGuest_108_junction", GenericJunctionActor.class);
	}
	
	@Override
	public void createReferenceNodes() {
		classes.put("Team_speaks_0_reference",Team_speaks_0_reference.class);
		classes.put("Team_hasCriticalAllergiesAtHome_0_reference",Team_hasCriticalAllergiesAtHome_0_reference.class);
		classes.put("Team_isAllergicToCriticalAllergie_0_reference",Team_isAllergicToCriticalAllergie_0_reference.class);
		classes.put("Team_way_0_reference",Team_way_0_reference.class);
		classes.put("Way_destination_0_reference",Way_destination_0_reference.class);
		classes.put("Team_hosts_0_reference",Team_hosts_0_reference.class);
		
	}
	
	@Override
	public void createObjectNodes() {
		classes.put("Language_object",Language_object.class);
		classes.put("CriticalAllergie_object",CriticalAllergie_object.class);
		classes.put("Way_object",Way_object.class);
		classes.put("Team_object_SP0",Team_object_SP0.class);
		classes.put("Team_object_SP1",Team_object_SP1.class);
		classes.put("Team_object_SP2",Team_object_SP2.class);
		classes.put("Team_object_SP3",Team_object_SP3.class);
		classes.put("Course_object_SP0",Course_object_SP0.class);
		classes.put("Course_object_SP1",Course_object_SP1.class);
		
	}
	
	@Override
	public void initializeReferenceNodes() {
		name2initRefGen.put("Team_speaks_0_reference", new InitGenReferenceActor<runningdinnermetamodel.Team,runningdinnermetamodel.Language>(name2actor, name2node.get("Team_speaks_0_reference"), (o) -> o instanceof runningdinnermetamodel.Team, null, (o) -> o.getSpeaks(), false, prodUtil, incUtil));
		name2initRefGen.put("Team_hasCriticalAllergiesAtHome_0_reference", new InitGenReferenceActor<runningdinnermetamodel.Team,runningdinnermetamodel.CriticalAllergie>(name2actor, name2node.get("Team_hasCriticalAllergiesAtHome_0_reference"), (o) -> o instanceof runningdinnermetamodel.Team, null, (o) -> o.getHasCriticalAllergiesAtHome(), false, prodUtil, incUtil));
		name2initRefGen.put("Team_isAllergicToCriticalAllergie_0_reference", new InitGenReferenceActor<runningdinnermetamodel.Team,runningdinnermetamodel.CriticalAllergie>(name2actor, name2node.get("Team_isAllergicToCriticalAllergie_0_reference"), (o) -> o instanceof runningdinnermetamodel.Team, null, (o) -> o.getIsAllergicToCriticalAllergie(), false, prodUtil, incUtil));
		name2initRefGen.put("Team_way_0_reference", new InitGenReferenceActor<runningdinnermetamodel.Team,runningdinnermetamodel.Way>(name2actor, name2node.get("Team_way_0_reference"), (o) -> o instanceof runningdinnermetamodel.Team, null, (o) -> o.getWay(), false, prodUtil, incUtil));
		name2initRefGen.put("Way_destination_0_reference", new InitGenReferenceActor<runningdinnermetamodel.Way,runningdinnermetamodel.Team>(name2actor, name2node.get("Way_destination_0_reference"), (o) -> o instanceof runningdinnermetamodel.Way, (o) -> o.getDestination(), null, false, prodUtil, incUtil));
		name2initRefGen.put("Team_hosts_0_reference", new InitGenReferenceActor<runningdinnermetamodel.Team,runningdinnermetamodel.Course>(name2actor, name2node.get("Team_hosts_0_reference"), (o) -> o instanceof runningdinnermetamodel.Team, (o) -> o.getHosts(), null, false, prodUtil, incUtil));
	}
}

class Language_object extends GenericObjectActor<runningdinnermetamodel.Language> { }
class CriticalAllergie_object extends GenericObjectActor<runningdinnermetamodel.CriticalAllergie> { }
class Way_object extends GenericObjectActor<runningdinnermetamodel.Way> { }
class Team_object_SP0 extends GenericObjectActor<runningdinnermetamodel.Team> { }
class Team_object_SP1 extends GenericObjectActor<runningdinnermetamodel.Team> { }
class Team_object_SP2 extends GenericObjectActor<runningdinnermetamodel.Team> { }
class Team_object_SP3 extends GenericObjectActor<runningdinnermetamodel.Team> { }
class Course_object_SP0 extends GenericObjectActor<runningdinnermetamodel.Course> { }
class Course_object_SP1 extends GenericObjectActor<runningdinnermetamodel.Course> { }

class Team_speaks_0_reference extends GenericReferenceActor<runningdinnermetamodel.Team, runningdinnermetamodel.Language> { }
class Team_hasCriticalAllergiesAtHome_0_reference extends GenericReferenceActor<runningdinnermetamodel.Team, runningdinnermetamodel.CriticalAllergie> { }
class Team_isAllergicToCriticalAllergie_0_reference extends GenericReferenceActor<runningdinnermetamodel.Team, runningdinnermetamodel.CriticalAllergie> { }
class Team_way_0_reference extends GenericReferenceActor<runningdinnermetamodel.Team, runningdinnermetamodel.Way> { }
class Way_destination_0_reference extends GenericReferenceActor<runningdinnermetamodel.Way, runningdinnermetamodel.Team> { }
class Team_hosts_0_reference extends GenericReferenceActor<runningdinnermetamodel.Team, runningdinnermetamodel.Course> { }

