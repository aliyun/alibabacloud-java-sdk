// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class CreateProtectionGroupRequest extends TeaModel {
    /**
     * <p>The storage set ID of the production site.</p>
     * 
     * <strong>example:</strong>
     * <p>ss-000000000002</p>
     */
    @NameInMap("DrStorageSetId")
    public String drStorageSetId;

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
     * <p>The infrastructure ID of the production site. This parameter is used for non-cloud disaster recovery.</p>
     * 
     * <strong>example:</strong>
     * <p>is-000ycsaug4umgcaacgmu</p>
     */
    @NameInMap("PrimaryInfrastructureId")
    public String primaryInfrastructureId;

    /**
     * <p>The zone ID of the production site.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hongkong-d</p>
     */
    @NameInMap("PrimaryZoneId")
    public String primaryZoneId;

    /**
     * <p>The storage set ID of the production site.</p>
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
     * <p>The expected recovery point objective (RPO) of the protection group, in seconds. Valid values: 120 to 604800. Default value: 900.</p>
     * 
     * <strong>example:</strong>
     * <p>900</p>
     */
    @NameInMap("Rpo")
    public Long rpo;

    /**
     * <p>The infrastructure ID of the disaster recovery site. This parameter is used for non-cloud disaster recovery.</p>
     * 
     * <strong>example:</strong>
     * <p>is-0005jzh1nb1tnjhhjnt1</p>
     */
    @NameInMap("SecondaryInfrastructureId")
    public String secondaryInfrastructureId;

    /**
     * <p>The zone ID of the disaster recovery site.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hongkong-c</p>
     */
    @NameInMap("SecondaryZoneId")
    public String secondaryZoneId;

    /**
     * <p>The ID of the site pair.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>s-0007l1j3pd3vpljjlpv3</p>
     */
    @NameInMap("SitePairId")
    public String sitePairId;

    public static CreateProtectionGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateProtectionGroupRequest self = new CreateProtectionGroupRequest();
        return TeaModel.build(map, self);
    }

    public CreateProtectionGroupRequest setDrStorageSetId(String drStorageSetId) {
        this.drStorageSetId = drStorageSetId;
        return this;
    }
    public String getDrStorageSetId() {
        return this.drStorageSetId;
    }

    public CreateProtectionGroupRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateProtectionGroupRequest setPrimaryInfrastructureId(String primaryInfrastructureId) {
        this.primaryInfrastructureId = primaryInfrastructureId;
        return this;
    }
    public String getPrimaryInfrastructureId() {
        return this.primaryInfrastructureId;
    }

    public CreateProtectionGroupRequest setPrimaryZoneId(String primaryZoneId) {
        this.primaryZoneId = primaryZoneId;
        return this;
    }
    public String getPrimaryZoneId() {
        return this.primaryZoneId;
    }

    public CreateProtectionGroupRequest setProductStorageSetId(String productStorageSetId) {
        this.productStorageSetId = productStorageSetId;
        return this;
    }
    public String getProductStorageSetId() {
        return this.productStorageSetId;
    }

    public CreateProtectionGroupRequest setReplicaBandwidth(Long replicaBandwidth) {
        this.replicaBandwidth = replicaBandwidth;
        return this;
    }
    public Long getReplicaBandwidth() {
        return this.replicaBandwidth;
    }

    public CreateProtectionGroupRequest setRpo(Long rpo) {
        this.rpo = rpo;
        return this;
    }
    public Long getRpo() {
        return this.rpo;
    }

    public CreateProtectionGroupRequest setSecondaryInfrastructureId(String secondaryInfrastructureId) {
        this.secondaryInfrastructureId = secondaryInfrastructureId;
        return this;
    }
    public String getSecondaryInfrastructureId() {
        return this.secondaryInfrastructureId;
    }

    public CreateProtectionGroupRequest setSecondaryZoneId(String secondaryZoneId) {
        this.secondaryZoneId = secondaryZoneId;
        return this;
    }
    public String getSecondaryZoneId() {
        return this.secondaryZoneId;
    }

    public CreateProtectionGroupRequest setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

}
