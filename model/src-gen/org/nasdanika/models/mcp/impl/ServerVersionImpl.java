/**
 */
package org.nasdanika.models.mcp.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.EObjectImpl;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.models.mcp.McpPackage;
import org.nasdanika.models.mcp.Prompt;
import org.nasdanika.models.mcp.Remote;
import org.nasdanika.models.mcp.Resource;
import org.nasdanika.models.mcp.ResourceTemplate;
import org.nasdanika.models.mcp.Server;
import org.nasdanika.models.mcp.ServerVersion;
import org.nasdanika.models.mcp.Tool;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Server Version</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.models.mcp.impl.ServerVersionImpl#getServer <em>Server</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ServerVersionImpl#getVersion <em>Version</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ServerVersionImpl#getProtocolVersion <em>Protocol Version</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ServerVersionImpl#getTools <em>Tools</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ServerVersionImpl#getResources <em>Resources</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ServerVersionImpl#getResourceTemplates <em>Resource Templates</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ServerVersionImpl#getPrompts <em>Prompts</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ServerVersionImpl#isLogging <em>Logging</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ServerVersionImpl#isCompletions <em>Completions</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ServerVersionImpl#getExtensions <em>Extensions</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ServerVersionImpl#getPackages <em>Packages</em>}</li>
 *   <li>{@link org.nasdanika.models.mcp.impl.ServerVersionImpl#getRemotes <em>Remotes</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ServerVersionImpl extends EObjectImpl implements ServerVersion {
	/**
	 * The default value of the '{@link #getVersion() <em>Version</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getVersion()
	 * @generated
	 * @ordered
	 */
	protected static final String VERSION_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getProtocolVersion() <em>Protocol Version</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getProtocolVersion()
	 * @generated
	 * @ordered
	 */
	protected static final String PROTOCOL_VERSION_EDEFAULT = null;

	/**
	 * The default value of the '{@link #isLogging() <em>Logging</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isLogging()
	 * @generated
	 * @ordered
	 */
	protected static final boolean LOGGING_EDEFAULT = false;

	/**
	 * The default value of the '{@link #isCompletions() <em>Completions</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isCompletions()
	 * @generated
	 * @ordered
	 */
	protected static final boolean COMPLETIONS_EDEFAULT = false;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ServerVersionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return McpPackage.Literals.SERVER_VERSION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected int eStaticFeatureCount() {
		return 0;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Server getServer() {
		return (Server)eDynamicGet(McpPackage.SERVER_VERSION__SERVER, McpPackage.Literals.SERVER_VERSION__SERVER, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Server basicGetServer() {
		return (Server)eDynamicGet(McpPackage.SERVER_VERSION__SERVER, McpPackage.Literals.SERVER_VERSION__SERVER, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetServer(Server newServer, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newServer, McpPackage.SERVER_VERSION__SERVER, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setServer(Server newServer) {
		eDynamicSet(McpPackage.SERVER_VERSION__SERVER, McpPackage.Literals.SERVER_VERSION__SERVER, newServer);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getVersion() {
		return (String)eDynamicGet(McpPackage.SERVER_VERSION__VERSION, McpPackage.Literals.SERVER_VERSION__VERSION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setVersion(String newVersion) {
		eDynamicSet(McpPackage.SERVER_VERSION__VERSION, McpPackage.Literals.SERVER_VERSION__VERSION, newVersion);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getProtocolVersion() {
		return (String)eDynamicGet(McpPackage.SERVER_VERSION__PROTOCOL_VERSION, McpPackage.Literals.SERVER_VERSION__PROTOCOL_VERSION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setProtocolVersion(String newProtocolVersion) {
		eDynamicSet(McpPackage.SERVER_VERSION__PROTOCOL_VERSION, McpPackage.Literals.SERVER_VERSION__PROTOCOL_VERSION, newProtocolVersion);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<Tool> getTools() {
		return (EList<Tool>)eDynamicGet(McpPackage.SERVER_VERSION__TOOLS, McpPackage.Literals.SERVER_VERSION__TOOLS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<Resource> getResources() {
		return (EList<Resource>)eDynamicGet(McpPackage.SERVER_VERSION__RESOURCES, McpPackage.Literals.SERVER_VERSION__RESOURCES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<ResourceTemplate> getResourceTemplates() {
		return (EList<ResourceTemplate>)eDynamicGet(McpPackage.SERVER_VERSION__RESOURCE_TEMPLATES, McpPackage.Literals.SERVER_VERSION__RESOURCE_TEMPLATES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<Prompt> getPrompts() {
		return (EList<Prompt>)eDynamicGet(McpPackage.SERVER_VERSION__PROMPTS, McpPackage.Literals.SERVER_VERSION__PROMPTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isLogging() {
		return (Boolean)eDynamicGet(McpPackage.SERVER_VERSION__LOGGING, McpPackage.Literals.SERVER_VERSION__LOGGING, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLogging(boolean newLogging) {
		eDynamicSet(McpPackage.SERVER_VERSION__LOGGING, McpPackage.Literals.SERVER_VERSION__LOGGING, newLogging);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isCompletions() {
		return (Boolean)eDynamicGet(McpPackage.SERVER_VERSION__COMPLETIONS, McpPackage.Literals.SERVER_VERSION__COMPLETIONS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCompletions(boolean newCompletions) {
		eDynamicSet(McpPackage.SERVER_VERSION__COMPLETIONS, McpPackage.Literals.SERVER_VERSION__COMPLETIONS, newCompletions);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<String> getExtensions() {
		return (EList<String>)eDynamicGet(McpPackage.SERVER_VERSION__EXTENSIONS, McpPackage.Literals.SERVER_VERSION__EXTENSIONS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<org.nasdanika.models.mcp.Package> getPackages() {
		return (EList<org.nasdanika.models.mcp.Package>)eDynamicGet(McpPackage.SERVER_VERSION__PACKAGES, McpPackage.Literals.SERVER_VERSION__PACKAGES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public EList<Remote> getRemotes() {
		return (EList<Remote>)eDynamicGet(McpPackage.SERVER_VERSION__REMOTES, McpPackage.Literals.SERVER_VERSION__REMOTES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case McpPackage.SERVER_VERSION__SERVER:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetServer((Server)otherEnd, msgs);
		}
		return super.eInverseAdd(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case McpPackage.SERVER_VERSION__SERVER:
				return basicSetServer(null, msgs);
			case McpPackage.SERVER_VERSION__TOOLS:
				return ((InternalEList<?>)getTools()).basicRemove(otherEnd, msgs);
			case McpPackage.SERVER_VERSION__RESOURCES:
				return ((InternalEList<?>)getResources()).basicRemove(otherEnd, msgs);
			case McpPackage.SERVER_VERSION__RESOURCE_TEMPLATES:
				return ((InternalEList<?>)getResourceTemplates()).basicRemove(otherEnd, msgs);
			case McpPackage.SERVER_VERSION__PROMPTS:
				return ((InternalEList<?>)getPrompts()).basicRemove(otherEnd, msgs);
			case McpPackage.SERVER_VERSION__PACKAGES:
				return ((InternalEList<?>)getPackages()).basicRemove(otherEnd, msgs);
			case McpPackage.SERVER_VERSION__REMOTES:
				return ((InternalEList<?>)getRemotes()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eBasicRemoveFromContainerFeature(NotificationChain msgs) {
		switch (eContainerFeatureID()) {
			case McpPackage.SERVER_VERSION__SERVER:
				return eInternalContainer().eInverseRemove(this, McpPackage.SERVER__VERSIONS, Server.class, msgs);
		}
		return super.eBasicRemoveFromContainerFeature(msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case McpPackage.SERVER_VERSION__SERVER:
				if (resolve) return getServer();
				return basicGetServer();
			case McpPackage.SERVER_VERSION__VERSION:
				return getVersion();
			case McpPackage.SERVER_VERSION__PROTOCOL_VERSION:
				return getProtocolVersion();
			case McpPackage.SERVER_VERSION__TOOLS:
				return getTools();
			case McpPackage.SERVER_VERSION__RESOURCES:
				return getResources();
			case McpPackage.SERVER_VERSION__RESOURCE_TEMPLATES:
				return getResourceTemplates();
			case McpPackage.SERVER_VERSION__PROMPTS:
				return getPrompts();
			case McpPackage.SERVER_VERSION__LOGGING:
				return isLogging();
			case McpPackage.SERVER_VERSION__COMPLETIONS:
				return isCompletions();
			case McpPackage.SERVER_VERSION__EXTENSIONS:
				return getExtensions();
			case McpPackage.SERVER_VERSION__PACKAGES:
				return getPackages();
			case McpPackage.SERVER_VERSION__REMOTES:
				return getRemotes();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case McpPackage.SERVER_VERSION__SERVER:
				setServer((Server)newValue);
				return;
			case McpPackage.SERVER_VERSION__VERSION:
				setVersion((String)newValue);
				return;
			case McpPackage.SERVER_VERSION__PROTOCOL_VERSION:
				setProtocolVersion((String)newValue);
				return;
			case McpPackage.SERVER_VERSION__TOOLS:
				getTools().clear();
				getTools().addAll((Collection<? extends Tool>)newValue);
				return;
			case McpPackage.SERVER_VERSION__RESOURCES:
				getResources().clear();
				getResources().addAll((Collection<? extends Resource>)newValue);
				return;
			case McpPackage.SERVER_VERSION__RESOURCE_TEMPLATES:
				getResourceTemplates().clear();
				getResourceTemplates().addAll((Collection<? extends ResourceTemplate>)newValue);
				return;
			case McpPackage.SERVER_VERSION__PROMPTS:
				getPrompts().clear();
				getPrompts().addAll((Collection<? extends Prompt>)newValue);
				return;
			case McpPackage.SERVER_VERSION__LOGGING:
				setLogging((Boolean)newValue);
				return;
			case McpPackage.SERVER_VERSION__COMPLETIONS:
				setCompletions((Boolean)newValue);
				return;
			case McpPackage.SERVER_VERSION__EXTENSIONS:
				getExtensions().clear();
				getExtensions().addAll((Collection<? extends String>)newValue);
				return;
			case McpPackage.SERVER_VERSION__PACKAGES:
				getPackages().clear();
				getPackages().addAll((Collection<? extends org.nasdanika.models.mcp.Package>)newValue);
				return;
			case McpPackage.SERVER_VERSION__REMOTES:
				getRemotes().clear();
				getRemotes().addAll((Collection<? extends Remote>)newValue);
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
			case McpPackage.SERVER_VERSION__SERVER:
				setServer((Server)null);
				return;
			case McpPackage.SERVER_VERSION__VERSION:
				setVersion(VERSION_EDEFAULT);
				return;
			case McpPackage.SERVER_VERSION__PROTOCOL_VERSION:
				setProtocolVersion(PROTOCOL_VERSION_EDEFAULT);
				return;
			case McpPackage.SERVER_VERSION__TOOLS:
				getTools().clear();
				return;
			case McpPackage.SERVER_VERSION__RESOURCES:
				getResources().clear();
				return;
			case McpPackage.SERVER_VERSION__RESOURCE_TEMPLATES:
				getResourceTemplates().clear();
				return;
			case McpPackage.SERVER_VERSION__PROMPTS:
				getPrompts().clear();
				return;
			case McpPackage.SERVER_VERSION__LOGGING:
				setLogging(LOGGING_EDEFAULT);
				return;
			case McpPackage.SERVER_VERSION__COMPLETIONS:
				setCompletions(COMPLETIONS_EDEFAULT);
				return;
			case McpPackage.SERVER_VERSION__EXTENSIONS:
				getExtensions().clear();
				return;
			case McpPackage.SERVER_VERSION__PACKAGES:
				getPackages().clear();
				return;
			case McpPackage.SERVER_VERSION__REMOTES:
				getRemotes().clear();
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
			case McpPackage.SERVER_VERSION__SERVER:
				return basicGetServer() != null;
			case McpPackage.SERVER_VERSION__VERSION:
				return VERSION_EDEFAULT == null ? getVersion() != null : !VERSION_EDEFAULT.equals(getVersion());
			case McpPackage.SERVER_VERSION__PROTOCOL_VERSION:
				return PROTOCOL_VERSION_EDEFAULT == null ? getProtocolVersion() != null : !PROTOCOL_VERSION_EDEFAULT.equals(getProtocolVersion());
			case McpPackage.SERVER_VERSION__TOOLS:
				return !getTools().isEmpty();
			case McpPackage.SERVER_VERSION__RESOURCES:
				return !getResources().isEmpty();
			case McpPackage.SERVER_VERSION__RESOURCE_TEMPLATES:
				return !getResourceTemplates().isEmpty();
			case McpPackage.SERVER_VERSION__PROMPTS:
				return !getPrompts().isEmpty();
			case McpPackage.SERVER_VERSION__LOGGING:
				return isLogging() != LOGGING_EDEFAULT;
			case McpPackage.SERVER_VERSION__COMPLETIONS:
				return isCompletions() != COMPLETIONS_EDEFAULT;
			case McpPackage.SERVER_VERSION__EXTENSIONS:
				return !getExtensions().isEmpty();
			case McpPackage.SERVER_VERSION__PACKAGES:
				return !getPackages().isEmpty();
			case McpPackage.SERVER_VERSION__REMOTES:
				return !getRemotes().isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //ServerVersionImpl
