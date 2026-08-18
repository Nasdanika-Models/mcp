/**
 */
package org.nasdanika.models.mcp;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Proxy Binding</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 *  Proxy to another modeled server capability � composition/federation of servers.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.ProxyBinding#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.mcp.McpPackage#getProxyBinding()
 * @model
 * @generated
 */
public interface ProxyBinding extends Binding {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(Capability)
	 * @see org.nasdanika.models.mcp.McpPackage#getProxyBinding_Target()
	 * @model
	 * @generated
	 */
	Capability getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.ProxyBinding#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(Capability value);

} // ProxyBinding
