/**
 */
package org.nasdanika.models.mcp;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Server</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 *  ---- Server and versions ----
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.Server#getCatalog <em>Catalog</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Server#getWebsite <em>Website</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Server#getRepository <em>Repository</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Server#getVersions <em>Versions</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.mcp.McpPackage#getServer()
 * @model superTypes="org.eclipse.emf.ecore.EJavaObject"
 * @generated
 */
public interface Server extends EObject {
	/**
	 * Returns the value of the '<em><b>Catalog</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.models.mcp.Catalog#getServers <em>Servers</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Catalog</em>' container reference.
	 * @see #setCatalog(Catalog)
	 * @see org.nasdanika.models.mcp.McpPackage#getServer_Catalog()
	 * @see org.nasdanika.models.mcp.Catalog#getServers
	 * @model opposite="servers" transient="false"
	 * @generated
	 */
	Catalog getCatalog();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Server#getCatalog <em>Catalog</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Catalog</em>' container reference.
	 * @see #getCatalog()
	 * @generated
	 */
	void setCatalog(Catalog value);

	/**
	 * Returns the value of the '<em><b>Website</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Website</em>' attribute.
	 * @see #setWebsite(String)
	 * @see org.nasdanika.models.mcp.McpPackage#getServer_Website()
	 * @model unique="false"
	 * @generated
	 */
	String getWebsite();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Server#getWebsite <em>Website</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Website</em>' attribute.
	 * @see #getWebsite()
	 * @generated
	 */
	void setWebsite(String value);

	/**
	 * Returns the value of the '<em><b>Repository</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Repository</em>' attribute.
	 * @see #setRepository(String)
	 * @see org.nasdanika.models.mcp.McpPackage#getServer_Repository()
	 * @model unique="false"
	 * @generated
	 */
	String getRepository();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Server#getRepository <em>Repository</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Repository</em>' attribute.
	 * @see #getRepository()
	 * @generated
	 */
	void setRepository(String value);

	/**
	 * Returns the value of the '<em><b>Versions</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.models.mcp.ServerVersion}.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.models.mcp.ServerVersion#getServer <em>Server</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Versions</em>' containment reference list.
	 * @see org.nasdanika.models.mcp.McpPackage#getServer_Versions()
	 * @see org.nasdanika.models.mcp.ServerVersion#getServer
	 * @model opposite="server" containment="true"
	 * @generated
	 */
	EList<ServerVersion> getVersions();

} // Server
