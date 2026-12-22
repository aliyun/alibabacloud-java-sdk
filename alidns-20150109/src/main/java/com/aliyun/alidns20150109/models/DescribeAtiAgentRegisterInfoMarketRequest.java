// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribeAtiAgentRegisterInfoMarketRequest extends TeaModel {
    /**
     * <p>The domain name of the endpoint that the agent uses to provide external services.</p>
     * 
     * <strong>example:</strong>
     * <p>example.com</p>
     */
    @NameInMap("AgentHost")
    public String agentHost;

    /**
     * <p>The agent version.</p>
     * 
     * <strong>example:</strong>
     * <p>5.0.1</p>
     */
    @NameInMap("AgentVersion")
    public String agentVersion;

    /**
     * <p>Ensures the idempotence of the request. You can generate a value on your client to ensure that the value is unique across different requests. The ClientToken parameter supports only ASCII characters and can be up to 64 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJhbGciOiJIUzI1NiIsInR5cC.....</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The maximum number of entries to return for this request.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token used to start the next query.</p>
     * 
     * <strong>example:</strong>
     * <p>4698691</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The trust and authentication level of the agent. Valid values:</p>
     * <ul>
     * <li>BASIC: Basic authentication.</li>
     * <li>ENHANCED: Enhanced authentication.</li>
     * <li>HIGHEST: Highest authentication.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>BASIC</p>
     */
    @NameInMap("TrustLevel")
    public String trustLevel;

    public static DescribeAtiAgentRegisterInfoMarketRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeAtiAgentRegisterInfoMarketRequest self = new DescribeAtiAgentRegisterInfoMarketRequest();
        return TeaModel.build(map, self);
    }

    public DescribeAtiAgentRegisterInfoMarketRequest setAgentHost(String agentHost) {
        this.agentHost = agentHost;
        return this;
    }
    public String getAgentHost() {
        return this.agentHost;
    }

    public DescribeAtiAgentRegisterInfoMarketRequest setAgentVersion(String agentVersion) {
        this.agentVersion = agentVersion;
        return this;
    }
    public String getAgentVersion() {
        return this.agentVersion;
    }

    public DescribeAtiAgentRegisterInfoMarketRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public DescribeAtiAgentRegisterInfoMarketRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribeAtiAgentRegisterInfoMarketRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeAtiAgentRegisterInfoMarketRequest setTrustLevel(String trustLevel) {
        this.trustLevel = trustLevel;
        return this;
    }
    public String getTrustLevel() {
        return this.trustLevel;
    }

}
