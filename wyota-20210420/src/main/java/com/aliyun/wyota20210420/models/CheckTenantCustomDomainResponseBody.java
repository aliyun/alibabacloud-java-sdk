// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class CheckTenantCustomDomainResponseBody extends TeaModel {
    /**
     * <p>The status code that indicates the business processing result. If the call fails, you can use this code and the error message for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>PARAM_ERROR</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The query results for the custom domain name enablement status.</p>
     */
    @NameInMap("Data")
    public CheckTenantCustomDomainResponseBodyData data;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The error message returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>parameter error</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID used to trace the call.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call is successful. A value of true indicates success, and a value of false indicates failure.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static CheckTenantCustomDomainResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CheckTenantCustomDomainResponseBody self = new CheckTenantCustomDomainResponseBody();
        return TeaModel.build(map, self);
    }

    public CheckTenantCustomDomainResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CheckTenantCustomDomainResponseBody setData(CheckTenantCustomDomainResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CheckTenantCustomDomainResponseBodyData getData() {
        return this.data;
    }

    public CheckTenantCustomDomainResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CheckTenantCustomDomainResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CheckTenantCustomDomainResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CheckTenantCustomDomainResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CheckTenantCustomDomainResponseBodyData extends TeaModel {
        /**
         * <p>Indicates whether custom domain names are enabled.</p>
         */
        @NameInMap("EnabledCustomDomain")
        public Boolean enabledCustomDomain;

        public static CheckTenantCustomDomainResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CheckTenantCustomDomainResponseBodyData self = new CheckTenantCustomDomainResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CheckTenantCustomDomainResponseBodyData setEnabledCustomDomain(Boolean enabledCustomDomain) {
            this.enabledCustomDomain = enabledCustomDomain;
            return this;
        }
        public Boolean getEnabledCustomDomain() {
            return this.enabledCustomDomain;
        }

    }

}
