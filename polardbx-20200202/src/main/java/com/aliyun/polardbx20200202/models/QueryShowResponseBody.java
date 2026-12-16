// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardbx20200202.models;

import com.aliyun.tea.*;

public class QueryShowResponseBody extends TeaModel {
    /**
     * <p>The diagnostic details returned when the request is denied by the permission check.</p>
     */
    @NameInMap("AccessDeniedDetail")
    public QueryShowResponseBodyAccessDeniedDetail accessDeniedDetail;

    /**
     * <p>The results on the current page. Each object in the array represents a row, and the field names are the column names returned by the kernel. The columns vary based on the query type and Milvus version. SQL NULL values are represented as the character string <code>&quot;null&quot;</code>. If no results are found, an empty array is returned.</p>
     */
    @NameInMap("Data")
    public java.util.List<java.util.Map<String, ?>> data;

    /**
     * <p>The message returned for the call. This parameter can be an empty string if the call is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Unable to connect to the instance</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The page number returned in the current response.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The maximum number of rows per page for the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID, which is used to troubleshoot the call.</p>
     * 
     * <strong>example:</strong>
     * <p>1090E608-D26F-5A08-BAE3-80D350E9FE20</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The total number of rows returned for the current query.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalNumber")
    public Integer totalNumber;

    public static QueryShowResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryShowResponseBody self = new QueryShowResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryShowResponseBody setAccessDeniedDetail(QueryShowResponseBodyAccessDeniedDetail accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public QueryShowResponseBodyAccessDeniedDetail getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public QueryShowResponseBody setData(java.util.List<java.util.Map<String, ?>> data) {
        this.data = data;
        return this;
    }
    public java.util.List<java.util.Map<String, ?>> getData() {
        return this.data;
    }

    public QueryShowResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public QueryShowResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public QueryShowResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public QueryShowResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QueryShowResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public QueryShowResponseBody setTotalNumber(Integer totalNumber) {
        this.totalNumber = totalNumber;
        return this;
    }
    public Integer getTotalNumber() {
        return this.totalNumber;
    }

    public static class QueryShowResponseBodyAccessDeniedDetail extends TeaModel {
        /**
         * <p>The operation checked during authentication.</p>
         * 
         * <strong>example:</strong>
         * <p>polardbx:QueryShow</p>
         */
        @NameInMap("AuthAction")
        public String authAction;

        /**
         * <p>The type of the identity that initiated the call.</p>
         * 
         * <strong>example:</strong>
         * <p>SubUser</p>
         */
        @NameInMap("AuthPrincipalType")
        public String authPrincipalType;

        /**
         * <p>The encoded message used for RAM permission diagnostics.</p>
         * 
         * <strong>example:</strong>
         * <p>AQIBIAAAAMDAbkn...jHF4TLvjT8hp17I0RFKObkV4=</p>
         */
        @NameInMap("EncodedDiagnosticMessage")
        public String encodedDiagnosticMessage;

        /**
         * <p>The type of the permission denial.</p>
         * 
         * <strong>example:</strong>
         * <p>ImplicitDeny</p>
         */
        @NameInMap("NoPermissionType")
        public String noPermissionType;

        /**
         * <p>The type of the policy that caused the denial.</p>
         * 
         * <strong>example:</strong>
         * <p>AccountLevelIdentityBasedPolicy</p>
         */
        @NameInMap("PolicyType")
        public String policyType;

        public static QueryShowResponseBodyAccessDeniedDetail build(java.util.Map<String, ?> map) throws Exception {
            QueryShowResponseBodyAccessDeniedDetail self = new QueryShowResponseBodyAccessDeniedDetail();
            return TeaModel.build(map, self);
        }

        public QueryShowResponseBodyAccessDeniedDetail setAuthAction(String authAction) {
            this.authAction = authAction;
            return this;
        }
        public String getAuthAction() {
            return this.authAction;
        }

        public QueryShowResponseBodyAccessDeniedDetail setAuthPrincipalType(String authPrincipalType) {
            this.authPrincipalType = authPrincipalType;
            return this;
        }
        public String getAuthPrincipalType() {
            return this.authPrincipalType;
        }

        public QueryShowResponseBodyAccessDeniedDetail setEncodedDiagnosticMessage(String encodedDiagnosticMessage) {
            this.encodedDiagnosticMessage = encodedDiagnosticMessage;
            return this;
        }
        public String getEncodedDiagnosticMessage() {
            return this.encodedDiagnosticMessage;
        }

        public QueryShowResponseBodyAccessDeniedDetail setNoPermissionType(String noPermissionType) {
            this.noPermissionType = noPermissionType;
            return this;
        }
        public String getNoPermissionType() {
            return this.noPermissionType;
        }

        public QueryShowResponseBodyAccessDeniedDetail setPolicyType(String policyType) {
            this.policyType = policyType;
            return this;
        }
        public String getPolicyType() {
            return this.policyType;
        }

    }

}
