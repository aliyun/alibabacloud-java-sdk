// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class OfflineFactTableRequest extends TeaModel {
    /**
     * <p>必填，传事实表的 ModelId，可取自 CreateFactTable 或 ListLogicalTables 的 FACT 行。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223390</p>
     */
    @NameInMap("ModelId")
    public Long modelId;

    /**
     * <p>选填，下线原因或变更说明。最多 128 个字符，省略时使用空字符串。</p>
     * 
     * <strong>example:</strong>
     * <p>c21c3ac0a</p>
     */
    @NameInMap("OfflineComment")
    public String offlineComment;

    /**
     * <p>必填，操作所在的租户 ID。项目、业务板块及引用的模型必须属于该租户。后续查询和提交使用同一租户。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpTenantId")
    public Long opTenantId;

    /**
     * <p>选填，实际操作用户的 ID 字符串。操作后查询异步结果时，须保持操作用户一致。</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>必填，传目标项目的正整数 ID。基础模式操作生产环境，标准模式操作开发环境，无需另传 Env。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static OfflineFactTableRequest build(java.util.Map<String, ?> map) throws Exception {
        OfflineFactTableRequest self = new OfflineFactTableRequest();
        return TeaModel.build(map, self);
    }

    public OfflineFactTableRequest setModelId(Long modelId) {
        this.modelId = modelId;
        return this;
    }
    public Long getModelId() {
        return this.modelId;
    }

    public OfflineFactTableRequest setOfflineComment(String offlineComment) {
        this.offlineComment = offlineComment;
        return this;
    }
    public String getOfflineComment() {
        return this.offlineComment;
    }

    public OfflineFactTableRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public OfflineFactTableRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public OfflineFactTableRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
