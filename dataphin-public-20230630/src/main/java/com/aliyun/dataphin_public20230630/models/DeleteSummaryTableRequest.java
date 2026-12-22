// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class DeleteSummaryTableRequest extends TeaModel {
    /**
     * <p>Optional. The deletion reason or change description. Up to 128 characters. An empty string is used if omitted.</p>
     * 
     * <strong>example:</strong>
     * <p>c21c3ac0a</p>
     */
    @NameInMap("DeleteComment")
    public String deleteComment;

    /**
     * <p>Required. Use the ModelId from ListSummaryTables to specify the target aggregate table. Do not pass a derived metric ID or statistical granularity ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223553</p>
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
     * <p>Required. Pass the ProjectId of the aggregate table from ListSummaryTables or GetSummaryTable. Do not pass BizUnitId or other project IDs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static DeleteSummaryTableRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteSummaryTableRequest self = new DeleteSummaryTableRequest();
        return TeaModel.build(map, self);
    }

    public DeleteSummaryTableRequest setDeleteComment(String deleteComment) {
        this.deleteComment = deleteComment;
        return this;
    }
    public String getDeleteComment() {
        return this.deleteComment;
    }

    public DeleteSummaryTableRequest setModelId(Long modelId) {
        this.modelId = modelId;
        return this;
    }
    public Long getModelId() {
        return this.modelId;
    }

    public DeleteSummaryTableRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public DeleteSummaryTableRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public DeleteSummaryTableRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
