// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class SubmitFpDBDeleteJobRequest extends TeaModel {
    /**
     * <p>The operation type. Valid values:</p>
     * <ul>
     * <li><p><strong>Purge</strong>: clears the DNA library. This removes all content in the DNA library without deleting the library itself.</p>
     * </li>
     * <li><p><strong>Delete</strong>: deletes the DNA library. New fingerprint libraries with a modelId in the range of [11, 14] only support this operation.</p>
     * </li>
     * <li><p>Default value: <strong>Purge</strong>.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Purge</p>
     */
    @NameInMap("DelType")
    public String delType;

    /**
     * <p>The ID of the DNA library. You can obtain the ID from the response parameters of the <a href="https://help.aliyun.com/document_detail/170149.html">Submit a DNA library creation job</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>88c6ca184c0e47098a5b665e2a12****</p>
     */
    @NameInMap("FpDBId")
    public String fpDBId;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The ID of the MPS queue, which is used to bind message notifications. You can obtain the ID by choosing <strong>MPS console</strong> &gt; <strong>Global settings</strong> &gt; <strong>MPS queues</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>fb712a6890464059b1b2ea7c8647****</p>
     */
    @NameInMap("PipelineId")
    public String pipelineId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The custom data. It supports Chinese and English characters, digits, and other characters, and can be up to 128 bytes in length.</p>
     * 
     * <strong>example:</strong>
     * <p>example data</p>
     */
    @NameInMap("UserData")
    public String userData;

    public static SubmitFpDBDeleteJobRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitFpDBDeleteJobRequest self = new SubmitFpDBDeleteJobRequest();
        return TeaModel.build(map, self);
    }

    public SubmitFpDBDeleteJobRequest setDelType(String delType) {
        this.delType = delType;
        return this;
    }
    public String getDelType() {
        return this.delType;
    }

    public SubmitFpDBDeleteJobRequest setFpDBId(String fpDBId) {
        this.fpDBId = fpDBId;
        return this;
    }
    public String getFpDBId() {
        return this.fpDBId;
    }

    public SubmitFpDBDeleteJobRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public SubmitFpDBDeleteJobRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public SubmitFpDBDeleteJobRequest setPipelineId(String pipelineId) {
        this.pipelineId = pipelineId;
        return this;
    }
    public String getPipelineId() {
        return this.pipelineId;
    }

    public SubmitFpDBDeleteJobRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public SubmitFpDBDeleteJobRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public SubmitFpDBDeleteJobRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

}
