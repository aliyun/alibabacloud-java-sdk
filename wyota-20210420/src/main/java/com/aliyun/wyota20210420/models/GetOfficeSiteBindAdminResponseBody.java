// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class GetOfficeSiteBindAdminResponseBody extends TeaModel {
    /**
     * <p>The status code that indicates the business processing result. If the call fails, you can use this code along with the error message for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>PARAM_ERROR</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The administrator records associated with the workspace.</p>
     */
    @NameInMap("Data")
    public GetOfficeSiteBindAdminResponseBodyData data;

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
     * <p>Indicates whether the call was successful. Valid values:</p>
     * <ul>
     * <li>true: The call was successful.</li>
     * <li>false: The call failed.</li>
     * </ul>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetOfficeSiteBindAdminResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetOfficeSiteBindAdminResponseBody self = new GetOfficeSiteBindAdminResponseBody();
        return TeaModel.build(map, self);
    }

    public GetOfficeSiteBindAdminResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetOfficeSiteBindAdminResponseBody setData(GetOfficeSiteBindAdminResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetOfficeSiteBindAdminResponseBodyData getData() {
        return this.data;
    }

    public GetOfficeSiteBindAdminResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetOfficeSiteBindAdminResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetOfficeSiteBindAdminResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetOfficeSiteBindAdminResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetOfficeSiteBindAdminResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the administrator user associated with the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>user-001</p>
         */
        @NameInMap("EndUserId")
        public String endUserId;

        public static GetOfficeSiteBindAdminResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetOfficeSiteBindAdminResponseBodyData self = new GetOfficeSiteBindAdminResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetOfficeSiteBindAdminResponseBodyData setEndUserId(String endUserId) {
            this.endUserId = endUserId;
            return this;
        }
        public String getEndUserId() {
            return this.endUserId;
        }

    }

}
