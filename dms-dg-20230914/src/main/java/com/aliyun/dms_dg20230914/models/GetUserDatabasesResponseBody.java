// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_dg20230914.models;

import com.aliyun.tea.*;

public class GetUserDatabasesResponseBody extends TeaModel {
    /**
     * <p>The details of the request failure.</p>
     */
    @NameInMap("AccessDeniedDetail")
    public GetUserDatabasesResponseBodyAccessDeniedDetail accessDeniedDetail;

    /**
     * <p>The response code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The number of added databases.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("Count")
    public Integer count;

    @NameInMap("DbInstanceList")
    public GetUserDatabasesResponseBodyDbInstanceList dbInstanceList;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>Gateway exception, please launch local dg first</p>
     */
    @NameInMap("ErrorMsg")
    public String errorMsg;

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
    public String success;

    public static GetUserDatabasesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetUserDatabasesResponseBody self = new GetUserDatabasesResponseBody();
        return TeaModel.build(map, self);
    }

    public GetUserDatabasesResponseBody setAccessDeniedDetail(GetUserDatabasesResponseBodyAccessDeniedDetail accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public GetUserDatabasesResponseBodyAccessDeniedDetail getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public GetUserDatabasesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetUserDatabasesResponseBody setCount(Integer count) {
        this.count = count;
        return this;
    }
    public Integer getCount() {
        return this.count;
    }

    public GetUserDatabasesResponseBody setDbInstanceList(GetUserDatabasesResponseBodyDbInstanceList dbInstanceList) {
        this.dbInstanceList = dbInstanceList;
        return this;
    }
    public GetUserDatabasesResponseBodyDbInstanceList getDbInstanceList() {
        return this.dbInstanceList;
    }

    public GetUserDatabasesResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetUserDatabasesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetUserDatabasesResponseBody setSuccess(String success) {
        this.success = success;
        return this;
    }
    public String getSuccess() {
        return this.success;
    }

    public static class GetUserDatabasesResponseBodyAccessDeniedDetail extends TeaModel {
        /**
         * <p>The name of the API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>dms-dg:GetUserDatabases</p>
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
         * <p>The owner ID of the authorization principal.</p>
         * 
         * <strong>example:</strong>
         * <p>1218522260143***</p>
         */
        @NameInMap("AuthPrincipalOwnerId")
        public String authPrincipalOwnerId;

        /**
         * <p>The type of the authorization principal.</p>
         * 
         * <strong>example:</strong>
         * <p>SubUser</p>
         */
        @NameInMap("AuthPrincipalType")
        public String authPrincipalType;

        /**
         * <p>The complete encoded diagnostic message.</p>
         * 
         * <strong>example:</strong>
         * <p>AQEAAAAAaKvGBjQwQzQ3OUI0LUVDNjQtNTIwQi1CRENDLTY5MDVDQ0Y3N0MxRA==</p>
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

        public static GetUserDatabasesResponseBodyAccessDeniedDetail build(java.util.Map<String, ?> map) throws Exception {
            GetUserDatabasesResponseBodyAccessDeniedDetail self = new GetUserDatabasesResponseBodyAccessDeniedDetail();
            return TeaModel.build(map, self);
        }

        public GetUserDatabasesResponseBodyAccessDeniedDetail setAuthAction(String authAction) {
            this.authAction = authAction;
            return this;
        }
        public String getAuthAction() {
            return this.authAction;
        }

        public GetUserDatabasesResponseBodyAccessDeniedDetail setAuthPrincipalDisplayName(String authPrincipalDisplayName) {
            this.authPrincipalDisplayName = authPrincipalDisplayName;
            return this;
        }
        public String getAuthPrincipalDisplayName() {
            return this.authPrincipalDisplayName;
        }

        public GetUserDatabasesResponseBodyAccessDeniedDetail setAuthPrincipalOwnerId(String authPrincipalOwnerId) {
            this.authPrincipalOwnerId = authPrincipalOwnerId;
            return this;
        }
        public String getAuthPrincipalOwnerId() {
            return this.authPrincipalOwnerId;
        }

        public GetUserDatabasesResponseBodyAccessDeniedDetail setAuthPrincipalType(String authPrincipalType) {
            this.authPrincipalType = authPrincipalType;
            return this;
        }
        public String getAuthPrincipalType() {
            return this.authPrincipalType;
        }

        public GetUserDatabasesResponseBodyAccessDeniedDetail setEncodedDiagnosticMessage(String encodedDiagnosticMessage) {
            this.encodedDiagnosticMessage = encodedDiagnosticMessage;
            return this;
        }
        public String getEncodedDiagnosticMessage() {
            return this.encodedDiagnosticMessage;
        }

        public GetUserDatabasesResponseBodyAccessDeniedDetail setNoPermissionType(String noPermissionType) {
            this.noPermissionType = noPermissionType;
            return this;
        }
        public String getNoPermissionType() {
            return this.noPermissionType;
        }

        public GetUserDatabasesResponseBodyAccessDeniedDetail setPolicyType(String policyType) {
            this.policyType = policyType;
            return this;
        }
        public String getPolicyType() {
            return this.policyType;
        }

    }

    public static class GetUserDatabasesResponseBodyDbInstanceListDbInstance extends TeaModel {
        /**
         * <p>连接使用的主机</p>
         */
        @NameInMap("ConnectHost")
        public String connectHost;

        @NameInMap("ConnectPort")
        public Integer connectPort;

        /**
         * <p>备注信息</p>
         */
        @NameInMap("DbDescription")
        public String dbDescription;

        /**
         * <p>数据库类型。</p>
         */
        @NameInMap("DbType")
        public String dbType;

        /**
         * <p>数据库所在网关ID。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("GatewayId")
        public String gatewayId;

        /**
         * <p>网关名称</p>
         */
        @NameInMap("GatewayName")
        public String gatewayName;

        /**
         * <p>创建时间</p>
         */
        @NameInMap("GmtCreate")
        public Long gmtCreate;

        /**
         * <p>通过网关所在宿主机去访问数据库的地址。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Host")
        public String host;

        /**
         * <p>数据库实例ID</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>当前实例的状态</p>
         */
        @NameInMap("InstanceStatus")
        public String instanceStatus;

        /**
         * <p>网络类型</p>
         */
        @NameInMap("NetworkType")
        public String networkType;

        /**
         * <p>节点的ID</p>
         */
        @NameInMap("NodeId")
        public String nodeId;

        /**
         * <p>归属主账号ID</p>
         */
        @NameInMap("ParentId")
        public String parentId;

        /**
         * <p>通过网关所在宿主机去访问数据库的端口。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Port")
        public Integer port;

        /**
         * <p>所在的地域编号</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>服务类型</p>
         */
        @NameInMap("ServiceType")
        public String serviceType;

        /**
         * <p>用户ID</p>
         */
        @NameInMap("UserId")
        public String userId;

        /**
         * <p>VpcId</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        /**
         * <p>VpcInstanceId</p>
         */
        @NameInMap("VpcInstanceId")
        public String vpcInstanceId;

        public static GetUserDatabasesResponseBodyDbInstanceListDbInstance build(java.util.Map<String, ?> map) throws Exception {
            GetUserDatabasesResponseBodyDbInstanceListDbInstance self = new GetUserDatabasesResponseBodyDbInstanceListDbInstance();
            return TeaModel.build(map, self);
        }

        public GetUserDatabasesResponseBodyDbInstanceListDbInstance setConnectHost(String connectHost) {
            this.connectHost = connectHost;
            return this;
        }
        public String getConnectHost() {
            return this.connectHost;
        }

        public GetUserDatabasesResponseBodyDbInstanceListDbInstance setConnectPort(Integer connectPort) {
            this.connectPort = connectPort;
            return this;
        }
        public Integer getConnectPort() {
            return this.connectPort;
        }

        public GetUserDatabasesResponseBodyDbInstanceListDbInstance setDbDescription(String dbDescription) {
            this.dbDescription = dbDescription;
            return this;
        }
        public String getDbDescription() {
            return this.dbDescription;
        }

        public GetUserDatabasesResponseBodyDbInstanceListDbInstance setDbType(String dbType) {
            this.dbType = dbType;
            return this;
        }
        public String getDbType() {
            return this.dbType;
        }

        public GetUserDatabasesResponseBodyDbInstanceListDbInstance setGatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }
        public String getGatewayId() {
            return this.gatewayId;
        }

        public GetUserDatabasesResponseBodyDbInstanceListDbInstance setGatewayName(String gatewayName) {
            this.gatewayName = gatewayName;
            return this;
        }
        public String getGatewayName() {
            return this.gatewayName;
        }

        public GetUserDatabasesResponseBodyDbInstanceListDbInstance setGmtCreate(Long gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        public GetUserDatabasesResponseBodyDbInstanceListDbInstance setHost(String host) {
            this.host = host;
            return this;
        }
        public String getHost() {
            return this.host;
        }

        public GetUserDatabasesResponseBodyDbInstanceListDbInstance setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public GetUserDatabasesResponseBodyDbInstanceListDbInstance setInstanceStatus(String instanceStatus) {
            this.instanceStatus = instanceStatus;
            return this;
        }
        public String getInstanceStatus() {
            return this.instanceStatus;
        }

        public GetUserDatabasesResponseBodyDbInstanceListDbInstance setNetworkType(String networkType) {
            this.networkType = networkType;
            return this;
        }
        public String getNetworkType() {
            return this.networkType;
        }

        public GetUserDatabasesResponseBodyDbInstanceListDbInstance setNodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }
        public String getNodeId() {
            return this.nodeId;
        }

        public GetUserDatabasesResponseBodyDbInstanceListDbInstance setParentId(String parentId) {
            this.parentId = parentId;
            return this;
        }
        public String getParentId() {
            return this.parentId;
        }

        public GetUserDatabasesResponseBodyDbInstanceListDbInstance setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

        public GetUserDatabasesResponseBodyDbInstanceListDbInstance setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetUserDatabasesResponseBodyDbInstanceListDbInstance setServiceType(String serviceType) {
            this.serviceType = serviceType;
            return this;
        }
        public String getServiceType() {
            return this.serviceType;
        }

        public GetUserDatabasesResponseBodyDbInstanceListDbInstance setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

        public GetUserDatabasesResponseBodyDbInstanceListDbInstance setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

        public GetUserDatabasesResponseBodyDbInstanceListDbInstance setVpcInstanceId(String vpcInstanceId) {
            this.vpcInstanceId = vpcInstanceId;
            return this;
        }
        public String getVpcInstanceId() {
            return this.vpcInstanceId;
        }

    }

    public static class GetUserDatabasesResponseBodyDbInstanceList extends TeaModel {
        @NameInMap("DbInstance")
        public java.util.List<GetUserDatabasesResponseBodyDbInstanceListDbInstance> dbInstance;

        public static GetUserDatabasesResponseBodyDbInstanceList build(java.util.Map<String, ?> map) throws Exception {
            GetUserDatabasesResponseBodyDbInstanceList self = new GetUserDatabasesResponseBodyDbInstanceList();
            return TeaModel.build(map, self);
        }

        public GetUserDatabasesResponseBodyDbInstanceList setDbInstance(java.util.List<GetUserDatabasesResponseBodyDbInstanceListDbInstance> dbInstance) {
            this.dbInstance = dbInstance;
            return this;
        }
        public java.util.List<GetUserDatabasesResponseBodyDbInstanceListDbInstance> getDbInstance() {
            return this.dbInstance;
        }

    }

}
