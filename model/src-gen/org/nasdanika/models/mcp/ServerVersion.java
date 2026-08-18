/**
 */
package org.nasdanika.models.mcp;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Server Version</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 *  A concrete published version � the unit of distribution, lifecycle and execution.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.ServerVersion#getServer <em>Server</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.ServerVersion#getVersion <em>Version</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.ServerVersion#getProtocolVersion <em>Protocol Version</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.ServerVersion#getTools <em>Tools</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.ServerVersion#getResources <em>Resources</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.ServerVersion#getResourceTemplates <em>Resource Templates</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.ServerVersion#getPrompts <em>Prompts</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.ServerVersion#isLogging <em>Logging</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.ServerVersion#isCompletions <em>Completions</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.ServerVersion#getExtensions <em>Extensions</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.ServerVersion#getPackages <em>Packages</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.ServerVersion#getRemotes <em>Remotes</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.mcp.McpPackage#getServerVersion()
 * @model superTypes="org.eclipse.emf.ecore.EJavaObject"
 * @generated
 */
public interface ServerVersion extends EObject {
	/**
	 * Returns the value of the '<em><b>Server</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.models.mcp.Server#getVersions <em>Versions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Server</em>' container reference.
	 * @see #setServer(Server)
	 * @see org.nasdanika.models.mcp.McpPackage#getServerVersion_Server()
	 * @see org.nasdanika.models.mcp.Server#getVersions
	 * @model opposite="versions" transient="false"
	 * @generated
	 */
	Server getServer();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.ServerVersion#getServer <em>Server</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Server</em>' container reference.
	 * @see #getServer()
	 * @generated
	 */
	void setServer(Server value);

	/**
	 * Returns the value of the '<em><b>Version</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Version</em>' attribute.
	 * @see #setVersion(String)
	 * @see org.nasdanika.models.mcp.McpPackage#getServerVersion_Version()
	 * @model unique="false"
	 * @generated
	 */
	String getVersion();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.ServerVersion#getVersion <em>Version</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Version</em>' attribute.
	 * @see #getVersion()
	 * @generated
	 */
	void setVersion(String value);

	/**
	 * Returns the value of the '<em><b>Protocol Version</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Protocol Version</em>' attribute.
	 * @see #setProtocolVersion(String)
	 * @see org.nasdanika.models.mcp.McpPackage#getServerVersion_ProtocolVersion()
	 * @model unique="false"
	 * @generated
	 */
	String getProtocolVersion();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.ServerVersion#getProtocolVersion <em>Protocol Version</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Protocol Version</em>' attribute.
	 * @see #getProtocolVersion()
	 * @generated
	 */
	void setProtocolVersion(String value);

	/**
	 * Returns the value of the '<em><b>Tools</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.models.mcp.Tool}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Tools</em>' containment reference list.
	 * @see org.nasdanika.models.mcp.McpPackage#getServerVersion_Tools()
	 * @model containment="true"
	 * @generated
	 */
	EList<Tool> getTools();

	/**
	 * Returns the value of the '<em><b>Resources</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.models.mcp.Resource}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Resources</em>' containment reference list.
	 * @see org.nasdanika.models.mcp.McpPackage#getServerVersion_Resources()
	 * @model containment="true"
	 * @generated
	 */
	EList<Resource> getResources();

	/**
	 * Returns the value of the '<em><b>Resource Templates</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.models.mcp.ResourceTemplate}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Resource Templates</em>' containment reference list.
	 * @see org.nasdanika.models.mcp.McpPackage#getServerVersion_ResourceTemplates()
	 * @model containment="true"
	 * @generated
	 */
	EList<ResourceTemplate> getResourceTemplates();

	/**
	 * Returns the value of the '<em><b>Prompts</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.models.mcp.Prompt}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Prompts</em>' containment reference list.
	 * @see org.nasdanika.models.mcp.McpPackage#getServerVersion_Prompts()
	 * @model containment="true"
	 * @generated
	 */
	EList<Prompt> getPrompts();

	/**
	 * Returns the value of the '<em><b>Logging</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Logging</em>' attribute.
	 * @see #setLogging(boolean)
	 * @see org.nasdanika.models.mcp.McpPackage#getServerVersion_Logging()
	 * @model unique="false"
	 * @generated
	 */
	boolean isLogging();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.ServerVersion#isLogging <em>Logging</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Logging</em>' attribute.
	 * @see #isLogging()
	 * @generated
	 */
	void setLogging(boolean value);

	/**
	 * Returns the value of the '<em><b>Completions</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Completions</em>' attribute.
	 * @see #setCompletions(boolean)
	 * @see org.nasdanika.models.mcp.McpPackage#getServerVersion_Completions()
	 * @model unique="false"
	 * @generated
	 */
	boolean isCompletions();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.ServerVersion#isCompletions <em>Completions</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Completions</em>' attribute.
	 * @see #isCompletions()
	 * @generated
	 */
	void setCompletions(boolean value);

	/**
	 * Returns the value of the '<em><b>Extensions</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.String}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Extension ids (reverse-DNS) negotiated per the 2026 extensions framework.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Extensions</em>' attribute list.
	 * @see org.nasdanika.models.mcp.McpPackage#getServerVersion_Extensions()
	 * @model unique="false"
	 * @generated
	 */
	EList<String> getExtensions();

	/**
	 * Returns the value of the '<em><b>Packages</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.models.mcp.Package}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Packages</em>' containment reference list.
	 * @see org.nasdanika.models.mcp.McpPackage#getServerVersion_Packages()
	 * @model containment="true"
	 * @generated
	 */
	EList<org.nasdanika.models.mcp.Package> getPackages();

	/**
	 * Returns the value of the '<em><b>Remotes</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.models.mcp.Remote}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Remotes</em>' containment reference list.
	 * @see org.nasdanika.models.mcp.McpPackage#getServerVersion_Remotes()
	 * @model containment="true"
	 * @generated
	 */
	EList<Remote> getRemotes();

} // ServerVersion
