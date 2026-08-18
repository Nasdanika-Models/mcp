/**
 */
package org.nasdanika.models.mcp;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Tool</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.Tool#getInputSchema <em>Input Schema</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Tool#getOutputSchema <em>Output Schema</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Tool#isReadOnlyHint <em>Read Only Hint</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Tool#isDestructiveHint <em>Destructive Hint</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Tool#isIdempotentHint <em>Idempotent Hint</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.Tool#isOpenWorldHint <em>Open World Hint</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.models.mcp.McpPackage#getTool()
 * @model
 * @generated
 */
public interface Tool extends Capability {
	/**
	 * Returns the value of the '<em><b>Input Schema</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Input Schema</em>' containment reference.
	 * @see #setInputSchema(Schema)
	 * @see org.nasdanika.models.mcp.McpPackage#getTool_InputSchema()
	 * @model containment="true"
	 * @generated
	 */
	Schema getInputSchema();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Tool#getInputSchema <em>Input Schema</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Input Schema</em>' containment reference.
	 * @see #getInputSchema()
	 * @generated
	 */
	void setInputSchema(Schema value);

	/**
	 * Returns the value of the '<em><b>Output Schema</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Output Schema</em>' containment reference.
	 * @see #setOutputSchema(Schema)
	 * @see org.nasdanika.models.mcp.McpPackage#getTool_OutputSchema()
	 * @model containment="true"
	 * @generated
	 */
	Schema getOutputSchema();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Tool#getOutputSchema <em>Output Schema</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Output Schema</em>' containment reference.
	 * @see #getOutputSchema()
	 * @generated
	 */
	void setOutputSchema(Schema value);

	/**
	 * Returns the value of the '<em><b>Read Only Hint</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Spec tool annotations � hints, not guarantees.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Read Only Hint</em>' attribute.
	 * @see #setReadOnlyHint(boolean)
	 * @see org.nasdanika.models.mcp.McpPackage#getTool_ReadOnlyHint()
	 * @model unique="false"
	 * @generated
	 */
	boolean isReadOnlyHint();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Tool#isReadOnlyHint <em>Read Only Hint</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Read Only Hint</em>' attribute.
	 * @see #isReadOnlyHint()
	 * @generated
	 */
	void setReadOnlyHint(boolean value);

	/**
	 * Returns the value of the '<em><b>Destructive Hint</b></em>' attribute.
	 * The default value is <code>"true"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Destructive Hint</em>' attribute.
	 * @see #setDestructiveHint(boolean)
	 * @see org.nasdanika.models.mcp.McpPackage#getTool_DestructiveHint()
	 * @model default="true" unique="false"
	 * @generated
	 */
	boolean isDestructiveHint();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Tool#isDestructiveHint <em>Destructive Hint</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Destructive Hint</em>' attribute.
	 * @see #isDestructiveHint()
	 * @generated
	 */
	void setDestructiveHint(boolean value);

	/**
	 * Returns the value of the '<em><b>Idempotent Hint</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Idempotent Hint</em>' attribute.
	 * @see #setIdempotentHint(boolean)
	 * @see org.nasdanika.models.mcp.McpPackage#getTool_IdempotentHint()
	 * @model unique="false"
	 * @generated
	 */
	boolean isIdempotentHint();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Tool#isIdempotentHint <em>Idempotent Hint</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Idempotent Hint</em>' attribute.
	 * @see #isIdempotentHint()
	 * @generated
	 */
	void setIdempotentHint(boolean value);

	/**
	 * Returns the value of the '<em><b>Open World Hint</b></em>' attribute.
	 * The default value is <code>"true"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Open World Hint</em>' attribute.
	 * @see #setOpenWorldHint(boolean)
	 * @see org.nasdanika.models.mcp.McpPackage#getTool_OpenWorldHint()
	 * @model default="true" unique="false"
	 * @generated
	 */
	boolean isOpenWorldHint();

	/**
	 * Sets the value of the '{@link org.nasdanika.models.mcp.Tool#isOpenWorldHint <em>Open World Hint</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Open World Hint</em>' attribute.
	 * @see #isOpenWorldHint()
	 * @generated
	 */
	void setOpenWorldHint(boolean value);

} // Tool
