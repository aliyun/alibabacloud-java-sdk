// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class DeleteBizConditionRequest extends TeaModel {
    /**
     * <p>Required. The ID of the basic or composite business filter. You can obtain the ID from the creation result or ListBizCondition.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223532</p>
     */
    @NameInMap("BizConditionId")
    public Long bizConditionId;

    /**
     * <p>Optional. The reason for deletion or change description. The maximum length is 128 characters. An empty string is used if omitted.</p>
     * 
     * <strong>example:</strong>
     * <p>c21c3ac0a</p>
     */
    @NameInMap("DeleteComment")
    public String deleteComment;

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
     * <p>Required. The positive integer ID of the target project. In basic mode, this operates on the production environment. In standard mode, this operates on the development environment. You do not need to specify Env.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static DeleteBizConditionRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteBizConditionRequest self = new DeleteBizConditionRequest();
        return TeaModel.build(map, self);
    }

    public DeleteBizConditionRequest setBizConditionId(Long bizConditionId) {
        this.bizConditionId = bizConditionId;
        return this;
    }
    public Long getBizConditionId() {
        return this.bizConditionId;
    }

    public DeleteBizConditionRequest setDeleteComment(String deleteComment) {
        this.deleteComment = deleteComment;
        return this;
    }
    public String getDeleteComment() {
        return this.deleteComment;
    }

    public DeleteBizConditionRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public DeleteBizConditionRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public DeleteBizConditionRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
