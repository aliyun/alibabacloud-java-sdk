// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListUsersInfoByProjectResponseBody extends TeaModel {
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
     * <p>The HTTP status code returned for an error response, such as a parameter validation failure.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The ID of the request. You can use the request ID to query request logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The list of project members.</p>
     */
    @NameInMap("userInfo")
    public java.util.List<ListUsersInfoByProjectResponseBodyUserInfo> userInfo;

    public static ListUsersInfoByProjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListUsersInfoByProjectResponseBody self = new ListUsersInfoByProjectResponseBody();
        return TeaModel.build(map, self);
    }

    public ListUsersInfoByProjectResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListUsersInfoByProjectResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListUsersInfoByProjectResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListUsersInfoByProjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListUsersInfoByProjectResponseBody setUserInfo(java.util.List<ListUsersInfoByProjectResponseBodyUserInfo> userInfo) {
        this.userInfo = userInfo;
        return this;
    }
    public java.util.List<ListUsersInfoByProjectResponseBodyUserInfo> getUserInfo() {
        return this.userInfo;
    }

    public static class ListUsersInfoByProjectResponseBodyUserInfo extends TeaModel {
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

        public static ListUsersInfoByProjectResponseBodyUserInfo build(java.util.Map<String, ?> map) throws Exception {
            ListUsersInfoByProjectResponseBodyUserInfo self = new ListUsersInfoByProjectResponseBodyUserInfo();
            return TeaModel.build(map, self);
        }

        public ListUsersInfoByProjectResponseBodyUserInfo setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListUsersInfoByProjectResponseBodyUserInfo setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

}
