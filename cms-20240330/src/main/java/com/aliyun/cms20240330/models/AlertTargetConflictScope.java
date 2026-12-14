// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictScope extends TeaModel {
    /**
     * <p>The list of object types, which is fixed to CONTACT, CONTACT_GROUP, ALERT_ROBOT, and WEBHOOK, returned as a string array and excluding on-call schedules.</p>
     */
    @NameInMap("objectTypes")
    public java.util.List<String> objectTypes;

    /**
     * <p>The Boolean value that indicates whether a consistent snapshot is guaranteed during detection. For the current phase, an instantaneous snapshot for the entire account is not guaranteed, and the read start and end times are provided separately.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("snapshotConsistentAcrossDetection")
    public Boolean snapshotConsistentAcrossDetection;

    /**
     * <p>The list of source systems, which is fixed to CMS and ARMS and returned as a string array.</p>
     */
    @NameInMap("sourceSystems")
    public java.util.List<String> sourceSystems;

    /**
     * <p>The target system, which is fixed to OBS and represents the reference object for CMS 2.0.</p>
     * 
     * <strong>example:</strong>
     * <p>OBS</p>
     */
    @NameInMap("targetSystem")
    public String targetSystem;

    /**
     * <p>The Boolean value that indicates whether to filter by workspace. For the current phase, this is fixed to the full account scope and is not filtered by workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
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
