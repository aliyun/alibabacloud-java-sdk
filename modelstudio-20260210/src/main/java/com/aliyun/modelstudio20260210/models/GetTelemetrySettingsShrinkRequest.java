// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.modelstudio20260210.models;

import com.aliyun.tea.*;

public class GetTelemetrySettingsShrinkRequest extends TeaModel {
    /**
     * <p>The language used for returning business error messages. Valid values:</p>
     * <ul>
     * <li><code>zh-CN</code>: Chinese.</li>
     * <li><code>en-US</code>: English.
     * Default value: <code>en-US</code>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh-CN</p>
     */
    @NameInMap("locale")
    public String locale;

    /**
     * <p>The array of resource IDs to query. Currently, only the JSON array <code>[&quot;all&quot;]</code> is supported. The array length is fixed to 1, which indicates all models. Pass the value as an array without wrapping it in extra JSON string quotes.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;all&quot;]</p>
     */
    @NameInMap("resourceIds")
    public String resourceIdsShrink;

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
     * <p>The observability type to query. Valid values:</p>
     * <ul>
     * <li><code>AuditLog</code>: model audit logs.</li>
     * <li><code>InferenceLog</code>: model inference logs.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>AuditLog</p>
     */
    @NameInMap("telemetryType")
    public String telemetryType;

    /**
     * <p>The workspace ID used for authentication and determining the query scope. A sub-workspace queries only its own configurations. A main workspace may query configurations of multiple workspaces under the account. Refer to the workspaceId in the returned records.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ws-xxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("workspaceId")
    public String workspaceId;

    public static GetTelemetrySettingsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        GetTelemetrySettingsShrinkRequest self = new GetTelemetrySettingsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public GetTelemetrySettingsShrinkRequest setLocale(String locale) {
        this.locale = locale;
        return this;
    }
    public String getLocale() {
        return this.locale;
    }

    public GetTelemetrySettingsShrinkRequest setResourceIdsShrink(String resourceIdsShrink) {
        this.resourceIdsShrink = resourceIdsShrink;
        return this;
    }
    public String getResourceIdsShrink() {
        return this.resourceIdsShrink;
    }

    public GetTelemetrySettingsShrinkRequest setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }
    public String getResourceType() {
        return this.resourceType;
    }

    public GetTelemetrySettingsShrinkRequest setTelemetryType(String telemetryType) {
        this.telemetryType = telemetryType;
        return this;
    }
    public String getTelemetryType() {
        return this.telemetryType;
    }

    public GetTelemetrySettingsShrinkRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
