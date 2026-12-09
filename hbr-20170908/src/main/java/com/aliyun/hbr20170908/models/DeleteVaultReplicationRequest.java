// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class DeleteVaultReplicationRequest extends TeaModel {
    /**
     * <p>The region ID of the replication source. If this parameter is not specified, the default value is the region where the API operation is called.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("ReplicationSourceRegionId")
    public String replicationSourceRegionId;

    /**
     * <p>The ID of the replication source vault.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>v-*********************</p>
     */
    @NameInMap("ReplicationSourceVaultId")
    public String replicationSourceVaultId;

    /**
     * <p>The ID of the replication target vault.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>r-*********************</p>
     */
    @NameInMap("ReplicationTargetVaultId")
    public String replicationTargetVaultId;

    public static DeleteVaultReplicationRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteVaultReplicationRequest self = new DeleteVaultReplicationRequest();
        return TeaModel.build(map, self);
    }

    public DeleteVaultReplicationRequest setReplicationSourceRegionId(String replicationSourceRegionId) {
        this.replicationSourceRegionId = replicationSourceRegionId;
        return this;
    }
    public String getReplicationSourceRegionId() {
        return this.replicationSourceRegionId;
    }

    public DeleteVaultReplicationRequest setReplicationSourceVaultId(String replicationSourceVaultId) {
        this.replicationSourceVaultId = replicationSourceVaultId;
        return this;
    }
    public String getReplicationSourceVaultId() {
        return this.replicationSourceVaultId;
    }

    public DeleteVaultReplicationRequest setReplicationTargetVaultId(String replicationTargetVaultId) {
        this.replicationTargetVaultId = replicationTargetVaultId;
        return this;
    }
    public String getReplicationTargetVaultId() {
        return this.replicationTargetVaultId;
    }

}
