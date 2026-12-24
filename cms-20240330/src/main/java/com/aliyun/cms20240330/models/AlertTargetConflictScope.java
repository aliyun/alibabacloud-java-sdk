// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictScope extends TeaModel {
    /**
     * <p>固定为 CONTACT、CONTACT_GROUP、ALERT_ROBOT、WEBHOOK，字符串数组，不含排班。</p>
     */
    @NameInMap("objectTypes")
    public java.util.List<String> objectTypes;

    /**
     * <p>布尔值，本期不承诺整户单瞬间快照，读取起止时间仍单独提供。</p>
     */
    @NameInMap("snapshotConsistentAcrossDetection")
    public Boolean snapshotConsistentAcrossDetection;

    /**
     * <p>固定为 CMS、ARMS，类型为字符串数组。</p>
     */
    @NameInMap("sourceSystems")
    public java.util.List<String> sourceSystems;

    /**
     * <p>固定为 OBS，表示 CMS 2.0 对照对象。</p>
     */
    @NameInMap("targetSystem")
    public String targetSystem;

    /**
     * <p>布尔值，本期固定账号完整范围，不按工作空间过滤。</p>
     */
    @NameInMap("workspaceFiltered")
    public Boolean workspaceFiltered;

    public static AlertTargetConflictScope build(java.util.Map<String, ?> map) throws Exception {
        AlertTargetConflictScope self = new AlertTargetConflictScope();
        return TeaModel.build(map, self);
    }

    public AlertTargetConflictScope setObjectTypes(java.util.List<String> objectTypes) {
        this.objectTypes = objectTypes;
        return this;
    }
    public java.util.List<String> getObjectTypes() {
        return this.objectTypes;
    }

    public AlertTargetConflictScope setSnapshotConsistentAcrossDetection(Boolean snapshotConsistentAcrossDetection) {
        this.snapshotConsistentAcrossDetection = snapshotConsistentAcrossDetection;
        return this;
    }
    public Boolean getSnapshotConsistentAcrossDetection() {
        return this.snapshotConsistentAcrossDetection;
    }

    public AlertTargetConflictScope setSourceSystems(java.util.List<String> sourceSystems) {
        this.sourceSystems = sourceSystems;
        return this;
    }
    public java.util.List<String> getSourceSystems() {
        return this.sourceSystems;
    }

    public AlertTargetConflictScope setTargetSystem(String targetSystem) {
        this.targetSystem = targetSystem;
        return this;
    }
    public String getTargetSystem() {
        return this.targetSystem;
    }

    public AlertTargetConflictScope setWorkspaceFiltered(Boolean workspaceFiltered) {
        this.workspaceFiltered = workspaceFiltered;
        return this;
    }
    public Boolean getWorkspaceFiltered() {
        return this.workspaceFiltered;
    }

}
