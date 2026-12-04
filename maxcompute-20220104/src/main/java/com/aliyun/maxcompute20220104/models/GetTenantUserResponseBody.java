// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetTenantUserResponseBody extends TeaModel {
    /**
     * <p>The business data of the queried tenant user.</p>
     */
    @NameInMap("data")
    public GetTenantUserResponseBodyData data;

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
     * <p>The unique identifier of the API request, which can be used to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetTenantUserResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetTenantUserResponseBody self = new GetTenantUserResponseBody();
        return TeaModel.build(map, self);
    }

    public GetTenantUserResponseBody setData(GetTenantUserResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetTenantUserResponseBodyData getData() {
        return this.data;
    }

    public GetTenantUserResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetTenantUserResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetTenantUserResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetTenantUserResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetTenantUserResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the user account in the MaxCompute tenant.</p>
         * 
         * <strong>example:</strong>
         * <p>100931896542****</p>
         */
        @NameInMap("accountId")
        public String accountId;

        /**
         * <p>The account name of the tenant user.</p>
         * 
         * <strong>example:</strong>
         * <p>RAM$example:analytics_reader</p>
         */
        @NameInMap("accountName")
        public String accountName;

        /**
         * <p>The account type of the tenant user. A value of sub indicates a RAM user.</p>
         * 
         * <strong>example:</strong>
         * <p>sub</p>
         */
        @NameInMap("accountType")
        public String accountType;

        /**
         * <p>The display name of the tenant user.</p>
         * 
         * <strong>example:</strong>
         * <p>analytics_reader</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The list of role names associated with the tenant user.</p>
         */
        @NameInMap("roles")
        public java.util.List<String> roles;

        /**
         * <p>The ID of the MaxCompute tenant to which the user belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>mc-tenant-123456</p>
         */
        @NameInMap("tenantId")
        public String tenantId;

        public static GetTenantUserResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetTenantUserResponseBodyData self = new GetTenantUserResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetTenantUserResponseBodyData setAccountId(String accountId) {
            this.accountId = accountId;
            return this;
        }
        public String getAccountId() {
            return this.accountId;
        }

        public GetTenantUserResponseBodyData setAccountName(String accountName) {
            this.accountName = accountName;
            return this;
        }
        public String getAccountName() {
            return this.accountName;
        }

        public GetTenantUserResponseBodyData setAccountType(String accountType) {
            this.accountType = accountType;
            return this;
        }
        public String getAccountType() {
            return this.accountType;
        }

        public GetTenantUserResponseBodyData setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetTenantUserResponseBodyData setRoles(java.util.List<String> roles) {
            this.roles = roles;
            return this;
        }
        public java.util.List<String> getRoles() {
            return this.roles;
        }

        public GetTenantUserResponseBodyData setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

    }

}
