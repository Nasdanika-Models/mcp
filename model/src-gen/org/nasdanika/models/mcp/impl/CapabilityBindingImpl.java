/**
 */
package org.nasdanika.models.mcp.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.models.mcp.CapabilityBinding;
import org.nasdanika.models.mcp.McpPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Capability Binding</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.impl.CapabilityBindingImpl#getRequirement <em>Requirement</em>}</li>
 * </ul>
 *
 * @generated
 */
public class CapabilityBindingImpl extends BindingImpl implements CapabilityBinding {
	/**
	 * The default value of the '{@link #getRequirement() <em>Requirement</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRequirement()
	 * @generated
	 * @ordered
	 */
	protected static final String REQUIREMENT_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CapabilityBindingImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return McpPackage.Literals.CAPABILITY_BINDING;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getRequirement() {
		return (String)eDynamicGet(McpPackage.CAPABILITY_BINDING__REQUIREMENT, McpPackage.Literals.CAPABILITY_BINDING__REQUIREMENT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRequirement(String newRequirement) {
		eDynamicSet(McpPackage.CAPABILITY_BINDING__REQUIREMENT, McpPackage.Literals.CAPABILITY_BINDING__REQUIREMENT, newRequirement);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case McpPackage.CAPABILITY_BINDING__REQUIREMENT:
				return getRequirement();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case McpPackage.CAPABILITY_BINDING__REQUIREMENT:
				setRequirement((String)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case McpPackage.CAPABILITY_BINDING__REQUIREMENT:
				setRequirement(REQUIREMENT_EDEFAULT);
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case McpPackage.CAPABILITY_BINDING__REQUIREMENT:
				return REQUIREMENT_EDEFAULT == null ? getRequirement() != null : !REQUIREMENT_EDEFAULT.equals(getRequirement());
		}
		return super.eIsSet(featureID);
	}

} //CapabilityBindingImpl
