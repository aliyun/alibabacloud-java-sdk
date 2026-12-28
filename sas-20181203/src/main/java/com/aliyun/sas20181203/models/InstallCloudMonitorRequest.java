// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class InstallCloudMonitorRequest extends TeaModel {
    /**
     * <p>The AccessKey required to install the CloudMonitor agent. You can call the <a href="https://help.aliyun.com/document_detail/114948.html">DescribeMonitoringAgentAccessKey</a> operation to obtain this parameter.</p>
     * <blockquote>
     * <p>This parameter is required only when you install the CloudMonitor agent on a non-Alibaba Cloud server.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>usY*****R_U</p>
     */
    @NameInMap("AgentAccessKey")
    public String agentAccessKey;

    /**
     * <p>The AccessKey secret required to install the CloudMonitor agent. You can call the <a href="https://help.aliyun.com/document_detail/114948.html">DescribeMonitoringAgentAccessKey</a> operation to obtain this parameter.</p>
     * <blockquote>
     * <p>This parameter is required only when you install the CloudMonitor agent on a non-Alibaba Cloud server.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>UCxF2R1sIO90XlU9****</p>
     */
    @NameInMap("AgentSecretKey")
    public String agentSecretKey;

    /**
     * <p>The version of the CloudMonitor agent to be installed. You can obtain the latest CloudMonitor agent version from <a href="https://help.aliyun.com/document_detail/183431.html">Agent overview</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>3.5.6</p>
     */
    @NameInMap("ArgusVersion")
    public String argusVersion;

    /**
     * <p>The list of instance IDs of the servers on which you want to install the CloudMonitor agent. Separate multiple IDs with commas (,).</p>
     */
    @NameInMap("InstanceIdList")
    public java.util.List<String> instanceIdList;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The list of UUIDs of the servers on which you want to install the CloudMonitor agent. Separate multiple UUIDs with commas (,).</p>
     */
    @NameInMap("UuidList")
    public java.util.List<String> uuidList;

    public static InstallCloudMonitorRequest build(java.util.Map<String, ?> map) throws Exception {
        InstallCloudMonitorRequest self = new InstallCloudMonitorRequest();
        return TeaModel.build(map, self);
    }

    public InstallCloudMonitorRequest setAgentAccessKey(String agentAccessKey) {
        this.agentAccessKey = agentAccessKey;
        return this;
    }
    public String getAgentAccessKey() {
        return this.agentAccessKey;
    }

    public InstallCloudMonitorRequest setAgentSecretKey(String agentSecretKey) {
        this.agentSecretKey = agentSecretKey;
        return this;
    }
    public String getAgentSecretKey() {
        return this.agentSecretKey;
    }

    public InstallCloudMonitorRequest setArgusVersion(String argusVersion) {
        this.argusVersion = argusVersion;
        return this;
    }
    public String getArgusVersion() {
        return this.argusVersion;
    }

    public InstallCloudMonitorRequest setInstanceIdList(java.util.List<String> instanceIdList) {
        this.instanceIdList = instanceIdList;
        return this;
    }
    public java.util.List<String> getInstanceIdList() {
        return this.instanceIdList;
    }

    public InstallCloudMonitorRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public InstallCloudMonitorRequest setUuidList(java.util.List<String> uuidList) {
        this.uuidList = uuidList;
        return this;
    }
    public java.util.List<String> getUuidList() {
        return this.uuidList;
    }

}
