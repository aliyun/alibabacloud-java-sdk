// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class OfflineDimTableRequest extends TeaModel {
    /**
     * <p>Required. The ModelId of the dimension table. You can obtain this value from the DIM row in the response of the CreateDimTable or ListLogicalTables operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223396</p>
     */
    @NameInMap("ModelId")
    public Long modelId;

    /**
     * <p>Optional. The reason for taking the dimension table offline or the change description. The value can be up to 128 characters in length. If this parameter is not specified, an empty string is used.</p>
     * 
     * <strong>example:</strong>
     * <p>c21c3ac0a</p>
     */
    @NameInMap("OfflineComment")
    public String offlineComment;

    /**
     * <p>The tenant ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpTenantId")
    public Long opTenantId;

    /**
     * <p>The operating user ID.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>Required. The positive integer ID of the target project. In Basic mode, the operation applies to the production environment. In Standard mode, the operation applies to the development environment. You do not need to specify the Env parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static OfflineDimTableRequest build(java.util.Map<String, ?> map) throws Exception {
        OfflineDimTableRequest self = new OfflineDimTableRequest();
        return TeaModel.build(map, self);
    }

    public OfflineDimTableRequest setModelId(Long modelId) {
        this.modelId = modelId;
        return this;
    }
    public Long getModelId() {
        return this.modelId;
    }

    public OfflineDimTableRequest setOfflineComment(String offlineComment) {
        this.offlineComment = offlineComment;
        return this;
    }
    public String getOfflineComment() {
        return this.offlineComment;
    }

    public OfflineDimTableRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public OfflineDimTableRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public OfflineDimTableRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
