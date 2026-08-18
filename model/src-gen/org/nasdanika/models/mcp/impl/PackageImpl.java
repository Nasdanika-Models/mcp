/**
 */
package org.nasdanika.models.mcp.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.EObjectImpl;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.models.mcp.McpPackage;
import org.nasdanika.models.mcp.TransportType;
import org.nasdanika.models.mcp.Variable;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Package</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.impl.PackageImpl#getRegistryType <em>Registry Type</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.PackageImpl#getArtifact <em>Artifact</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.PackageImpl#getVersion <em>Version</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.PackageImpl#getTransport <em>Transport</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.PackageImpl#getEnvironmentVariables <em>Environment Variables</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.PackageImpl#getArguments <em>Arguments</em>}</li>
 * </ul>
 *
 * @generated
 */
public class PackageImpl extends EObjectImpl implements org.nasdanika.models.mcp.Package {
	/**
	 * The default value of the '{@link #getRegistryType() <em>Registry Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRegistryType()
	 * @generated
	 * @ordered
	 */
	protected static final String REGISTRY_TYPE_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getArtifact() <em>Artifact</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getArtifact()
	 * @generated
	 * @ordered
	 */
	protected static final String ARTIFACT_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getVersion() <em>Version</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getVersion()
	 * @generated
	 * @ordered
	 */
	protected static final String VERSION_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getTransport() <em>Transport</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTransport()
	 * @generated
	 * @ordered
	 */
	protected static final TransportType TRANSPORT_EDEFAULT = TransportType.STDIO;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PackageImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return McpPackage.Literals.PACKAGE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected int eStaticFeatureCount() {
		return 0;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getRegistryType() {
		return (String)eDynamicGet(McpPackage.PACKAGE__REGISTRY_TYPE, McpPackage.Literals.PACKAGE__REGISTRY_TYPE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRegistryType(String newRegistryType) {
		eDynamicSet(McpPackage.PACKAGE__REGISTRY_TYPE, McpPackage.Literals.PACKAGE__REGISTRY_TYPE, newRegistryType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getArtifact() {
		return (String)eDynamicGet(McpPackage.PACKAGE__ARTIFACT, McpPackage.Literals.PACKAGE__ARTIFACT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setArtifact(String newArtifact) {
		eDynamicSet(McpPackage.PACKAGE__ARTIFACT, McpPackage.Literals.PACKAGE__ARTIFACT, newArtifact);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getVersion() {
		return (String)eDynamicGet(McpPackage.PACKAGE__VERSION, McpPackage.Literals.PACKAGE__VERSION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setVersion(String newVersion) {
		eDynamicSet(McpPackage.PACKAGE__VERSION, McpPackage.Literals.PACKAGE__VERSION, newVersion);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TransportType getTransport() {
		return (TransportType)eDynamicGet(McpPackage.PACKAGE__TRANSPORT, McpPackage.Literals.PACKAGE__TRANSPORT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTransport(TransportType newTransport) {
		eDynamicSet(McpPackage.PACKAGE__TRANSPORT, McpPackage.Literals.PACKAGE__TRANSPORT, newTransport);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<Variable> getEnvironmentVariables() {
		return (EList<Variable>)eDynamicGet(McpPackage.PACKAGE__ENVIRONMENT_VARIABLES, McpPackage.Literals.PACKAGE__ENVIRONMENT_VARIABLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<Variable> getArguments() {
		return (EList<Variable>)eDynamicGet(McpPackage.PACKAGE__ARGUMENTS, McpPackage.Literals.PACKAGE__ARGUMENTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case McpPackage.PACKAGE__ENVIRONMENT_VARIABLES:
				return ((InternalEList<?>)getEnvironmentVariables()).basicRemove(otherEnd, msgs);
			case McpPackage.PACKAGE__ARGUMENTS:
				return ((InternalEList<?>)getArguments()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case McpPackage.PACKAGE__REGISTRY_TYPE:
				return getRegistryType();
			case McpPackage.PACKAGE__ARTIFACT:
				return getArtifact();
			case McpPackage.PACKAGE__VERSION:
				return getVersion();
			case McpPackage.PACKAGE__TRANSPORT:
				return getTransport();
			case McpPackage.PACKAGE__ENVIRONMENT_VARIABLES:
				return getEnvironmentVariables();
			case McpPackage.PACKAGE__ARGUMENTS:
				return getArguments();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case McpPackage.PACKAGE__REGISTRY_TYPE:
				setRegistryType((String)newValue);
				return;
			case McpPackage.PACKAGE__ARTIFACT:
				setArtifact((String)newValue);
				return;
			case McpPackage.PACKAGE__VERSION:
				setVersion((String)newValue);
				return;
			case McpPackage.PACKAGE__TRANSPORT:
				setTransport((TransportType)newValue);
				return;
			case McpPackage.PACKAGE__ENVIRONMENT_VARIABLES:
				getEnvironmentVariables().clear();
				getEnvironmentVariables().addAll((Collection<? extends Variable>)newValue);
				return;
			case McpPackage.PACKAGE__ARGUMENTS:
				getArguments().clear();
				getArguments().addAll((Collection<? extends Variable>)newValue);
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
			case McpPackage.PACKAGE__REGISTRY_TYPE:
				setRegistryType(REGISTRY_TYPE_EDEFAULT);
				return;
			case McpPackage.PACKAGE__ARTIFACT:
				setArtifact(ARTIFACT_EDEFAULT);
				return;
			case McpPackage.PACKAGE__VERSION:
				setVersion(VERSION_EDEFAULT);
				return;
			case McpPackage.PACKAGE__TRANSPORT:
				setTransport(TRANSPORT_EDEFAULT);
				return;
			case McpPackage.PACKAGE__ENVIRONMENT_VARIABLES:
				getEnvironmentVariables().clear();
				return;
			case McpPackage.PACKAGE__ARGUMENTS:
				getArguments().clear();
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
			case McpPackage.PACKAGE__REGISTRY_TYPE:
				return REGISTRY_TYPE_EDEFAULT == null ? getRegistryType() != null : !REGISTRY_TYPE_EDEFAULT.equals(getRegistryType());
			case McpPackage.PACKAGE__ARTIFACT:
				return ARTIFACT_EDEFAULT == null ? getArtifact() != null : !ARTIFACT_EDEFAULT.equals(getArtifact());
			case McpPackage.PACKAGE__VERSION:
				return VERSION_EDEFAULT == null ? getVersion() != null : !VERSION_EDEFAULT.equals(getVersion());
			case McpPackage.PACKAGE__TRANSPORT:
				return getTransport() != TRANSPORT_EDEFAULT;
			case McpPackage.PACKAGE__ENVIRONMENT_VARIABLES:
				return !getEnvironmentVariables().isEmpty();
			case McpPackage.PACKAGE__ARGUMENTS:
				return !getArguments().isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //PackageImpl
