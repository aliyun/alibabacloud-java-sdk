// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.modelstudio20260210.models;

import com.aliyun.tea.*;

public class DisableTelemetryRequest extends TeaModel {
    /**
     * <p>The language used to return business error messages. <code>zh-CN</code>: Chinese. <code>en-US</code>: English. Default value: <code>en-US</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>zh-CN</p>
     */
    @NameInMap("locale")
    public String locale;

    /**
     * <p>The resource ID. Currently, only <code>all</code> is supported, which indicates all models in the target workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>all</p>
     */
    @NameInMap("resourceId")
    public String resourceId;

    /**
     * <p>The resource type. Currently, only <code>model</code> is supported, which indicates a model.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>model</p>
     */
    @NameInMap("resourceType")
    public String resourceType;

    /**
     * <p>The telemetry type to disable. <code>AuditLog</code>: model audit logs. <code>InferenceLog</code>: model inference logs. You must disable inference logs before disabling audit logs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>InferenceLog</p>
     */
    @NameInMap("telemetryType")
    public String telemetryType;

    /**
     * <p>The ID of the workspace for which to disable model log telemetry.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ws-xxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("workspaceId")
    public String workspaceId;

    public static DisableTelemetryRequest build(java.util.Map<String, ?> map) throws Exception {
        DisableTelemetryRequest self = new DisableTelemetryRequest();
        return TeaModel.build(map, self);
    }

    public DisableTelemetryRequest setLocale(String locale) {
        this.locale = locale;
        return this;
    }
    public String getLocale() {
        return this.locale;
    }

    public DisableTelemetryRequest setResourceId(String resourceId) {
        this.resourceId = resourceId;
        return this;
    }
    public String getResourceId() {
        return this.resourceId;
    }

    public DisableTelemetryRequest setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }
    public String getResourceType() {
        return this.resourceType;
    }

    public DisableTelemetryRequest setTelemetryType(String telemetryType) {
        this.telemetryType = telemetryType;
        return this;
    }
    public String getTelemetryType() {
        return this.telemetryType;
    }

    public DisableTelemetryRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
