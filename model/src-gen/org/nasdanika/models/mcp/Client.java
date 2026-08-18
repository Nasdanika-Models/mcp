/**
 */
package org.nasdanika.models.mcp;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Client</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.Client#getHost <em>Host</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Client#isRoots <em>Roots</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Client#isSampling <em>Sampling</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Client#isElicitation <em>Elicitation</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Client#getExtensions <em>Extensions</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Client#getServerVersion <em>Server Version</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Client#getTransport <em>Transport</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.mcp.McpPackage#getClient()
 * @model superTypes="org.eclipse.emf.ecore.EJavaObject"
 * @generated
 */
public interface Client extends EObject {
	/**
	 * Returns the value of the '<em><b>Host</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.models.mcp.Host#getClients <em>Clients</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Host</em>' container reference.
	 * @see #setHost(Host)
	 * @see org.nasdanika.models.mcp.McpPackage#getClient_Host()
	 * @see org.nasdanika.models.mcp.Host#getClients
	 * @model opposite="clients" transient="false"
	 * @generated
	 */
	Host getHost();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Client#getHost <em>Host</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Host</em>' container reference.
	 * @see #getHost()
	 * @generated
	 */
	void setHost(Host value);

	/**
	 * Returns the value of the '<em><b>Roots</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Client capabilities per the spec.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Roots</em>' attribute.
	 * @see #setRoots(boolean)
	 * @see org.nasdanika.models.mcp.McpPackage#getClient_Roots()
	 * @model unique="false"
	 * @generated
	 */
	boolean isRoots();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Client#isRoots <em>Roots</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Roots</em>' attribute.
	 * @see #isRoots()
	 * @generated
	 */
	void setRoots(boolean value);

	/**
	 * Returns the value of the '<em><b>Sampling</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Sampling</em>' attribute.
	 * @see #setSampling(boolean)
	 * @see org.nasdanika.models.mcp.McpPackage#getClient_Sampling()
	 * @model unique="false"
	 * @generated
	 */
	boolean isSampling();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Client#isSampling <em>Sampling</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Sampling</em>' attribute.
	 * @see #isSampling()
	 * @generated
	 */
	void setSampling(boolean value);

	/**
	 * Returns the value of the '<em><b>Elicitation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Elicitation</em>' attribute.
	 * @see #setElicitation(boolean)
	 * @see org.nasdanika.models.mcp.McpPackage#getClient_Elicitation()
	 * @model unique="false"
	 * @generated
	 */
	boolean isElicitation();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Client#isElicitation <em>Elicitation</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Elicitation</em>' attribute.
	 * @see #isElicitation()
	 * @generated
	 */
	void setElicitation(boolean value);

	/**
	 * Returns the value of the '<em><b>Extensions</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.String}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Extensions</em>' attribute list.
	 * @see org.nasdanika.models.mcp.McpPackage#getClient_Extensions()
	 * @model unique="false"
	 * @generated
	 */
	EList<String> getExtensions();

	/**
	 * Returns the value of the '<em><b>Server Version</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  The server (version) this client connects to.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Server Version</em>' reference.
	 * @see #setServerVersion(ServerVersion)
	 * @see org.nasdanika.models.mcp.McpPackage#getClient_ServerVersion()
	 * @model
	 * @generated
	 */
	ServerVersion getServerVersion();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Client#getServerVersion <em>Server Version</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Server Version</em>' reference.
	 * @see #getServerVersion()
	 * @generated
	 */
	void setServerVersion(ServerVersion value);

	/**
	 * Returns the value of the '<em><b>Transport</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.models.mcp.TransportType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Transport</em>' attribute.
	 * @see org.nasdanika.models.mcp.TransportType
	 * @see #setTransport(TransportType)
	 * @see org.nasdanika.models.mcp.McpPackage#getClient_Transport()
	 * @model unique="false"
	 * @generated
	 */
	TransportType getTransport();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Client#getTransport <em>Transport</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Transport</em>' attribute.
	 * @see org.nasdanika.models.mcp.TransportType
	 * @see #getTransport()
	 * @generated
	 */
	void setTransport(TransportType value);

} // Client
