// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class OfflineBizConditionRequest extends TeaModel {
    /**
     * <p>Required. The ID of the basic or composite business condition. You can obtain the ID from the creation result or by calling ListBizCondition.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223532</p>
     */
    @NameInMap("BizConditionId")
    public Long bizConditionId;

    /**
     * <p>Optional. The reason for taking the business condition offline or the change description. The value can be up to 128 characters in length. If this parameter is not specified, an empty string is used.</p>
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
     * <p>Required. The positive integer ID of the target project. In basic mode, this parameter specifies the production environment. In standard mode, this parameter specifies the development environment. You do not need to specify Env.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static OfflineBizConditionRequest build(java.util.Map<String, ?> map) throws Exception {
        OfflineBizConditionRequest self = new OfflineBizConditionRequest();
        return TeaModel.build(map, self);
    }

    public OfflineBizConditionRequest setBizConditionId(Long bizConditionId) {
        this.bizConditionId = bizConditionId;
        return this;
    }
    public Long getBizConditionId() {
        return this.bizConditionId;
    }

    public OfflineBizConditionRequest setOfflineComment(String offlineComment) {
        this.offlineComment = offlineComment;
        return this;
    }
    public String getOfflineComment() {
        return this.offlineComment;
    }

    public OfflineBizConditionRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public OfflineBizConditionRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public OfflineBizConditionRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
