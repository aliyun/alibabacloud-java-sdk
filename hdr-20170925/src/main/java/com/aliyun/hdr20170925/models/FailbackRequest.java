// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class FailbackRequest extends TeaModel {
    /**
     * <p>Number of CPU cores for the disaster recovery instance</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("RecoveryCpu")
    public Integer recoveryCpu;

    /**
     * <p>Recovery site infrastructure ID</p>
     * 
     * <strong>example:</strong>
     * <p>is-0007rvzart0rz2byr2x0</p>
     */
    @NameInMap("RecoveryInfrastructureId")
    public String recoveryInfrastructureId;

    /**
     * <p>Instance name for disaster recovery</p>
     * 
     * <strong>example:</strong>
     * <p>HDR_Recovery-sr-0007rvzart0rz2bv9fzm</p>
     */
    @NameInMap("RecoveryInstanceName")
    public String recoveryInstanceName;

    /**
     * <p>Instance type for disaster recovery. If not specified, the system automatically selects an available instance type based on the number of CPU cores and memory size.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs.c5.2xlarge</p>
     */
    @NameInMap("RecoveryInstanceType")
    public String recoveryInstanceType;

    /**
     * <p>Manually set the IP address for the failback instance</p>
     * 
     * <strong>example:</strong>
     * <p>192.168.2.2</p>
     */
    @NameInMap("RecoveryIpAddress")
    public String recoveryIpAddress;

    /**
     * <p>Memory size for the disaster recovery instance, in MB</p>
     * 
     * <strong>example:</strong>
     * <p>4294967296</p>
     */
    @NameInMap("RecoveryMemory")
    public Long recoveryMemory;

    /**
     * <p>VSwitch ID of the failback instance</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1xmea0mkjtxqoubk7q8</p>
     */
    @NameInMap("RecoveryNetwork")
    public String recoveryNetwork;

    /**
     * <p>Recovery point ID</p>
     * 
     * <strong>example:</strong>
     * <p>rp-0001625ljmig7ahibe0y</p>
     */
    @NameInMap("RecoveryPointId")
    public String recoveryPointId;

    /**
     * <p>Script content to run after the failback instance starts</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;echo &quot;127.0.0.1 kubernetes.docker.internal&quot; &gt;&gt; /etc/hosts&quot;</p>
     */
    @NameInMap("RecoveryPostScriptContent")
    public String recoveryPostScriptContent;

    /**
     * <p>Script type to run after the failback instance starts</p>
     * 
     * <strong>example:</strong>
     * <p>SHELL</p>
     */
    @NameInMap("RecoveryPostScriptType")
    public String recoveryPostScriptType;

    /**
     * <p>Retain the original IP address for the failback instance</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("RecoveryReserveIp")
    public Boolean recoveryReserveIp;

    /**
     * <p>Use DHCP to assign an IP address to the failback instance</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RecoveryUseDhcp")
    public Boolean recoveryUseDhcp;

    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>Protected server ID</p>
     * 
     * <strong>example:</strong>
     * <p>sr-000bzkmmlwghj95tnx15</p>
     */
    @NameInMap("ServerId")
    public String serverId;

    public static FailbackRequest build(java.util.Map<String, ?> map) throws Exception {
        FailbackRequest self = new FailbackRequest();
        return TeaModel.build(map, self);
    }

    public FailbackRequest setRecoveryCpu(Integer recoveryCpu) {
        this.recoveryCpu = recoveryCpu;
        return this;
    }
    public Integer getRecoveryCpu() {
        return this.recoveryCpu;
    }

    public FailbackRequest setRecoveryInfrastructureId(String recoveryInfrastructureId) {
        this.recoveryInfrastructureId = recoveryInfrastructureId;
        return this;
    }
    public String getRecoveryInfrastructureId() {
        return this.recoveryInfrastructureId;
    }

    public FailbackRequest setRecoveryInstanceName(String recoveryInstanceName) {
        this.recoveryInstanceName = recoveryInstanceName;
        return this;
    }
    public String getRecoveryInstanceName() {
        return this.recoveryInstanceName;
    }

    public FailbackRequest setRecoveryInstanceType(String recoveryInstanceType) {
        this.recoveryInstanceType = recoveryInstanceType;
        return this;
    }
    public String getRecoveryInstanceType() {
        return this.recoveryInstanceType;
    }

    public FailbackRequest setRecoveryIpAddress(String recoveryIpAddress) {
        this.recoveryIpAddress = recoveryIpAddress;
        return this;
    }
    public String getRecoveryIpAddress() {
        return this.recoveryIpAddress;
    }

    public FailbackRequest setRecoveryMemory(Long recoveryMemory) {
        this.recoveryMemory = recoveryMemory;
        return this;
    }
    public Long getRecoveryMemory() {
        return this.recoveryMemory;
    }

    public FailbackRequest setRecoveryNetwork(String recoveryNetwork) {
        this.recoveryNetwork = recoveryNetwork;
        return this;
    }
    public String getRecoveryNetwork() {
        return this.recoveryNetwork;
    }

    public FailbackRequest setRecoveryPointId(String recoveryPointId) {
        this.recoveryPointId = recoveryPointId;
        return this;
    }
    public String getRecoveryPointId() {
        return this.recoveryPointId;
    }

    public FailbackRequest setRecoveryPostScriptContent(String recoveryPostScriptContent) {
        this.recoveryPostScriptContent = recoveryPostScriptContent;
        return this;
    }
    public String getRecoveryPostScriptContent() {
        return this.recoveryPostScriptContent;
    }

    public FailbackRequest setRecoveryPostScriptType(String recoveryPostScriptType) {
        this.recoveryPostScriptType = recoveryPostScriptType;
        return this;
    }
    public String getRecoveryPostScriptType() {
        return this.recoveryPostScriptType;
    }

    public FailbackRequest setRecoveryReserveIp(Boolean recoveryReserveIp) {
        this.recoveryReserveIp = recoveryReserveIp;
        return this;
    }
    public Boolean getRecoveryReserveIp() {
        return this.recoveryReserveIp;
    }

    public FailbackRequest setRecoveryUseDhcp(Boolean recoveryUseDhcp) {
        this.recoveryUseDhcp = recoveryUseDhcp;
        return this;
    }
    public Boolean getRecoveryUseDhcp() {
        return this.recoveryUseDhcp;
    }

    public FailbackRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public FailbackRequest setServerId(String serverId) {
        this.serverId = serverId;
        return this;
    }
    public String getServerId() {
        return this.serverId;
    }

}
