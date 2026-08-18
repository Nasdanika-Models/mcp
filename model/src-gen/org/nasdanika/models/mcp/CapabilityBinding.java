/**
 */
package org.nasdanika.models.mcp;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Capability Binding</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 *  Delegate to a capability obtained from the Nasdanika capability framework.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.CapabilityBinding#getRequirement <em>Requirement</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.mcp.McpPackage#getCapabilityBinding()
 * @model
 * @generated
 */
public interface CapabilityBinding extends Binding {
	/**
	 * Returns the value of the '<em><b>Requirement</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Requirement</em>' attribute.
	 * @see #setRequirement(String)
	 * @see org.nasdanika.models.mcp.McpPackage#getCapabilityBinding_Requirement()
	 * @model unique="false"
	 * @generated
	 */
	String getRequirement();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.CapabilityBinding#getRequirement <em>Requirement</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Requirement</em>' attribute.
	 * @see #getRequirement()
	 * @generated
	 */
	void setRequirement(String value);

} // CapabilityBinding
