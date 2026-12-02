// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class RegisterServersRequest extends TeaModel {
    /**
     * <p>Agent service port. Default is 9080.</p>
     * 
     * <strong>example:</strong>
     * <p>9080</p>
     */
    @NameInMap("AgentPort")
    public Integer agentPort;

    /**
     * <p>Server registration information</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;[{&quot;instanceId&quot;:&quot;i-uf60ngpe9sseu5gsgu45&quot;,&quot;privateIpAddress&quot;:&quot;192.168.1.198&quot;,&quot;osType&quot;:&quot;linux&quot;,&quot;osName&quot;:&quot;CentOS  7.8 64位&quot;,&quot;cpu&quot;:2,&quot;memory&quot;:4294967296,&quot;hostName&quot;:&quot;hdr-test&quot;}]&quot;</p>
     */
    @NameInMap("ServerInstancesInfo")
    public String serverInstancesInfo;

    /**
     * <p>Site pair ID</p>
     * 
     * <strong>example:</strong>
     * <p>s-000cm9ax8sgzwujrzdwt</p>
     */
    @NameInMap("SitePairId")
    public String sitePairId;

    public static RegisterServersRequest build(java.util.Map<String, ?> map) throws Exception {
        RegisterServersRequest self = new RegisterServersRequest();
        return TeaModel.build(map, self);
    }

    public RegisterServersRequest setAgentPort(Integer agentPort) {
        this.agentPort = agentPort;
        return this;
    }
    public Integer getAgentPort() {
        return this.agentPort;
    }

    public RegisterServersRequest setServerInstancesInfo(String serverInstancesInfo) {
        this.serverInstancesInfo = serverInstancesInfo;
        return this;
    }
    public String getServerInstancesInfo() {
        return this.serverInstancesInfo;
    }

    public RegisterServersRequest setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

}
