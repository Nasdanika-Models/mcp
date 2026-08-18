/**
 */
package org.nasdanika.models.mcp;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Resource Template</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.ResourceTemplate#getUriTemplate <em>Uri Template</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.ResourceTemplate#getMimeType <em>Mime Type</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.mcp.McpPackage#getResourceTemplate()
 * @model
 * @generated
 */
public interface ResourceTemplate extends Capability {
	/**
	 * Returns the value of the '<em><b>Uri Template</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  RFC 6570 URI template.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Uri Template</em>' attribute.
	 * @see #setUriTemplate(String)
	 * @see org.nasdanika.models.mcp.McpPackage#getResourceTemplate_UriTemplate()
	 * @model unique="false"
	 * @generated
	 */
	String getUriTemplate();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.ResourceTemplate#getUriTemplate <em>Uri Template</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Uri Template</em>' attribute.
	 * @see #getUriTemplate()
	 * @generated
	 */
	void setUriTemplate(String value);

	/**
	 * Returns the value of the '<em><b>Mime Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Mime Type</em>' attribute.
	 * @see #setMimeType(String)
	 * @see org.nasdanika.models.mcp.McpPackage#getResourceTemplate_MimeType()
	 * @model unique="false"
	 * @generated
	 */
	String getMimeType();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.ResourceTemplate#getMimeType <em>Mime Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Mime Type</em>' attribute.
	 * @see #getMimeType()
	 * @generated
	 */
	void setMimeType(String value);

} // ResourceTemplate
