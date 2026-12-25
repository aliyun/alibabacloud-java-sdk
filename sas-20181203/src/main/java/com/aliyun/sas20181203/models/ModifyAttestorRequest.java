// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyAttestorRequest extends TeaModel {
    /**
     * <p>The ID of the KMS key.</p>
     * 
     * <strong>example:</strong>
     * <p>key-********</p>
     */
    @NameInMap("KeyId")
    public String keyId;

    /**
     * <p>The region ID of the KMS key.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("KeyRegionId")
    public String keyRegionId;

    /**
     * <p>The ID of the KMS key version.</p>
     * 
     * <strong>example:</strong>
     * <p>key-****</p>
     */
    @NameInMap("KeyVersionId")
    public String keyVersionId;

    /**
     * <p>The name of the attester.</p>
     * <blockquote>
     * <p>Note: This parameter is required. If it is not provided, the API returns an InvalidParam error (HTTP 400) with the error message &quot;The parameter Name should not be empty&quot;.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>attestor-auto-ad5316</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The remark.</p>
     * 
     * <strong>example:</strong>
     * <p>remark</p>
     */
    @NameInMap("Remark")
    public String remark;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The source IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>1.2.XX.XX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    public static ModifyAttestorRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyAttestorRequest self = new ModifyAttestorRequest();
        return TeaModel.build(map, self);
    }

    public ModifyAttestorRequest setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }
    public String getKeyId() {
        return this.keyId;
    }

    public ModifyAttestorRequest setKeyRegionId(String keyRegionId) {
        this.keyRegionId = keyRegionId;
        return this;
    }
    public String getKeyRegionId() {
        return this.keyRegionId;
    }

    public ModifyAttestorRequest setKeyVersionId(String keyVersionId) {
        this.keyVersionId = keyVersionId;
        return this;
    }
    public String getKeyVersionId() {
        return this.keyVersionId;
    }

    public ModifyAttestorRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ModifyAttestorRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public ModifyAttestorRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ModifyAttestorRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public ModifyAttestorRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

}
