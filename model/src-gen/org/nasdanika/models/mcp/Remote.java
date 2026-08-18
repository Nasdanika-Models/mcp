/**
 */
package org.nasdanika.models.mcp;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Remote</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 *  Hosted endpoint.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.Remote#getTransport <em>Transport</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Remote#getUrl <em>Url</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Remote#getHeaders <em>Headers</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.mcp.McpPackage#getRemote()
 * @model superTypes="org.eclipse.emf.ecore.EJavaObject"
 * @generated
 */
public interface Remote extends EObject {
	/**
	 * Returns the value of the '<em><b>Transport</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.models.mcp.TransportType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Transport</em>' attribute.
	 * @see org.nasdanika.models.mcp.TransportType
	 * @see #setTransport(TransportType)
	 * @see org.nasdanika.models.mcp.McpPackage#getRemote_Transport()
	 * @model unique="false"
	 * @generated
	 */
	TransportType getTransport();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Remote#getTransport <em>Transport</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Transport</em>' attribute.
	 * @see org.nasdanika.models.mcp.TransportType
	 * @see #getTransport()
	 * @generated
	 */
	void setTransport(TransportType value);

	/**
	 * Returns the value of the '<em><b>Url</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Url</em>' attribute.
	 * @see #setUrl(String)
	 * @see org.nasdanika.models.mcp.McpPackage#getRemote_Url()
	 * @model unique="false"
	 * @generated
	 */
	String getUrl();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Remote#getUrl <em>Url</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Url</em>' attribute.
	 * @see #getUrl()
	 * @generated
	 */
	void setUrl(String value);

	/**
	 * Returns the value of the '<em><b>Headers</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.models.mcp.Variable}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Headers</em>' containment reference list.
	 * @see org.nasdanika.models.mcp.McpPackage#getRemote_Headers()
	 * @model containment="true"
	 * @generated
	 */
	EList<Variable> getHeaders();

} // Remote
