// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetTenantResponseBody extends TeaModel {
    /**
     * <p>The tenant ID and settings.</p>
     */
    @NameInMap("data")
    public GetTenantResponseBodyData data;

    /**
     * <p>The error code returned if the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidArgument</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned if the request fails.</p>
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
     * <p>The unique ID of the API request. Provide this ID when you troubleshoot API call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetTenantResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetTenantResponseBody self = new GetTenantResponseBody();
        return TeaModel.build(map, self);
    }

    public GetTenantResponseBody setData(GetTenantResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetTenantResponseBodyData getData() {
        return this.data;
    }

    public GetTenantResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetTenantResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetTenantResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetTenantResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetTenantResponseBodyData extends TeaModel {
        /**
         * <p>The tenant settings. The key represents the setting item, and the value is a Boolean value. true indicates that the setting is enabled, and false indicates that the setting is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;namespaceSchema&quot;:true,&quot;openStorage&quot;:false}</p>
         */
        @NameInMap("settings")
        public java.util.Map<String, Boolean> settings;

        /**
         * <p>The MaxCompute tenant ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("tenantId")
        public String tenantId;

        public static GetTenantResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetTenantResponseBodyData self = new GetTenantResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetTenantResponseBodyData setSettings(java.util.Map<String, Boolean> settings) {
            this.settings = settings;
            return this;
        }
        public java.util.Map<String, Boolean> getSettings() {
            return this.settings;
        }

        public GetTenantResponseBodyData setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

    }

}
