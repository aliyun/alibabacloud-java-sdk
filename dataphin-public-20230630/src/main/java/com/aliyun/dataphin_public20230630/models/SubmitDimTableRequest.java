// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class SubmitDimTableRequest extends TeaModel {
    /**
     * <p>Required. The ModelId of the dimension table. You can obtain this value from the DIM row returned by the CreateDimTable or ListLogicalTables operation.</p>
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
     * <p>Required. The positive integer ID of the target project. In Basic mode, the operation is performed in the production environment. In Standard mode, the operation is performed in the development environment. You do not need to specify the Env parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>Optional. The reason for submission or description of changes. The value can be up to 128 characters in length. If this parameter is omitted, an empty string is used.</p>
     * 
     * <strong>example:</strong>
     * <p>c21c3ac0a</p>
     */
    @NameInMap("SubmitComment")
    public String submitComment;

    public static SubmitDimTableRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitDimTableRequest self = new SubmitDimTableRequest();
        return TeaModel.build(map, self);
    }

    public SubmitDimTableRequest setModelId(Long modelId) {
        this.modelId = modelId;
        return this;
    }
    public Long getModelId() {
        return this.modelId;
    }

    public SubmitDimTableRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public SubmitDimTableRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public SubmitDimTableRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public SubmitDimTableRequest setSubmitComment(String submitComment) {
        this.submitComment = submitComment;
        return this;
    }
    public String getSubmitComment() {
        return this.submitComment;
    }

}
