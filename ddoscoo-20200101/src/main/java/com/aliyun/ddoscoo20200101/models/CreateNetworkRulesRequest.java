// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ddoscoo20200101.models;

import com.aliyun.tea.*;

public class CreateNetworkRulesRequest extends TeaModel {
    /**
     * <p>The IP forwarding mode. Valid values:</p>
     * <ul>
     * <li><strong>v6tov4</strong>: forwards requests from IPv6 clients to IPv4 origin servers.</li>
     * <li><strong>fnat</strong>: forwards requests to origin servers that use the same IP version as the clients. Specifically, requests from IPv4 clients are forwarded to IPv4 origin servers, and requests from IPv6 clients are forwarded to IPv6 origin servers.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>fnat</p>
     */
    @NameInMap("IpMode")
    public String ipMode;

    /**
     * <p>The details of the port forwarding rules, expressed as a string in JSON format. The structure is as follows:</p>
     * <ul>
     * <li><strong>InstanceId</strong>: String type, required. The Anti-DDoS Pro or Anti-DDoS Premium instance ID.</li>
     * <li><strong>Protocol</strong>: String type, required. The forwarding protocol type. Valid values: <strong>tcp</strong> and <strong>udp</strong>.</li>
     * <li><strong>FrontendPort</strong>: Integer type, required. The redirection port.</li>
     * <li><strong>BackendPort</strong>: Integer type, required. The origin server port.</li>
     * <li><strong>RealServers</strong>: JSON array type, required. The IP addresses of the origin server. A maximum of 20 IP addresses are supported.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;InstanceId&quot;:&quot;ddoscoo-cn-mp91j1ao****&quot;,&quot;Protocol&quot;:&quot;tcp&quot;,&quot;FrontendPort&quot;:8080,&quot;BackendPort&quot;:8080,&quot;RealServers&quot;:[&quot;1.1.1.1&quot;,&quot;2.2.2.2&quot;]}]</p>
     */
    @NameInMap("NetworkRules")
    public String networkRules;

    public static CreateNetworkRulesRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateNetworkRulesRequest self = new CreateNetworkRulesRequest();
        return TeaModel.build(map, self);
    }

    public CreateNetworkRulesRequest setIpMode(String ipMode) {
        this.ipMode = ipMode;
        return this;
    }
    public String getIpMode() {
        return this.ipMode;
    }

    public CreateNetworkRulesRequest setNetworkRules(String networkRules) {
        this.networkRules = networkRules;
        return this;
    }
    public String getNetworkRules() {
        return this.networkRules;
    }

}
