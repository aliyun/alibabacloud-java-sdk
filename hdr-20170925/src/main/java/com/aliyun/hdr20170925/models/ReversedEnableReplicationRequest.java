// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class ReversedEnableReplicationRequest extends TeaModel {
    /**
     * <ul>
     * <li></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <ul>
     * <li></li>
     * </ul>
     */
    @NameInMap("AppConsistentPointPolicy")
    public String appConsistentPointPolicy;

    /**
     * <ul>
     * <li></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <ul>
     * <li></li>
     * </ul>
     */
    @NameInMap("CrashConsistentPointPolicy")
    public String crashConsistentPointPolicy;

    /**
     * <p>VSwitch ID of the recovery network for reverse replication.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1xmea0mkjtxqoubk7q8</p>
     */
    @NameInMap("RecoveryNetwork")
    public String recoveryNetwork;

    /**
     * <ul>
     * <li></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <ul>
     * <li></li>
     * </ul>
     */
    @NameInMap("ReplicationComputeResource")
    public String replicationComputeResource;

    /**
     * <ul>
     * <li></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <ul>
     * <li></li>
     * </ul>
     */
    @NameInMap("ReplicationDatastore")
    public String replicationDatastore;

    /**
     * <ul>
     * <li></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <ul>
     * <li></li>
     * </ul>
     */
    @NameInMap("ReplicationDns")
    public String replicationDns;

    /**
     * <ul>
     * <li></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <ul>
     * <li></li>
     * </ul>
     */
    @NameInMap("ReplicationGateway")
    public String replicationGateway;

    /**
     * <p>Target site infrastructure ID.</p>
     * 
     * <strong>example:</strong>
     * <p>is-000bzkmmlwgibbduuoff</p>
     */
    @NameInMap("ReplicationInfrastructureId")
    public String replicationInfrastructureId;

    /**
     * <ul>
     * <li></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <ul>
     * <li></li>
     * </ul>
     */
    @NameInMap("ReplicationIpAddress")
    public String replicationIpAddress;

    /**
     * <ul>
     * <li></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <ul>
     * <li></li>
     * </ul>
     */
    @NameInMap("ReplicationLocation")
    public String replicationLocation;

    /**
     * <ul>
     * <li></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <ul>
     * <li></li>
     * </ul>
     */
    @NameInMap("ReplicationNetMask")
    public String replicationNetMask;

    /**
     * <p>VSwitch ID of the replication network for reverse replication.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1ii4x07tey6sisg4blp</p>
     */
    @NameInMap("ReplicationNetwork")
    public String replicationNetwork;

    /**
     * <ul>
     * <li></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <ul>
     * <li></li>
     * </ul>
     */
    @NameInMap("ReplicationUseDhcp")
    public Boolean replicationUseDhcp;

    /**
     * <p>Use the source instance for reverse replication.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ReplicationUseOriginalInstance")
    public Boolean replicationUseOriginalInstance;

    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>Protected server ID.</p>
     * 
     * <strong>example:</strong>
     * <p>sr-000cm9ax8sh2381wa7kv</p>
     */
    @NameInMap("ServerId")
    public String serverId;

    /**
     * <ul>
     * <li></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <ul>
     * <li></li>
     * </ul>
     */
    @NameInMap("ShadowInstanceType")
    public String shadowInstanceType;

    public static ReversedEnableReplicationRequest build(java.util.Map<String, ?> map) throws Exception {
        ReversedEnableReplicationRequest self = new ReversedEnableReplicationRequest();
        return TeaModel.build(map, self);
    }

    public ReversedEnableReplicationRequest setAppConsistentPointPolicy(String appConsistentPointPolicy) {
        this.appConsistentPointPolicy = appConsistentPointPolicy;
        return this;
    }
    public String getAppConsistentPointPolicy() {
        return this.appConsistentPointPolicy;
    }

    public ReversedEnableReplicationRequest setCrashConsistentPointPolicy(String crashConsistentPointPolicy) {
        this.crashConsistentPointPolicy = crashConsistentPointPolicy;
        return this;
    }
    public String getCrashConsistentPointPolicy() {
        return this.crashConsistentPointPolicy;
    }

    public ReversedEnableReplicationRequest setRecoveryNetwork(String recoveryNetwork) {
        this.recoveryNetwork = recoveryNetwork;
        return this;
    }
    public String getRecoveryNetwork() {
        return this.recoveryNetwork;
    }

    public ReversedEnableReplicationRequest setReplicationComputeResource(String replicationComputeResource) {
        this.replicationComputeResource = replicationComputeResource;
        return this;
    }
    public String getReplicationComputeResource() {
        return this.replicationComputeResource;
    }

    public ReversedEnableReplicationRequest setReplicationDatastore(String replicationDatastore) {
        this.replicationDatastore = replicationDatastore;
        return this;
    }
    public String getReplicationDatastore() {
        return this.replicationDatastore;
    }

    public ReversedEnableReplicationRequest setReplicationDns(String replicationDns) {
        this.replicationDns = replicationDns;
        return this;
    }
    public String getReplicationDns() {
        return this.replicationDns;
    }

    public ReversedEnableReplicationRequest setReplicationGateway(String replicationGateway) {
        this.replicationGateway = replicationGateway;
        return this;
    }
    public String getReplicationGateway() {
        return this.replicationGateway;
    }

    public ReversedEnableReplicationRequest setReplicationInfrastructureId(String replicationInfrastructureId) {
        this.replicationInfrastructureId = replicationInfrastructureId;
        return this;
    }
    public String getReplicationInfrastructureId() {
        return this.replicationInfrastructureId;
    }

    public ReversedEnableReplicationRequest setReplicationIpAddress(String replicationIpAddress) {
        this.replicationIpAddress = replicationIpAddress;
        return this;
    }
    public String getReplicationIpAddress() {
        return this.replicationIpAddress;
    }

    public ReversedEnableReplicationRequest setReplicationLocation(String replicationLocation) {
        this.replicationLocation = replicationLocation;
        return this;
    }
    public String getReplicationLocation() {
        return this.replicationLocation;
    }

    public ReversedEnableReplicationRequest setReplicationNetMask(String replicationNetMask) {
        this.replicationNetMask = replicationNetMask;
        return this;
    }
    public String getReplicationNetMask() {
        return this.replicationNetMask;
    }

    public ReversedEnableReplicationRequest setReplicationNetwork(String replicationNetwork) {
        this.replicationNetwork = replicationNetwork;
        return this;
    }
    public String getReplicationNetwork() {
        return this.replicationNetwork;
    }

    public ReversedEnableReplicationRequest setReplicationUseDhcp(Boolean replicationUseDhcp) {
        this.replicationUseDhcp = replicationUseDhcp;
        return this;
    }
    public Boolean getReplicationUseDhcp() {
        return this.replicationUseDhcp;
    }

    public ReversedEnableReplicationRequest setReplicationUseOriginalInstance(Boolean replicationUseOriginalInstance) {
        this.replicationUseOriginalInstance = replicationUseOriginalInstance;
        return this;
    }
    public Boolean getReplicationUseOriginalInstance() {
        return this.replicationUseOriginalInstance;
    }

    public ReversedEnableReplicationRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public ReversedEnableReplicationRequest setServerId(String serverId) {
        this.serverId = serverId;
        return this;
    }
    public String getServerId() {
        return this.serverId;
    }

    public ReversedEnableReplicationRequest setShadowInstanceType(String shadowInstanceType) {
        this.shadowInstanceType = shadowInstanceType;
        return this;
    }
    public String getShadowInstanceType() {
        return this.shadowInstanceType;
    }

}
