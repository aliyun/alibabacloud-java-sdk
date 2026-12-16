// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetWorkspaceResponseBody extends TeaModel {
    /**
     * <p>The business status code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The workspace details.</p>
     */
    @NameInMap("data")
    public GetWorkspaceResponseBodyData data;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The response message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>request-123456</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static GetWorkspaceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetWorkspaceResponseBody self = new GetWorkspaceResponseBody();
        return TeaModel.build(map, self);
    }

    public GetWorkspaceResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetWorkspaceResponseBody setData(GetWorkspaceResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetWorkspaceResponseBodyData getData() {
        return this.data;
    }

    public GetWorkspaceResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetWorkspaceResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetWorkspaceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetWorkspaceResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetWorkspaceResponseBodyDataNetworkConfigurationVpc extends TeaModel {
        /**
         * <p>The ID of the VPC egress security group.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1234567890</p>
         */
        @NameInMap("egressSecurityGroupId")
        public String egressSecurityGroupId;

        /**
         * <p>Specifies whether the VPC network is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The ID of the VPC ingress security group.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1234567890</p>
         */
        @NameInMap("ingressSecurityGroupId")
        public String ingressSecurityGroupId;

        /**
         * <p>The vSwitch IDs.</p>
         */
        @NameInMap("vSwitchIds")
        public java.util.List<String> vSwitchIds;

        /**
         * <p>The ID of the user VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1234567890</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        public static GetWorkspaceResponseBodyDataNetworkConfigurationVpc build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataNetworkConfigurationVpc self = new GetWorkspaceResponseBodyDataNetworkConfigurationVpc();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataNetworkConfigurationVpc setEgressSecurityGroupId(String egressSecurityGroupId) {
            this.egressSecurityGroupId = egressSecurityGroupId;
            return this;
        }
        public String getEgressSecurityGroupId() {
            return this.egressSecurityGroupId;
        }

        public GetWorkspaceResponseBodyDataNetworkConfigurationVpc setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetWorkspaceResponseBodyDataNetworkConfigurationVpc setIngressSecurityGroupId(String ingressSecurityGroupId) {
            this.ingressSecurityGroupId = ingressSecurityGroupId;
            return this;
        }
        public String getIngressSecurityGroupId() {
            return this.ingressSecurityGroupId;
        }

        public GetWorkspaceResponseBodyDataNetworkConfigurationVpc setVSwitchIds(java.util.List<String> vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public java.util.List<String> getVSwitchIds() {
            return this.vSwitchIds;
        }

        public GetWorkspaceResponseBodyDataNetworkConfigurationVpc setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class GetWorkspaceResponseBodyDataNetworkConfiguration extends TeaModel {
        /**
         * <p>The private ingress access switch for the workspace. A value of true indicates that the feature is enabled, and a value of false indicates that the feature is disabled. This switch is independent of the enabled field in the user VPC network configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("privateIngressEnabled")
        public Boolean privateIngressEnabled;

        /**
         * <p>Returns the target configuration value. Updating indicates that the change is still being executed, and UpdateFailed indicates that the change failed in the current round. This parameter only controls the platform public egress for the latest versions of managed and custom agents. It does not control fixed historical versions, model or MCP proxy egress, or the public egress of the user VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("publicEgressEnabled")
        public Boolean publicEgressEnabled;

        /**
         * <p>The public egress IP address of the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>203.0.113.10</p>
         */
        @NameInMap("publicEgressIp")
        public String publicEgressIp;

        /**
         * <p>Returns the target configuration value. Updating indicates that the change is in progress, and UpdateFailed indicates that the change failed. When this feature is disabled, the public endpoints of all agent endpoints in the workspace are disabled. When this feature is re-enabled, the original public endpoints are restored. INNER_DIRECT and user VPC endpoints are not affected. Collaboration and Element Web endpoints are not controlled by this feature.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("publicIngressEnabled")
        public Boolean publicIngressEnabled;

        /**
         * <p>The user VPC network configuration.</p>
         */
        @NameInMap("vpc")
        public GetWorkspaceResponseBodyDataNetworkConfigurationVpc vpc;

        public static GetWorkspaceResponseBodyDataNetworkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataNetworkConfiguration self = new GetWorkspaceResponseBodyDataNetworkConfiguration();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataNetworkConfiguration setPrivateIngressEnabled(Boolean privateIngressEnabled) {
            this.privateIngressEnabled = privateIngressEnabled;
            return this;
        }
        public Boolean getPrivateIngressEnabled() {
            return this.privateIngressEnabled;
        }

        public GetWorkspaceResponseBodyDataNetworkConfiguration setPublicEgressEnabled(Boolean publicEgressEnabled) {
            this.publicEgressEnabled = publicEgressEnabled;
            return this;
        }
        public Boolean getPublicEgressEnabled() {
            return this.publicEgressEnabled;
        }

        public GetWorkspaceResponseBodyDataNetworkConfiguration setPublicEgressIp(String publicEgressIp) {
            this.publicEgressIp = publicEgressIp;
            return this;
        }
        public String getPublicEgressIp() {
            return this.publicEgressIp;
        }

        public GetWorkspaceResponseBodyDataNetworkConfiguration setPublicIngressEnabled(Boolean publicIngressEnabled) {
            this.publicIngressEnabled = publicIngressEnabled;
            return this;
        }
        public Boolean getPublicIngressEnabled() {
            return this.publicIngressEnabled;
        }

        public GetWorkspaceResponseBodyDataNetworkConfiguration setVpc(GetWorkspaceResponseBodyDataNetworkConfigurationVpc vpc) {
            this.vpc = vpc;
            return this;
        }
        public GetWorkspaceResponseBodyDataNetworkConfigurationVpc getVpc() {
            return this.vpc;
        }

    }

    public static class GetWorkspaceResponseBodyData extends TeaModel {
        /**
         * <p>The authorization status of OSS storage.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTHORIZED</p>
         */
        @NameInMap("authorizationStatus")
        public String authorizationStatus;

        /**
         * <p>The name of the private OSS bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>bucket-001</p>
         */
        @NameInMap("bucketName")
        public String bucketName;

        /**
         * <p>The creation time. The time is in RFC 3339 format. The Z at the end of the example indicates the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-06T03:56:56Z</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The workspace name.</p>
         * 
         * <strong>example:</strong>
         * <p>production-agents</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The network configuration of the workspace.</p>
         */
        @NameInMap("networkConfiguration")
        public GetWorkspaceResponseBodyDataNetworkConfiguration networkConfiguration;

        /**
         * <p>The ID of the region where the workspace is located.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The ID of the resource group to which the workspace belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfm1234567890</p>
         */
        @NameInMap("resourceGroupId")
        public String resourceGroupId;

        /**
         * <p>The workspace status. Valid values: Initializing, InitializationFailed, Initialized, Deleting, and Deleted.</p>
         * 
         * <strong>example:</strong>
         * <p>Initialized</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The reason for the workspace status.</p>
         * 
         * <strong>example:</strong>
         * <p>InitializationFailed: VPC not found</p>
         */
        @NameInMap("statusReason")
        public String statusReason;

        /**
         * <p>The storage type of the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>PRIVATE</p>
         */
        @NameInMap("storageType")
        public String storageType;

        /**
         * <p>The ID of the tenant to which the workspace belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>tenant-123456</p>
         */
        @NameInMap("tenantId")
        public String tenantId;

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-123456</p>
         */
        @NameInMap("workspaceId")
        public String workspaceId;

        public static GetWorkspaceResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyData self = new GetWorkspaceResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyData setAuthorizationStatus(String authorizationStatus) {
            this.authorizationStatus = authorizationStatus;
            return this;
        }
        public String getAuthorizationStatus() {
            return this.authorizationStatus;
        }

        public GetWorkspaceResponseBodyData setBucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }
        public String getBucketName() {
            return this.bucketName;
        }

        public GetWorkspaceResponseBodyData setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public GetWorkspaceResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetWorkspaceResponseBodyData setNetworkConfiguration(GetWorkspaceResponseBodyDataNetworkConfiguration networkConfiguration) {
            this.networkConfiguration = networkConfiguration;
            return this;
        }
        public GetWorkspaceResponseBodyDataNetworkConfiguration getNetworkConfiguration() {
            return this.networkConfiguration;
        }

        public GetWorkspaceResponseBodyData setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetWorkspaceResponseBodyData setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public GetWorkspaceResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetWorkspaceResponseBodyData setStatusReason(String statusReason) {
            this.statusReason = statusReason;
            return this;
        }
        public String getStatusReason() {
            return this.statusReason;
        }

        public GetWorkspaceResponseBodyData setStorageType(String storageType) {
            this.storageType = storageType;
            return this;
        }
        public String getStorageType() {
            return this.storageType;
        }

        public GetWorkspaceResponseBodyData setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

        public GetWorkspaceResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
