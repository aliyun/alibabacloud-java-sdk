// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class ForcedFailoverRequest extends TeaModel {
    /**
     * <p>The ID of the elastic network interface (ENI) that is attached to the instance for failover.</p>
     * 
     * <strong>example:</strong>
     * <p>eip-bp1x7nua6eab8m4vsis9k</p>
     */
    @NameInMap("EipAddressId")
    public String eipAddressId;

    /**
     * <p>The number of vCPUs for the failover instance.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("RecoveryCpu")
    public Integer recoveryCpu;

    /**
     * <p>The performance level (PL) of the ESSD. The supported PL is determined by the minimum cloud disk size.</p>
     * 
     * <strong>example:</strong>
     * <p>PL2</p>
     */
    @NameInMap("RecoveryEssdPerformanceLevel")
    public String recoveryEssdPerformanceLevel;

    /**
     * <p>The name of the failover instance.</p>
     * 
     * <strong>example:</strong>
     * <p>HDR_Recovery-sr-000bzkmmlwghq3soqry2</p>
     */
    @NameInMap("RecoveryInstanceName")
    public String recoveryInstanceName;

    /**
     * <p>The instance type of the failover instance.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs.r5.3xlarge</p>
     */
    @NameInMap("RecoveryInstanceType")
    public String recoveryInstanceType;

    /**
     * <p>The IP address that is manually specified for the failover instance.</p>
     * 
     * <strong>example:</strong>
     * <p>192.168.2.2</p>
     */
    @NameInMap("RecoveryIpAddress")
    public String recoveryIpAddress;

    /**
     * <p>The memory size of the failover instance.</p>
     * 
     * <strong>example:</strong>
     * <p>4294967296</p>
     */
    @NameInMap("RecoveryMemory")
    public Long recoveryMemory;

    /**
     * <p>The ID of the vSwitch where the failover instance is located.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1fh05y7ybq9kep6rtwu</p>
     */
    @NameInMap("RecoveryNetwork")
    public String recoveryNetwork;

    /**
     * <p>The recovery point ID.</p>
     * 
     * <strong>example:</strong>
     * <p>rp-000184qxs690bth6jyqn</p>
     */
    @NameInMap("RecoveryPointId")
    public String recoveryPointId;

    /**
     * <p>The time of the recovery point.</p>
     * 
     * <strong>example:</strong>
     * <p>1636526948</p>
     */
    @NameInMap("RecoveryPointTime")
    public Long recoveryPointTime;

    /**
     * <p>The content of the script to execute after the failover instance starts.</p>
     * 
     * <strong>example:</strong>
     * <p>echo &quot;127.0.0.1 kubernetes.docker.internal&quot; &gt;&gt; /etc/hosts</p>
     */
    @NameInMap("RecoveryPostScriptContent")
    public String recoveryPostScriptContent;

    /**
     * <p>The type of the script to execute after the failover instance starts.</p>
     * 
     * <strong>example:</strong>
     * <p>SHELL</p>
     */
    @NameInMap("RecoveryPostScriptType")
    public String recoveryPostScriptType;

    /**
     * <p>Indicates whether the failover instance retains the IP address of the source server.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RecoveryReserveIp")
    public Boolean recoveryReserveIp;

    /**
     * <p>Indicates whether the failover instance uses Dynamic Host Configuration Protocol (DHCP) to assign an IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RecoveryUseDhcp")
    public Boolean recoveryUseDhcp;

    /**
     * <p>Indicates whether the cloud disks of the failover instance are Enhanced SSDs (ESSDs).</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RecoveryUseEssd")
    public Boolean recoveryUseEssd;

    /**
     * <p>Indicates whether the cloud disks of the failover instance are solid-state drives (SSDs).</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RecoveryUseSsd")
    public Boolean recoveryUseSsd;

    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>The ID of the protected server.</p>
     * 
     * <strong>example:</strong>
     * <p>sr-000ih1rl47q6hksc910d</p>
     */
    @NameInMap("ServerId")
    public String serverId;

    public static ForcedFailoverRequest build(java.util.Map<String, ?> map) throws Exception {
        ForcedFailoverRequest self = new ForcedFailoverRequest();
        return TeaModel.build(map, self);
    }

    public ForcedFailoverRequest setEipAddressId(String eipAddressId) {
        this.eipAddressId = eipAddressId;
        return this;
    }
    public String getEipAddressId() {
        return this.eipAddressId;
    }

    public ForcedFailoverRequest setRecoveryCpu(Integer recoveryCpu) {
        this.recoveryCpu = recoveryCpu;
        return this;
    }
    public Integer getRecoveryCpu() {
        return this.recoveryCpu;
    }

    public ForcedFailoverRequest setRecoveryEssdPerformanceLevel(String recoveryEssdPerformanceLevel) {
        this.recoveryEssdPerformanceLevel = recoveryEssdPerformanceLevel;
        return this;
    }
    public String getRecoveryEssdPerformanceLevel() {
        return this.recoveryEssdPerformanceLevel;
    }

    public ForcedFailoverRequest setRecoveryInstanceName(String recoveryInstanceName) {
        this.recoveryInstanceName = recoveryInstanceName;
        return this;
    }
    public String getRecoveryInstanceName() {
        return this.recoveryInstanceName;
    }

    public ForcedFailoverRequest setRecoveryInstanceType(String recoveryInstanceType) {
        this.recoveryInstanceType = recoveryInstanceType;
        return this;
    }
    public String getRecoveryInstanceType() {
        return this.recoveryInstanceType;
    }

    public ForcedFailoverRequest setRecoveryIpAddress(String recoveryIpAddress) {
        this.recoveryIpAddress = recoveryIpAddress;
        return this;
    }
    public String getRecoveryIpAddress() {
        return this.recoveryIpAddress;
    }

    public ForcedFailoverRequest setRecoveryMemory(Long recoveryMemory) {
        this.recoveryMemory = recoveryMemory;
        return this;
    }
    public Long getRecoveryMemory() {
        return this.recoveryMemory;
    }

    public ForcedFailoverRequest setRecoveryNetwork(String recoveryNetwork) {
        this.recoveryNetwork = recoveryNetwork;
        return this;
    }
    public String getRecoveryNetwork() {
        return this.recoveryNetwork;
    }

    public ForcedFailoverRequest setRecoveryPointId(String recoveryPointId) {
        this.recoveryPointId = recoveryPointId;
        return this;
    }
    public String getRecoveryPointId() {
        return this.recoveryPointId;
    }

    public ForcedFailoverRequest setRecoveryPointTime(Long recoveryPointTime) {
        this.recoveryPointTime = recoveryPointTime;
        return this;
    }
    public Long getRecoveryPointTime() {
        return this.recoveryPointTime;
    }

    public ForcedFailoverRequest setRecoveryPostScriptContent(String recoveryPostScriptContent) {
        this.recoveryPostScriptContent = recoveryPostScriptContent;
        return this;
    }
    public String getRecoveryPostScriptContent() {
        return this.recoveryPostScriptContent;
    }

    public ForcedFailoverRequest setRecoveryPostScriptType(String recoveryPostScriptType) {
        this.recoveryPostScriptType = recoveryPostScriptType;
        return this;
    }
    public String getRecoveryPostScriptType() {
        return this.recoveryPostScriptType;
    }

    public ForcedFailoverRequest setRecoveryReserveIp(Boolean recoveryReserveIp) {
        this.recoveryReserveIp = recoveryReserveIp;
        return this;
    }
    public Boolean getRecoveryReserveIp() {
        return this.recoveryReserveIp;
    }

    public ForcedFailoverRequest setRecoveryUseDhcp(Boolean recoveryUseDhcp) {
        this.recoveryUseDhcp = recoveryUseDhcp;
        return this;
    }
    public Boolean getRecoveryUseDhcp() {
        return this.recoveryUseDhcp;
    }

    public ForcedFailoverRequest setRecoveryUseEssd(Boolean recoveryUseEssd) {
        this.recoveryUseEssd = recoveryUseEssd;
        return this;
    }
    public Boolean getRecoveryUseEssd() {
        return this.recoveryUseEssd;
    }

    public ForcedFailoverRequest setRecoveryUseSsd(Boolean recoveryUseSsd) {
        this.recoveryUseSsd = recoveryUseSsd;
        return this;
    }
    public Boolean getRecoveryUseSsd() {
        return this.recoveryUseSsd;
    }

    public ForcedFailoverRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public ForcedFailoverRequest setServerId(String serverId) {
        this.serverId = serverId;
        return this;
    }
    public String getServerId() {
        return this.serverId;
    }

}
