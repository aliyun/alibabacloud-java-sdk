// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateWorkspaceRequest extends TeaModel {
    /**
     * <p>The request body for creating a workspace.</p>
     */
    @NameInMap("body")
    public CreateWorkspaceRequestBody body;

    /**
     * <p>The client idempotency token.</p>
     * 
     * <strong>example:</strong>
     * <p>workspace-create-20260805-001</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    /**
     * <p>The region ID where the workspace is located.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("regionId")
    public String regionId;

    /**
     * <p>The resource group to which the workspace belongs. If omitted, the default resource group of the account is used.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfm1234567890</p>
     */
    @NameInMap("resourceGroupId")
    public String resourceGroupId;

    public static CreateWorkspaceRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateWorkspaceRequest self = new CreateWorkspaceRequest();
        return TeaModel.build(map, self);
    }

    public CreateWorkspaceRequest setBody(CreateWorkspaceRequestBody body) {
        this.body = body;
        return this;
    }
    public CreateWorkspaceRequestBody getBody() {
        return this.body;
    }

    public CreateWorkspaceRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateWorkspaceRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateWorkspaceRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public static class CreateWorkspaceRequestBodyNetworkConfigurationVpc extends TeaModel {
        /**
         * <p>Whether to enable the VPC network.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The list of vSwitch IDs. At least one vSwitch is required when VPC network is enabled, and all vSwitches must belong to the VPC specified by VpcId.</p>
         */
        @NameInMap("vSwitchIds")
        public java.util.List<String> vSwitchIds;

        /**
         * <p>The user VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1234567890</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        public static CreateWorkspaceRequestBodyNetworkConfigurationVpc build(java.util.Map<String, ?> map) throws Exception {
            CreateWorkspaceRequestBodyNetworkConfigurationVpc self = new CreateWorkspaceRequestBodyNetworkConfigurationVpc();
            return TeaModel.build(map, self);
        }

        public CreateWorkspaceRequestBodyNetworkConfigurationVpc setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public CreateWorkspaceRequestBodyNetworkConfigurationVpc setVSwitchIds(java.util.List<String> vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public java.util.List<String> getVSwitchIds() {
            return this.vSwitchIds;
        }

        public CreateWorkspaceRequestBodyNetworkConfigurationVpc setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateWorkspaceRequestBodyNetworkConfiguration extends TeaModel {
        /**
         * <p>Whether to enable private network ingress. A VPC must be bound when enabled. Disabled by default when not specified.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("privateIngressEnabled")
        public Boolean privateIngressEnabled;

        /**
         * <p>Enabled by default when not specified. Controls only the platform public network egress for the latest version of managed and custom agents; does not control pinned historical versions, model/MCP proxy egress, or the public network egress of the user&quot;s own VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("publicEgressEnabled")
        public Boolean publicEgressEnabled;

        /**
         * <p>Enabled by default when not specified. When disabled, all Agent Endpoint public network entries in the workspace are closed, and the original public network entries are restored when re-enabled; INNER_DIRECT and user VPC entries are not affected, and collaboration and Element Web entries are not within the scope of control. When set to false, the workspace VPC must be enabled.</p>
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
        public CreateWorkspaceRequestBodyNetworkConfigurationVpc vpc;

        public static CreateWorkspaceRequestBodyNetworkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateWorkspaceRequestBodyNetworkConfiguration self = new CreateWorkspaceRequestBodyNetworkConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateWorkspaceRequestBodyNetworkConfiguration setPrivateIngressEnabled(Boolean privateIngressEnabled) {
            this.privateIngressEnabled = privateIngressEnabled;
            return this;
        }
        public Boolean getPrivateIngressEnabled() {
            return this.privateIngressEnabled;
        }

        public CreateWorkspaceRequestBodyNetworkConfiguration setPublicEgressEnabled(Boolean publicEgressEnabled) {
            this.publicEgressEnabled = publicEgressEnabled;
            return this;
        }
        public Boolean getPublicEgressEnabled() {
            return this.publicEgressEnabled;
        }

        public CreateWorkspaceRequestBodyNetworkConfiguration setPublicIngressEnabled(Boolean publicIngressEnabled) {
            this.publicIngressEnabled = publicIngressEnabled;
            return this;
        }
        public Boolean getPublicIngressEnabled() {
            return this.publicIngressEnabled;
        }

        public CreateWorkspaceRequestBodyNetworkConfiguration setVpc(CreateWorkspaceRequestBodyNetworkConfigurationVpc vpc) {
            this.vpc = vpc;
            return this;
        }
        public CreateWorkspaceRequestBodyNetworkConfigurationVpc getVpc() {
            return this.vpc;
        }

    }

    public static class CreateWorkspaceRequestBody extends TeaModel {
        /**
         * <p>If specified, the workspace will directly bind to this existing AgentSpace (instead of creating a new one), and its associated CMS workspace is determined by the server-side lookup result, so CmsWorkspace validation is not required in this case. When the workspace is deleted, only the binding is removed and this AgentSpace is not deleted. Must match the current account and region, and the associated CMS workspace must be resolvable via server-side lookup; otherwise, InvalidParameter is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>my-agent-space</p>
         */
        @NameInMap("agentSpace")
        public String agentSpace;

        /**
         * <p>If specified, the workspace will bind to this existing CMS workspace and the platform will not create a new one; when the workspace is deleted, only the binding is removed and this CMS workspace is not deleted. Must match the current account and region; otherwise, InvalidParameter is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>my-cms-workspace</p>
         */
        @NameInMap("cmsWorkspace")
        public String cmsWorkspace;

        /**
         * <p>The name of the workspace.</p>
         * <p>This parameter is required.</p>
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
        public CreateWorkspaceRequestBodyNetworkConfiguration networkConfiguration;

        /**
         * <p>An optional JSON string for the Workspace Skill security scan policy. When omitted, the existing legacy behavior is maintained.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;enabled&quot;:false,&quot;minBlockRiskLevel&quot;:&quot;medium&quot;,&quot;maxSkipRatio&quot;:0.8}</p>
         */
        @NameInMap("scanPolicy")
        public String scanPolicy;

        /**
         * <p>The workspace storage type. PLATFORM indicates platform-managed storage, and PRIVATE indicates user private OSS storage.</p>
         * 
         * <strong>example:</strong>
         * <p>PRIVATE</p>
         */
        @NameInMap("storageType")
        public String storageType;

        public static CreateWorkspaceRequestBody build(java.util.Map<String, ?> map) throws Exception {
            CreateWorkspaceRequestBody self = new CreateWorkspaceRequestBody();
            return TeaModel.build(map, self);
        }

        public CreateWorkspaceRequestBody setAgentSpace(String agentSpace) {
            this.agentSpace = agentSpace;
            return this;
        }
        public String getAgentSpace() {
            return this.agentSpace;
        }

        public CreateWorkspaceRequestBody setCmsWorkspace(String cmsWorkspace) {
            this.cmsWorkspace = cmsWorkspace;
            return this;
        }
        public String getCmsWorkspace() {
            return this.cmsWorkspace;
        }

        public CreateWorkspaceRequestBody setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateWorkspaceRequestBody setNetworkConfiguration(CreateWorkspaceRequestBodyNetworkConfiguration networkConfiguration) {
            this.networkConfiguration = networkConfiguration;
            return this;
        }
        public CreateWorkspaceRequestBodyNetworkConfiguration getNetworkConfiguration() {
            return this.networkConfiguration;
        }

        public CreateWorkspaceRequestBody setScanPolicy(String scanPolicy) {
            this.scanPolicy = scanPolicy;
            return this;
        }
        public String getScanPolicy() {
            return this.scanPolicy;
        }

        public CreateWorkspaceRequestBody setStorageType(String storageType) {
            this.storageType = storageType;
            return this;
        }
        public String getStorageType() {
            return this.storageType;
        }

    }

}
