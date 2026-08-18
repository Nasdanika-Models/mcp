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
import org.nasdanika.models.mcp.Remote;
import org.nasdanika.models.mcp.TransportType;
import org.nasdanika.models.mcp.Variable;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Remote</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.impl.RemoteImpl#getTransport <em>Transport</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.RemoteImpl#getUrl <em>Url</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.RemoteImpl#getHeaders <em>Headers</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RemoteImpl extends EObjectImpl implements Remote {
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
	 * The default value of the '{@link #getUrl() <em>Url</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getUrl()
	 * @generated
	 * @ordered
	 */
	protected static final String URL_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RemoteImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return McpPackage.Literals.REMOTE;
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
	public TransportType getTransport() {
		return (TransportType)eDynamicGet(McpPackage.REMOTE__TRANSPORT, McpPackage.Literals.REMOTE__TRANSPORT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTransport(TransportType newTransport) {
		eDynamicSet(McpPackage.REMOTE__TRANSPORT, McpPackage.Literals.REMOTE__TRANSPORT, newTransport);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getUrl() {
		return (String)eDynamicGet(McpPackage.REMOTE__URL, McpPackage.Literals.REMOTE__URL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setUrl(String newUrl) {
		eDynamicSet(McpPackage.REMOTE__URL, McpPackage.Literals.REMOTE__URL, newUrl);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<Variable> getHeaders() {
		return (EList<Variable>)eDynamicGet(McpPackage.REMOTE__HEADERS, McpPackage.Literals.REMOTE__HEADERS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case McpPackage.REMOTE__HEADERS:
				return ((InternalEList<?>)getHeaders()).basicRemove(otherEnd, msgs);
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
			case McpPackage.REMOTE__TRANSPORT:
				return getTransport();
			case McpPackage.REMOTE__URL:
				return getUrl();
			case McpPackage.REMOTE__HEADERS:
				return getHeaders();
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
			case McpPackage.REMOTE__TRANSPORT:
				setTransport((TransportType)newValue);
				return;
			case McpPackage.REMOTE__URL:
				setUrl((String)newValue);
				return;
			case McpPackage.REMOTE__HEADERS:
				getHeaders().clear();
				getHeaders().addAll((Collection<? extends Variable>)newValue);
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
			case McpPackage.REMOTE__TRANSPORT:
				setTransport(TRANSPORT_EDEFAULT);
				return;
			case McpPackage.REMOTE__URL:
				setUrl(URL_EDEFAULT);
				return;
			case McpPackage.REMOTE__HEADERS:
				getHeaders().clear();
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
			case McpPackage.REMOTE__TRANSPORT:
				return getTransport() != TRANSPORT_EDEFAULT;
			case McpPackage.REMOTE__URL:
				return URL_EDEFAULT == null ? getUrl() != null : !URL_EDEFAULT.equals(getUrl());
			case McpPackage.REMOTE__HEADERS:
				return !getHeaders().isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //RemoteImpl
