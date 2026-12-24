// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_dg20230914.models;

import com.aliyun.tea.*;

public class GetUserGatewayInstancesResponseBody extends TeaModel {
    /**
     * <p>The details of the access denial.</p>
     */
    @NameInMap("AccessDeniedDetail")
    public GetUserGatewayInstancesResponseBodyAccessDeniedDetail accessDeniedDetail;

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
     * <p>The list of gateway node instances.</p>
     */
    @NameInMap("GatewayInstanceList")
    public java.util.List<GetUserGatewayInstancesResponseBodyGatewayInstanceList> gatewayInstanceList;

    /**
     * <p>The request ID, which is used to locate logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>514F794F-7E30-5DAA-97C0-0B0D75DA0259</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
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

    public static GetUserGatewayInstancesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetUserGatewayInstancesResponseBody self = new GetUserGatewayInstancesResponseBody();
        return TeaModel.build(map, self);
    }

    public GetUserGatewayInstancesResponseBody setAccessDeniedDetail(GetUserGatewayInstancesResponseBodyAccessDeniedDetail accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public GetUserGatewayInstancesResponseBodyAccessDeniedDetail getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public GetUserGatewayInstancesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetUserGatewayInstancesResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetUserGatewayInstancesResponseBody setGatewayInstanceList(java.util.List<GetUserGatewayInstancesResponseBodyGatewayInstanceList> gatewayInstanceList) {
        this.gatewayInstanceList = gatewayInstanceList;
        return this;
    }
    public java.util.List<GetUserGatewayInstancesResponseBodyGatewayInstanceList> getGatewayInstanceList() {
        return this.gatewayInstanceList;
    }

    public GetUserGatewayInstancesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetUserGatewayInstancesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetUserGatewayInstancesResponseBodyAccessDeniedDetail extends TeaModel {
        /**
         * <p>The API operation name.</p>
         * 
         * <strong>example:</strong>
         * <p>dms-dg:GetUserGatewayInstances</p>
         */
        @NameInMap("AuthAction")
        public String authAction;

        /**
         * <p>The identity identifier used for authentication in the request.</p>
         * 
         * <strong>example:</strong>
         * <p>23894333884425****</p>
         */
        @NameInMap("AuthPrincipalDisplayName")
        public String authPrincipalDisplayName;

        /**
         * <p>The ID of the principal owner.</p>
         * 
         * <strong>example:</strong>
         * <p>1218522260143***</p>
         */
        @NameInMap("AuthPrincipalOwnerId")
        public String authPrincipalOwnerId;

        /**
         * <p>The type of the principal.</p>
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
         * <p>AQEAAAAAaKvGBjQwQzQ3OUI0LUVDNjQtNTIwQi1CRENDLTY5MDVDQ0Y3N0MxRA==</p>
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

        public static GetUserGatewayInstancesResponseBodyAccessDeniedDetail build(java.util.Map<String, ?> map) throws Exception {
            GetUserGatewayInstancesResponseBodyAccessDeniedDetail self = new GetUserGatewayInstancesResponseBodyAccessDeniedDetail();
            return TeaModel.build(map, self);
        }

        public GetUserGatewayInstancesResponseBodyAccessDeniedDetail setAuthAction(String authAction) {
            this.authAction = authAction;
            return this;
        }
        public String getAuthAction() {
            return this.authAction;
        }

        public GetUserGatewayInstancesResponseBodyAccessDeniedDetail setAuthPrincipalDisplayName(String authPrincipalDisplayName) {
            this.authPrincipalDisplayName = authPrincipalDisplayName;
            return this;
        }
        public String getAuthPrincipalDisplayName() {
            return this.authPrincipalDisplayName;
        }

        public GetUserGatewayInstancesResponseBodyAccessDeniedDetail setAuthPrincipalOwnerId(String authPrincipalOwnerId) {
            this.authPrincipalOwnerId = authPrincipalOwnerId;
            return this;
        }
        public String getAuthPrincipalOwnerId() {
            return this.authPrincipalOwnerId;
        }

        public GetUserGatewayInstancesResponseBodyAccessDeniedDetail setAuthPrincipalType(String authPrincipalType) {
            this.authPrincipalType = authPrincipalType;
            return this;
        }
        public String getAuthPrincipalType() {
            return this.authPrincipalType;
        }

        public GetUserGatewayInstancesResponseBodyAccessDeniedDetail setEncodedDiagnosticMessage(String encodedDiagnosticMessage) {
            this.encodedDiagnosticMessage = encodedDiagnosticMessage;
            return this;
        }
        public String getEncodedDiagnosticMessage() {
            return this.encodedDiagnosticMessage;
        }

        public GetUserGatewayInstancesResponseBodyAccessDeniedDetail setNoPermissionType(String noPermissionType) {
            this.noPermissionType = noPermissionType;
            return this;
        }
        public String getNoPermissionType() {
            return this.noPermissionType;
        }

        public GetUserGatewayInstancesResponseBodyAccessDeniedDetail setPolicyType(String policyType) {
            this.policyType = policyType;
            return this;
        }
        public String getPolicyType() {
            return this.policyType;
        }

    }

    public static class GetUserGatewayInstancesResponseBodyGatewayInstanceList extends TeaModel {
        /**
         * <p>The connection type.</p>
         * 
         * <strong>example:</strong>
         * <p>internet</p>
         */
        @NameInMap("ConnectEndpointType")
        public String connectEndpointType;

        /**
         * <p>The version of the daemon process.</p>
         * 
         * <strong>example:</strong>
         * <p>3.0</p>
         */
        @NameInMap("CurrentDaemonVersion")
        public String currentDaemonVersion;

        /**
         * <p>The version number.</p>
         * 
         * <strong>example:</strong>
         * <p>3.0</p>
         */
        @NameInMap("CurrentVersion")
        public String currentVersion;

        /**
         * <p>The endpoint address.</p>
         * 
         * <strong>example:</strong>
         * <p>127.0.XX.XX</p>
         */
        @NameInMap("EndPoint")
        public String endPoint;

        /**
         * <p>The gateway ID.</p>
         * 
         * <strong>example:</strong>
         * <p>dg-159t17m19ps0****</p>
         */
        @NameInMap("GatewayId")
        public String gatewayId;

        /**
         * <p>The gateway node ID.</p>
         * 
         * <strong>example:</strong>
         * <p>dg-node-wJOb0tO-gaaWFCug****</p>
         */
        @NameInMap("GatewayInstanceId")
        public String gatewayInstanceId;

        /**
         * <p>The status of the gateway node.</p>
         * 
         * <strong>example:</strong>
         * <p>STOPPED</p>
         */
        @NameInMap("GatewayInstanceStatus")
        public String gatewayInstanceStatus;

        /**
         * <p>The timestamp when the gateway node was last updated.</p>
         * 
         * <strong>example:</strong>
         * <p>1699330233000</p>
         */
        @NameInMap("LastUpdateTime")
        public Long lastUpdateTime;

        /**
         * <p>The local IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>127.0.XX.XX</p>
         */
        @NameInMap("LocalIP")
        public String localIP;

        /**
         * <p>The message.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("Message")
        public String message;

        /**
         * <p>The host.</p>
         * 
         * <strong>example:</strong>
         * <p>127.0.0.1</p>
         */
        @NameInMap("OutputIP")
        public String outputIP;

        /**
         * <p>The region where the gateway node is located.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        public static GetUserGatewayInstancesResponseBodyGatewayInstanceList build(java.util.Map<String, ?> map) throws Exception {
            GetUserGatewayInstancesResponseBodyGatewayInstanceList self = new GetUserGatewayInstancesResponseBodyGatewayInstanceList();
            return TeaModel.build(map, self);
        }

        public GetUserGatewayInstancesResponseBodyGatewayInstanceList setConnectEndpointType(String connectEndpointType) {
            this.connectEndpointType = connectEndpointType;
            return this;
        }
        public String getConnectEndpointType() {
            return this.connectEndpointType;
        }

        public GetUserGatewayInstancesResponseBodyGatewayInstanceList setCurrentDaemonVersion(String currentDaemonVersion) {
            this.currentDaemonVersion = currentDaemonVersion;
            return this;
        }
        public String getCurrentDaemonVersion() {
            return this.currentDaemonVersion;
        }

        public GetUserGatewayInstancesResponseBodyGatewayInstanceList setCurrentVersion(String currentVersion) {
            this.currentVersion = currentVersion;
            return this;
        }
        public String getCurrentVersion() {
            return this.currentVersion;
        }

        public GetUserGatewayInstancesResponseBodyGatewayInstanceList setEndPoint(String endPoint) {
            this.endPoint = endPoint;
            return this;
        }
        public String getEndPoint() {
            return this.endPoint;
        }

        public GetUserGatewayInstancesResponseBodyGatewayInstanceList setGatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }
        public String getGatewayId() {
            return this.gatewayId;
        }

        public GetUserGatewayInstancesResponseBodyGatewayInstanceList setGatewayInstanceId(String gatewayInstanceId) {
            this.gatewayInstanceId = gatewayInstanceId;
            return this;
        }
        public String getGatewayInstanceId() {
            return this.gatewayInstanceId;
        }

        public GetUserGatewayInstancesResponseBodyGatewayInstanceList setGatewayInstanceStatus(String gatewayInstanceStatus) {
            this.gatewayInstanceStatus = gatewayInstanceStatus;
            return this;
        }
        public String getGatewayInstanceStatus() {
            return this.gatewayInstanceStatus;
        }

        public GetUserGatewayInstancesResponseBodyGatewayInstanceList setLastUpdateTime(Long lastUpdateTime) {
            this.lastUpdateTime = lastUpdateTime;
            return this;
        }
        public Long getLastUpdateTime() {
            return this.lastUpdateTime;
        }

        public GetUserGatewayInstancesResponseBodyGatewayInstanceList setLocalIP(String localIP) {
            this.localIP = localIP;
            return this;
        }
        public String getLocalIP() {
            return this.localIP;
        }

        public GetUserGatewayInstancesResponseBodyGatewayInstanceList setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public GetUserGatewayInstancesResponseBodyGatewayInstanceList setOutputIP(String outputIP) {
            this.outputIP = outputIP;
            return this;
        }
        public String getOutputIP() {
            return this.outputIP;
        }

        public GetUserGatewayInstancesResponseBodyGatewayInstanceList setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

    }

}
