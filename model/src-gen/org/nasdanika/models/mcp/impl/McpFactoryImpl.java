/**
 */
package org.nasdanika.models.mcp.impl;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

import org.nasdanika.models.mcp.CapabilityBinding;
import org.nasdanika.models.mcp.Catalog;
import org.nasdanika.models.mcp.Client;
import org.nasdanika.models.mcp.Example;
import org.nasdanika.models.mcp.Host;
import org.nasdanika.models.mcp.JavaBinding;
import org.nasdanika.models.mcp.McpFactory;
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
import org.nasdanika.models.mcp.TransportType;
import org.nasdanika.models.mcp.Variable;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class McpFactoryImpl extends EFactoryImpl implements McpFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static McpFactory init() {
		try {
			McpFactory theMcpFactory = (McpFactory)EPackage.Registry.INSTANCE.getEFactory(McpPackage.eNS_URI);
			if (theMcpFactory != null) {
				return theMcpFactory;
			}
		}
		catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new McpFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public McpFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
			case McpPackage.CATALOG: return createCatalog();
			case McpPackage.SERVER: return createServer();
			case McpPackage.SERVER_VERSION: return createServerVersion();
			case McpPackage.PACKAGE: return createPackage();
			case McpPackage.REMOTE: return createRemote();
			case McpPackage.VARIABLE: return createVariable();
			case McpPackage.EXAMPLE: return createExample();
			case McpPackage.SCHEMA: return createSchema();
			case McpPackage.TOOL: return createTool();
			case McpPackage.RESOURCE: return createResource();
			case McpPackage.RESOURCE_TEMPLATE: return createResourceTemplate();
			case McpPackage.PROMPT: return createPrompt();
			case McpPackage.PROMPT_ARGUMENT: return createPromptArgument();
			case McpPackage.HOST: return createHost();
			case McpPackage.CLIENT: return createClient();
			case McpPackage.JAVA_BINDING: return createJavaBinding();
			case McpPackage.SCRIPT_BINDING: return createScriptBinding();
			case McpPackage.CAPABILITY_BINDING: return createCapabilityBinding();
			case McpPackage.PROXY_BINDING: return createProxyBinding();
			default:
				throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object createFromString(EDataType eDataType, String initialValue) {
		switch (eDataType.getClassifierID()) {
			case McpPackage.TRANSPORT_TYPE:
				return createTransportTypeFromString(eDataType, initialValue);
			default:
				throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String convertToString(EDataType eDataType, Object instanceValue) {
		switch (eDataType.getClassifierID()) {
			case McpPackage.TRANSPORT_TYPE:
				return convertTransportTypeToString(eDataType, instanceValue);
			default:
				throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Catalog createCatalog() {
		CatalogImpl catalog = new CatalogImpl();
		return catalog;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Server createServer() {
		ServerImpl server = new ServerImpl();
		return server;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ServerVersion createServerVersion() {
		ServerVersionImpl serverVersion = new ServerVersionImpl();
		return serverVersion;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public org.nasdanika.models.mcp.Package createPackage() {
		PackageImpl package_ = new PackageImpl();
		return package_;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Remote createRemote() {
		RemoteImpl remote = new RemoteImpl();
		return remote;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Variable createVariable() {
		VariableImpl variable = new VariableImpl();
		return variable;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Example createExample() {
		ExampleImpl example = new ExampleImpl();
		return example;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Schema createSchema() {
		SchemaImpl schema = new SchemaImpl();
		return schema;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Tool createTool() {
		ToolImpl tool = new ToolImpl();
		return tool;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Resource createResource() {
		ResourceImpl resource = new ResourceImpl();
		return resource;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceTemplate createResourceTemplate() {
		ResourceTemplateImpl resourceTemplate = new ResourceTemplateImpl();
		return resourceTemplate;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Prompt createPrompt() {
		PromptImpl prompt = new PromptImpl();
		return prompt;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PromptArgument createPromptArgument() {
		PromptArgumentImpl promptArgument = new PromptArgumentImpl();
		return promptArgument;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Host createHost() {
		HostImpl host = new HostImpl();
		return host;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Client createClient() {
		ClientImpl client = new ClientImpl();
		return client;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public JavaBinding createJavaBinding() {
		JavaBindingImpl javaBinding = new JavaBindingImpl();
		return javaBinding;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ScriptBinding createScriptBinding() {
		ScriptBindingImpl scriptBinding = new ScriptBindingImpl();
		return scriptBinding;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CapabilityBinding createCapabilityBinding() {
		CapabilityBindingImpl capabilityBinding = new CapabilityBindingImpl();
		return capabilityBinding;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ProxyBinding createProxyBinding() {
		ProxyBindingImpl proxyBinding = new ProxyBindingImpl();
		return proxyBinding;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public TransportType createTransportTypeFromString(EDataType eDataType, String initialValue) {
		TransportType result = TransportType.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertTransportTypeToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public McpPackage getMcpPackage() {
		return (McpPackage)getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static McpPackage getPackage() {
		return McpPackage.eINSTANCE;
	}

} //McpFactoryImpl
