/**
 */
package org.nasdanika.models.mcp.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.models.mcp.McpPackage;
import org.nasdanika.models.mcp.ResourceTemplate;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Resource Template</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.impl.ResourceTemplateImpl#getUriTemplate <em>Uri Template</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ResourceTemplateImpl#getMimeType <em>Mime Type</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ResourceTemplateImpl extends CapabilityImpl implements ResourceTemplate {
	/**
	 * The default value of the '{@link #getUriTemplate() <em>Uri Template</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getUriTemplate()
	 * @generated
	 * @ordered
	 */
	protected static final String URI_TEMPLATE_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getMimeType() <em>Mime Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMimeType()
	 * @generated
	 * @ordered
	 */
	protected static final String MIME_TYPE_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ResourceTemplateImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return McpPackage.Literals.RESOURCE_TEMPLATE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getUriTemplate() {
		return (String)eDynamicGet(McpPackage.RESOURCE_TEMPLATE__URI_TEMPLATE, McpPackage.Literals.RESOURCE_TEMPLATE__URI_TEMPLATE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setUriTemplate(String newUriTemplate) {
		eDynamicSet(McpPackage.RESOURCE_TEMPLATE__URI_TEMPLATE, McpPackage.Literals.RESOURCE_TEMPLATE__URI_TEMPLATE, newUriTemplate);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getMimeType() {
		return (String)eDynamicGet(McpPackage.RESOURCE_TEMPLATE__MIME_TYPE, McpPackage.Literals.RESOURCE_TEMPLATE__MIME_TYPE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMimeType(String newMimeType) {
		eDynamicSet(McpPackage.RESOURCE_TEMPLATE__MIME_TYPE, McpPackage.Literals.RESOURCE_TEMPLATE__MIME_TYPE, newMimeType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case McpPackage.RESOURCE_TEMPLATE__URI_TEMPLATE:
				return getUriTemplate();
			case McpPackage.RESOURCE_TEMPLATE__MIME_TYPE:
				return getMimeType();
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
			case McpPackage.RESOURCE_TEMPLATE__URI_TEMPLATE:
				setUriTemplate((String)newValue);
				return;
			case McpPackage.RESOURCE_TEMPLATE__MIME_TYPE:
				setMimeType((String)newValue);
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
			case McpPackage.RESOURCE_TEMPLATE__URI_TEMPLATE:
				setUriTemplate(URI_TEMPLATE_EDEFAULT);
				return;
			case McpPackage.RESOURCE_TEMPLATE__MIME_TYPE:
				setMimeType(MIME_TYPE_EDEFAULT);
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
			case McpPackage.RESOURCE_TEMPLATE__URI_TEMPLATE:
				return URI_TEMPLATE_EDEFAULT == null ? getUriTemplate() != null : !URI_TEMPLATE_EDEFAULT.equals(getUriTemplate());
			case McpPackage.RESOURCE_TEMPLATE__MIME_TYPE:
				return MIME_TYPE_EDEFAULT == null ? getMimeType() != null : !MIME_TYPE_EDEFAULT.equals(getMimeType());
		}
		return super.eIsSet(featureID);
	}

} //ResourceTemplateImpl
