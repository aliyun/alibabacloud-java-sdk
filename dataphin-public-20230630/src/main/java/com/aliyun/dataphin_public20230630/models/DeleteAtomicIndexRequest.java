// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class DeleteAtomicIndexRequest extends TeaModel {
    /**
     * <p>Required. The ID of the native or derived atomic metric. You can obtain the ID from ListAtomicIndex. Do not pass the ID of a derived metric.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223528</p>
     */
    @NameInMap("AtomicIndexId")
    public Long atomicIndexId;

    /**
     * <p>Optional. The reason for deletion or the description of the change. The value can be up to 128 characters in length. If this parameter is omitted, an empty string is used.</p>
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
     * <p>The ID of the operating user.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>Required. The positive integer ID of the target project. In basic mode, this parameter specifies the production environment. In standard mode, this parameter specifies the development environment. You do not need to pass Env.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static DeleteAtomicIndexRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteAtomicIndexRequest self = new DeleteAtomicIndexRequest();
        return TeaModel.build(map, self);
    }

    public DeleteAtomicIndexRequest setAtomicIndexId(Long atomicIndexId) {
        this.atomicIndexId = atomicIndexId;
        return this;
    }
    public Long getAtomicIndexId() {
        return this.atomicIndexId;
    }

    public DeleteAtomicIndexRequest setDeleteComment(String deleteComment) {
        this.deleteComment = deleteComment;
        return this;
    }
    public String getDeleteComment() {
        return this.deleteComment;
    }

    public DeleteAtomicIndexRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public DeleteAtomicIndexRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public DeleteAtomicIndexRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
