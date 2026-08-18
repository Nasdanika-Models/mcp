/**
 */
package org.nasdanika.models.mcp.impl;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.nasdanika.models.mcp.McpPackage;
import org.nasdanika.models.mcp.Schema;
import org.nasdanika.models.mcp.Tool;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Tool</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.impl.ToolImpl#getInputSchema <em>Input Schema</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ToolImpl#getOutputSchema <em>Output Schema</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ToolImpl#isReadOnlyHint <em>Read Only Hint</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ToolImpl#isDestructiveHint <em>Destructive Hint</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ToolImpl#isIdempotentHint <em>Idempotent Hint</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ToolImpl#isOpenWorldHint <em>Open World Hint</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ToolImpl extends CapabilityImpl implements Tool {
	/**
	 * The default value of the '{@link #isReadOnlyHint() <em>Read Only Hint</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isReadOnlyHint()
	 * @generated
	 * @ordered
	 */
	protected static final boolean READ_ONLY_HINT_EDEFAULT = false;

	/**
	 * The default value of the '{@link #isDestructiveHint() <em>Destructive Hint</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isDestructiveHint()
	 * @generated
	 * @ordered
	 */
	protected static final boolean DESTRUCTIVE_HINT_EDEFAULT = true;

	/**
	 * The default value of the '{@link #isIdempotentHint() <em>Idempotent Hint</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isIdempotentHint()
	 * @generated
	 * @ordered
	 */
	protected static final boolean IDEMPOTENT_HINT_EDEFAULT = false;

	/**
	 * The default value of the '{@link #isOpenWorldHint() <em>Open World Hint</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isOpenWorldHint()
	 * @generated
	 * @ordered
	 */
	protected static final boolean OPEN_WORLD_HINT_EDEFAULT = true;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ToolImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return McpPackage.Literals.TOOL;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Schema getInputSchema() {
		return (Schema)eDynamicGet(McpPackage.TOOL__INPUT_SCHEMA, McpPackage.Literals.TOOL__INPUT_SCHEMA, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetInputSchema(Schema newInputSchema, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newInputSchema, McpPackage.TOOL__INPUT_SCHEMA, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setInputSchema(Schema newInputSchema) {
		eDynamicSet(McpPackage.TOOL__INPUT_SCHEMA, McpPackage.Literals.TOOL__INPUT_SCHEMA, newInputSchema);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Schema getOutputSchema() {
		return (Schema)eDynamicGet(McpPackage.TOOL__OUTPUT_SCHEMA, McpPackage.Literals.TOOL__OUTPUT_SCHEMA, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetOutputSchema(Schema newOutputSchema, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newOutputSchema, McpPackage.TOOL__OUTPUT_SCHEMA, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setOutputSchema(Schema newOutputSchema) {
		eDynamicSet(McpPackage.TOOL__OUTPUT_SCHEMA, McpPackage.Literals.TOOL__OUTPUT_SCHEMA, newOutputSchema);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isReadOnlyHint() {
		return (Boolean)eDynamicGet(McpPackage.TOOL__READ_ONLY_HINT, McpPackage.Literals.TOOL__READ_ONLY_HINT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setReadOnlyHint(boolean newReadOnlyHint) {
		eDynamicSet(McpPackage.TOOL__READ_ONLY_HINT, McpPackage.Literals.TOOL__READ_ONLY_HINT, newReadOnlyHint);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isDestructiveHint() {
		return (Boolean)eDynamicGet(McpPackage.TOOL__DESTRUCTIVE_HINT, McpPackage.Literals.TOOL__DESTRUCTIVE_HINT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDestructiveHint(boolean newDestructiveHint) {
		eDynamicSet(McpPackage.TOOL__DESTRUCTIVE_HINT, McpPackage.Literals.TOOL__DESTRUCTIVE_HINT, newDestructiveHint);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isIdempotentHint() {
		return (Boolean)eDynamicGet(McpPackage.TOOL__IDEMPOTENT_HINT, McpPackage.Literals.TOOL__IDEMPOTENT_HINT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setIdempotentHint(boolean newIdempotentHint) {
		eDynamicSet(McpPackage.TOOL__IDEMPOTENT_HINT, McpPackage.Literals.TOOL__IDEMPOTENT_HINT, newIdempotentHint);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isOpenWorldHint() {
		return (Boolean)eDynamicGet(McpPackage.TOOL__OPEN_WORLD_HINT, McpPackage.Literals.TOOL__OPEN_WORLD_HINT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setOpenWorldHint(boolean newOpenWorldHint) {
		eDynamicSet(McpPackage.TOOL__OPEN_WORLD_HINT, McpPackage.Literals.TOOL__OPEN_WORLD_HINT, newOpenWorldHint);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case McpPackage.TOOL__INPUT_SCHEMA:
				return basicSetInputSchema(null, msgs);
			case McpPackage.TOOL__OUTPUT_SCHEMA:
				return basicSetOutputSchema(null, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case McpPackage.TOOL__INPUT_SCHEMA:
				return getInputSchema();
			case McpPackage.TOOL__OUTPUT_SCHEMA:
				return getOutputSchema();
			case McpPackage.TOOL__READ_ONLY_HINT:
				return isReadOnlyHint();
			case McpPackage.TOOL__DESTRUCTIVE_HINT:
				return isDestructiveHint();
			case McpPackage.TOOL__IDEMPOTENT_HINT:
				return isIdempotentHint();
			case McpPackage.TOOL__OPEN_WORLD_HINT:
				return isOpenWorldHint();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case McpPackage.TOOL__INPUT_SCHEMA:
				setInputSchema((Schema)newValue);
				return;
			case McpPackage.TOOL__OUTPUT_SCHEMA:
				setOutputSchema((Schema)newValue);
				return;
			case McpPackage.TOOL__READ_ONLY_HINT:
				setReadOnlyHint((Boolean)newValue);
				return;
			case McpPackage.TOOL__DESTRUCTIVE_HINT:
				setDestructiveHint((Boolean)newValue);
				return;
			case McpPackage.TOOL__IDEMPOTENT_HINT:
				setIdempotentHint((Boolean)newValue);
				return;
			case McpPackage.TOOL__OPEN_WORLD_HINT:
				setOpenWorldHint((Boolean)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case McpPackage.TOOL__INPUT_SCHEMA:
				setInputSchema((Schema)null);
				return;
			case McpPackage.TOOL__OUTPUT_SCHEMA:
				setOutputSchema((Schema)null);
				return;
			case McpPackage.TOOL__READ_ONLY_HINT:
				setReadOnlyHint(READ_ONLY_HINT_EDEFAULT);
				return;
			case McpPackage.TOOL__DESTRUCTIVE_HINT:
				setDestructiveHint(DESTRUCTIVE_HINT_EDEFAULT);
				return;
			case McpPackage.TOOL__IDEMPOTENT_HINT:
				setIdempotentHint(IDEMPOTENT_HINT_EDEFAULT);
				return;
			case McpPackage.TOOL__OPEN_WORLD_HINT:
				setOpenWorldHint(OPEN_WORLD_HINT_EDEFAULT);
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case McpPackage.TOOL__INPUT_SCHEMA:
				return getInputSchema() != null;
			case McpPackage.TOOL__OUTPUT_SCHEMA:
				return getOutputSchema() != null;
			case McpPackage.TOOL__READ_ONLY_HINT:
				return isReadOnlyHint() != READ_ONLY_HINT_EDEFAULT;
			case McpPackage.TOOL__DESTRUCTIVE_HINT:
				return isDestructiveHint() != DESTRUCTIVE_HINT_EDEFAULT;
			case McpPackage.TOOL__IDEMPOTENT_HINT:
				return isIdempotentHint() != IDEMPOTENT_HINT_EDEFAULT;
			case McpPackage.TOOL__OPEN_WORLD_HINT:
				return isOpenWorldHint() != OPEN_WORLD_HINT_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //ToolImpl
