// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.modelstudio20260210.models;

import com.aliyun.tea.*;

public class EnableTelemetryRequest extends TeaModel {
    /**
     * <p>The language of the returned business error messages. Valid values: <code>zh-CN</code> (Chinese) and <code>en-US</code> (English). Default value: <code>en-US</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>zh-CN</p>
     */
    @NameInMap("locale")
    public String locale;

    /**
     * <p>The resource ID. Only <code>all</code> is supported, which indicates all models in the target workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>all</p>
     */
    @NameInMap("resourceId")
    public String resourceId;

    /**
     * <p>The resource type. Only <code>model</code> is supported, which indicates a model.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>model</p>
     */
    @NameInMap("resourceType")
    public String resourceType;

    /**
     * <p>The telemetry type. Valid values: <code>AuditLog</code> for model audit logs, and <code>InferenceLog</code> for model inference logs. You must enable audit logs before enabling inference logs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>AuditLog</p>
     */
    @NameInMap("telemetryType")
    public String telemetryType;

    /**
     * <p>The ID of the workspace for which you want to enable model log telemetry.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ws-xxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("workspaceId")
    public String workspaceId;

    public static EnableTelemetryRequest build(java.util.Map<String, ?> map) throws Exception {
        EnableTelemetryRequest self = new EnableTelemetryRequest();
        return TeaModel.build(map, self);
    }

    public EnableTelemetryRequest setLocale(String locale) {
        this.locale = locale;
        return this;
    }
    public String getLocale() {
        return this.locale;
    }

    public EnableTelemetryRequest setResourceId(String resourceId) {
        this.resourceId = resourceId;
        return this;
    }
    public String getResourceId() {
        return this.resourceId;
    }

    public EnableTelemetryRequest setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }
    public String getResourceType() {
        return this.resourceType;
    }

    public EnableTelemetryRequest setTelemetryType(String telemetryType) {
        this.telemetryType = telemetryType;
        return this;
    }
    public String getTelemetryType() {
        return this.telemetryType;
    }

    public EnableTelemetryRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
