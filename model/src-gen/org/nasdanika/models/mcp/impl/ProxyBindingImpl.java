/**
 */
package org.nasdanika.models.mcp.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.models.mcp.Capability;
import org.nasdanika.models.mcp.McpPackage;
import org.nasdanika.models.mcp.ProxyBinding;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Proxy Binding</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.impl.ProxyBindingImpl#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ProxyBindingImpl extends BindingImpl implements ProxyBinding {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ProxyBindingImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return McpPackage.Literals.PROXY_BINDING;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Capability getTarget() {
		return (Capability)eDynamicGet(McpPackage.PROXY_BINDING__TARGET, McpPackage.Literals.PROXY_BINDING__TARGET, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Capability basicGetTarget() {
		return (Capability)eDynamicGet(McpPackage.PROXY_BINDING__TARGET, McpPackage.Literals.PROXY_BINDING__TARGET, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTarget(Capability newTarget) {
		eDynamicSet(McpPackage.PROXY_BINDING__TARGET, McpPackage.Literals.PROXY_BINDING__TARGET, newTarget);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case McpPackage.PROXY_BINDING__TARGET:
				if (resolve) return getTarget();
				return basicGetTarget();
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
			case McpPackage.PROXY_BINDING__TARGET:
				setTarget((Capability)newValue);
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
			case McpPackage.PROXY_BINDING__TARGET:
				setTarget((Capability)null);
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
			case McpPackage.PROXY_BINDING__TARGET:
				return basicGetTarget() != null;
		}
		return super.eIsSet(featureID);
	}

} //ProxyBindingImpl
