// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class CreateAtiAgentRegisterInfoRequest extends TeaModel {
    /**
     * <p>The description of the agent capabilities.</p>
     * 
     * <strong>example:</strong>
     * <p>Payment service</p>
     */
    @NameInMap("AgentDescription")
    public String agentDescription;

    /**
     * <p>The display name of the agent.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TestAgent</p>
     */
    @NameInMap("AgentDisplayName")
    public String agentDisplayName;

    /**
     * <p>The domain name of the endpoint that the agent uses to provide external services.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example.com</p>
     */
    @NameInMap("AgentHost")
    public String agentHost;

    /**
     * <p>The subdomain of the agent endpoint. This is required only in shared domain name mode and is used to uniquely identify the agent under the shared parent domain name.</p>
     * 
     * <strong>example:</strong>
     * <p>agent.example.com</p>
     */
    @NameInMap("AgentSubHost")
    public String agentSubHost;

    /**
     * <p>The version of the agent.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1.0.1</p>
     */
    @NameInMap("AgentVersion")
    public String agentVersion;

    /**
     * <p>Ensures idempotency. The same value takes effect only once within 3 minutes.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJhbGciOiJIUzI1NiIsInR5cC.....</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The domain name mode of the agent, which is used to determine the relationship between the access hostname and the identity hostname. In independent domain name mode, the two are the same. In shared domain name mode, an additional subdomain must be used as the identity hostname.</p>
     * 
     * <strong>example:</strong>
     * <p>INDEPENDENT</p>
     */
    @NameInMap("DomainMode")
    public String domainMode;

    /**
     * <p>The endpoint information of the agent.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;AgentUrl&quot;:&quot;<a href="https://www.example.com/mcp%22,%22Protocol%22:%22A2A%22,%22Transports%22:%5B%22STREAMABLE-HTTP%22%5D%7D%5D">https://www.example.com/mcp&quot;,&quot;Protocol&quot;:&quot;A2A&quot;,&quot;Transports&quot;:[&quot;STREAMABLE-HTTP&quot;]}]</a></p>
     */
    @NameInMap("Endpoints")
    public java.util.List<CreateAtiAgentRegisterInfoRequestEndpoints> endpoints;

    /**
     * <p>The ID of the real-name verified registrant. Obtain this ID by calling the real-name verification API operation or from the ATS console.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2072277378616354816</p>
     */
    @NameInMap("RegistrantId")
    public String registrantId;

    public static CreateAtiAgentRegisterInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAtiAgentRegisterInfoRequest self = new CreateAtiAgentRegisterInfoRequest();
        return TeaModel.build(map, self);
    }

    public CreateAtiAgentRegisterInfoRequest setAgentDescription(String agentDescription) {
        this.agentDescription = agentDescription;
        return this;
    }
    public String getAgentDescription() {
        return this.agentDescription;
    }

    public CreateAtiAgentRegisterInfoRequest setAgentDisplayName(String agentDisplayName) {
        this.agentDisplayName = agentDisplayName;
        return this;
    }
    public String getAgentDisplayName() {
        return this.agentDisplayName;
    }

    public CreateAtiAgentRegisterInfoRequest setAgentHost(String agentHost) {
        this.agentHost = agentHost;
        return this;
    }
    public String getAgentHost() {
        return this.agentHost;
    }

    public CreateAtiAgentRegisterInfoRequest setAgentSubHost(String agentSubHost) {
        this.agentSubHost = agentSubHost;
        return this;
    }
    public String getAgentSubHost() {
        return this.agentSubHost;
    }

    public CreateAtiAgentRegisterInfoRequest setAgentVersion(String agentVersion) {
        this.agentVersion = agentVersion;
        return this;
    }
    public String getAgentVersion() {
        return this.agentVersion;
    }

    public CreateAtiAgentRegisterInfoRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateAtiAgentRegisterInfoRequest setDomainMode(String domainMode) {
        this.domainMode = domainMode;
        return this;
    }
    public String getDomainMode() {
        return this.domainMode;
    }

    public CreateAtiAgentRegisterInfoRequest setEndpoints(java.util.List<CreateAtiAgentRegisterInfoRequestEndpoints> endpoints) {
        this.endpoints = endpoints;
        return this;
    }
    public java.util.List<CreateAtiAgentRegisterInfoRequestEndpoints> getEndpoints() {
        return this.endpoints;
    }

    public CreateAtiAgentRegisterInfoRequest setRegistrantId(String registrantId) {
        this.registrantId = registrantId;
        return this;
    }
    public String getRegistrantId() {
        return this.registrantId;
    }

    public static class CreateAtiAgentRegisterInfoRequestEndpoints extends TeaModel {
        /**
         * <p>The actual service address of the agent endpoint, which is the HTTPS entry point for the online agent. This field is required and can be up to 500 characters in length.</p>
         * <ul>
         * <li>Example: <a href="https://my-agent.example.com/mcp">https://my-agent.example.com/mcp</a></li>
         * </ul>
         * <p>Purpose: After a caller discovers the agent through DNS, the caller can use this URL to initiate a connection directly. This is the actual online address of the agent.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://www.example.com/mcp">https://www.example.com/mcp</a></p>
         */
        @NameInMap("AgentUrl")
        public String agentUrl;

        /**
         * <p>An optional URL that points to the metadata description file of the agent, which is typically in JSON format. Purpose: This URL allows other agents or clients to automatically discover the capability descriptions of the agent before connecting, including:</p>
         * <ul>
         * <li>Features supported by the agent</li>
         * <li>Input/output formats</li>
         * <li>Version information</li>
         * <li>Other capability declarations</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>// <a href="https://my-agent.example.com/.well-known/agent.json">https://my-agent.example.com/.well-known/agent.json</a>
         * {
         *   &quot;name&quot;: &quot;Smart Customer Service Assistant&quot;,
         *   &quot;version&quot;: &quot;1.2.0&quot;,
         *   &quot;protocol&quot;: &quot;MCP&quot;,
         *   &quot;description&quot;: &quot;An intelligent customer service agent that provides product consultation, order inquiry, and after-sales services.&quot;,
         *   &quot;capabilities&quot;: {
         *     &quot;tools&quot;: [
         *       { &quot;name&quot;: &quot;order_query&quot;, &quot;description&quot;: &quot;Query order status&quot; },
         *       { &quot;name&quot;: &quot;product_search&quot;, &quot;description&quot;: &quot;Search product information&quot; },
         *       { &quot;name&quot;: &quot;refund_request&quot;, &quot;description&quot;: &quot;Initiate a refund request&quot; }
         *     ],
         *     &quot;resources&quot;: [
         *       { &quot;uri&quot;: &quot;faq://knowledge-base&quot;, &quot;description&quot;: &quot;FAQ knowledge base&quot; }
         *     ]
         *   },
         *   &quot;endpoint&quot;: {
         *     &quot;url&quot;: &quot;<a href="https://my-agent.example.com/mcp">https://my-agent.example.com/mcp</a>&quot;,
         *     &quot;transport&quot;: [&quot;STREAMABLE-HTTP&quot;, &quot;SSE&quot;]
         *   },
         *   &quot;policy&quot;: {
         *     &quot;authentication&quot;: &quot;mTLS&quot;,
         *     &quot;rateLimit&quot;: &quot;100/min&quot;
         *   }
         * }</p>
         */
        @NameInMap("MetadataUrl")
        public String metadataUrl;

        /**
         * <p>Specifies the communication protocol standard that the agent endpoint follows, which determines how callers interact with the agent:
         * Protocol | Description</p>
         * <ul>
         * <li>MCP: Model Context Protocol, an agent tool calling protocol introduced by Anthropic.</li>
         * <li>A2A: Agent-to-Agent Protocol, a cross-agent communication protocol introduced by Google.</li>
         * <li>OpenAPI: Standard RESTful API specification (Swagger/OpenAPI).</li>
         * </ul>
         * <p>Purpose: Other agents or clients use this protocol identifier to determine how to communicate with the agent. For example, the MCP protocol uses the MCP SDK, A2A uses the A2A SDK, and OpenAPI uses standard HTTP requests.</p>
         * 
         * <strong>example:</strong>
         * <p>A2A</p>
         */
        @NameInMap("Protocol")
        public String protocol;

        /**
         * <p>The transport method.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;STREAMABLE-HTTP&quot;]</p>
         */
        @NameInMap("Transports")
        public java.util.List<String> transports;

        public static CreateAtiAgentRegisterInfoRequestEndpoints build(java.util.Map<String, ?> map) throws Exception {
            CreateAtiAgentRegisterInfoRequestEndpoints self = new CreateAtiAgentRegisterInfoRequestEndpoints();
            return TeaModel.build(map, self);
        }

        public CreateAtiAgentRegisterInfoRequestEndpoints setAgentUrl(String agentUrl) {
            this.agentUrl = agentUrl;
            return this;
        }
        public String getAgentUrl() {
            return this.agentUrl;
        }

        public CreateAtiAgentRegisterInfoRequestEndpoints setMetadataUrl(String metadataUrl) {
            this.metadataUrl = metadataUrl;
            return this;
        }
        public String getMetadataUrl() {
            return this.metadataUrl;
        }

        public CreateAtiAgentRegisterInfoRequestEndpoints setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

        public CreateAtiAgentRegisterInfoRequestEndpoints setTransports(java.util.List<String> transports) {
            this.transports = transports;
            return this;
        }
        public java.util.List<String> getTransports() {
            return this.transports;
        }

    }

}
