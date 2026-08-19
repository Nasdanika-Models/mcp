/**
 */
package org.nasdanika.models.mcp.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.models.iam.AccessControlEntry;
import org.nasdanika.models.iam.AccessControlled;
import org.nasdanika.models.iam.IamPackage;

import org.nasdanika.models.lifecycle.Lifecycle;
import org.nasdanika.models.lifecycle.LifecyclePackage;
import org.nasdanika.models.lifecycle.Sojourn;
import org.nasdanika.models.lifecycle.Stage;
import org.nasdanika.models.lifecycle.Staged;

import org.nasdanika.models.mcp.Catalog;
import org.nasdanika.models.mcp.McpPackage;
import org.nasdanika.models.mcp.Server;

import org.nasdanika.models.nxcore.impl.NamedElementImpl;

import org.nasdanika.models.role.Role;
import org.nasdanika.models.role.RolePackage;
import org.nasdanika.models.role.Undergoer;

import org.nasdanika.models.seal.EncryptedFeature;
import org.nasdanika.models.seal.SealPackage;
import org.nasdanika.models.seal.SealedElement;
import org.nasdanika.models.seal.Signature;
import org.nasdanika.models.seal.VariantFeature;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Catalog</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.impl.CatalogImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.CatalogImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.CatalogImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.CatalogImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.CatalogImpl#getLifecycles <em>Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.CatalogImpl#getSojourns <em>Sojourns</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.CatalogImpl#getCurrent <em>Current</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.CatalogImpl#getRoles <em>Roles</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.CatalogImpl#getServers <em>Servers</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.CatalogImpl#getIncludes <em>Includes</em>}</li>
 * </ul>
 *
 * @generated
 */
public class CatalogImpl extends NamedElementImpl implements Catalog {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CatalogImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return McpPackage.Literals.CATALOG;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(McpPackage.CATALOG__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(McpPackage.CATALOG__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(McpPackage.CATALOG__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(McpPackage.CATALOG__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<Lifecycle> getLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(McpPackage.CATALOG__LIFECYCLES, LifecyclePackage.Literals.STAGED__LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<Sojourn> getSojourns() {
		return (EList<Sojourn>)eDynamicGet(McpPackage.CATALOG__SOJOURNS, LifecyclePackage.Literals.STAGED__SOJOURNS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Stage> getCurrent() {
		return null;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<Role> getRoles() {
		return (EList<Role>)eDynamicGet(McpPackage.CATALOG__ROLES, RolePackage.Literals.UNDERGOER__ROLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<Server> getServers() {
		return (EList<Server>)eDynamicGet(McpPackage.CATALOG__SERVERS, McpPackage.Literals.CATALOG__SERVERS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<Catalog> getIncludes() {
		return (EList<Catalog>)eDynamicGet(McpPackage.CATALOG__INCLUDES, McpPackage.Literals.CATALOG__INCLUDES, true, true);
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
			case McpPackage.CATALOG__SERVERS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getServers()).basicAdd(otherEnd, msgs);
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
			case McpPackage.CATALOG__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case McpPackage.CATALOG__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case McpPackage.CATALOG__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case McpPackage.CATALOG__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
			case McpPackage.CATALOG__SOJOURNS:
				return ((InternalEList<?>)getSojourns()).basicRemove(otherEnd, msgs);
			case McpPackage.CATALOG__ROLES:
				return ((InternalEList<?>)getRoles()).basicRemove(otherEnd, msgs);
			case McpPackage.CATALOG__SERVERS:
				return ((InternalEList<?>)getServers()).basicRemove(otherEnd, msgs);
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
			case McpPackage.CATALOG__ACCESS_CONTROL:
				return getAccessControl();
			case McpPackage.CATALOG__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case McpPackage.CATALOG__VARIANT_FEATURES:
				return getVariantFeatures();
			case McpPackage.CATALOG__SIGNATURES:
				return getSignatures();
			case McpPackage.CATALOG__LIFECYCLES:
				return getLifecycles();
			case McpPackage.CATALOG__SOJOURNS:
				return getSojourns();
			case McpPackage.CATALOG__CURRENT:
				return getCurrent();
			case McpPackage.CATALOG__ROLES:
				return getRoles();
			case McpPackage.CATALOG__SERVERS:
				return getServers();
			case McpPackage.CATALOG__INCLUDES:
				return getIncludes();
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
			case McpPackage.CATALOG__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case McpPackage.CATALOG__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case McpPackage.CATALOG__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case McpPackage.CATALOG__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case McpPackage.CATALOG__LIFECYCLES:
				getLifecycles().clear();
				getLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case McpPackage.CATALOG__SOJOURNS:
				getSojourns().clear();
				getSojourns().addAll((Collection<? extends Sojourn>)newValue);
				return;
			case McpPackage.CATALOG__ROLES:
				getRoles().clear();
				getRoles().addAll((Collection<? extends Role>)newValue);
				return;
			case McpPackage.CATALOG__SERVERS:
				getServers().clear();
				getServers().addAll((Collection<? extends Server>)newValue);
				return;
			case McpPackage.CATALOG__INCLUDES:
				getIncludes().clear();
				getIncludes().addAll((Collection<? extends Catalog>)newValue);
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
			case McpPackage.CATALOG__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case McpPackage.CATALOG__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case McpPackage.CATALOG__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case McpPackage.CATALOG__SIGNATURES:
				getSignatures().clear();
				return;
			case McpPackage.CATALOG__LIFECYCLES:
				getLifecycles().clear();
				return;
			case McpPackage.CATALOG__SOJOURNS:
				getSojourns().clear();
				return;
			case McpPackage.CATALOG__ROLES:
				getRoles().clear();
				return;
			case McpPackage.CATALOG__SERVERS:
				getServers().clear();
				return;
			case McpPackage.CATALOG__INCLUDES:
				getIncludes().clear();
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
			case McpPackage.CATALOG__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case McpPackage.CATALOG__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case McpPackage.CATALOG__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case McpPackage.CATALOG__SIGNATURES:
				return !getSignatures().isEmpty();
			case McpPackage.CATALOG__LIFECYCLES:
				return !getLifecycles().isEmpty();
			case McpPackage.CATALOG__SOJOURNS:
				return !getSojourns().isEmpty();
			case McpPackage.CATALOG__CURRENT:
				return !getCurrent().isEmpty();
			case McpPackage.CATALOG__ROLES:
				return !getRoles().isEmpty();
			case McpPackage.CATALOG__SERVERS:
				return !getServers().isEmpty();
			case McpPackage.CATALOG__INCLUDES:
				return !getIncludes().isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eBaseStructuralFeatureID(int derivedFeatureID, Class<?> baseClass) {
		if (baseClass == AccessControlled.class) {
			switch (derivedFeatureID) {
				case McpPackage.CATALOG__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case McpPackage.CATALOG__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case McpPackage.CATALOG__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case McpPackage.CATALOG__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (derivedFeatureID) {
				case McpPackage.CATALOG__LIFECYCLES: return LifecyclePackage.STAGED__LIFECYCLES;
				case McpPackage.CATALOG__SOJOURNS: return LifecyclePackage.STAGED__SOJOURNS;
				case McpPackage.CATALOG__CURRENT: return LifecyclePackage.STAGED__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (derivedFeatureID) {
				case McpPackage.CATALOG__ROLES: return RolePackage.UNDERGOER__ROLES;
				default: return -1;
			}
		}
		return super.eBaseStructuralFeatureID(derivedFeatureID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eDerivedStructuralFeatureID(int baseFeatureID, Class<?> baseClass) {
		if (baseClass == AccessControlled.class) {
			switch (baseFeatureID) {
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return McpPackage.CATALOG__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return McpPackage.CATALOG__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return McpPackage.CATALOG__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return McpPackage.CATALOG__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (baseFeatureID) {
				case LifecyclePackage.STAGED__LIFECYCLES: return McpPackage.CATALOG__LIFECYCLES;
				case LifecyclePackage.STAGED__SOJOURNS: return McpPackage.CATALOG__SOJOURNS;
				case LifecyclePackage.STAGED__CURRENT: return McpPackage.CATALOG__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseFeatureID) {
				case RolePackage.UNDERGOER__ROLES: return McpPackage.CATALOG__ROLES;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

} //CatalogImpl
