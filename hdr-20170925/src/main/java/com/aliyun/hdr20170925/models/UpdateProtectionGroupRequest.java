// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class UpdateProtectionGroupRequest extends TeaModel {
    /**
     * <p>The ID of the storage set at the production site.</p>
     * 
     * <strong>example:</strong>
     * <p>ss-000000000002</p>
     */
    @NameInMap("DrStorageSetId")
    public String drStorageSetId;

    /**
     * <p>The ID of the protection group.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pg-0006k0i2oc2uokiikou2</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <p>The name of the protection group. The name must be 2 to 128 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>PG-hkg-example</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The ID of the storage set at the production site.</p>
     * 
     * <strong>example:</strong>
     * <p>ss-000000000001</p>
     */
    @NameInMap("ProductStorageSetId")
    public String productStorageSetId;

    /**
     * <p>The maximum replication bandwidth, in Mbit/s. Valid values: 80 to 640. The value must be a multiple of 8. Default value: 640.</p>
     * 
     * <strong>example:</strong>
     * <p>640</p>
     */
    @NameInMap("ReplicaBandwidth")
    public Long replicaBandwidth;

    /**
     * <p>The expected recovery point objective (RPO) of the protection group, in seconds. Valid values: 120 to 604800. Default value: 900 for the production site.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>900</p>
     */
    @NameInMap("Rpo")
    public Long rpo;

    public static UpdateProtectionGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateProtectionGroupRequest self = new UpdateProtectionGroupRequest();
        return TeaModel.build(map, self);
    }

    public UpdateProtectionGroupRequest setDrStorageSetId(String drStorageSetId) {
        this.drStorageSetId = drStorageSetId;
        return this;
    }
    public String getDrStorageSetId() {
        return this.drStorageSetId;
    }

    public UpdateProtectionGroupRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

    public UpdateProtectionGroupRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateProtectionGroupRequest setProductStorageSetId(String productStorageSetId) {
        this.productStorageSetId = productStorageSetId;
        return this;
    }
    public String getProductStorageSetId() {
        return this.productStorageSetId;
    }

    public UpdateProtectionGroupRequest setReplicaBandwidth(Long replicaBandwidth) {
        this.replicaBandwidth = replicaBandwidth;
        return this;
    }
    public Long getReplicaBandwidth() {
        return this.replicaBandwidth;
    }

    public UpdateProtectionGroupRequest setRpo(Long rpo) {
        this.rpo = rpo;
        return this;
    }
    public Long getRpo() {
        return this.rpo;
    }

}
