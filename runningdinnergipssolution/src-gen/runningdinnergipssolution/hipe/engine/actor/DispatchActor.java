package runningdinnergipssolution.hipe.engine.actor;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EObject;

import java.text.DecimalFormat;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;

import akka.actor.AbstractActor;
import akka.actor.ActorRef;
import akka.stream.ActorMaterializer;
import akka.stream.javadsl.*;
import static akka.pattern.Patterns.ask;

import hipe.engine.util.HiPEMultiUtil;
import hipe.engine.util.IncUtil;
import hipe.engine.message.NewInput;
import hipe.engine.message.NoMoreInput;
import hipe.engine.message.input.ObjectAdded;
import hipe.engine.message.input.ObjectDeleted;
import hipe.engine.message.input.ReferenceAdded;
import hipe.engine.message.input.ReferenceDeleted;		
import hipe.engine.message.input.AttributeChanged;
import hipe.engine.message.input.NotificationContainer;

import hipe.generic.actor.junction.util.HiPEConfig;

public class DispatchActor extends AbstractActor {
	
	private int counter = 0;
	public long time = 0;
				
	private Map<String, ActorRef> name2actor;
	
	private Map<Object, Consumer<Object>> type2addConsumer = HiPEMultiUtil.createMap();
	private Map<Object, Consumer<Notification>> feature2setConsumer = HiPEMultiUtil.createMap();
	private Map<Object, Consumer<Notification>> feature2addEdgeConsumer = HiPEMultiUtil.createMap();
	private Map<Object, Consumer<Notification>> feature2removeEdgeConsumer = HiPEMultiUtil.createMap();
	
	private IncUtil incUtil;
	
	private ActorMaterializer materializer;
	
	public DispatchActor(Map<String, ActorRef> name2actor, IncUtil incUtil) {
		this.name2actor = name2actor;
		this.incUtil = incUtil;
		
		initializeAdd();
		initializeSet();
		initializeAddEdge();
		initializeRemoveEdge();
	
		materializer = ActorMaterializer.create(getContext());
	}
	
	private void initializeAdd() {
		type2addConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getCriticalAllergie(), obj -> {
			runningdinnermetamodel.CriticalAllergie _criticalallergie = (runningdinnermetamodel.CriticalAllergie) obj;
			incUtil.newMessage();
			name2actor.get("CriticalAllergie_object").tell(new ObjectAdded<runningdinnermetamodel.CriticalAllergie>(incUtil, _criticalallergie), getSelf());
		});
		type2addConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getWay(), obj -> {
			runningdinnermetamodel.Way _way = (runningdinnermetamodel.Way) obj;
			incUtil.newMessage();
			name2actor.get("Way_object").tell(new ObjectAdded<runningdinnermetamodel.Way>(incUtil, _way), getSelf());
		});
		type2addConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getCourse(), obj -> {
			runningdinnermetamodel.Course _course = (runningdinnermetamodel.Course) obj;
			incUtil.newMessage();
			name2actor.get("Course_object_SP0").tell(new ObjectAdded<runningdinnermetamodel.Course>(incUtil, _course), getSelf());
			incUtil.newMessage();
			name2actor.get("Course_object_SP1").tell(new ObjectAdded<runningdinnermetamodel.Course>(incUtil, _course), getSelf());
		});
		type2addConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getLanguage(), obj -> {
			runningdinnermetamodel.Language _language = (runningdinnermetamodel.Language) obj;
			incUtil.newMessage();
			name2actor.get("Language_object").tell(new ObjectAdded<runningdinnermetamodel.Language>(incUtil, _language), getSelf());
		});
		type2addConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getTeam(), obj -> {
			runningdinnermetamodel.Team _team = (runningdinnermetamodel.Team) obj;
			incUtil.newMessage();
			name2actor.get("Team_object_SP0").tell(new ObjectAdded<runningdinnermetamodel.Team>(incUtil, _team), getSelf());
			incUtil.newMessage();
			name2actor.get("Team_object_SP1").tell(new ObjectAdded<runningdinnermetamodel.Team>(incUtil, _team), getSelf());
			incUtil.newMessage();
			name2actor.get("Team_object_SP2").tell(new ObjectAdded<runningdinnermetamodel.Team>(incUtil, _team), getSelf());
			incUtil.newMessage();
			name2actor.get("Team_object_SP3").tell(new ObjectAdded<runningdinnermetamodel.Team>(incUtil, _team), getSelf());
		});
	}
	
	private void initializeSet() {
		feature2setConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getTeam_Name(), notification -> {
			if(notification.getNotifier() instanceof runningdinnermetamodel.Team) {
				incUtil.newMessage();
				name2actor.get("Team_object_SP3").tell(new AttributeChanged<runningdinnermetamodel.Team>(incUtil, (runningdinnermetamodel.Team) notification.getNotifier(), notification.getOldValue()), getSelf());
			}
			if(notification.getNotifier() instanceof runningdinnermetamodel.Team) {
				incUtil.newMessage();
				name2actor.get("Team_object_SP0").tell(new AttributeChanged<runningdinnermetamodel.Team>(incUtil, (runningdinnermetamodel.Team) notification.getNotifier(), notification.getOldValue()), getSelf());
			}
			if(notification.getNotifier() instanceof runningdinnermetamodel.Team) {
				incUtil.newMessage();
				name2actor.get("Team_object_SP1").tell(new AttributeChanged<runningdinnermetamodel.Team>(incUtil, (runningdinnermetamodel.Team) notification.getNotifier(), notification.getOldValue()), getSelf());
			}
			if(notification.getNotifier() instanceof runningdinnermetamodel.Team) {
				incUtil.newMessage();
				name2actor.get("Team_object_SP2").tell(new AttributeChanged<runningdinnermetamodel.Team>(incUtil, (runningdinnermetamodel.Team) notification.getNotifier(), notification.getOldValue()), getSelf());
			}
		});
		
	}
	
	private void initializeAddEdge() {
		feature2addEdgeConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getTeam_Hosts(), notification -> {
			incUtil.newMessage();
			name2actor.get("Team_hosts_0_reference").tell(new ReferenceAdded<runningdinnermetamodel.Team, runningdinnermetamodel.Course>(incUtil,(runningdinnermetamodel.Team) notification.getNotifier(), (runningdinnermetamodel.Course) notification.getNewValue(), "runningdinnermetamodel.Team_hosts_Course"), getSelf());
		});
		feature2addEdgeConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getTeam_HasCriticalAllergiesAtHome(), notification -> {
			incUtil.newMessage();
			name2actor.get("Team_hasCriticalAllergiesAtHome_0_reference").tell(new ReferenceAdded<runningdinnermetamodel.Team, runningdinnermetamodel.CriticalAllergie>(incUtil,(runningdinnermetamodel.Team) notification.getNotifier(), (runningdinnermetamodel.CriticalAllergie) notification.getNewValue(), "runningdinnermetamodel.Team_hasCriticalAllergiesAtHome_CriticalAllergie"), getSelf());
		});
		feature2addEdgeConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getTeam_Speaks(), notification -> {
			incUtil.newMessage();
			name2actor.get("Team_speaks_0_reference").tell(new ReferenceAdded<runningdinnermetamodel.Team, runningdinnermetamodel.Language>(incUtil,(runningdinnermetamodel.Team) notification.getNotifier(), (runningdinnermetamodel.Language) notification.getNewValue(), "runningdinnermetamodel.Team_speaks_Language"), getSelf());
		});
		feature2addEdgeConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getWay_Destination(), notification -> {
			incUtil.newMessage();
			name2actor.get("Way_destination_0_reference").tell(new ReferenceAdded<runningdinnermetamodel.Way, runningdinnermetamodel.Team>(incUtil,(runningdinnermetamodel.Way) notification.getNotifier(), (runningdinnermetamodel.Team) notification.getNewValue(), "runningdinnermetamodel.Way_destination_Team"), getSelf());
		});
		feature2addEdgeConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getTeam_Way(), notification -> {
			incUtil.newMessage();
			name2actor.get("Team_way_0_reference").tell(new ReferenceAdded<runningdinnermetamodel.Team, runningdinnermetamodel.Way>(incUtil,(runningdinnermetamodel.Team) notification.getNotifier(), (runningdinnermetamodel.Way) notification.getNewValue(), "runningdinnermetamodel.Team_way_Way"), getSelf());
		});
		feature2addEdgeConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getTeam_IsAllergicToCriticalAllergie(), notification -> {
			incUtil.newMessage();
			name2actor.get("Team_isAllergicToCriticalAllergie_0_reference").tell(new ReferenceAdded<runningdinnermetamodel.Team, runningdinnermetamodel.CriticalAllergie>(incUtil,(runningdinnermetamodel.Team) notification.getNotifier(), (runningdinnermetamodel.CriticalAllergie) notification.getNewValue(), "runningdinnermetamodel.Team_isAllergicToCriticalAllergie_CriticalAllergie"), getSelf());
		});
	}
	
	private void initializeRemoveEdge() {
		feature2removeEdgeConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getTeam_Hosts(), notification -> {
			incUtil.newMessage();
			name2actor.get("Team_hosts_0_reference").tell(new ReferenceDeleted<runningdinnermetamodel.Team, runningdinnermetamodel.Course>(incUtil, (runningdinnermetamodel.Team) notification.getNotifier(), (runningdinnermetamodel.Course) notification.getOldValue(), "runningdinnermetamodel.Team_hosts_Course"), getSelf());
		});
		feature2removeEdgeConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getTeam_HasCriticalAllergiesAtHome(), notification -> {
			incUtil.newMessage();
			name2actor.get("Team_hasCriticalAllergiesAtHome_0_reference").tell(new ReferenceDeleted<runningdinnermetamodel.Team, runningdinnermetamodel.CriticalAllergie>(incUtil, (runningdinnermetamodel.Team) notification.getNotifier(), (runningdinnermetamodel.CriticalAllergie) notification.getOldValue(), "runningdinnermetamodel.Team_hasCriticalAllergiesAtHome_CriticalAllergie"), getSelf());
		});
		feature2removeEdgeConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getTeam_Speaks(), notification -> {
			incUtil.newMessage();
			name2actor.get("Team_speaks_0_reference").tell(new ReferenceDeleted<runningdinnermetamodel.Team, runningdinnermetamodel.Language>(incUtil, (runningdinnermetamodel.Team) notification.getNotifier(), (runningdinnermetamodel.Language) notification.getOldValue(), "runningdinnermetamodel.Team_speaks_Language"), getSelf());
		});
		feature2removeEdgeConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getWay_Destination(), notification -> {
			incUtil.newMessage();
			name2actor.get("Way_destination_0_reference").tell(new ReferenceDeleted<runningdinnermetamodel.Way, runningdinnermetamodel.Team>(incUtil, (runningdinnermetamodel.Way) notification.getNotifier(), (runningdinnermetamodel.Team) notification.getOldValue(), "runningdinnermetamodel.Way_destination_Team"), getSelf());
		});
		feature2removeEdgeConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getTeam_Way(), notification -> {
			incUtil.newMessage();
			name2actor.get("Team_way_0_reference").tell(new ReferenceDeleted<runningdinnermetamodel.Team, runningdinnermetamodel.Way>(incUtil, (runningdinnermetamodel.Team) notification.getNotifier(), (runningdinnermetamodel.Way) notification.getOldValue(), "runningdinnermetamodel.Team_way_Way"), getSelf());
		});
		feature2removeEdgeConsumer.put(runningdinnermetamodel.RunningdinnermetamodelPackage.eINSTANCE.getTeam_IsAllergicToCriticalAllergie(), notification -> {
			incUtil.newMessage();
			name2actor.get("Team_isAllergicToCriticalAllergie_0_reference").tell(new ReferenceDeleted<runningdinnermetamodel.Team, runningdinnermetamodel.CriticalAllergie>(incUtil, (runningdinnermetamodel.Team) notification.getNotifier(), (runningdinnermetamodel.CriticalAllergie) notification.getOldValue(), "runningdinnermetamodel.Team_isAllergicToCriticalAllergie_CriticalAllergie"), getSelf());
		});
	}

	@Override
	public void preStart() throws Exception {
		super.preStart();
	}

	@Override
	public void postStop() throws Exception {
		if(HiPEConfig.logWorkloadActivated) {
			DecimalFormat df = new DecimalFormat("0.#####");
	        df.setMaximumFractionDigits(5);
			System.err.println("DispatchNode" + ";"  + counter + ";" + df.format((double) time / (double) (1000 * 1000 * 1000)));
		}
	}

	@Override
	public Receive createReceive() {
		return receiveBuilder() //
				.match(NotificationContainer.class, this::handleNotificationContainer)
				.match(NoMoreInput.class, this::sendFinished) //
				.build();
	}

	private void sendFinished(NoMoreInput m) {
		incUtil.allMessagesInserted();
	}
	
	private void handleNotificationContainer(NotificationContainer nc) {
		counter++;
		long tic = System.nanoTime();
		nc.notifications.parallelStream().forEach(this::handleNotification);
		time += System.nanoTime() - tic;
	}
	
	private void handleNotification(Notification notification) {
		switch (notification.getEventType()) {
		case Notification.ADD:
			handleAdd(notification);
			break;
		case Notification.REMOVE:
			handleRemove(notification);
			break;
		case Notification.REMOVING_ADAPTER:
			handleRemoveAdapter(notification);
			break;	
		case Notification.SET:
			handleSet(notification);
			break;
		}
	}

	private void handleAdd(Notification notification) {
		if(notification.getFeature() == null) 
			handleAddedNode(notification.getNewValue());
		else
			handleAddedEdge(notification);
	}

	private void handleAddedNode(Object node) {
		if(node == null) 
			return;
			
		EObject obj = (EObject) node;
		if(type2addConsumer.containsKey(obj.eClass())) {
			type2addConsumer.get(obj.eClass()).accept(node);
		}
	}
	
	private void handleSet(Notification notification) {
		Object feature = notification.getFeature();
		if(feature2setConsumer.containsKey(feature)) {
			feature2setConsumer.get(feature).accept(notification);
		}
	}

	private void handleAddedEdge(Notification notification) {
		//check for self-edges
		if(notification.getNotifier().equals(notification.getNewValue()))
			handleAddedNode(notification.getNewValue());
					
		Object feature = notification.getFeature();
		if(feature2addEdgeConsumer.containsKey(feature)) {
			feature2addEdgeConsumer.get(feature).accept(notification);
		}
	}

	private void handleRemove(Notification notification) {
		Object feature = notification.getFeature();
		if(feature2removeEdgeConsumer.containsKey(feature)) {
			feature2removeEdgeConsumer.get(feature).accept(notification);
		}
	}
	
	private void handleRemoveAdapter(Notification notification) {
		Object node = notification.getNotifier();
		if (node instanceof runningdinnermetamodel.Language) {
			incUtil.newMessage();
			name2actor.get("Language_object").tell(new ObjectDeleted<runningdinnermetamodel.Language>(incUtil, (runningdinnermetamodel.Language) node), getSelf());
		}
		if (node instanceof runningdinnermetamodel.CriticalAllergie) {
			incUtil.newMessage();
			name2actor.get("CriticalAllergie_object").tell(new ObjectDeleted<runningdinnermetamodel.CriticalAllergie>(incUtil, (runningdinnermetamodel.CriticalAllergie) node), getSelf());
		}
		if (node instanceof runningdinnermetamodel.Way) {
			incUtil.newMessage();
			name2actor.get("Way_object").tell(new ObjectDeleted<runningdinnermetamodel.Way>(incUtil, (runningdinnermetamodel.Way) node), getSelf());
		}
		if (node instanceof runningdinnermetamodel.Team) {
			incUtil.newMessage();
			name2actor.get("Team_object_SP0").tell(new ObjectDeleted<runningdinnermetamodel.Team>(incUtil, (runningdinnermetamodel.Team) node), getSelf());
		}
		if (node instanceof runningdinnermetamodel.Team) {
			incUtil.newMessage();
			name2actor.get("Team_object_SP1").tell(new ObjectDeleted<runningdinnermetamodel.Team>(incUtil, (runningdinnermetamodel.Team) node), getSelf());
		}
		if (node instanceof runningdinnermetamodel.Team) {
			incUtil.newMessage();
			name2actor.get("Team_object_SP2").tell(new ObjectDeleted<runningdinnermetamodel.Team>(incUtil, (runningdinnermetamodel.Team) node), getSelf());
		}
		if (node instanceof runningdinnermetamodel.Team) {
			incUtil.newMessage();
			name2actor.get("Team_object_SP3").tell(new ObjectDeleted<runningdinnermetamodel.Team>(incUtil, (runningdinnermetamodel.Team) node), getSelf());
		}
		if (node instanceof runningdinnermetamodel.Course) {
			incUtil.newMessage();
			name2actor.get("Course_object_SP0").tell(new ObjectDeleted<runningdinnermetamodel.Course>(incUtil, (runningdinnermetamodel.Course) node), getSelf());
		}
		if (node instanceof runningdinnermetamodel.Course) {
			incUtil.newMessage();
			name2actor.get("Course_object_SP1").tell(new ObjectDeleted<runningdinnermetamodel.Course>(incUtil, (runningdinnermetamodel.Course) node), getSelf());
		}
	}
}

