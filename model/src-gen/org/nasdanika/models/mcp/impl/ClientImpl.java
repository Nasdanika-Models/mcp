/**
 */
package org.nasdanika.models.mcp.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.EObjectImpl;

import org.nasdanika.models.mcp.Client;
import org.nasdanika.models.mcp.Host;
import org.nasdanika.models.mcp.McpPackage;
import org.nasdanika.models.mcp.ServerVersion;
import org.nasdanika.models.mcp.TransportType;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Client</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.impl.ClientImpl#getHost <em>Host</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ClientImpl#isRoots <em>Roots</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ClientImpl#isSampling <em>Sampling</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ClientImpl#isElicitation <em>Elicitation</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ClientImpl#getExtensions <em>Extensions</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ClientImpl#getServerVersion <em>Server Version</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ClientImpl#getTransport <em>Transport</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ClientImpl extends EObjectImpl implements Client {
	/**
	 * The default value of the '{@link #isRoots() <em>Roots</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isRoots()
	 * @generated
	 * @ordered
	 */
	protected static final boolean ROOTS_EDEFAULT = false;

	/**
	 * The default value of the '{@link #isSampling() <em>Sampling</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isSampling()
	 * @generated
	 * @ordered
	 */
	protected static final boolean SAMPLING_EDEFAULT = false;

	/**
	 * The default value of the '{@link #isElicitation() <em>Elicitation</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isElicitation()
	 * @generated
	 * @ordered
	 */
	protected static final boolean ELICITATION_EDEFAULT = false;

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
	protected ClientImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return McpPackage.Literals.CLIENT;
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
	public Host getHost() {
		return (Host)eDynamicGet(McpPackage.CLIENT__HOST, McpPackage.Literals.CLIENT__HOST, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Host basicGetHost() {
		return (Host)eDynamicGet(McpPackage.CLIENT__HOST, McpPackage.Literals.CLIENT__HOST, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetHost(Host newHost, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newHost, McpPackage.CLIENT__HOST, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setHost(Host newHost) {
		eDynamicSet(McpPackage.CLIENT__HOST, McpPackage.Literals.CLIENT__HOST, newHost);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isRoots() {
		return (Boolean)eDynamicGet(McpPackage.CLIENT__ROOTS, McpPackage.Literals.CLIENT__ROOTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRoots(boolean newRoots) {
		eDynamicSet(McpPackage.CLIENT__ROOTS, McpPackage.Literals.CLIENT__ROOTS, newRoots);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isSampling() {
		return (Boolean)eDynamicGet(McpPackage.CLIENT__SAMPLING, McpPackage.Literals.CLIENT__SAMPLING, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSampling(boolean newSampling) {
		eDynamicSet(McpPackage.CLIENT__SAMPLING, McpPackage.Literals.CLIENT__SAMPLING, newSampling);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isElicitation() {
		return (Boolean)eDynamicGet(McpPackage.CLIENT__ELICITATION, McpPackage.Literals.CLIENT__ELICITATION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setElicitation(boolean newElicitation) {
		eDynamicSet(McpPackage.CLIENT__ELICITATION, McpPackage.Literals.CLIENT__ELICITATION, newElicitation);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<String> getExtensions() {
		return (EList<String>)eDynamicGet(McpPackage.CLIENT__EXTENSIONS, McpPackage.Literals.CLIENT__EXTENSIONS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ServerVersion getServerVersion() {
		return (ServerVersion)eDynamicGet(McpPackage.CLIENT__SERVER_VERSION, McpPackage.Literals.CLIENT__SERVER_VERSION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ServerVersion basicGetServerVersion() {
		return (ServerVersion)eDynamicGet(McpPackage.CLIENT__SERVER_VERSION, McpPackage.Literals.CLIENT__SERVER_VERSION, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setServerVersion(ServerVersion newServerVersion) {
		eDynamicSet(McpPackage.CLIENT__SERVER_VERSION, McpPackage.Literals.CLIENT__SERVER_VERSION, newServerVersion);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TransportType getTransport() {
		return (TransportType)eDynamicGet(McpPackage.CLIENT__TRANSPORT, McpPackage.Literals.CLIENT__TRANSPORT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTransport(TransportType newTransport) {
		eDynamicSet(McpPackage.CLIENT__TRANSPORT, McpPackage.Literals.CLIENT__TRANSPORT, newTransport);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case McpPackage.CLIENT__HOST:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetHost((Host)otherEnd, msgs);
		}
		return super.eInverseAdd(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case McpPackage.CLIENT__HOST:
				return basicSetHost(null, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eBasicRemoveFromContainerFeature(NotificationChain msgs) {
		switch (eContainerFeatureID()) {
			case McpPackage.CLIENT__HOST:
				return eInternalContainer().eInverseRemove(this, McpPackage.HOST__CLIENTS, Host.class, msgs);
		}
		return super.eBasicRemoveFromContainerFeature(msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case McpPackage.CLIENT__HOST:
				if (resolve) return getHost();
				return basicGetHost();
			case McpPackage.CLIENT__ROOTS:
				return isRoots();
			case McpPackage.CLIENT__SAMPLING:
				return isSampling();
			case McpPackage.CLIENT__ELICITATION:
				return isElicitation();
			case McpPackage.CLIENT__EXTENSIONS:
				return getExtensions();
			case McpPackage.CLIENT__SERVER_VERSION:
				if (resolve) return getServerVersion();
				return basicGetServerVersion();
			case McpPackage.CLIENT__TRANSPORT:
				return getTransport();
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
			case McpPackage.CLIENT__HOST:
				setHost((Host)newValue);
				return;
			case McpPackage.CLIENT__ROOTS:
				setRoots((Boolean)newValue);
				return;
			case McpPackage.CLIENT__SAMPLING:
				setSampling((Boolean)newValue);
				return;
			case McpPackage.CLIENT__ELICITATION:
				setElicitation((Boolean)newValue);
				return;
			case McpPackage.CLIENT__EXTENSIONS:
				getExtensions().clear();
				getExtensions().addAll((Collection<? extends String>)newValue);
				return;
			case McpPackage.CLIENT__SERVER_VERSION:
				setServerVersion((ServerVersion)newValue);
				return;
			case McpPackage.CLIENT__TRANSPORT:
				setTransport((TransportType)newValue);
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
			case McpPackage.CLIENT__HOST:
				setHost((Host)null);
				return;
			case McpPackage.CLIENT__ROOTS:
				setRoots(ROOTS_EDEFAULT);
				return;
			case McpPackage.CLIENT__SAMPLING:
				setSampling(SAMPLING_EDEFAULT);
				return;
			case McpPackage.CLIENT__ELICITATION:
				setElicitation(ELICITATION_EDEFAULT);
				return;
			case McpPackage.CLIENT__EXTENSIONS:
				getExtensions().clear();
				return;
			case McpPackage.CLIENT__SERVER_VERSION:
				setServerVersion((ServerVersion)null);
				return;
			case McpPackage.CLIENT__TRANSPORT:
				setTransport(TRANSPORT_EDEFAULT);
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
			case McpPackage.CLIENT__HOST:
				return basicGetHost() != null;
			case McpPackage.CLIENT__ROOTS:
				return isRoots() != ROOTS_EDEFAULT;
			case McpPackage.CLIENT__SAMPLING:
				return isSampling() != SAMPLING_EDEFAULT;
			case McpPackage.CLIENT__ELICITATION:
				return isElicitation() != ELICITATION_EDEFAULT;
			case McpPackage.CLIENT__EXTENSIONS:
				return !getExtensions().isEmpty();
			case McpPackage.CLIENT__SERVER_VERSION:
				return basicGetServerVersion() != null;
			case McpPackage.CLIENT__TRANSPORT:
				return getTransport() != TRANSPORT_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //ClientImpl
