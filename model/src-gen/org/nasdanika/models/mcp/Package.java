/**
 */
package org.nasdanika.models.mcp;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Package</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 *  Installable artifact: npm | pypi | oci | nuget | mcpb ...
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.Package#getRegistryType <em>Registry Type</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Package#getArtifact <em>Artifact</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Package#getVersion <em>Version</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Package#getTransport <em>Transport</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Package#getEnvironmentVariables <em>Environment Variables</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Package#getArguments <em>Arguments</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.mcp.McpPackage#getPackage()
 * @model superTypes="org.eclipse.emf.ecore.EJavaObject"
 * @generated
 */
public interface Package extends EObject {
	/**
	 * Returns the value of the '<em><b>Registry Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Registry Type</em>' attribute.
	 * @see #setRegistryType(String)
	 * @see org.nasdanika.models.mcp.McpPackage#getPackage_RegistryType()
	 * @model unique="false"
	 * @generated
	 */
	String getRegistryType();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Package#getRegistryType <em>Registry Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Registry Type</em>' attribute.
	 * @see #getRegistryType()
	 * @generated
	 */
	void setRegistryType(String value);

	/**
	 * Returns the value of the '<em><b>Artifact</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Artifact</em>' attribute.
	 * @see #setArtifact(String)
	 * @see org.nasdanika.models.mcp.McpPackage#getPackage_Artifact()
	 * @model unique="false"
	 * @generated
	 */
	String getArtifact();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Package#getArtifact <em>Artifact</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Artifact</em>' attribute.
	 * @see #getArtifact()
	 * @generated
	 */
	void setArtifact(String value);

	/**
	 * Returns the value of the '<em><b>Version</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Version</em>' attribute.
	 * @see #setVersion(String)
	 * @see org.nasdanika.models.mcp.McpPackage#getPackage_Version()
	 * @model unique="false"
	 * @generated
	 */
	String getVersion();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Package#getVersion <em>Version</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Version</em>' attribute.
	 * @see #getVersion()
	 * @generated
	 */
	void setVersion(String value);

	/**
	 * Returns the value of the '<em><b>Transport</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.models.mcp.TransportType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Transport</em>' attribute.
	 * @see org.nasdanika.models.mcp.TransportType
	 * @see #setTransport(TransportType)
	 * @see org.nasdanika.models.mcp.McpPackage#getPackage_Transport()
	 * @model unique="false"
	 * @generated
	 */
	TransportType getTransport();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Package#getTransport <em>Transport</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Transport</em>' attribute.
	 * @see org.nasdanika.models.mcp.TransportType
	 * @see #getTransport()
	 * @generated
	 */
	void setTransport(TransportType value);

	/**
	 * Returns the value of the '<em><b>Environment Variables</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.models.mcp.Variable}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Environment Variables</em>' containment reference list.
	 * @see org.nasdanika.models.mcp.McpPackage#getPackage_EnvironmentVariables()
	 * @model containment="true"
	 * @generated
	 */
	EList<Variable> getEnvironmentVariables();

	/**
	 * Returns the value of the '<em><b>Arguments</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.models.mcp.Variable}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Arguments</em>' containment reference list.
	 * @see org.nasdanika.models.mcp.McpPackage#getPackage_Arguments()
	 * @model containment="true"
	 * @generated
	 */
	EList<Variable> getArguments();

} // Package
