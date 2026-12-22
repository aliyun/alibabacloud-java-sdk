// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class CreateAtiAgentRegisterInfoShrinkRequest extends TeaModel {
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
    public String endpointsShrink;

    /**
     * <p>The ID of the real-name verified registrant. Obtain this ID by calling the real-name verification API operation or from the ATS console.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2072277378616354816</p>
     */
    @NameInMap("RegistrantId")
    public String registrantId;

    public static CreateAtiAgentRegisterInfoShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAtiAgentRegisterInfoShrinkRequest self = new CreateAtiAgentRegisterInfoShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateAtiAgentRegisterInfoShrinkRequest setAgentDescription(String agentDescription) {
        this.agentDescription = agentDescription;
        return this;
    }
    public String getAgentDescription() {
        return this.agentDescription;
    }

    public CreateAtiAgentRegisterInfoShrinkRequest setAgentDisplayName(String agentDisplayName) {
        this.agentDisplayName = agentDisplayName;
        return this;
    }
    public String getAgentDisplayName() {
        return this.agentDisplayName;
    }

    public CreateAtiAgentRegisterInfoShrinkRequest setAgentHost(String agentHost) {
        this.agentHost = agentHost;
        return this;
    }
    public String getAgentHost() {
        return this.agentHost;
    }

    public CreateAtiAgentRegisterInfoShrinkRequest setAgentSubHost(String agentSubHost) {
        this.agentSubHost = agentSubHost;
        return this;
    }
    public String getAgentSubHost() {
        return this.agentSubHost;
    }

    public CreateAtiAgentRegisterInfoShrinkRequest setAgentVersion(String agentVersion) {
        this.agentVersion = agentVersion;
        return this;
    }
    public String getAgentVersion() {
        return this.agentVersion;
    }

    public CreateAtiAgentRegisterInfoShrinkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateAtiAgentRegisterInfoShrinkRequest setDomainMode(String domainMode) {
        this.domainMode = domainMode;
        return this;
    }
    public String getDomainMode() {
        return this.domainMode;
    }

    public CreateAtiAgentRegisterInfoShrinkRequest setEndpointsShrink(String endpointsShrink) {
        this.endpointsShrink = endpointsShrink;
        return this;
    }
    public String getEndpointsShrink() {
        return this.endpointsShrink;
    }

    public CreateAtiAgentRegisterInfoShrinkRequest setRegistrantId(String registrantId) {
        this.registrantId = registrantId;
        return this;
    }
    public String getRegistrantId() {
        return this.registrantId;
    }

}
