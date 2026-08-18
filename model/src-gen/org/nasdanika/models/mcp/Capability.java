/**
 */
package org.nasdanika.models.mcp;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Capability</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 *  ---- Capabilities ----
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.Capability#getBinding <em>Binding</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Capability#getExamples <em>Examples</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.mcp.McpPackage#getCapability()
 * @model abstract="true" superTypes="org.eclipse.emf.ecore.EJavaObject"
 * @generated
 */
public interface Capability extends EObject {
	/**
	 * Returns the value of the '<em><b>Binding</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Implementation binding � used by the interpreting runtime; absent for pure documentation models.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Binding</em>' containment reference.
	 * @see #setBinding(Binding)
	 * @see org.nasdanika.models.mcp.McpPackage#getCapability_Binding()
	 * @model containment="true"
	 * @generated
	 */
	Binding getBinding();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Capability#getBinding <em>Binding</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Binding</em>' containment reference.
	 * @see #getBinding()
	 * @generated
	 */
	void setBinding(Binding value);

	/**
	 * Returns the value of the '<em><b>Examples</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.models.mcp.Example}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Examples</em>' containment reference list.
	 * @see org.nasdanika.models.mcp.McpPackage#getCapability_Examples()
	 * @model containment="true"
	 * @generated
	 */
	EList<Example> getExamples();

} // Capability
