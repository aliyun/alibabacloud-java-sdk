// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.modelstudio20260210.models;

import com.aliyun.tea.*;

public class GetTelemetryStoreInstanceRequest extends TeaModel {
    /**
     * <p>The language used to return business error messages. Valid values: <code>zh-CN</code> for Chinese and <code>en-US</code> for English. Default value: <code>en-US</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>zh-CN</p>
     */
    @NameInMap("locale")
    public String locale;

    /**
     * <p>The log storage type to query or initialize. Valid values: <code>ModelAuditLog</code> for model audit logs and <code>ModelInferenceLog</code> for model inference logs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ModelAuditLog</p>
     */
    @NameInMap("serviceType")
    public String serviceType;

    /**
     * <p>The workspace ID, which is used for workspace authentication and call context. Model log storage instances are shared by the current account, service region, and log type, and are not independently created for each workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ws-xxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("workspaceId")
    public String workspaceId;

    public static GetTelemetryStoreInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        GetTelemetryStoreInstanceRequest self = new GetTelemetryStoreInstanceRequest();
        return TeaModel.build(map, self);
    }

    public GetTelemetryStoreInstanceRequest setLocale(String locale) {
        this.locale = locale;
        return this;
    }
    public String getLocale() {
        return this.locale;
    }

    public GetTelemetryStoreInstanceRequest setServiceType(String serviceType) {
        this.serviceType = serviceType;
        return this;
    }
    public String getServiceType() {
        return this.serviceType;
    }

    public GetTelemetryStoreInstanceRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
