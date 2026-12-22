// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class DeleteDimTableRequest extends TeaModel {
    /**
     * <p>Optional. The reason for deletion or change description. Maximum 128 characters. An empty string is used if omitted.</p>
     * 
     * <strong>example:</strong>
     * <p>c21c3ac0a</p>
     */
    @NameInMap("DeleteComment")
    public String deleteComment;

    /**
     * <p>Required. The ModelId of the dimension table. You can obtain this value from the DIM row in the response of CreateDimTable or ListLogicalTables.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223396</p>
     */
    @NameInMap("ModelId")
    public Long modelId;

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
     * <p>Required. The positive integer ID of the target project. In basic mode, the operation applies to the production environment. In standard mode, the operation applies to the development environment. The Env parameter is not required.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static DeleteDimTableRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteDimTableRequest self = new DeleteDimTableRequest();
        return TeaModel.build(map, self);
    }

    public DeleteDimTableRequest setDeleteComment(String deleteComment) {
        this.deleteComment = deleteComment;
        return this;
    }
    public String getDeleteComment() {
        return this.deleteComment;
    }

    public DeleteDimTableRequest setModelId(Long modelId) {
        this.modelId = modelId;
        return this;
    }
    public Long getModelId() {
        return this.modelId;
    }

    public DeleteDimTableRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public DeleteDimTableRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public DeleteDimTableRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
