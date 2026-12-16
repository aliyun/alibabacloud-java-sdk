// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class RevokeConsumerModelCardGrantsRequest extends TeaModel {
    /**
     * <p>The set of model card IDs to be revoked within this API. Revoking non-existent permissions is a valid no-op.</p>
     */
    @NameInMap("modelCardIds")
    public java.util.List<String> modelCardIds;

    /**
     * <p>The actual model group IDs to be revoked within this API. When revoking only group permissions, modelCardIds can be empty, and the group or principal is not required to still exist. At least one of the two target types must be non-empty. This operation does not delete consumers, keys, or quotas.</p>
     */
    @NameInMap("modelGroupIds")
    public java.util.List<String> modelGroupIds;

    /**
     * <p>The immutable ID of the principal to be revoked, not the name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cs-d00000000000000000000</p>
     */
    @NameInMap("principalId")
    public String principalId;

    /**
     * <p>The type of the principal to be revoked. Valid values: Consumer and ConsumerGroup.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Consumer</p>
     */
    @NameInMap("principalType")
    public String principalType;

    public static RevokeConsumerModelCardGrantsRequest build(java.util.Map<String, ?> map) throws Exception {
        RevokeConsumerModelCardGrantsRequest self = new RevokeConsumerModelCardGrantsRequest();
        return TeaModel.build(map, self);
    }

    public RevokeConsumerModelCardGrantsRequest setModelCardIds(java.util.List<String> modelCardIds) {
        this.modelCardIds = modelCardIds;
        return this;
    }
    public java.util.List<String> getModelCardIds() {
        return this.modelCardIds;
    }

    public RevokeConsumerModelCardGrantsRequest setModelGroupIds(java.util.List<String> modelGroupIds) {
        this.modelGroupIds = modelGroupIds;
        return this;
    }
    public java.util.List<String> getModelGroupIds() {
        return this.modelGroupIds;
    }

    public RevokeConsumerModelCardGrantsRequest setPrincipalId(String principalId) {
        this.principalId = principalId;
        return this;
    }
    public String getPrincipalId() {
        return this.principalId;
    }

    public RevokeConsumerModelCardGrantsRequest setPrincipalType(String principalType) {
        this.principalType = principalType;
        return this;
    }
    public String getPrincipalType() {
        return this.principalType;
    }

}
