/**
 */
package org.nasdanika.models.mcp.util;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.Switch;

import org.nasdanika.models.iam.AccessControlled;

import org.nasdanika.models.lifecycle.Staged;

import org.nasdanika.models.mcp.Binding;
import org.nasdanika.models.mcp.Capability;
import org.nasdanika.models.mcp.CapabilityBinding;
import org.nasdanika.models.mcp.Catalog;
import org.nasdanika.models.mcp.Client;
import org.nasdanika.models.mcp.Example;
import org.nasdanika.models.mcp.Host;
import org.nasdanika.models.mcp.JavaBinding;
import org.nasdanika.models.mcp.McpPackage;
import org.nasdanika.models.mcp.Prompt;
import org.nasdanika.models.mcp.PromptArgument;
import org.nasdanika.models.mcp.ProxyBinding;
import org.nasdanika.models.mcp.Remote;
import org.nasdanika.models.mcp.Resource;
import org.nasdanika.models.mcp.ResourceTemplate;
import org.nasdanika.models.mcp.Schema;
import org.nasdanika.models.mcp.ScriptBinding;
import org.nasdanika.models.mcp.Server;
import org.nasdanika.models.mcp.ServerVersion;
import org.nasdanika.models.mcp.Tool;
import org.nasdanika.models.mcp.Variable;

import org.nasdanika.models.nxcore.Documented;
import org.nasdanika.models.nxcore.Marked;
import org.nasdanika.models.nxcore.ModelElement;
import org.nasdanika.models.nxcore.NamedElement;
import org.nasdanika.models.nxcore.Referrable;
import org.nasdanika.models.nxcore.StringIdentity;

import org.nasdanika.models.role.Undergoer;

import org.nasdanika.models.seal.SealedElement;

/**
 * <!-- begin-user-doc -->
 * The <b>Switch</b> for the model's inheritance hierarchy.
 * It supports the call {@link #doSwitch(EObject) doSwitch(object)}
 * to invoke the <code>caseXXX</code> method for each class of the model,
 * starting with the actual class of the object
 * and proceeding up the inheritance hierarchy
 * until a non-null result is returned,
 * which is the result of the switch.
 * <!-- end-user-doc -->
 * @see org.nasdanika.models.mcp.McpPackage
 * @generated
 */
public class McpSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static McpPackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public McpSwitch() {
		if (modelPackage == null) {
			modelPackage = McpPackage.eINSTANCE;
		}
	}

	/**
	 * Checks whether this is a switch for the given package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param ePackage the package in question.
	 * @return whether this is a switch for the given package.
	 * @generated
	 */
	@Override
	protected boolean isSwitchFor(EPackage ePackage) {
		return ePackage == modelPackage;
	}

	/**
	 * Calls <code>caseXXX</code> for each class of the model until one returns a non null result; it yields that result.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the first non-null result returned by a <code>caseXXX</code> call.
	 * @generated
	 */
	@Override
	protected T doSwitch(int classifierID, EObject theEObject) {
		switch (classifierID) {
			case McpPackage.CATALOG: {
				Catalog catalog = (Catalog)theEObject;
				T result = caseCatalog(catalog);
				if (result == null) result = caseNamedElement(catalog);
				if (result == null) result = caseStaged(catalog);
				if (result == null) result = caseUndergoer(catalog);
				if (result == null) result = caseModelElement(catalog);
				if (result == null) result = caseSealedElement(catalog);
				if (result == null) result = caseStringIdentity(catalog);
				if (result == null) result = caseDocumented(catalog);
				if (result == null) result = caseMarked(catalog);
				if (result == null) result = caseAccessControlled(catalog);
				if (result == null) result = caseReferrable(catalog);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case McpPackage.SERVER: {
				Server server = (Server)theEObject;
				T result = caseServer(server);
				if (result == null) result = caseNamedElement(server);
				if (result == null) result = caseModelElement(server);
				if (result == null) result = caseStringIdentity(server);
				if (result == null) result = caseDocumented(server);
				if (result == null) result = caseMarked(server);
				if (result == null) result = caseReferrable(server);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case McpPackage.SERVER_VERSION: {
				ServerVersion serverVersion = (ServerVersion)theEObject;
				T result = caseServerVersion(serverVersion);
				if (result == null) result = caseNamedElement(serverVersion);
				if (result == null) result = caseModelElement(serverVersion);
				if (result == null) result = caseStringIdentity(serverVersion);
				if (result == null) result = caseDocumented(serverVersion);
				if (result == null) result = caseMarked(serverVersion);
				if (result == null) result = caseReferrable(serverVersion);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case McpPackage.PACKAGE: {
				org.nasdanika.models.mcp.Package package_ = (org.nasdanika.models.mcp.Package)theEObject;
				T result = casePackage(package_);
				if (result == null) result = caseNamedElement(package_);
				if (result == null) result = caseModelElement(package_);
				if (result == null) result = caseStringIdentity(package_);
				if (result == null) result = caseDocumented(package_);
				if (result == null) result = caseMarked(package_);
				if (result == null) result = caseReferrable(package_);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case McpPackage.REMOTE: {
				Remote remote = (Remote)theEObject;
				T result = caseRemote(remote);
				if (result == null) result = caseNamedElement(remote);
				if (result == null) result = caseModelElement(remote);
				if (result == null) result = caseStringIdentity(remote);
				if (result == null) result = caseDocumented(remote);
				if (result == null) result = caseMarked(remote);
				if (result == null) result = caseReferrable(remote);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case McpPackage.VARIABLE: {
				Variable variable = (Variable)theEObject;
				T result = caseVariable(variable);
				if (result == null) result = caseNamedElement(variable);
				if (result == null) result = caseModelElement(variable);
				if (result == null) result = caseStringIdentity(variable);
				if (result == null) result = caseDocumented(variable);
				if (result == null) result = caseMarked(variable);
				if (result == null) result = caseReferrable(variable);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case McpPackage.CAPABILITY: {
				Capability capability = (Capability)theEObject;
				T result = caseCapability(capability);
				if (result == null) result = caseNamedElement(capability);
				if (result == null) result = caseModelElement(capability);
				if (result == null) result = caseStringIdentity(capability);
				if (result == null) result = caseDocumented(capability);
				if (result == null) result = caseMarked(capability);
				if (result == null) result = caseReferrable(capability);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case McpPackage.EXAMPLE: {
				Example example = (Example)theEObject;
				T result = caseExample(example);
				if (result == null) result = caseNamedElement(example);
				if (result == null) result = caseModelElement(example);
				if (result == null) result = caseStringIdentity(example);
				if (result == null) result = caseDocumented(example);
				if (result == null) result = caseMarked(example);
				if (result == null) result = caseReferrable(example);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case McpPackage.SCHEMA: {
				Schema schema = (Schema)theEObject;
				T result = caseSchema(schema);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case McpPackage.TOOL: {
				Tool tool = (Tool)theEObject;
				T result = caseTool(tool);
				if (result == null) result = caseCapability(tool);
				if (result == null) result = caseNamedElement(tool);
				if (result == null) result = caseModelElement(tool);
				if (result == null) result = caseStringIdentity(tool);
				if (result == null) result = caseDocumented(tool);
				if (result == null) result = caseMarked(tool);
				if (result == null) result = caseReferrable(tool);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case McpPackage.RESOURCE: {
				Resource resource = (Resource)theEObject;
				T result = caseResource(resource);
				if (result == null) result = caseCapability(resource);
				if (result == null) result = caseNamedElement(resource);
				if (result == null) result = caseModelElement(resource);
				if (result == null) result = caseStringIdentity(resource);
				if (result == null) result = caseDocumented(resource);
				if (result == null) result = caseMarked(resource);
				if (result == null) result = caseReferrable(resource);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case McpPackage.RESOURCE_TEMPLATE: {
				ResourceTemplate resourceTemplate = (ResourceTemplate)theEObject;
				T result = caseResourceTemplate(resourceTemplate);
				if (result == null) result = caseCapability(resourceTemplate);
				if (result == null) result = caseNamedElement(resourceTemplate);
				if (result == null) result = caseModelElement(resourceTemplate);
				if (result == null) result = caseStringIdentity(resourceTemplate);
				if (result == null) result = caseDocumented(resourceTemplate);
				if (result == null) result = caseMarked(resourceTemplate);
				if (result == null) result = caseReferrable(resourceTemplate);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case McpPackage.PROMPT: {
				Prompt prompt = (Prompt)theEObject;
				T result = casePrompt(prompt);
				if (result == null) result = caseCapability(prompt);
				if (result == null) result = caseNamedElement(prompt);
				if (result == null) result = caseModelElement(prompt);
				if (result == null) result = caseStringIdentity(prompt);
				if (result == null) result = caseDocumented(prompt);
				if (result == null) result = caseMarked(prompt);
				if (result == null) result = caseReferrable(prompt);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case McpPackage.PROMPT_ARGUMENT: {
				PromptArgument promptArgument = (PromptArgument)theEObject;
				T result = casePromptArgument(promptArgument);
				if (result == null) result = caseNamedElement(promptArgument);
				if (result == null) result = caseModelElement(promptArgument);
				if (result == null) result = caseStringIdentity(promptArgument);
				if (result == null) result = caseDocumented(promptArgument);
				if (result == null) result = caseMarked(promptArgument);
				if (result == null) result = caseReferrable(promptArgument);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case McpPackage.HOST: {
				Host host = (Host)theEObject;
				T result = caseHost(host);
				if (result == null) result = caseNamedElement(host);
				if (result == null) result = caseModelElement(host);
				if (result == null) result = caseStringIdentity(host);
				if (result == null) result = caseDocumented(host);
				if (result == null) result = caseMarked(host);
				if (result == null) result = caseReferrable(host);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case McpPackage.CLIENT: {
				Client client = (Client)theEObject;
				T result = caseClient(client);
				if (result == null) result = caseNamedElement(client);
				if (result == null) result = caseModelElement(client);
				if (result == null) result = caseStringIdentity(client);
				if (result == null) result = caseDocumented(client);
				if (result == null) result = caseMarked(client);
				if (result == null) result = caseReferrable(client);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case McpPackage.BINDING: {
				Binding binding = (Binding)theEObject;
				T result = caseBinding(binding);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case McpPackage.JAVA_BINDING: {
				JavaBinding javaBinding = (JavaBinding)theEObject;
				T result = caseJavaBinding(javaBinding);
				if (result == null) result = caseBinding(javaBinding);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case McpPackage.SCRIPT_BINDING: {
				ScriptBinding scriptBinding = (ScriptBinding)theEObject;
				T result = caseScriptBinding(scriptBinding);
				if (result == null) result = caseBinding(scriptBinding);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case McpPackage.CAPABILITY_BINDING: {
				CapabilityBinding capabilityBinding = (CapabilityBinding)theEObject;
				T result = caseCapabilityBinding(capabilityBinding);
				if (result == null) result = caseBinding(capabilityBinding);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case McpPackage.PROXY_BINDING: {
				ProxyBinding proxyBinding = (ProxyBinding)theEObject;
				T result = caseProxyBinding(proxyBinding);
				if (result == null) result = caseBinding(proxyBinding);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			default: return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Catalog</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Catalog</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCatalog(Catalog object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Server</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Server</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseServer(Server object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Server Version</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Server Version</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseServerVersion(ServerVersion object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Package</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Package</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePackage(org.nasdanika.models.mcp.Package object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Remote</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Remote</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRemote(Remote object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Variable</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Variable</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseVariable(Variable object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Capability</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Capability</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCapability(Capability object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Example</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Example</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseExample(Example object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Schema</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Schema</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSchema(Schema object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Tool</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Tool</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTool(Tool object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Resource</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Resource</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseResource(Resource object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Resource Template</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Resource Template</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseResourceTemplate(ResourceTemplate object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Prompt</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Prompt</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePrompt(Prompt object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Prompt Argument</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Prompt Argument</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePromptArgument(PromptArgument object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Host</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Host</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseHost(Host object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Client</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Client</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseClient(Client object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Binding</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Binding</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBinding(Binding object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Java Binding</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Java Binding</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseJavaBinding(JavaBinding object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Script Binding</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Script Binding</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseScriptBinding(ScriptBinding object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Capability Binding</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Capability Binding</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCapabilityBinding(CapabilityBinding object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Proxy Binding</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Proxy Binding</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseProxyBinding(ProxyBinding object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Referrable</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Referrable</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseReferrable(Referrable object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>String Identity</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>String Identity</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseStringIdentity(StringIdentity object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Documented</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Documented</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDocumented(Documented object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Marked</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Marked</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMarked(Marked object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Model Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Model Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseModelElement(ModelElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Named Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Named Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNamedElement(NamedElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Access Controlled</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Access Controlled</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAccessControlled(AccessControlled object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Sealed Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Sealed Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSealedElement(SealedElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Staged</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Staged</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseStaged(Staged object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Undergoer</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Undergoer</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseUndergoer(Undergoer object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch, but this is the last case anyway.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject)
	 * @generated
	 */
	@Override
	public T defaultCase(EObject object) {
		return null;
	}

} //McpSwitch
