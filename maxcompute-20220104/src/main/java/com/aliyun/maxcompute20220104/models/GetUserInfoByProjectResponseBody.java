// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetUserInfoByProjectResponseBody extends TeaModel {
    /**
     * <p>The information about the specified project member.</p>
     */
    @NameInMap("data")
    public GetUserInfoByProjectResponseBodyData data;

    /**
     * <p>The error code returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>ILLEGAL_ARGUMENT</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>projectName cannot be empty</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code returned for an error response. The example value indicates a parameter validation failure.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The ID of the request. You can use this ID to query request logs and locate exceptions.</p>
     * 
     * <strong>example:</strong>
     * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetUserInfoByProjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetUserInfoByProjectResponseBody self = new GetUserInfoByProjectResponseBody();
        return TeaModel.build(map, self);
    }

    public GetUserInfoByProjectResponseBody setData(GetUserInfoByProjectResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetUserInfoByProjectResponseBodyData getData() {
        return this.data;
    }

    public GetUserInfoByProjectResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetUserInfoByProjectResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetUserInfoByProjectResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetUserInfoByProjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetUserInfoByProjectResponseBodyData extends TeaModel {
        /**
         * <p>The user ID of the project member.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The name of the user in the project.</p>
         * 
         * <strong>example:</strong>
         * <p>RAM$example_account:example_user</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The security level of the project member.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("securityLevel")
        public Integer securityLevel;

        public static GetUserInfoByProjectResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetUserInfoByProjectResponseBodyData self = new GetUserInfoByProjectResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetUserInfoByProjectResponseBodyData setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetUserInfoByProjectResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetUserInfoByProjectResponseBodyData setSecurityLevel(Integer securityLevel) {
            this.securityLevel = securityLevel;
            return this;
        }
        public Integer getSecurityLevel() {
            return this.securityLevel;
        }

    }

}
