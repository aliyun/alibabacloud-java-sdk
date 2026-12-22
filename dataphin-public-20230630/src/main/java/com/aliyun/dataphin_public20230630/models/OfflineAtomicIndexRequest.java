// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class OfflineAtomicIndexRequest extends TeaModel {
    /**
     * <p>Required. The ID of the native or derived atomic metric. You can obtain the ID from ListAtomicIndex. Do not pass a derived metric ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223528</p>
     */
    @NameInMap("AtomicIndexId")
    public Long atomicIndexId;

    /**
     * <p>Optional. The reason for taking the metric offline or the change description. Maximum 128 characters. If omitted, an empty string is used.</p>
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
     * <p>Required. The positive integer ID of the target project. In basic mode, the operation is performed in the production environment. In standard mode, the operation is performed in the development environment. You do not need to specify Env.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static OfflineAtomicIndexRequest build(java.util.Map<String, ?> map) throws Exception {
        OfflineAtomicIndexRequest self = new OfflineAtomicIndexRequest();
        return TeaModel.build(map, self);
    }

    public OfflineAtomicIndexRequest setAtomicIndexId(Long atomicIndexId) {
        this.atomicIndexId = atomicIndexId;
        return this;
    }
    public Long getAtomicIndexId() {
        return this.atomicIndexId;
    }

    public OfflineAtomicIndexRequest setOfflineComment(String offlineComment) {
        this.offlineComment = offlineComment;
        return this;
    }
    public String getOfflineComment() {
        return this.offlineComment;
    }

    public OfflineAtomicIndexRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public OfflineAtomicIndexRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public OfflineAtomicIndexRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
