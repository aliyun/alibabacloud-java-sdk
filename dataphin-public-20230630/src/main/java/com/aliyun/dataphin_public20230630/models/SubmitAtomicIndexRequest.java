// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class SubmitAtomicIndexRequest extends TeaModel {
    /**
     * <p>Required. The ID of the native or derived atomic metric. You can obtain the ID from the ListAtomicIndex operation. You cannot pass the ID of a derived metric.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223528</p>
     */
    @NameInMap("AtomicIndexId")
    public Long atomicIndexId;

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
     * <p>Required. The positive integer ID of the target project. In basic mode, the operation is performed in the production environment. In standard mode, the operation is performed in the development environment. You do not need to pass the Env parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>Optional. The reason for submission or change description. The value can be up to 128 characters in length. If this parameter is omitted, an empty string is used.</p>
     * 
     * <strong>example:</strong>
     * <p>c21c3ac0a</p>
     */
    @NameInMap("SubmitComment")
    public String submitComment;

    public static SubmitAtomicIndexRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitAtomicIndexRequest self = new SubmitAtomicIndexRequest();
        return TeaModel.build(map, self);
    }

    public SubmitAtomicIndexRequest setAtomicIndexId(Long atomicIndexId) {
        this.atomicIndexId = atomicIndexId;
        return this;
    }
    public Long getAtomicIndexId() {
        return this.atomicIndexId;
    }

    public SubmitAtomicIndexRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public SubmitAtomicIndexRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public SubmitAtomicIndexRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public SubmitAtomicIndexRequest setSubmitComment(String submitComment) {
        this.submitComment = submitComment;
        return this;
    }
    public String getSubmitComment() {
        return this.submitComment;
    }

}
