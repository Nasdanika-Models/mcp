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

import org.nasdanika.models.mcp.Catalog;
import org.nasdanika.models.mcp.McpPackage;
import org.nasdanika.models.mcp.Server;
import org.nasdanika.models.mcp.ServerVersion;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Server</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.impl.ServerImpl#getCatalog <em>Catalog</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ServerImpl#getWebsite <em>Website</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ServerImpl#getRepository <em>Repository</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ServerImpl#getVersions <em>Versions</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ServerImpl extends EObjectImpl implements Server {
	/**
	 * The default value of the '{@link #getWebsite() <em>Website</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getWebsite()
	 * @generated
	 * @ordered
	 */
	protected static final String WEBSITE_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getRepository() <em>Repository</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRepository()
	 * @generated
	 * @ordered
	 */
	protected static final String REPOSITORY_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ServerImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return McpPackage.Literals.SERVER;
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
	public Catalog getCatalog() {
		return (Catalog)eDynamicGet(McpPackage.SERVER__CATALOG, McpPackage.Literals.SERVER__CATALOG, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Catalog basicGetCatalog() {
		return (Catalog)eDynamicGet(McpPackage.SERVER__CATALOG, McpPackage.Literals.SERVER__CATALOG, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetCatalog(Catalog newCatalog, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newCatalog, McpPackage.SERVER__CATALOG, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCatalog(Catalog newCatalog) {
		eDynamicSet(McpPackage.SERVER__CATALOG, McpPackage.Literals.SERVER__CATALOG, newCatalog);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getWebsite() {
		return (String)eDynamicGet(McpPackage.SERVER__WEBSITE, McpPackage.Literals.SERVER__WEBSITE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setWebsite(String newWebsite) {
		eDynamicSet(McpPackage.SERVER__WEBSITE, McpPackage.Literals.SERVER__WEBSITE, newWebsite);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getRepository() {
		return (String)eDynamicGet(McpPackage.SERVER__REPOSITORY, McpPackage.Literals.SERVER__REPOSITORY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRepository(String newRepository) {
		eDynamicSet(McpPackage.SERVER__REPOSITORY, McpPackage.Literals.SERVER__REPOSITORY, newRepository);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<ServerVersion> getVersions() {
		return (EList<ServerVersion>)eDynamicGet(McpPackage.SERVER__VERSIONS, McpPackage.Literals.SERVER__VERSIONS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case McpPackage.SERVER__CATALOG:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetCatalog((Catalog)otherEnd, msgs);
			case McpPackage.SERVER__VERSIONS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getVersions()).basicAdd(otherEnd, msgs);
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
			case McpPackage.SERVER__CATALOG:
				return basicSetCatalog(null, msgs);
			case McpPackage.SERVER__VERSIONS:
				return ((InternalEList<?>)getVersions()).basicRemove(otherEnd, msgs);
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
			case McpPackage.SERVER__CATALOG:
				return eInternalContainer().eInverseRemove(this, McpPackage.CATALOG__SERVERS, Catalog.class, msgs);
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
			case McpPackage.SERVER__CATALOG:
				if (resolve) return getCatalog();
				return basicGetCatalog();
			case McpPackage.SERVER__WEBSITE:
				return getWebsite();
			case McpPackage.SERVER__REPOSITORY:
				return getRepository();
			case McpPackage.SERVER__VERSIONS:
				return getVersions();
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
			case McpPackage.SERVER__CATALOG:
				setCatalog((Catalog)newValue);
				return;
			case McpPackage.SERVER__WEBSITE:
				setWebsite((String)newValue);
				return;
			case McpPackage.SERVER__REPOSITORY:
				setRepository((String)newValue);
				return;
			case McpPackage.SERVER__VERSIONS:
				getVersions().clear();
				getVersions().addAll((Collection<? extends ServerVersion>)newValue);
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
			case McpPackage.SERVER__CATALOG:
				setCatalog((Catalog)null);
				return;
			case McpPackage.SERVER__WEBSITE:
				setWebsite(WEBSITE_EDEFAULT);
				return;
			case McpPackage.SERVER__REPOSITORY:
				setRepository(REPOSITORY_EDEFAULT);
				return;
			case McpPackage.SERVER__VERSIONS:
				getVersions().clear();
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
			case McpPackage.SERVER__CATALOG:
				return basicGetCatalog() != null;
			case McpPackage.SERVER__WEBSITE:
				return WEBSITE_EDEFAULT == null ? getWebsite() != null : !WEBSITE_EDEFAULT.equals(getWebsite());
			case McpPackage.SERVER__REPOSITORY:
				return REPOSITORY_EDEFAULT == null ? getRepository() != null : !REPOSITORY_EDEFAULT.equals(getRepository());
			case McpPackage.SERVER__VERSIONS:
				return !getVersions().isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //ServerImpl
