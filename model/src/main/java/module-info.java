import org.nasdanika.capability.CapabilityFactory;
import org.nasdanika.models.mcp.capability.McpEPackageResourceSetCapabilityFactory;

module org.nasdanika.models.mcp {
	
	exports org.nasdanika.models.mcp;
	exports org.nasdanika.models.mcp.impl;
	exports org.nasdanika.models.mcp.util;
	
	requires transitive org.eclipse.emf.ecore;
	requires transitive org.eclipse.emf.common;
	requires transitive org.nasdanika.models.agent;
		
	provides CapabilityFactory with 
		McpEPackageResourceSetCapabilityFactory;
	
}