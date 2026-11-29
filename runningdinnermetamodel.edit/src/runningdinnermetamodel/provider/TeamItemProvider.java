/**
 */
package runningdinnermetamodel.provider;


import java.util.Collection;
import java.util.List;

import org.eclipse.emf.common.notify.AdapterFactory;
import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EStructuralFeature;

import org.eclipse.emf.edit.provider.ComposeableAdapterFactory;
import org.eclipse.emf.edit.provider.IEditingDomainItemProvider;
import org.eclipse.emf.edit.provider.IItemLabelProvider;
import org.eclipse.emf.edit.provider.IItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.IItemPropertySource;
import org.eclipse.emf.edit.provider.IStructuredItemContentProvider;
import org.eclipse.emf.edit.provider.ITreeItemContentProvider;
import org.eclipse.emf.edit.provider.ItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.ItemProviderAdapter;
import org.eclipse.emf.edit.provider.ViewerNotification;

import runningdinnermetamodel.CriticalAllergies;
import runningdinnermetamodel.RunningdinnermetamodelFactory;
import runningdinnermetamodel.RunningdinnermetamodelPackage;
import runningdinnermetamodel.Team;

/**
 * This is the item provider adapter for a {@link runningdinnermetamodel.Team} object.
 * <!-- begin-user-doc -->
 * <!-- end-user-doc -->
 * @generated
 */
public class TeamItemProvider 
	extends ItemProviderAdapter
	implements
		IEditingDomainItemProvider,
		IStructuredItemContentProvider,
		ITreeItemContentProvider,
		IItemLabelProvider,
		IItemPropertySource {
	/**
	 * This constructs an instance from a factory and a notifier.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public TeamItemProvider(AdapterFactory adapterFactory) {
		super(adapterFactory);
	}

	/**
	 * This returns the property descriptors for the adapted class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public List<IItemPropertyDescriptor> getPropertyDescriptors(Object object) {
		if (itemPropertyDescriptors == null) {
			super.getPropertyDescriptors(object);

			addNamePropertyDescriptor(object);
			addIsGuestAtPropertyDescriptor(object);
			addLanguagePropertyDescriptor(object);
			addEatingHabitPropertyDescriptor(object);
		}
		return itemPropertyDescriptors;
	}

	/**
	 * This adds a property descriptor for the Name feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addNamePropertyDescriptor(Object object) {
		itemPropertyDescriptors.add
			(createItemPropertyDescriptor
				(((ComposeableAdapterFactory)adapterFactory).getRootAdapterFactory(),
				 getResourceLocator(),
				 getString("_UI_Team_name_feature"),
				 getString("_UI_PropertyDescriptor_description", "_UI_Team_name_feature", "_UI_Team_type"),
				 RunningdinnermetamodelPackage.Literals.TEAM__NAME,
				 true,
				 false,
				 false,
				 ItemPropertyDescriptor.INTEGRAL_VALUE_IMAGE,
				 null,
				 null));
	}

	/**
	 * This adds a property descriptor for the Is Guest At feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addIsGuestAtPropertyDescriptor(Object object) {
		itemPropertyDescriptors.add
			(createItemPropertyDescriptor
				(((ComposeableAdapterFactory)adapterFactory).getRootAdapterFactory(),
				 getResourceLocator(),
				 getString("_UI_Team_isGuestAt_feature"),
				 getString("_UI_PropertyDescriptor_description", "_UI_Team_isGuestAt_feature", "_UI_Team_type"),
				 RunningdinnermetamodelPackage.Literals.TEAM__IS_GUEST_AT,
				 true,
				 false,
				 true,
				 null,
				 null,
				 null));
	}

	/**
	 * This adds a property descriptor for the Language feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addLanguagePropertyDescriptor(Object object) {
		itemPropertyDescriptors.add
			(createItemPropertyDescriptor
				(((ComposeableAdapterFactory)adapterFactory).getRootAdapterFactory(),
				 getResourceLocator(),
				 getString("_UI_Team_language_feature"),
				 getString("_UI_PropertyDescriptor_description", "_UI_Team_language_feature", "_UI_Team_type"),
				 RunningdinnermetamodelPackage.Literals.TEAM__LANGUAGE,
				 true,
				 false,
				 false,
				 ItemPropertyDescriptor.GENERIC_VALUE_IMAGE,
				 null,
				 null));
	}

	/**
	 * This adds a property descriptor for the Eating Habit feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addEatingHabitPropertyDescriptor(Object object) {
		itemPropertyDescriptors.add
			(createItemPropertyDescriptor
				(((ComposeableAdapterFactory)adapterFactory).getRootAdapterFactory(),
				 getResourceLocator(),
				 getString("_UI_Team_eatingHabit_feature"),
				 getString("_UI_PropertyDescriptor_description", "_UI_Team_eatingHabit_feature", "_UI_Team_type"),
				 RunningdinnermetamodelPackage.Literals.TEAM__EATING_HABIT,
				 true,
				 false,
				 false,
				 ItemPropertyDescriptor.GENERIC_VALUE_IMAGE,
				 null,
				 null));
	}

	/**
	 * This specifies how to implement {@link #getChildren} and is used to deduce an appropriate feature for an
	 * {@link org.eclipse.emf.edit.command.AddCommand}, {@link org.eclipse.emf.edit.command.RemoveCommand} or
	 * {@link org.eclipse.emf.edit.command.MoveCommand} in {@link #createCommand}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Collection<? extends EStructuralFeature> getChildrenFeatures(Object object) {
		if (childrenFeatures == null) {
			super.getChildrenFeatures(object);
			childrenFeatures.add(RunningdinnermetamodelPackage.Literals.TEAM__HOSTS);
			childrenFeatures.add(RunningdinnermetamodelPackage.Literals.TEAM__GROUP);
			childrenFeatures.add(RunningdinnermetamodelPackage.Literals.TEAM__ENVIRONMENT);
			childrenFeatures.add(RunningdinnermetamodelPackage.Literals.TEAM__ENVIRONMENTAL_ALLERGIES);
			childrenFeatures.add(RunningdinnermetamodelPackage.Literals.TEAM__FOOD_ALLERGIES);
			childrenFeatures.add(RunningdinnermetamodelPackage.Literals.TEAM__WAY);
		}
		return childrenFeatures;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EStructuralFeature getChildFeature(Object object, Object child) {
		// Check the type of the specified child object and return the proper feature to use for
		// adding (see {@link AddCommand}) it as a child.

		return super.getChildFeature(object, child);
	}

	/**
	 * This returns Team.gif.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object getImage(Object object) {
		return overlayImage(object, getResourceLocator().getImage("full/obj16/Team"));
	}

	/**
	 * This returns the label text for the adapted class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getText(Object object) {
		Team team = (Team)object;
		return getString("_UI_Team_type") + " " + team.getName();
	}


	/**
	 * This handles model notifications by calling {@link #updateChildren} to update any cached
	 * children and by creating a viewer notification, which it passes to {@link #fireNotifyChanged}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void notifyChanged(Notification notification) {
		updateChildren(notification);

		switch (notification.getFeatureID(Team.class)) {
			case RunningdinnermetamodelPackage.TEAM__NAME:
			case RunningdinnermetamodelPackage.TEAM__LANGUAGE:
			case RunningdinnermetamodelPackage.TEAM__EATING_HABIT:
				fireNotifyChanged(new ViewerNotification(notification, notification.getNotifier(), false, true));
				return;
			case RunningdinnermetamodelPackage.TEAM__HOSTS:
			case RunningdinnermetamodelPackage.TEAM__GROUP:
			case RunningdinnermetamodelPackage.TEAM__ENVIRONMENT:
			case RunningdinnermetamodelPackage.TEAM__ENVIRONMENTAL_ALLERGIES:
			case RunningdinnermetamodelPackage.TEAM__FOOD_ALLERGIES:
			case RunningdinnermetamodelPackage.TEAM__WAY:
				fireNotifyChanged(new ViewerNotification(notification, notification.getNotifier(), true, false));
				return;
		}
		super.notifyChanged(notification);
	}

	/**
	 * This adds {@link org.eclipse.emf.edit.command.CommandParameter}s describing the children
	 * that can be created under this object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected void collectNewChildDescriptors(Collection<Object> newChildDescriptors, Object object) {
		super.collectNewChildDescriptors(newChildDescriptors, object);

		newChildDescriptors.add
			(createChildParameter
				(RunningdinnermetamodelPackage.Literals.TEAM__HOSTS,
				 RunningdinnermetamodelFactory.eINSTANCE.createCourse()));

		newChildDescriptors.add
			(createChildParameter
				(RunningdinnermetamodelPackage.Literals.TEAM__GROUP,
				 RunningdinnermetamodelFactory.eINSTANCE.createGroup()));

		newChildDescriptors.add
			(createChildParameter
				(RunningdinnermetamodelPackage.Literals.TEAM__ENVIRONMENT,
				 CriticalAllergies.HUNDE));

		newChildDescriptors.add
			(createChildParameter
				(RunningdinnermetamodelPackage.Literals.TEAM__ENVIRONMENTAL_ALLERGIES,
				 CriticalAllergies.HUNDE));

		newChildDescriptors.add
			(createChildParameter
				(RunningdinnermetamodelPackage.Literals.TEAM__FOOD_ALLERGIES,
				 ""));

		newChildDescriptors.add
			(createChildParameter
				(RunningdinnermetamodelPackage.Literals.TEAM__WAY,
				 RunningdinnermetamodelFactory.eINSTANCE.createWay()));
	}

	/**
	 * Return the resource locator for this item provider's resources.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		return RunningdinnermetamodelEditPlugin.INSTANCE;
	}

}
