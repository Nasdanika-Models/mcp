/**
 */
package org.nasdanika.models.mcp.impl;

import java.util.Date;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.models.mcp.McpPackage;
import org.nasdanika.models.mcp.Resource;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Resource</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.impl.ResourceImpl#getUri <em>Uri</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ResourceImpl#getMimeType <em>Mime Type</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ResourceImpl#getSize <em>Size</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ResourceImpl#getLastModified <em>Last Modified</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ResourceImpl extends CapabilityImpl implements Resource {
	/**
	 * The default value of the '{@link #getUri() <em>Uri</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getUri()
	 * @generated
	 * @ordered
	 */
	protected static final String URI_EDEFAULT = null;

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
	 * The default value of the '{@link #getSize() <em>Size</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSize()
	 * @generated
	 * @ordered
	 */
	protected static final long SIZE_EDEFAULT = 0L;

	/**
	 * The default value of the '{@link #getLastModified() <em>Last Modified</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLastModified()
	 * @generated
	 * @ordered
	 */
	protected static final Date LAST_MODIFIED_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ResourceImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return McpPackage.Literals.RESOURCE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getUri() {
		return (String)eDynamicGet(McpPackage.RESOURCE__URI, McpPackage.Literals.RESOURCE__URI, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setUri(String newUri) {
		eDynamicSet(McpPackage.RESOURCE__URI, McpPackage.Literals.RESOURCE__URI, newUri);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getMimeType() {
		return (String)eDynamicGet(McpPackage.RESOURCE__MIME_TYPE, McpPackage.Literals.RESOURCE__MIME_TYPE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMimeType(String newMimeType) {
		eDynamicSet(McpPackage.RESOURCE__MIME_TYPE, McpPackage.Literals.RESOURCE__MIME_TYPE, newMimeType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public long getSize() {
		return (Long)eDynamicGet(McpPackage.RESOURCE__SIZE, McpPackage.Literals.RESOURCE__SIZE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSize(long newSize) {
		eDynamicSet(McpPackage.RESOURCE__SIZE, McpPackage.Literals.RESOURCE__SIZE, newSize);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Date getLastModified() {
		return (Date)eDynamicGet(McpPackage.RESOURCE__LAST_MODIFIED, McpPackage.Literals.RESOURCE__LAST_MODIFIED, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLastModified(Date newLastModified) {
		eDynamicSet(McpPackage.RESOURCE__LAST_MODIFIED, McpPackage.Literals.RESOURCE__LAST_MODIFIED, newLastModified);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case McpPackage.RESOURCE__URI:
				return getUri();
			case McpPackage.RESOURCE__MIME_TYPE:
				return getMimeType();
			case McpPackage.RESOURCE__SIZE:
				return getSize();
			case McpPackage.RESOURCE__LAST_MODIFIED:
				return getLastModified();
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
			case McpPackage.RESOURCE__URI:
				setUri((String)newValue);
				return;
			case McpPackage.RESOURCE__MIME_TYPE:
				setMimeType((String)newValue);
				return;
			case McpPackage.RESOURCE__SIZE:
				setSize((Long)newValue);
				return;
			case McpPackage.RESOURCE__LAST_MODIFIED:
				setLastModified((Date)newValue);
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
			case McpPackage.RESOURCE__URI:
				setUri(URI_EDEFAULT);
				return;
			case McpPackage.RESOURCE__MIME_TYPE:
				setMimeType(MIME_TYPE_EDEFAULT);
				return;
			case McpPackage.RESOURCE__SIZE:
				setSize(SIZE_EDEFAULT);
				return;
			case McpPackage.RESOURCE__LAST_MODIFIED:
				setLastModified(LAST_MODIFIED_EDEFAULT);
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
			case McpPackage.RESOURCE__URI:
				return URI_EDEFAULT == null ? getUri() != null : !URI_EDEFAULT.equals(getUri());
			case McpPackage.RESOURCE__MIME_TYPE:
				return MIME_TYPE_EDEFAULT == null ? getMimeType() != null : !MIME_TYPE_EDEFAULT.equals(getMimeType());
			case McpPackage.RESOURCE__SIZE:
				return getSize() != SIZE_EDEFAULT;
			case McpPackage.RESOURCE__LAST_MODIFIED:
				return LAST_MODIFIED_EDEFAULT == null ? getLastModified() != null : !LAST_MODIFIED_EDEFAULT.equals(getLastModified());
		}
		return super.eIsSet(featureID);
	}

} //ResourceImpl
