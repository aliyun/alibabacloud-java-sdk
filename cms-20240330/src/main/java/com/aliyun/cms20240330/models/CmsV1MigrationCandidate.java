// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CmsV1MigrationCandidate extends TeaModel {
    /**
     * <p>源应用分组名称。</p>
     * 
     * <strong>example:</strong>
     * <p>order-service</p>
     */
    @NameInMap("groupName")
    public String groupName;

    /**
     * <p>来源分组当前迁移或接管状态。NOT_MIGRATED 表示未迁移，PROCESSING 表示处理中，MIGRATED 表示已完成迁移。历史任务缺少源只读证明时，可通过 rejectionReason 返回 NEEDS_REVIEW。</p>
     * 
     * <strong>example:</strong>
     * <p>PROCESSING</p>
     */
    @NameInMap("migrationStatus")
    public String migrationStatus;

    /**
     * <p>目标观测分组 ID。</p>
     * 
     * <strong>example:</strong>
     * <p>og-0123456789abcdef</p>
     */
    @NameInMap("observeGroupId")
    public String observeGroupId;

    /**
     * <p>源云监控 1.0 应用分组 ID。</p>
     * 
     * <strong>example:</strong>
     * <p>247675311</p>
     */
    @NameInMap("originGroupId")
    public String originGroupId;

    /**
     * <p>不可选择的原因。</p>
     * 
     * <strong>example:</strong>
     * <p>NEEDS_REVIEW</p>
     */
    @NameInMap("rejectionReason")
    public String rejectionReason;

    /**
     * <p>是否允许选择迁移。</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("selectable")
    public Boolean selectable;

    /**
     * <p>源 1.0 分组是否已持久只读。</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("sourceReadOnly")
    public Boolean sourceReadOnly;

    /**
     * <p>来源应用分组类型。custom 为自定义分组，tag 为标签分组，regMgr 为资源组分组。</p>
     * 
     * <strong>example:</strong>
     * <p>custom</p>
     */
    @NameInMap("sourceType")
    public String sourceType;

    /**
     * <p>目标观测分组名称。</p>
     * 
     * <strong>example:</strong>
     * <p>order-service</p>
     */
    @NameInMap("targetGroupName")
    public String targetGroupName;

    public static CmsV1MigrationCandidate build(java.util.Map<String, ?> map) throws Exception {
        CmsV1MigrationCandidate self = new CmsV1MigrationCandidate();
        return TeaModel.build(map, self);
    }

    public CmsV1MigrationCandidate setGroupName(String groupName) {
        this.groupName = groupName;
        return this;
    }
    public String getGroupName() {
        return this.groupName;
    }

    public CmsV1MigrationCandidate setMigrationStatus(String migrationStatus) {
        this.migrationStatus = migrationStatus;
        return this;
    }
    public String getMigrationStatus() {
        return this.migrationStatus;
    }

    public CmsV1MigrationCandidate setObserveGroupId(String observeGroupId) {
        this.observeGroupId = observeGroupId;
        return this;
    }
    public String getObserveGroupId() {
        return this.observeGroupId;
    }

    public CmsV1MigrationCandidate setOriginGroupId(String originGroupId) {
        this.originGroupId = originGroupId;
        return this;
    }
    public String getOriginGroupId() {
        return this.originGroupId;
    }

    public CmsV1MigrationCandidate setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
        return this;
    }
    public String getRejectionReason() {
        return this.rejectionReason;
    }

    public CmsV1MigrationCandidate setSelectable(Boolean selectable) {
        this.selectable = selectable;
        return this;
    }
    public Boolean getSelectable() {
        return this.selectable;
    }

    public CmsV1MigrationCandidate setSourceReadOnly(Boolean sourceReadOnly) {
        this.sourceReadOnly = sourceReadOnly;
        return this;
    }
    public Boolean getSourceReadOnly() {
        return this.sourceReadOnly;
    }

    public CmsV1MigrationCandidate setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public CmsV1MigrationCandidate setTargetGroupName(String targetGroupName) {
        this.targetGroupName = targetGroupName;
        return this;
    }
    public String getTargetGroupName() {
        return this.targetGroupName;
    }

}
