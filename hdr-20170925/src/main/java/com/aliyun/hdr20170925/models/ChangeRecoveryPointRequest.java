// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class ChangeRecoveryPointRequest extends TeaModel {
    /**
     * <p>The ID of the elastic network interfaces (ENIs) attached to the recovered instance, which acts as a network interface controller (NIC).</p>
     * 
     * <strong>example:</strong>
     * <p>eip-2zelae2qye2ztjfj82f9z</p>
     */
    @NameInMap("EipAddressId")
    public String eipAddressId;

    /**
     * <p>The number of CPU cores for the recovered instance.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("RecoveryCpu")
    public Integer recoveryCpu;

    /**
     * <p>The performance level (PL) of the ESSD. The supported PLs are determined based on the minimum cloud disk size.</p>
     * 
     * <strong>example:</strong>
     * <p>PL1</p>
     */
    @NameInMap("RecoveryEssdPerformanceLevel")
    public String recoveryEssdPerformanceLevel;

    /**
     * <p>The name of the recovered instance.</p>
     * 
     * <strong>example:</strong>
     * <p>HDR_Recovery-sr-000c9550g8gycc8oi4fb-cpr</p>
     */
    @NameInMap("RecoveryInstanceName")
    public String recoveryInstanceName;

    /**
     * <p>The instance type of the recovered instance.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs.r6.3xlarge</p>
     */
    @NameInMap("RecoveryInstanceType")
    public String recoveryInstanceType;

    /**
     * <p>The manually specified IP address for the recovered instance.</p>
     * 
     * <strong>example:</strong>
     * <p>192.168.2.2</p>
     */
    @NameInMap("RecoveryIpAddress")
    public String recoveryIpAddress;

    /**
     * <p>The memory size of the recovered instance.</p>
     * 
     * <strong>example:</strong>
     * <p>4294967296</p>
     */
    @NameInMap("RecoveryMemory")
    public Long recoveryMemory;

    /**
     * <p>The ID of the vSwitch to which the recovered instance belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-uf61v3bg6r790ir22jqv4</p>
     */
    @NameInMap("RecoveryNetwork")
    public String recoveryNetwork;

    /**
     * <p>The ID of the recovery point.</p>
     * 
     * <strong>example:</strong>
     * <p>rp-0001625ljmig7ahibe0y</p>
     */
    @NameInMap("RecoveryPointId")
    public String recoveryPointId;

    /**
     * <p>The time of the recovery point.</p>
     * 
     * <strong>example:</strong>
     * <p>1637002799</p>
     */
    @NameInMap("RecoveryPointTime")
    public Long recoveryPointTime;

    /**
     * <p>The content of the script to be executed after the recovered instance starts.</p>
     * 
     * <strong>example:</strong>
     * <p>echo &quot;127.0.0.1 kubernetes.docker.internal&quot; &gt;&gt; /etc/hosts</p>
     */
    @NameInMap("RecoveryPostScriptContent")
    public String recoveryPostScriptContent;

    /**
     * <p>The type of the script to be executed after the recovered instance starts.</p>
     * 
     * <strong>example:</strong>
     * <p>SHELL</p>
     */
    @NameInMap("RecoveryPostScriptType")
    public String recoveryPostScriptType;

    /**
     * <p>Specifies whether the recovered instance retains the IP address of the source server.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RecoveryReserveIp")
    public Boolean recoveryReserveIp;

    /**
     * <p>Specifies whether the recovered instance uses DHCP to allocate IP addresses.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("RecoveryUseDhcp")
    public Boolean recoveryUseDhcp;

    /**
     * <p>Specifies whether the recovered instance uses ESSDs.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RecoveryUseEssd")
    public Boolean recoveryUseEssd;

    /**
     * <p>Specifies whether the recovered instance uses SSDs.</p>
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
     * <p>sr-000bak4sdet6gv8q0c2j</p>
     */
    @NameInMap("ServerId")
    public String serverId;

    public static ChangeRecoveryPointRequest build(java.util.Map<String, ?> map) throws Exception {
        ChangeRecoveryPointRequest self = new ChangeRecoveryPointRequest();
        return TeaModel.build(map, self);
    }

    public ChangeRecoveryPointRequest setEipAddressId(String eipAddressId) {
        this.eipAddressId = eipAddressId;
        return this;
    }
    public String getEipAddressId() {
        return this.eipAddressId;
    }

    public ChangeRecoveryPointRequest setRecoveryCpu(Integer recoveryCpu) {
        this.recoveryCpu = recoveryCpu;
        return this;
    }
    public Integer getRecoveryCpu() {
        return this.recoveryCpu;
    }

    public ChangeRecoveryPointRequest setRecoveryEssdPerformanceLevel(String recoveryEssdPerformanceLevel) {
        this.recoveryEssdPerformanceLevel = recoveryEssdPerformanceLevel;
        return this;
    }
    public String getRecoveryEssdPerformanceLevel() {
        return this.recoveryEssdPerformanceLevel;
    }

    public ChangeRecoveryPointRequest setRecoveryInstanceName(String recoveryInstanceName) {
        this.recoveryInstanceName = recoveryInstanceName;
        return this;
    }
    public String getRecoveryInstanceName() {
        return this.recoveryInstanceName;
    }

    public ChangeRecoveryPointRequest setRecoveryInstanceType(String recoveryInstanceType) {
        this.recoveryInstanceType = recoveryInstanceType;
        return this;
    }
    public String getRecoveryInstanceType() {
        return this.recoveryInstanceType;
    }

    public ChangeRecoveryPointRequest setRecoveryIpAddress(String recoveryIpAddress) {
        this.recoveryIpAddress = recoveryIpAddress;
        return this;
    }
    public String getRecoveryIpAddress() {
        return this.recoveryIpAddress;
    }

    public ChangeRecoveryPointRequest setRecoveryMemory(Long recoveryMemory) {
        this.recoveryMemory = recoveryMemory;
        return this;
    }
    public Long getRecoveryMemory() {
        return this.recoveryMemory;
    }

    public ChangeRecoveryPointRequest setRecoveryNetwork(String recoveryNetwork) {
        this.recoveryNetwork = recoveryNetwork;
        return this;
    }
    public String getRecoveryNetwork() {
        return this.recoveryNetwork;
    }

    public ChangeRecoveryPointRequest setRecoveryPointId(String recoveryPointId) {
        this.recoveryPointId = recoveryPointId;
        return this;
    }
    public String getRecoveryPointId() {
        return this.recoveryPointId;
    }

    public ChangeRecoveryPointRequest setRecoveryPointTime(Long recoveryPointTime) {
        this.recoveryPointTime = recoveryPointTime;
        return this;
    }
    public Long getRecoveryPointTime() {
        return this.recoveryPointTime;
    }

    public ChangeRecoveryPointRequest setRecoveryPostScriptContent(String recoveryPostScriptContent) {
        this.recoveryPostScriptContent = recoveryPostScriptContent;
        return this;
    }
    public String getRecoveryPostScriptContent() {
        return this.recoveryPostScriptContent;
    }

    public ChangeRecoveryPointRequest setRecoveryPostScriptType(String recoveryPostScriptType) {
        this.recoveryPostScriptType = recoveryPostScriptType;
        return this;
    }
    public String getRecoveryPostScriptType() {
        return this.recoveryPostScriptType;
    }

    public ChangeRecoveryPointRequest setRecoveryReserveIp(Boolean recoveryReserveIp) {
        this.recoveryReserveIp = recoveryReserveIp;
        return this;
    }
    public Boolean getRecoveryReserveIp() {
        return this.recoveryReserveIp;
    }

    public ChangeRecoveryPointRequest setRecoveryUseDhcp(Boolean recoveryUseDhcp) {
        this.recoveryUseDhcp = recoveryUseDhcp;
        return this;
    }
    public Boolean getRecoveryUseDhcp() {
        return this.recoveryUseDhcp;
    }

    public ChangeRecoveryPointRequest setRecoveryUseEssd(Boolean recoveryUseEssd) {
        this.recoveryUseEssd = recoveryUseEssd;
        return this;
    }
    public Boolean getRecoveryUseEssd() {
        return this.recoveryUseEssd;
    }

    public ChangeRecoveryPointRequest setRecoveryUseSsd(Boolean recoveryUseSsd) {
        this.recoveryUseSsd = recoveryUseSsd;
        return this;
    }
    public Boolean getRecoveryUseSsd() {
        return this.recoveryUseSsd;
    }

    public ChangeRecoveryPointRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public ChangeRecoveryPointRequest setServerId(String serverId) {
        this.serverId = serverId;
        return this;
    }
    public String getServerId() {
        return this.serverId;
    }

}
