/**
 */
package org.nasdanika.models.mcp;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Host</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 *  ---- Client side (education/completeness) ----
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.Host#getClients <em>Clients</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.mcp.McpPackage#getHost()
 * @model superTypes="org.eclipse.emf.ecore.EJavaObject"
 * @generated
 */
public interface Host extends EObject {
	/**
	 * Returns the value of the '<em><b>Clients</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.models.mcp.Client}.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.models.mcp.Client#getHost <em>Host</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Clients</em>' containment reference list.
	 * @see org.nasdanika.models.mcp.McpPackage#getHost_Clients()
	 * @see org.nasdanika.models.mcp.Client#getHost
	 * @model opposite="host" containment="true"
	 * @generated
	 */
	EList<Client> getClients();

} // Host
