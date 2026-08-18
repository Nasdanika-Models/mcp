/**
 */
package org.nasdanika.models.mcp.impl;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.EObjectImpl;

import org.nasdanika.models.mcp.McpPackage;
import org.nasdanika.models.mcp.Variable;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Variable</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.impl.VariableImpl#getValue <em>Value</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.VariableImpl#isRequired <em>Required</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.VariableImpl#isSecret <em>Secret</em>}</li>
 * </ul>
 *
 * @generated
 */
public class VariableImpl extends EObjectImpl implements Variable {
	/**
	 * The default value of the '{@link #getValue() <em>Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getValue()
	 * @generated
	 * @ordered
	 */
	protected static final String VALUE_EDEFAULT = null;

	/**
	 * The default value of the '{@link #isRequired() <em>Required</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isRequired()
	 * @generated
	 * @ordered
	 */
	protected static final boolean REQUIRED_EDEFAULT = false;

	/**
	 * The default value of the '{@link #isSecret() <em>Secret</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isSecret()
	 * @generated
	 * @ordered
	 */
	protected static final boolean SECRET_EDEFAULT = false;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected VariableImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return McpPackage.Literals.VARIABLE;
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
	public String getValue() {
		return (String)eDynamicGet(McpPackage.VARIABLE__VALUE, McpPackage.Literals.VARIABLE__VALUE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setValue(String newValue) {
		eDynamicSet(McpPackage.VARIABLE__VALUE, McpPackage.Literals.VARIABLE__VALUE, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isRequired() {
		return (Boolean)eDynamicGet(McpPackage.VARIABLE__REQUIRED, McpPackage.Literals.VARIABLE__REQUIRED, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRequired(boolean newRequired) {
		eDynamicSet(McpPackage.VARIABLE__REQUIRED, McpPackage.Literals.VARIABLE__REQUIRED, newRequired);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isSecret() {
		return (Boolean)eDynamicGet(McpPackage.VARIABLE__SECRET, McpPackage.Literals.VARIABLE__SECRET, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSecret(boolean newSecret) {
		eDynamicSet(McpPackage.VARIABLE__SECRET, McpPackage.Literals.VARIABLE__SECRET, newSecret);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case McpPackage.VARIABLE__VALUE:
				return getValue();
			case McpPackage.VARIABLE__REQUIRED:
				return isRequired();
			case McpPackage.VARIABLE__SECRET:
				return isSecret();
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
			case McpPackage.VARIABLE__VALUE:
				setValue((String)newValue);
				return;
			case McpPackage.VARIABLE__REQUIRED:
				setRequired((Boolean)newValue);
				return;
			case McpPackage.VARIABLE__SECRET:
				setSecret((Boolean)newValue);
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
			case McpPackage.VARIABLE__VALUE:
				setValue(VALUE_EDEFAULT);
				return;
			case McpPackage.VARIABLE__REQUIRED:
				setRequired(REQUIRED_EDEFAULT);
				return;
			case McpPackage.VARIABLE__SECRET:
				setSecret(SECRET_EDEFAULT);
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
			case McpPackage.VARIABLE__VALUE:
				return VALUE_EDEFAULT == null ? getValue() != null : !VALUE_EDEFAULT.equals(getValue());
			case McpPackage.VARIABLE__REQUIRED:
				return isRequired() != REQUIRED_EDEFAULT;
			case McpPackage.VARIABLE__SECRET:
				return isSecret() != SECRET_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //VariableImpl
