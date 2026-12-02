// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class EnableReplicationRequest extends TeaModel {
    /**
     * <p>The recovery point policy.</p>
     */
    @NameInMap("CrashConsistentPointPolicy")
    public String crashConsistentPointPolicy;

    /**
     * <p>The ID of the vSwitch for the recovery network.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1g0s2u3b2kbn46kiy53</p>
     */
    @NameInMap("RecoveryNetwork")
    public String recoveryNetwork;

    /**
     * <p>The ID of the vSwitch for the replication network.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1g0s2u3b2kbn46kiy53</p>
     */
    @NameInMap("ReplicationNetwork")
    public String replicationNetwork;

    /**
     * <p>Specifies whether the replica instance uses an ESSD.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ReplicationUseEssd")
    public Boolean replicationUseEssd;

    /**
     * <p>Specifies whether the replication instance uses standard SSDs.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ReplicationUseSsd")
    public Boolean replicationUseSsd;

    /**
     * <p>The ID of the protected server.</p>
     * 
     * <strong>example:</strong>
     * <p>sr-0005qxusucbo6yomzb9x</p>
     */
    @NameInMap("ServerId")
    public String serverId;

    public static EnableReplicationRequest build(java.util.Map<String, ?> map) throws Exception {
        EnableReplicationRequest self = new EnableReplicationRequest();
        return TeaModel.build(map, self);
    }

    public EnableReplicationRequest setCrashConsistentPointPolicy(String crashConsistentPointPolicy) {
        this.crashConsistentPointPolicy = crashConsistentPointPolicy;
        return this;
    }
    public String getCrashConsistentPointPolicy() {
        return this.crashConsistentPointPolicy;
    }

    public EnableReplicationRequest setRecoveryNetwork(String recoveryNetwork) {
        this.recoveryNetwork = recoveryNetwork;
        return this;
    }
    public String getRecoveryNetwork() {
        return this.recoveryNetwork;
    }

    public EnableReplicationRequest setReplicationNetwork(String replicationNetwork) {
        this.replicationNetwork = replicationNetwork;
        return this;
    }
    public String getReplicationNetwork() {
        return this.replicationNetwork;
    }

    public EnableReplicationRequest setReplicationUseEssd(Boolean replicationUseEssd) {
        this.replicationUseEssd = replicationUseEssd;
        return this;
    }
    public Boolean getReplicationUseEssd() {
        return this.replicationUseEssd;
    }

    public EnableReplicationRequest setReplicationUseSsd(Boolean replicationUseSsd) {
        this.replicationUseSsd = replicationUseSsd;
        return this;
    }
    public Boolean getReplicationUseSsd() {
        return this.replicationUseSsd;
    }

    public EnableReplicationRequest setServerId(String serverId) {
        this.serverId = serverId;
        return this;
    }
    public String getServerId() {
        return this.serverId;
    }

}
