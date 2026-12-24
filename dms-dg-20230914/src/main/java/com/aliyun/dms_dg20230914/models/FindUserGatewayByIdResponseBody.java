// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_dg20230914.models;

import com.aliyun.tea.*;

public class FindUserGatewayByIdResponseBody extends TeaModel {
    /**
     * <p>The details of the access denial.</p>
     */
    @NameInMap("AccessDeniedDetail")
    public FindUserGatewayByIdResponseBodyAccessDeniedDetail accessDeniedDetail;

    /**
     * <p>The response code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>Gateway exception, please launch local dg first</p>
     */
    @NameInMap("ErrorMsg")
    public String errorMsg;

    /**
     * <p>The gateway details.</p>
     */
    @NameInMap("Gateway")
    public FindUserGatewayByIdResponseBodyGateway gateway;

    /**
     * <p>The request ID, which is used to locate logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>41FC4DFE-EA8A-5A56-A16C-F607C3409C79</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Specifies whether the request is successful. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The request is successful.                                 </li>
     * <li><strong>false</strong>: The request fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static FindUserGatewayByIdResponseBody build(java.util.Map<String, ?> map) throws Exception {
        FindUserGatewayByIdResponseBody self = new FindUserGatewayByIdResponseBody();
        return TeaModel.build(map, self);
    }

    public FindUserGatewayByIdResponseBody setAccessDeniedDetail(FindUserGatewayByIdResponseBodyAccessDeniedDetail accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public FindUserGatewayByIdResponseBodyAccessDeniedDetail getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public FindUserGatewayByIdResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public FindUserGatewayByIdResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public FindUserGatewayByIdResponseBody setGateway(FindUserGatewayByIdResponseBodyGateway gateway) {
        this.gateway = gateway;
        return this;
    }
    public FindUserGatewayByIdResponseBodyGateway getGateway() {
        return this.gateway;
    }

    public FindUserGatewayByIdResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public FindUserGatewayByIdResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class FindUserGatewayByIdResponseBodyAccessDeniedDetail extends TeaModel {
        /**
         * <p>The name of the API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>dms-dg:FindUserGatewayById</p>
         */
        @NameInMap("AuthAction")
        public String authAction;

        /**
         * <p>The identity used for authentication in the request.</p>
         * 
         * <strong>example:</strong>
         * <p>23894333884425****</p>
         */
        @NameInMap("AuthPrincipalDisplayName")
        public String authPrincipalDisplayName;

        /**
         * <p>The owner ID of the authentication principal.</p>
         * 
         * <strong>example:</strong>
         * <p>1218522260143***</p>
         */
        @NameInMap("AuthPrincipalOwnerId")
        public String authPrincipalOwnerId;

        /**
         * <p>The type of the authentication principal.</p>
         * 
         * <strong>example:</strong>
         * <p>SubUser</p>
         */
        @NameInMap("AuthPrincipalType")
        public String authPrincipalType;

        /**
         * <p>The encoded complete diagnostic message.</p>
         * 
         * <strong>example:</strong>
         * <p>AQEAAAAAaEo6p0VFOTM5RkEwLTRBRUItNTA5NS04Q0JGLTJFRjUxNDJDRjkwQg==</p>
         */
        @NameInMap("EncodedDiagnosticMessage")
        public String encodedDiagnosticMessage;

        /**
         * <p>The cause of the authentication failure.</p>
         * 
         * <strong>example:</strong>
         * <p>ExplicitDeny</p>
         */
        @NameInMap("NoPermissionType")
        public String noPermissionType;

        /**
         * <p>The type of the policy that caused the authentication failure.</p>
         * 
         * <strong>example:</strong>
         * <p>COST_OPTIMIZED</p>
         */
        @NameInMap("PolicyType")
        public String policyType;

        public static FindUserGatewayByIdResponseBodyAccessDeniedDetail build(java.util.Map<String, ?> map) throws Exception {
            FindUserGatewayByIdResponseBodyAccessDeniedDetail self = new FindUserGatewayByIdResponseBodyAccessDeniedDetail();
            return TeaModel.build(map, self);
        }

        public FindUserGatewayByIdResponseBodyAccessDeniedDetail setAuthAction(String authAction) {
            this.authAction = authAction;
            return this;
        }
        public String getAuthAction() {
            return this.authAction;
        }

        public FindUserGatewayByIdResponseBodyAccessDeniedDetail setAuthPrincipalDisplayName(String authPrincipalDisplayName) {
            this.authPrincipalDisplayName = authPrincipalDisplayName;
            return this;
        }
        public String getAuthPrincipalDisplayName() {
            return this.authPrincipalDisplayName;
        }

        public FindUserGatewayByIdResponseBodyAccessDeniedDetail setAuthPrincipalOwnerId(String authPrincipalOwnerId) {
            this.authPrincipalOwnerId = authPrincipalOwnerId;
            return this;
        }
        public String getAuthPrincipalOwnerId() {
            return this.authPrincipalOwnerId;
        }

        public FindUserGatewayByIdResponseBodyAccessDeniedDetail setAuthPrincipalType(String authPrincipalType) {
            this.authPrincipalType = authPrincipalType;
            return this;
        }
        public String getAuthPrincipalType() {
            return this.authPrincipalType;
        }

        public FindUserGatewayByIdResponseBodyAccessDeniedDetail setEncodedDiagnosticMessage(String encodedDiagnosticMessage) {
            this.encodedDiagnosticMessage = encodedDiagnosticMessage;
            return this;
        }
        public String getEncodedDiagnosticMessage() {
            return this.encodedDiagnosticMessage;
        }

        public FindUserGatewayByIdResponseBodyAccessDeniedDetail setNoPermissionType(String noPermissionType) {
            this.noPermissionType = noPermissionType;
            return this;
        }
        public String getNoPermissionType() {
            return this.noPermissionType;
        }

        public FindUserGatewayByIdResponseBodyAccessDeniedDetail setPolicyType(String policyType) {
            this.policyType = policyType;
            return this;
        }
        public String getPolicyType() {
            return this.policyType;
        }

    }

    public static class FindUserGatewayByIdResponseBodyGateway extends TeaModel {
        /**
         * <p>The creator of the gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>test_user</p>
         */
        @NameInMap("CreatorId")
        public String creatorId;

        /**
         * <p>The DG version.</p>
         * 
         * <strong>example:</strong>
         * <p>3.0</p>
         */
        @NameInMap("DgVersion")
        public String dgVersion;

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>Gateway exception, please launch local dg first</p>
         */
        @NameInMap("ExceptionMsg")
        public String exceptionMsg;

        /**
         * <p>The gateway description.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("GatewayDesc")
        public String gatewayDesc;

        /**
         * <p>The gateway ID.</p>
         * 
         * <strong>example:</strong>
         * <p>dg-pv33g51gw69h****</p>
         */
        @NameInMap("GatewayId")
        public String gatewayId;

        /**
         * <p>The gateway name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("GatewayName")
        public String gatewayName;

        /**
         * <p>The number of abnormal gateway nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("NumOfExceptionInstance")
        public Integer numOfExceptionInstance;

        /**
         * <p>The number of running gateway nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("NumOfRunningInstance")
        public Integer numOfRunningInstance;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The status.</p>
         * 
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>100****</p>
         */
        @NameInMap("UserId")
        public String userId;

        public static FindUserGatewayByIdResponseBodyGateway build(java.util.Map<String, ?> map) throws Exception {
            FindUserGatewayByIdResponseBodyGateway self = new FindUserGatewayByIdResponseBodyGateway();
            return TeaModel.build(map, self);
        }

        public FindUserGatewayByIdResponseBodyGateway setCreatorId(String creatorId) {
            this.creatorId = creatorId;
            return this;
        }
        public String getCreatorId() {
            return this.creatorId;
        }

        public FindUserGatewayByIdResponseBodyGateway setDgVersion(String dgVersion) {
            this.dgVersion = dgVersion;
            return this;
        }
        public String getDgVersion() {
            return this.dgVersion;
        }

        public FindUserGatewayByIdResponseBodyGateway setExceptionMsg(String exceptionMsg) {
            this.exceptionMsg = exceptionMsg;
            return this;
        }
        public String getExceptionMsg() {
            return this.exceptionMsg;
        }

        public FindUserGatewayByIdResponseBodyGateway setGatewayDesc(String gatewayDesc) {
            this.gatewayDesc = gatewayDesc;
            return this;
        }
        public String getGatewayDesc() {
            return this.gatewayDesc;
        }

        public FindUserGatewayByIdResponseBodyGateway setGatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }
        public String getGatewayId() {
            return this.gatewayId;
        }

        public FindUserGatewayByIdResponseBodyGateway setGatewayName(String gatewayName) {
            this.gatewayName = gatewayName;
            return this;
        }
        public String getGatewayName() {
            return this.gatewayName;
        }

        public FindUserGatewayByIdResponseBodyGateway setNumOfExceptionInstance(Integer numOfExceptionInstance) {
            this.numOfExceptionInstance = numOfExceptionInstance;
            return this;
        }
        public Integer getNumOfExceptionInstance() {
            return this.numOfExceptionInstance;
        }

        public FindUserGatewayByIdResponseBodyGateway setNumOfRunningInstance(Integer numOfRunningInstance) {
            this.numOfRunningInstance = numOfRunningInstance;
            return this;
        }
        public Integer getNumOfRunningInstance() {
            return this.numOfRunningInstance;
        }

        public FindUserGatewayByIdResponseBodyGateway setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public FindUserGatewayByIdResponseBodyGateway setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public FindUserGatewayByIdResponseBodyGateway setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

    }

}
