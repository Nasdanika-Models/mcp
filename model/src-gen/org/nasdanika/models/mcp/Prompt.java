/**
 */
package org.nasdanika.models.mcp;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Prompt</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.Prompt#getArguments <em>Arguments</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Prompt#getTemplate <em>Template</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.mcp.McpPackage#getPrompt()
 * @model
 * @generated
 */
public interface Prompt extends Capability {
	/**
	 * Returns the value of the '<em><b>Arguments</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.models.mcp.PromptArgument}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Arguments</em>' containment reference list.
	 * @see org.nasdanika.models.mcp.McpPackage#getPrompt_Arguments()
	 * @model containment="true"
	 * @generated
	 */
	EList<PromptArgument> getArguments();

	/**
	 * Returns the value of the '<em><b>Template</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Message template with argument expansion.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Template</em>' attribute.
	 * @see #setTemplate(String)
	 * @see org.nasdanika.models.mcp.McpPackage#getPrompt_Template()
	 * @model unique="false"
	 * @generated
	 */
	String getTemplate();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Prompt#getTemplate <em>Template</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Template</em>' attribute.
	 * @see #getTemplate()
	 * @generated
	 */
	void setTemplate(String value);

} // Prompt
