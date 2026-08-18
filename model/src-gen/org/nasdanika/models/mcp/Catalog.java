/**
 */
package org.nasdanika.models.mcp;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Catalog</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 *  ---- Catalog ----
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.Catalog#getServers <em>Servers</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Catalog#getRoles <em>Roles</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Catalog#getIncludes <em>Includes</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.mcp.McpPackage#getCatalog()
 * @model superTypes="org.eclipse.emf.ecore.EJavaObject"
 * @generated
 */
public interface Catalog extends EObject {
	/**
	 * Returns the value of the '<em><b>Servers</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.models.mcp.Server}.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.models.mcp.Server#getCatalog <em>Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Servers</em>' containment reference list.
	 * @see org.nasdanika.models.mcp.McpPackage#getCatalog_Servers()
	 * @see org.nasdanika.models.mcp.Server#getCatalog
	 * @model opposite="catalog" containment="true"
	 * @generated
	 */
	EList<Server> getServers();

	/**
	 * Returns the value of the '<em><b>Roles</b></em>' containment reference list.
	 * The list contents are of type {@link java.lang.Object}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Roles</em>' containment reference list.
	 * @see org.nasdanika.models.mcp.McpPackage#getCatalog_Roles()
	 * @model type="org.eclipse.emf.ecore.EJavaObject" containment="true"
	 * @generated
	 */
	EList<Object> getRoles();

	/**
	 * Returns the value of the '<em><b>Includes</b></em>' reference list.
	 * The list contents are of type {@link org.nasdanika.models.mcp.Catalog}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Includes</em>' reference list.
	 * @see org.nasdanika.models.mcp.McpPackage#getCatalog_Includes()
	 * @model
	 * @generated
	 */
	EList<Catalog> getIncludes();

} // Catalog
