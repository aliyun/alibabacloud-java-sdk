// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_dg20230914.models;

import com.aliyun.tea.*;

public class GetUserGatewaysResponseBody extends TeaModel {
    /**
     * <p>The access denial details.</p>
     */
    @NameInMap("AccessDeniedDetail")
    public GetUserGatewaysResponseBodyAccessDeniedDetail accessDeniedDetail;

    /**
     * <p>The response code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The number of gateways created.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("Count")
    public Integer count;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>Gateway exception, please launch local dg first</p>
     */
    @NameInMap("ErrorMsg")
    public String errorMsg;

    @NameInMap("GatewayList")
    public GetUserGatewaysResponseBodyGatewayList gatewayList;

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

    public static GetUserGatewaysResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetUserGatewaysResponseBody self = new GetUserGatewaysResponseBody();
        return TeaModel.build(map, self);
    }

    public GetUserGatewaysResponseBody setAccessDeniedDetail(GetUserGatewaysResponseBodyAccessDeniedDetail accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public GetUserGatewaysResponseBodyAccessDeniedDetail getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public GetUserGatewaysResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetUserGatewaysResponseBody setCount(Integer count) {
        this.count = count;
        return this;
    }
    public Integer getCount() {
        return this.count;
    }

    public GetUserGatewaysResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetUserGatewaysResponseBody setGatewayList(GetUserGatewaysResponseBodyGatewayList gatewayList) {
        this.gatewayList = gatewayList;
        return this;
    }
    public GetUserGatewaysResponseBodyGatewayList getGatewayList() {
        return this.gatewayList;
    }

    public GetUserGatewaysResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetUserGatewaysResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetUserGatewaysResponseBodyAccessDeniedDetail extends TeaModel {
        /**
         * <p>The API operation name.</p>
         * 
         * <strong>example:</strong>
         * <p>dms-dg:GetUserGateways</p>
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
         * <p>The owner ID of the authenticated principal.</p>
         * 
         * <strong>example:</strong>
         * <p>1218522260143***</p>
         */
        @NameInMap("AuthPrincipalOwnerId")
        public String authPrincipalOwnerId;

        /**
         * <p>The type of the authenticated principal.</p>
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
         * <p>AQFprivgaa4r4EEyRDc1QjgxLUY2QkMtNTZDNS1BMkFELTQ5NEUzNURBMjQwNQ==</p>
         */
        @NameInMap("EncodedDiagnosticMessage")
        public String encodedDiagnosticMessage;

        /**
         * <p>The reason for the authentication failure.</p>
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

        public static GetUserGatewaysResponseBodyAccessDeniedDetail build(java.util.Map<String, ?> map) throws Exception {
            GetUserGatewaysResponseBodyAccessDeniedDetail self = new GetUserGatewaysResponseBodyAccessDeniedDetail();
            return TeaModel.build(map, self);
        }

        public GetUserGatewaysResponseBodyAccessDeniedDetail setAuthAction(String authAction) {
            this.authAction = authAction;
            return this;
        }
        public String getAuthAction() {
            return this.authAction;
        }

        public GetUserGatewaysResponseBodyAccessDeniedDetail setAuthPrincipalDisplayName(String authPrincipalDisplayName) {
            this.authPrincipalDisplayName = authPrincipalDisplayName;
            return this;
        }
        public String getAuthPrincipalDisplayName() {
            return this.authPrincipalDisplayName;
        }

        public GetUserGatewaysResponseBodyAccessDeniedDetail setAuthPrincipalOwnerId(String authPrincipalOwnerId) {
            this.authPrincipalOwnerId = authPrincipalOwnerId;
            return this;
        }
        public String getAuthPrincipalOwnerId() {
            return this.authPrincipalOwnerId;
        }

        public GetUserGatewaysResponseBodyAccessDeniedDetail setAuthPrincipalType(String authPrincipalType) {
            this.authPrincipalType = authPrincipalType;
            return this;
        }
        public String getAuthPrincipalType() {
            return this.authPrincipalType;
        }

        public GetUserGatewaysResponseBodyAccessDeniedDetail setEncodedDiagnosticMessage(String encodedDiagnosticMessage) {
            this.encodedDiagnosticMessage = encodedDiagnosticMessage;
            return this;
        }
        public String getEncodedDiagnosticMessage() {
            return this.encodedDiagnosticMessage;
        }

        public GetUserGatewaysResponseBodyAccessDeniedDetail setNoPermissionType(String noPermissionType) {
            this.noPermissionType = noPermissionType;
            return this;
        }
        public String getNoPermissionType() {
            return this.noPermissionType;
        }

        public GetUserGatewaysResponseBodyAccessDeniedDetail setPolicyType(String policyType) {
            this.policyType = policyType;
            return this;
        }
        public String getPolicyType() {
            return this.policyType;
        }

    }

    public static class GetUserGatewaysResponseBodyGatewayListGateway extends TeaModel {
        /**
         * <p>创建用户id</p>
         */
        @NameInMap("CreatorId")
        public String creatorId;

        /**
         * <p>网关版本</p>
         */
        @NameInMap("DgVersion")
        public String dgVersion;

        /**
         * <p>网关异常信息</p>
         */
        @NameInMap("ExceptionMsg")
        public String exceptionMsg;

        /**
         * <p>网关的描述</p>
         */
        @NameInMap("GatewayDesc")
        public String gatewayDesc;

        /**
         * <p>网关的编号</p>
         */
        @NameInMap("GatewayId")
        public String gatewayId;

        /**
         * <p>网关的名称</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("GatewayName")
        public String gatewayName;

        /**
         * <p>异常实例数量</p>
         */
        @NameInMap("NumOfExceptionInstance")
        public Integer numOfExceptionInstance;

        /**
         * <p>运行中实例数量</p>
         */
        @NameInMap("NumOfRunningInstance")
        public Integer numOfRunningInstance;

        /**
         * <p>地域的编号</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>网关的状态</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>用户的编号</p>
         */
        @NameInMap("UserId")
        public String userId;

        public static GetUserGatewaysResponseBodyGatewayListGateway build(java.util.Map<String, ?> map) throws Exception {
            GetUserGatewaysResponseBodyGatewayListGateway self = new GetUserGatewaysResponseBodyGatewayListGateway();
            return TeaModel.build(map, self);
        }

        public GetUserGatewaysResponseBodyGatewayListGateway setCreatorId(String creatorId) {
            this.creatorId = creatorId;
            return this;
        }
        public String getCreatorId() {
            return this.creatorId;
        }

        public GetUserGatewaysResponseBodyGatewayListGateway setDgVersion(String dgVersion) {
            this.dgVersion = dgVersion;
            return this;
        }
        public String getDgVersion() {
            return this.dgVersion;
        }

        public GetUserGatewaysResponseBodyGatewayListGateway setExceptionMsg(String exceptionMsg) {
            this.exceptionMsg = exceptionMsg;
            return this;
        }
        public String getExceptionMsg() {
            return this.exceptionMsg;
        }

        public GetUserGatewaysResponseBodyGatewayListGateway setGatewayDesc(String gatewayDesc) {
            this.gatewayDesc = gatewayDesc;
            return this;
        }
        public String getGatewayDesc() {
            return this.gatewayDesc;
        }

        public GetUserGatewaysResponseBodyGatewayListGateway setGatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }
        public String getGatewayId() {
            return this.gatewayId;
        }

        public GetUserGatewaysResponseBodyGatewayListGateway setGatewayName(String gatewayName) {
            this.gatewayName = gatewayName;
            return this;
        }
        public String getGatewayName() {
            return this.gatewayName;
        }

        public GetUserGatewaysResponseBodyGatewayListGateway setNumOfExceptionInstance(Integer numOfExceptionInstance) {
            this.numOfExceptionInstance = numOfExceptionInstance;
            return this;
        }
        public Integer getNumOfExceptionInstance() {
            return this.numOfExceptionInstance;
        }

        public GetUserGatewaysResponseBodyGatewayListGateway setNumOfRunningInstance(Integer numOfRunningInstance) {
            this.numOfRunningInstance = numOfRunningInstance;
            return this;
        }
        public Integer getNumOfRunningInstance() {
            return this.numOfRunningInstance;
        }

        public GetUserGatewaysResponseBodyGatewayListGateway setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetUserGatewaysResponseBodyGatewayListGateway setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetUserGatewaysResponseBodyGatewayListGateway setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

    }

    public static class GetUserGatewaysResponseBodyGatewayList extends TeaModel {
        @NameInMap("Gateway")
        public java.util.List<GetUserGatewaysResponseBodyGatewayListGateway> gateway;

        public static GetUserGatewaysResponseBodyGatewayList build(java.util.Map<String, ?> map) throws Exception {
            GetUserGatewaysResponseBodyGatewayList self = new GetUserGatewaysResponseBodyGatewayList();
            return TeaModel.build(map, self);
        }

        public GetUserGatewaysResponseBodyGatewayList setGateway(java.util.List<GetUserGatewaysResponseBodyGatewayListGateway> gateway) {
            this.gateway = gateway;
            return this;
        }
        public java.util.List<GetUserGatewaysResponseBodyGatewayListGateway> getGateway() {
            return this.gateway;
        }

    }

}
