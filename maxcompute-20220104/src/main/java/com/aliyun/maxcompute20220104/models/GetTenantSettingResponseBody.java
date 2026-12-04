// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetTenantSettingResponseBody extends TeaModel {
    /**
     * <p>The keys are tenant settings, and the values are Boolean values. true indicates that the setting is enabled, and false indicates that the setting is disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;namespaceSchema&quot;:true,&quot;openStorage&quot;:false}</p>
     */
    @NameInMap("data")
    public java.util.Map<String, Boolean> data;

    /**
     * <p>The error code returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidArgument</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>The specified parameter is invalid.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier of the API request. Provide this identifier when troubleshooting call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetTenantSettingResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetTenantSettingResponseBody self = new GetTenantSettingResponseBody();
        return TeaModel.build(map, self);
    }

    public GetTenantSettingResponseBody setData(java.util.Map<String, Boolean> data) {
        this.data = data;
        return this;
    }
    public java.util.Map<String, Boolean> getData() {
        return this.data;
    }

    public GetTenantSettingResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetTenantSettingResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetTenantSettingResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetTenantSettingResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
