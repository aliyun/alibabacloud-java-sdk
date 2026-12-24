// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CmsV1MigrationPreview extends TeaModel {
    /**
     * <p>名称和资源支持等分项检查结果。</p>
     */
    @NameInMap("checks")
    public java.util.List<CmsV1MigrationCheck> checks;

    /**
     * <p>源应用分组名称。</p>
     * 
     * <strong>example:</strong>
     * <p>order-service</p>
     */
    @NameInMap("groupName")
    public String groupName;

    /**
     * <p>是否通过预检。</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("migratable")
    public Boolean migratable;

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
     * <p>预检失败原因。</p>
     * 
     * <strong>example:</strong>
     * <p>NAME_INVALID</p>
     */
    @NameInMap("reason")
    public String reason;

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

    public static CmsV1MigrationPreview build(java.util.Map<String, ?> map) throws Exception {
        CmsV1MigrationPreview self = new CmsV1MigrationPreview();
        return TeaModel.build(map, self);
    }

    public CmsV1MigrationPreview setChecks(java.util.List<CmsV1MigrationCheck> checks) {
        this.checks = checks;
        return this;
    }
    public java.util.List<CmsV1MigrationCheck> getChecks() {
        return this.checks;
    }

    public CmsV1MigrationPreview setGroupName(String groupName) {
        this.groupName = groupName;
        return this;
    }
    public String getGroupName() {
        return this.groupName;
    }

    public CmsV1MigrationPreview setMigratable(Boolean migratable) {
        this.migratable = migratable;
        return this;
    }
    public Boolean getMigratable() {
        return this.migratable;
    }

    public CmsV1MigrationPreview setObserveGroupId(String observeGroupId) {
        this.observeGroupId = observeGroupId;
        return this;
    }
    public String getObserveGroupId() {
        return this.observeGroupId;
    }

    public CmsV1MigrationPreview setOriginGroupId(String originGroupId) {
        this.originGroupId = originGroupId;
        return this;
    }
    public String getOriginGroupId() {
        return this.originGroupId;
    }

    public CmsV1MigrationPreview setReason(String reason) {
        this.reason = reason;
        return this;
    }
    public String getReason() {
        return this.reason;
    }

    public CmsV1MigrationPreview setSourceReadOnly(Boolean sourceReadOnly) {
        this.sourceReadOnly = sourceReadOnly;
        return this;
    }
    public Boolean getSourceReadOnly() {
        return this.sourceReadOnly;
    }

    public CmsV1MigrationPreview setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public CmsV1MigrationPreview setTargetGroupName(String targetGroupName) {
        this.targetGroupName = targetGroupName;
        return this;
    }
    public String getTargetGroupName() {
        return this.targetGroupName;
    }

}
