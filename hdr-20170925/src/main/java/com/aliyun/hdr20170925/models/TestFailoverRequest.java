// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class TestFailoverRequest extends TeaModel {
    /**
     * <p>Elastic IP Address ID bound to the drill instance</p>
     * 
     * <strong>example:</strong>
     * <p>eip-bp1nf283u9p060q4gim7m</p>
     */
    @NameInMap("EipAddressId")
    public String eipAddressId;

    /**
     * <p>Number of CPU cores for the drill instance</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("RecoveryCpu")
    public Integer recoveryCpu;

    /**
     * <p>PL level of the ESSD disk. Supported PL levels are determined by the minimum cloud disk size.</p>
     * 
     * <strong>example:</strong>
     * <p>PL3</p>
     */
    @NameInMap("RecoveryEssdPerformanceLevel")
    public String recoveryEssdPerformanceLevel;

    /**
     * <p>Instance name for the drill</p>
     * 
     * <strong>example:</strong>
     * <p>test-failover-instance</p>
     */
    @NameInMap("RecoveryInstanceName")
    public String recoveryInstanceName;

    /**
     * <p>Instance type for the drill. If not specified, the system automatically finds an available instance type based on the specified number of CPU cores and memory size.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs.c5.large</p>
     */
    @NameInMap("RecoveryInstanceType")
    public String recoveryInstanceType;

    /**
     * <p>IP address of the drill instance</p>
     * 
     * <strong>example:</strong>
     * <p>10.10.10.10</p>
     */
    @NameInMap("RecoveryIpAddress")
    public String recoveryIpAddress;

    /**
     * <p>Memory size of the drill instance, in MB</p>
     * 
     * <strong>example:</strong>
     * <p>4294967296</p>
     */
    @NameInMap("RecoveryMemory")
    public Long recoveryMemory;

    /**
     * <p>VSwitch ID where the drill instance resides</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1g0s2u3b2kbn46kiy53</p>
     */
    @NameInMap("RecoveryNetwork")
    public String recoveryNetwork;

    /**
     * <p>Recovery point ID used by the drill instance</p>
     * 
     * <strong>example:</strong>
     * <p>rp-0001cgurtbrvrkj2p2pp</p>
     */
    @NameInMap("RecoveryPointId")
    public String recoveryPointId;

    /**
     * <p>Recovery point time. If the recovery point ID is not specified, query available recovery points based on the recovery point time.</p>
     * 
     * <strong>example:</strong>
     * <p>1646046000</p>
     */
    @NameInMap("RecoveryPointTime")
    public Long recoveryPointTime;

    /**
     * <p>Script to execute after the drill instance starts</p>
     * 
     * <strong>example:</strong>
     * <p>echo &quot;127.0.0.1 kubernetes.docker.internal&quot; &gt;&gt; /etc/hosts</p>
     */
    @NameInMap("RecoveryPostScriptContent")
    public String recoveryPostScriptContent;

    /**
     * <p>Script type to execute after the drill instance starts. Options: SHELL</p>
     * 
     * <strong>example:</strong>
     * <p>SHELL</p>
     */
    @NameInMap("RecoveryPostScriptType")
    public String recoveryPostScriptType;

    /**
     * <p>Whether the drill instance retains the source machine&quot;s IP address (requires the VSwitch where the drill runs to include the corresponding CIDR block)</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RecoveryReserveIp")
    public Boolean recoveryReserveIp;

    /**
     * <p>Whether the drill instance uses DHCP to assign an IP address</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RecoveryUseDhcp")
    public Boolean recoveryUseDhcp;

    /**
     * <p>Whether the drill instance uses ESSD cloud disks</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RecoveryUseEssd")
    public Boolean recoveryUseEssd;

    /**
     * <p>Whether the drill instance uses SSD cloud disks</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RecoveryUseSsd")
    public Boolean recoveryUseSsd;

    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>Protected server ID</p>
     * 
     * <strong>example:</strong>
     * <p>sr-000cvyfewfi7eudxml1a</p>
     */
    @NameInMap("ServerId")
    public String serverId;

    public static TestFailoverRequest build(java.util.Map<String, ?> map) throws Exception {
        TestFailoverRequest self = new TestFailoverRequest();
        return TeaModel.build(map, self);
    }

    public TestFailoverRequest setEipAddressId(String eipAddressId) {
        this.eipAddressId = eipAddressId;
        return this;
    }
    public String getEipAddressId() {
        return this.eipAddressId;
    }

    public TestFailoverRequest setRecoveryCpu(Integer recoveryCpu) {
        this.recoveryCpu = recoveryCpu;
        return this;
    }
    public Integer getRecoveryCpu() {
        return this.recoveryCpu;
    }

    public TestFailoverRequest setRecoveryEssdPerformanceLevel(String recoveryEssdPerformanceLevel) {
        this.recoveryEssdPerformanceLevel = recoveryEssdPerformanceLevel;
        return this;
    }
    public String getRecoveryEssdPerformanceLevel() {
        return this.recoveryEssdPerformanceLevel;
    }

    public TestFailoverRequest setRecoveryInstanceName(String recoveryInstanceName) {
        this.recoveryInstanceName = recoveryInstanceName;
        return this;
    }
    public String getRecoveryInstanceName() {
        return this.recoveryInstanceName;
    }

    public TestFailoverRequest setRecoveryInstanceType(String recoveryInstanceType) {
        this.recoveryInstanceType = recoveryInstanceType;
        return this;
    }
    public String getRecoveryInstanceType() {
        return this.recoveryInstanceType;
    }

    public TestFailoverRequest setRecoveryIpAddress(String recoveryIpAddress) {
        this.recoveryIpAddress = recoveryIpAddress;
        return this;
    }
    public String getRecoveryIpAddress() {
        return this.recoveryIpAddress;
    }

    public TestFailoverRequest setRecoveryMemory(Long recoveryMemory) {
        this.recoveryMemory = recoveryMemory;
        return this;
    }
    public Long getRecoveryMemory() {
        return this.recoveryMemory;
    }

    public TestFailoverRequest setRecoveryNetwork(String recoveryNetwork) {
        this.recoveryNetwork = recoveryNetwork;
        return this;
    }
    public String getRecoveryNetwork() {
        return this.recoveryNetwork;
    }

    public TestFailoverRequest setRecoveryPointId(String recoveryPointId) {
        this.recoveryPointId = recoveryPointId;
        return this;
    }
    public String getRecoveryPointId() {
        return this.recoveryPointId;
    }

    public TestFailoverRequest setRecoveryPointTime(Long recoveryPointTime) {
        this.recoveryPointTime = recoveryPointTime;
        return this;
    }
    public Long getRecoveryPointTime() {
        return this.recoveryPointTime;
    }

    public TestFailoverRequest setRecoveryPostScriptContent(String recoveryPostScriptContent) {
        this.recoveryPostScriptContent = recoveryPostScriptContent;
        return this;
    }
    public String getRecoveryPostScriptContent() {
        return this.recoveryPostScriptContent;
    }

    public TestFailoverRequest setRecoveryPostScriptType(String recoveryPostScriptType) {
        this.recoveryPostScriptType = recoveryPostScriptType;
        return this;
    }
    public String getRecoveryPostScriptType() {
        return this.recoveryPostScriptType;
    }

    public TestFailoverRequest setRecoveryReserveIp(Boolean recoveryReserveIp) {
        this.recoveryReserveIp = recoveryReserveIp;
        return this;
    }
    public Boolean getRecoveryReserveIp() {
        return this.recoveryReserveIp;
    }

    public TestFailoverRequest setRecoveryUseDhcp(Boolean recoveryUseDhcp) {
        this.recoveryUseDhcp = recoveryUseDhcp;
        return this;
    }
    public Boolean getRecoveryUseDhcp() {
        return this.recoveryUseDhcp;
    }

    public TestFailoverRequest setRecoveryUseEssd(Boolean recoveryUseEssd) {
        this.recoveryUseEssd = recoveryUseEssd;
        return this;
    }
    public Boolean getRecoveryUseEssd() {
        return this.recoveryUseEssd;
    }

    public TestFailoverRequest setRecoveryUseSsd(Boolean recoveryUseSsd) {
        this.recoveryUseSsd = recoveryUseSsd;
        return this;
    }
    public Boolean getRecoveryUseSsd() {
        return this.recoveryUseSsd;
    }

    public TestFailoverRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public TestFailoverRequest setServerId(String serverId) {
        this.serverId = serverId;
        return this;
    }
    public String getServerId() {
        return this.serverId;
    }

}
