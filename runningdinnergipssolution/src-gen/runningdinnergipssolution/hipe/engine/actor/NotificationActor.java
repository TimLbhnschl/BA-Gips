package runningdinnergipssolution.hipe.engine.actor;

import java.util.Collection;
import java.util.LinkedList;

import org.eclipse.emf.ecore.EObject;

import akka.actor.ActorRef;

import hipe.engine.actor.GenericNotificationActor;
import hipe.engine.util.IncUtil;

public class NotificationActor extends GenericNotificationActor {
	
	public NotificationActor(ActorRef dispatchActor, IncUtil incUtil, boolean cascadingNotifications) {
		super(dispatchActor, incUtil, cascadingNotifications);
	}
	
	@Override
	protected void initializeExploration() {
		explorationConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getCriticalAllergie(), obj -> {
			Collection<EObject> children = new LinkedList<>();
			return children;
		});
		explorationConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getWay(), obj -> {
			Collection<EObject> children = new LinkedList<>();
			return children;
		});
		explorationConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getRoot(), obj -> {
			Collection<EObject> children = new LinkedList<>();
			runningdinnermetamodel.Root _root = (runningdinnermetamodel.Root) obj;
			children.addAll(_root.getTeams());
			children.addAll(_root.getGroups());
			children.addAll(_root.getCourse());
			children.addAll(_root.getCriticalAllergies());
			children.addAll(_root.getLanguages());
			return children;
		});
		explorationConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getCourse(), obj -> {
			Collection<EObject> children = new LinkedList<>();
			return children;
		});
		explorationConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getLanguage(), obj -> {
			Collection<EObject> children = new LinkedList<>();
			return children;
		});
		explorationConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getTeam(), obj -> {
			Collection<EObject> children = new LinkedList<>();
			runningdinnermetamodel.Team _team = (runningdinnermetamodel.Team) obj;
			children.addAll(_team.getWay());
			return children;
		});
		explorationConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getGroup(), obj -> {
			Collection<EObject> children = new LinkedList<>();
			return children;
		});
	}
}

