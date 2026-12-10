// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictOrigin extends TeaModel {
    /**
     * <p>The modification time in ISO 8601 format, including the time zone. This is not the synchronization completion time and can be empty.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-17T17:00:02+08:00</p>
     */
    @NameInMap("gmtModified")
    public String gmtModified;

    /**
     * <p>The original business identifier of the origin, which is saved and returned as-is for newly detected objects without masking. The physical row ID is not returned.</p>
     * 
     * <strong>example:</strong>
     * <p>cms-contact-1001</p>
     */
    @NameInMap("identifier")
    public String identifier;

    /**
     * <p>The original name of the origin, which is saved and returned as-is for newly detected objects without masking and displayed as plain text.</p>
     * 
     * <strong>example:</strong>
     * <p>On-call contact</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The origin type of the independent or derived object, such as DIRECT_WEBHOOK or CONTACT_CALLBACK.</p>
     * 
     * <strong>example:</strong>
     * <p>CMS_CONTACT</p>
     */
    @NameInMap("originKind")
    public String originKind;

    public static AlertTargetConflictOrigin build(java.util.Map<String, ?> map) throws Exception {
        AlertTargetConflictOrigin self = new AlertTargetConflictOrigin();
        return TeaModel.build(map, self);
    }

    public AlertTargetConflictOrigin setGmtModified(String gmtModified) {
        this.gmtModified = gmtModified;
        return this;
    }
    public String getGmtModified() {
        return this.gmtModified;
    }

    public AlertTargetConflictOrigin setIdentifier(String identifier) {
        this.identifier = identifier;
        return this;
    }
    public String getIdentifier() {
        return this.identifier;
    }

    public AlertTargetConflictOrigin setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public AlertTargetConflictOrigin setOriginKind(String originKind) {
        this.originKind = originKind;
        return this;
    }
    public String getOriginKind() {
        return this.originKind;
    }

}
