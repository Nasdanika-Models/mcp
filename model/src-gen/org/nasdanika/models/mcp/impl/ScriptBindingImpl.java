/**
 */
package org.nasdanika.models.mcp.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.models.mcp.McpPackage;
import org.nasdanika.models.mcp.ScriptBinding;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Script Binding</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.impl.ScriptBindingImpl#getLanguage <em>Language</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ScriptBindingImpl#getScript <em>Script</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ScriptBindingImpl#getLocation <em>Location</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ScriptBindingImpl extends BindingImpl implements ScriptBinding {
	/**
	 * The default value of the '{@link #getLanguage() <em>Language</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLanguage()
	 * @generated
	 * @ordered
	 */
	protected static final String LANGUAGE_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getScript() <em>Script</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getScript()
	 * @generated
	 * @ordered
	 */
	protected static final String SCRIPT_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getLocation() <em>Location</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLocation()
	 * @generated
	 * @ordered
	 */
	protected static final String LOCATION_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ScriptBindingImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return McpPackage.Literals.SCRIPT_BINDING;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getLanguage() {
		return (String)eDynamicGet(McpPackage.SCRIPT_BINDING__LANGUAGE, McpPackage.Literals.SCRIPT_BINDING__LANGUAGE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLanguage(String newLanguage) {
		eDynamicSet(McpPackage.SCRIPT_BINDING__LANGUAGE, McpPackage.Literals.SCRIPT_BINDING__LANGUAGE, newLanguage);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getScript() {
		return (String)eDynamicGet(McpPackage.SCRIPT_BINDING__SCRIPT, McpPackage.Literals.SCRIPT_BINDING__SCRIPT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setScript(String newScript) {
		eDynamicSet(McpPackage.SCRIPT_BINDING__SCRIPT, McpPackage.Literals.SCRIPT_BINDING__SCRIPT, newScript);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getLocation() {
		return (String)eDynamicGet(McpPackage.SCRIPT_BINDING__LOCATION, McpPackage.Literals.SCRIPT_BINDING__LOCATION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLocation(String newLocation) {
		eDynamicSet(McpPackage.SCRIPT_BINDING__LOCATION, McpPackage.Literals.SCRIPT_BINDING__LOCATION, newLocation);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case McpPackage.SCRIPT_BINDING__LANGUAGE:
				return getLanguage();
			case McpPackage.SCRIPT_BINDING__SCRIPT:
				return getScript();
			case McpPackage.SCRIPT_BINDING__LOCATION:
				return getLocation();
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
			case McpPackage.SCRIPT_BINDING__LANGUAGE:
				setLanguage((String)newValue);
				return;
			case McpPackage.SCRIPT_BINDING__SCRIPT:
				setScript((String)newValue);
				return;
			case McpPackage.SCRIPT_BINDING__LOCATION:
				setLocation((String)newValue);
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
			case McpPackage.SCRIPT_BINDING__LANGUAGE:
				setLanguage(LANGUAGE_EDEFAULT);
				return;
			case McpPackage.SCRIPT_BINDING__SCRIPT:
				setScript(SCRIPT_EDEFAULT);
				return;
			case McpPackage.SCRIPT_BINDING__LOCATION:
				setLocation(LOCATION_EDEFAULT);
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
			case McpPackage.SCRIPT_BINDING__LANGUAGE:
				return LANGUAGE_EDEFAULT == null ? getLanguage() != null : !LANGUAGE_EDEFAULT.equals(getLanguage());
			case McpPackage.SCRIPT_BINDING__SCRIPT:
				return SCRIPT_EDEFAULT == null ? getScript() != null : !SCRIPT_EDEFAULT.equals(getScript());
			case McpPackage.SCRIPT_BINDING__LOCATION:
				return LOCATION_EDEFAULT == null ? getLocation() != null : !LOCATION_EDEFAULT.equals(getLocation());
		}
		return super.eIsSet(featureID);
	}

} //ScriptBindingImpl
