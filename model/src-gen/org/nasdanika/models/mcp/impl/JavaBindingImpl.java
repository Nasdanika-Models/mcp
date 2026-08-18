/**
 */
package org.nasdanika.models.mcp.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.models.mcp.JavaBinding;
import org.nasdanika.models.mcp.McpPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Java Binding</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.impl.JavaBindingImpl#getClassName <em>Class Name</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.JavaBindingImpl#getMethod <em>Method</em>}</li>
 * </ul>
 *
 * @generated
 */
public class JavaBindingImpl extends BindingImpl implements JavaBinding {
	/**
	 * The default value of the '{@link #getClassName() <em>Class Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getClassName()
	 * @generated
	 * @ordered
	 */
	protected static final String CLASS_NAME_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getMethod() <em>Method</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMethod()
	 * @generated
	 * @ordered
	 */
	protected static final String METHOD_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected JavaBindingImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return McpPackage.Literals.JAVA_BINDING;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getClassName() {
		return (String)eDynamicGet(McpPackage.JAVA_BINDING__CLASS_NAME, McpPackage.Literals.JAVA_BINDING__CLASS_NAME, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setClassName(String newClassName) {
		eDynamicSet(McpPackage.JAVA_BINDING__CLASS_NAME, McpPackage.Literals.JAVA_BINDING__CLASS_NAME, newClassName);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getMethod() {
		return (String)eDynamicGet(McpPackage.JAVA_BINDING__METHOD, McpPackage.Literals.JAVA_BINDING__METHOD, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMethod(String newMethod) {
		eDynamicSet(McpPackage.JAVA_BINDING__METHOD, McpPackage.Literals.JAVA_BINDING__METHOD, newMethod);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case McpPackage.JAVA_BINDING__CLASS_NAME:
				return getClassName();
			case McpPackage.JAVA_BINDING__METHOD:
				return getMethod();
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
			case McpPackage.JAVA_BINDING__CLASS_NAME:
				setClassName((String)newValue);
				return;
			case McpPackage.JAVA_BINDING__METHOD:
				setMethod((String)newValue);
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
			case McpPackage.JAVA_BINDING__CLASS_NAME:
				setClassName(CLASS_NAME_EDEFAULT);
				return;
			case McpPackage.JAVA_BINDING__METHOD:
				setMethod(METHOD_EDEFAULT);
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
			case McpPackage.JAVA_BINDING__CLASS_NAME:
				return CLASS_NAME_EDEFAULT == null ? getClassName() != null : !CLASS_NAME_EDEFAULT.equals(getClassName());
			case McpPackage.JAVA_BINDING__METHOD:
				return METHOD_EDEFAULT == null ? getMethod() != null : !METHOD_EDEFAULT.equals(getMethod());
		}
		return super.eIsSet(featureID);
	}

} //JavaBindingImpl
