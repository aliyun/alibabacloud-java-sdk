// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class CreateApplicationRequest extends TeaModel {
    /**
     * <p>The ID of the associated existing model operator instance. This parameter takes effect only when ApplicationType is set to polarclaw.</p>
     * 
     * <strong>example:</strong>
     * <p>pm-xxxxxx</p>
     */
    @NameInMap("AIDBClusterId")
    public String AIDBClusterId;

    /**
     * <p>The AgenticDB branch specifications.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;DBClusterId&quot;:&quot;pagc-2zea920mcvd5o87&quot;,&quot;TenantId&quot;:&quot;t-cfc2d7df0e59439681f0087f51&quot;,&quot;ProjectId&quot;:&quot;proj-d7849d0050664c758af795d468&quot;,&quot;BranchId&quot;:&quot;br-9054b3b7649e4c0d977bd0df37&quot;,&quot;ForkFromBranch&quot;:true,&quot;ForkFromApplicationId&quot;:&quot;pa-source&quot;}</p>
     */
    @NameInMap("AgenticDBBranchSpec")
    public CreateApplicationRequestAgenticDBBranchSpec agenticDBBranchSpec;

    /**
     * <p>The AgenticDB cluster ID.</p>
     * 
     * <strong>example:</strong>
     * <p>pagc-xxx</p>
     */
    @NameInMap("AgenticDBClusterId")
    public String agenticDBClusterId;

    /**
     * <p>The application type. Valid values:</p>
     * <ul>
     * <li>supabase: Create a managed Supabase application.</li>
     * <li>raycluster: Create a managed Ray Cluster application.</li>
     * <li>polarclaw: Create a managed PolarClaw application.</li>
     * <li>mem0: Create a memory service application. The ApplicationId of this type of application can be used for CreateApplicationPrompt. When creating the application, you must also configure the VPC, security group, and model or instance parameters as required.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>supabase</p>
     */
    @NameInMap("ApplicationType")
    public String applicationType;

    /**
     * <p>The CPU architecture. Valid values:</p>
     * <ul>
     * <li>x86</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>x86</p>
     */
    @NameInMap("Architecture")
    public String architecture;

    /**
     * <p>The authentication provider.</p>
     * 
     * <strong>example:</strong>
     * <p>feishu</p>
     */
    @NameInMap("AuthProvider")
    public String authProvider;

    /**
     * <p>The authentication provider configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;github&quot;:{&quot;authAppId&quot;:&quot;example-app-id&quot;,&quot;authAppSecret&quot;:&quot;example-secret&quot;,&quot;trustedDomain&quot;:&quot;example.com&quot;}}</p>
     */
    @NameInMap("AuthProviderConfig")
    public String authProviderConfig;

    /**
     * <p>Specifies whether an EIP is automatically created and attached.</p>
     */
    @NameInMap("AutoAllocatePublicEip")
    public Boolean autoAllocatePublicEip;

    /**
     * <p>Specifies whether to automatically create a PolarLakebase cold storage instance. Valid values:</p>
     * <ul>
     * <li>false (default): Do not automatically create.</li>
     * <li>true: Automatically create.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AutoCreatePolarFs")
    public Boolean autoCreatePolarFs;

    /**
     * <p>Specifies whether to enable auto-renewal.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("AutoRenew")
    public Boolean autoRenew;

    /**
     * <p>Specifies whether to automatically use a coupon. Valid values:</p>
     * <ul>
     * <li>true (default): Use a coupon.</li>
     * <li>false: Do not use a coupon.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("AutoUseCoupon")
    public Boolean autoUseCoupon;

    /**
     * <p>The list of custom application subcomponents.</p>
     */
    @NameInMap("Components")
    public java.util.List<CreateApplicationRequestComponents> components;

    /**
     * <p>The ID of the PolarDB instance that the application depends on.</p>
     * 
     * <strong>example:</strong>
     * <p>pc-**************</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    /**
     * <p>The description or remark of the application.</p>
     * 
     * <strong>example:</strong>
     * <p>myapp</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The expected list of DNAT entries for NAT mapping. Specify this parameter together with VpcNatGatewayId. This parameter can be left empty, which indicates that no DNAT entries are created.</p>
     */
    @NameInMap("DnatEntries")
    public java.util.List<CreateApplicationRequestDnatEntries> dnatEntries;

    /**
     * <p>The dedicated DNAT IP address allocated by the customer for NAT mapping, which is separate from the SNAT IP address. The IP address must belong to the NAT gateway, be in the available state, and the vSwitch where the gateway resides must belong to the primary CIDR block reachable from the office network. Specify this parameter together with VpcNatGatewayId. Prerequisite: An SNAT entry is bound to the vSwitch where the application resides.</p>
     * 
     * <strong>example:</strong>
     * <p>10.64.0.10</p>
     */
    @NameInMap("DnatIpAddress")
    public String dnatIpAddress;

    /**
     * <p>Specifies whether to perform a dry run. Default value: <code>false</code>. If you set this parameter to <code>true</code>, only parameter and resource validation is performed, and no resources are actually created.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The list of custom service endpoints. By default, a VPC endpoint is created.</p>
     */
    @NameInMap("Endpoints")
    public java.util.List<CreateApplicationRequestEndpoints> endpoints;

    /**
     * <p>The required parameters for the knowledge application.</p>
     */
    @NameInMap("KnowledgeApplicationSpec")
    public CreateApplicationRequestKnowledgeApplicationSpec knowledgeApplicationSpec;

    /**
     * <p>The required parameters for the mem0 application.</p>
     */
    @NameInMap("MemApplicationSpec")
    public CreateApplicationRequestMemApplicationSpec memApplicationSpec;

    /**
     * <p>The API of the model. This parameter takes effect only when ApplicationType is set to polarclaw.</p>
     * 
     * <strong>example:</strong>
     * <p>openai-completions</p>
     */
    @NameInMap("ModelApi")
    public String modelApi;

    /**
     * <p>The API key of the model. This parameter takes effect only when ApplicationType is set to polarclaw.</p>
     * 
     * <strong>example:</strong>
     * <p>sk-xxxxxx</p>
     */
    @NameInMap("ModelApiKey")
    public String modelApiKey;

    /**
     * <p>The base URL of the model. This parameter takes effect only when ApplicationType is set to polarclaw.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://dashscope.aliyuncs.com/compatible-mode/v1">https://dashscope.aliyuncs.com/compatible-mode/v1</a></p>
     */
    @NameInMap("ModelBaseUrl")
    public String modelBaseUrl;

    /**
     * <p>The source of the model. Valid values:</p>
     * <ul>
     * <li>bailian: Model Studio models.</li>
     * <li>custom: Custom models.</li>
     * <li>maas: PolarDB model operator.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>bailian</p>
     */
    @NameInMap("ModelFrom")
    public String modelFrom;

    /**
     * <p>The name of the model. This parameter takes effect only when ApplicationType is set to polarclaw.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen3-max</p>
     */
    @NameInMap("ModelName")
    public String modelName;

    /**
     * <p>The list of parameters.</p>
     */
    @NameInMap("Parameters")
    public java.util.List<CreateApplicationRequestParameters> parameters;

    /**
     * <p>The billing method.</p>
     * 
     * <strong>example:</strong>
     * <p>Postpaid</p>
     */
    @NameInMap("PayType")
    public String payType;

    /**
     * <p>The subscription period unit.</p>
     * 
     * <strong>example:</strong>
     * <p>Year</p>
     */
    @NameInMap("Period")
    public String period;

    /**
     * <p>The instance ID of the PolarLakebase cold storage or high-performance instance. Default value: empty. If you specify this parameter, the corresponding storage is mounted to the application.</p>
     * <p>This parameter is supported only for the following applications:</p>
     * <ul>
     * <li>supabase</li>
     * <li>raycluster</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>pcs-********************</p>
     */
    @NameInMap("PolarFSInstanceId")
    public String polarFSInstanceId;

    /**
     * <p>The coupon code. If you do not specify this parameter, the default coupon is used.</p>
     * 
     * <strong>example:</strong>
     * <p>727xxxxxx934</p>
     */
    @NameInMap("PromotionCode")
    public String promotionCode;

    /**
     * <p>The region ID. Default value: the region of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The resource group ID.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-********************</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The ID of the security group.</p>
     * 
     * <strong>example:</strong>
     * <p>sg-********************</p>
     */
    @NameInMap("SecurityGroupId")
    public String securityGroupId;

    /**
     * <p>The name of the IP address whitelist group. Default value: <code>default</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("SecurityIPArrayName")
    public String securityIPArrayName;

    /**
     * <p>The IP address whitelist. If you do not specify this parameter, the default value <code>127.0.0.1</code> is used.</p>
     * 
     * <strong>example:</strong>
     * <p>127.0.0.1,172.17.0.0/24</p>
     */
    @NameInMap("SecurityIPList")
    public String securityIPList;

    /**
     * <p>The type of the IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>ipv4</p>
     */
    @NameInMap("SecurityIPType")
    public String securityIPType;

    /**
     * <p>Specifies whether to apply for the use of model space. This parameter takes effect only for Mem0 applications. The final admission is determined by the server.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ShouldUseModelSpace")
    public Boolean shouldUseModelSpace;

    /**
     * <p>The skill template ID.</p>
     * 
     * <strong>example:</strong>
     * <p>pst-123456</p>
     */
    @NameInMap("SkillTemplateId")
    public String skillTemplateId;

    /**
     * <p>The list of application storages.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;StorageType&quot;:&quot;oss&quot;,&quot;StorageInstanceId&quot;:&quot;pfs-xxxx&quot;,&quot;EndpointId&quot;:&quot;pe-xxxx&quot;}]</p>
     */
    @NameInMap("Storages")
    public java.util.List<CreateApplicationRequestStorages> storages;

    /**
     * <p>The tag.</p>
     */
    @NameInMap("Tag")
    public java.util.List<CreateApplicationRequestTag> tag;

    /**
     * <p>The target version.</p>
     * 
     * <strong>example:</strong>
     * <p>latest</p>
     */
    @NameInMap("TargetVersion")
    public String targetVersion;

    /**
     * <p>The subscription period.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("UsedTime")
    public String usedTime;

    /**
     * <p>The vSwitch ID. Default value: the vSwitch in the primary zone of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-*********************</p>
     */
    @NameInMap("VSwitchId")
    public String vSwitchId;

    /**
     * <p>The VPC ID.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-********************</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    /**
     * <p>The NAT gateway ID of the customer-managed VPC NAT gateway for NAT mapping. If you specify this parameter, NAT mapping is enabled when the instance is created. The NAT gateway must be in the same VPC as the application, use the private network type (intranet), and be in the active state.</p>
     * 
     * <strong>example:</strong>
     * <p>ngw-xxx</p>
     */
    @NameInMap("VpcNatGatewayId")
    public String vpcNatGatewayId;

    /**
     * <p>The zone ID. Default value: the primary zone of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing-k</p>
     */
    @NameInMap("ZoneId")
    public String zoneId;

    public static CreateApplicationRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateApplicationRequest self = new CreateApplicationRequest();
        return TeaModel.build(map, self);
    }

    public CreateApplicationRequest setAIDBClusterId(String AIDBClusterId) {
        this.AIDBClusterId = AIDBClusterId;
        return this;
    }
    public String getAIDBClusterId() {
        return this.AIDBClusterId;
    }

    public CreateApplicationRequest setAgenticDBBranchSpec(CreateApplicationRequestAgenticDBBranchSpec agenticDBBranchSpec) {
        this.agenticDBBranchSpec = agenticDBBranchSpec;
        return this;
    }
    public CreateApplicationRequestAgenticDBBranchSpec getAgenticDBBranchSpec() {
        return this.agenticDBBranchSpec;
    }

    public CreateApplicationRequest setAgenticDBClusterId(String agenticDBClusterId) {
        this.agenticDBClusterId = agenticDBClusterId;
        return this;
    }
    public String getAgenticDBClusterId() {
        return this.agenticDBClusterId;
    }

    public CreateApplicationRequest setApplicationType(String applicationType) {
        this.applicationType = applicationType;
        return this;
    }
    public String getApplicationType() {
        return this.applicationType;
    }

    public CreateApplicationRequest setArchitecture(String architecture) {
        this.architecture = architecture;
        return this;
    }
    public String getArchitecture() {
        return this.architecture;
    }

    public CreateApplicationRequest setAuthProvider(String authProvider) {
        this.authProvider = authProvider;
        return this;
    }
    public String getAuthProvider() {
        return this.authProvider;
    }

    public CreateApplicationRequest setAuthProviderConfig(String authProviderConfig) {
        this.authProviderConfig = authProviderConfig;
        return this;
    }
    public String getAuthProviderConfig() {
        return this.authProviderConfig;
    }

    public CreateApplicationRequest setAutoAllocatePublicEip(Boolean autoAllocatePublicEip) {
        this.autoAllocatePublicEip = autoAllocatePublicEip;
        return this;
    }
    public Boolean getAutoAllocatePublicEip() {
        return this.autoAllocatePublicEip;
    }

    public CreateApplicationRequest setAutoCreatePolarFs(Boolean autoCreatePolarFs) {
        this.autoCreatePolarFs = autoCreatePolarFs;
        return this;
    }
    public Boolean getAutoCreatePolarFs() {
        return this.autoCreatePolarFs;
    }

    public CreateApplicationRequest setAutoRenew(Boolean autoRenew) {
        this.autoRenew = autoRenew;
        return this;
    }
    public Boolean getAutoRenew() {
        return this.autoRenew;
    }

    public CreateApplicationRequest setAutoUseCoupon(Boolean autoUseCoupon) {
        this.autoUseCoupon = autoUseCoupon;
        return this;
    }
    public Boolean getAutoUseCoupon() {
        return this.autoUseCoupon;
    }

    public CreateApplicationRequest setComponents(java.util.List<CreateApplicationRequestComponents> components) {
        this.components = components;
        return this;
    }
    public java.util.List<CreateApplicationRequestComponents> getComponents() {
        return this.components;
    }

    public CreateApplicationRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public CreateApplicationRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateApplicationRequest setDnatEntries(java.util.List<CreateApplicationRequestDnatEntries> dnatEntries) {
        this.dnatEntries = dnatEntries;
        return this;
    }
    public java.util.List<CreateApplicationRequestDnatEntries> getDnatEntries() {
        return this.dnatEntries;
    }

    public CreateApplicationRequest setDnatIpAddress(String dnatIpAddress) {
        this.dnatIpAddress = dnatIpAddress;
        return this;
    }
    public String getDnatIpAddress() {
        return this.dnatIpAddress;
    }

    public CreateApplicationRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public CreateApplicationRequest setEndpoints(java.util.List<CreateApplicationRequestEndpoints> endpoints) {
        this.endpoints = endpoints;
        return this;
    }
    public java.util.List<CreateApplicationRequestEndpoints> getEndpoints() {
        return this.endpoints;
    }

    public CreateApplicationRequest setKnowledgeApplicationSpec(CreateApplicationRequestKnowledgeApplicationSpec knowledgeApplicationSpec) {
        this.knowledgeApplicationSpec = knowledgeApplicationSpec;
        return this;
    }
    public CreateApplicationRequestKnowledgeApplicationSpec getKnowledgeApplicationSpec() {
        return this.knowledgeApplicationSpec;
    }

    public CreateApplicationRequest setMemApplicationSpec(CreateApplicationRequestMemApplicationSpec memApplicationSpec) {
        this.memApplicationSpec = memApplicationSpec;
        return this;
    }
    public CreateApplicationRequestMemApplicationSpec getMemApplicationSpec() {
        return this.memApplicationSpec;
    }

    public CreateApplicationRequest setModelApi(String modelApi) {
        this.modelApi = modelApi;
        return this;
    }
    public String getModelApi() {
        return this.modelApi;
    }

    public CreateApplicationRequest setModelApiKey(String modelApiKey) {
        this.modelApiKey = modelApiKey;
        return this;
    }
    public String getModelApiKey() {
        return this.modelApiKey;
    }

    public CreateApplicationRequest setModelBaseUrl(String modelBaseUrl) {
        this.modelBaseUrl = modelBaseUrl;
        return this;
    }
    public String getModelBaseUrl() {
        return this.modelBaseUrl;
    }

    public CreateApplicationRequest setModelFrom(String modelFrom) {
        this.modelFrom = modelFrom;
        return this;
    }
    public String getModelFrom() {
        return this.modelFrom;
    }

    public CreateApplicationRequest setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }
    public String getModelName() {
        return this.modelName;
    }

    public CreateApplicationRequest setParameters(java.util.List<CreateApplicationRequestParameters> parameters) {
        this.parameters = parameters;
        return this;
    }
    public java.util.List<CreateApplicationRequestParameters> getParameters() {
        return this.parameters;
    }

    public CreateApplicationRequest setPayType(String payType) {
        this.payType = payType;
        return this;
    }
    public String getPayType() {
        return this.payType;
    }

    public CreateApplicationRequest setPeriod(String period) {
        this.period = period;
        return this;
    }
    public String getPeriod() {
        return this.period;
    }

    public CreateApplicationRequest setPolarFSInstanceId(String polarFSInstanceId) {
        this.polarFSInstanceId = polarFSInstanceId;
        return this;
    }
    public String getPolarFSInstanceId() {
        return this.polarFSInstanceId;
    }

    public CreateApplicationRequest setPromotionCode(String promotionCode) {
        this.promotionCode = promotionCode;
        return this;
    }
    public String getPromotionCode() {
        return this.promotionCode;
    }

    public CreateApplicationRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateApplicationRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public CreateApplicationRequest setSecurityGroupId(String securityGroupId) {
        this.securityGroupId = securityGroupId;
        return this;
    }
    public String getSecurityGroupId() {
        return this.securityGroupId;
    }

    public CreateApplicationRequest setSecurityIPArrayName(String securityIPArrayName) {
        this.securityIPArrayName = securityIPArrayName;
        return this;
    }
    public String getSecurityIPArrayName() {
        return this.securityIPArrayName;
    }

    public CreateApplicationRequest setSecurityIPList(String securityIPList) {
        this.securityIPList = securityIPList;
        return this;
    }
    public String getSecurityIPList() {
        return this.securityIPList;
    }

    public CreateApplicationRequest setSecurityIPType(String securityIPType) {
        this.securityIPType = securityIPType;
        return this;
    }
    public String getSecurityIPType() {
        return this.securityIPType;
    }

    public CreateApplicationRequest setShouldUseModelSpace(Boolean shouldUseModelSpace) {
        this.shouldUseModelSpace = shouldUseModelSpace;
        return this;
    }
    public Boolean getShouldUseModelSpace() {
        return this.shouldUseModelSpace;
    }

    public CreateApplicationRequest setSkillTemplateId(String skillTemplateId) {
        this.skillTemplateId = skillTemplateId;
        return this;
    }
    public String getSkillTemplateId() {
        return this.skillTemplateId;
    }

    public CreateApplicationRequest setStorages(java.util.List<CreateApplicationRequestStorages> storages) {
        this.storages = storages;
        return this;
    }
    public java.util.List<CreateApplicationRequestStorages> getStorages() {
        return this.storages;
    }

    public CreateApplicationRequest setTag(java.util.List<CreateApplicationRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<CreateApplicationRequestTag> getTag() {
        return this.tag;
    }

    public CreateApplicationRequest setTargetVersion(String targetVersion) {
        this.targetVersion = targetVersion;
        return this;
    }
    public String getTargetVersion() {
        return this.targetVersion;
    }

    public CreateApplicationRequest setUsedTime(String usedTime) {
        this.usedTime = usedTime;
        return this;
    }
    public String getUsedTime() {
        return this.usedTime;
    }

    public CreateApplicationRequest setVSwitchId(String vSwitchId) {
        this.vSwitchId = vSwitchId;
        return this;
    }
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    public CreateApplicationRequest setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

    public CreateApplicationRequest setVpcNatGatewayId(String vpcNatGatewayId) {
        this.vpcNatGatewayId = vpcNatGatewayId;
        return this;
    }
    public String getVpcNatGatewayId() {
        return this.vpcNatGatewayId;
    }

    public CreateApplicationRequest setZoneId(String zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public String getZoneId() {
        return this.zoneId;
    }

    public static class CreateApplicationRequestAgenticDBBranchSpec extends TeaModel {
        /**
         * <p>The AgenticDB branch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>br-9054b3b7649e4c0d977bd0df37</p>
         */
        @NameInMap("BranchId")
        public String branchId;

        /**
         * <p>The AgenticDB cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>pagc-2zea920mcvd5o87</p>
         */
        @NameInMap("DBClusterId")
        public String DBClusterId;

        /**
         * <p>The source application ID.</p>
         * 
         * <strong>example:</strong>
         * <p>pa-source</p>
         */
        @NameInMap("ForkFromApplicationId")
        public String forkFromApplicationId;

        /**
         * <p>Specifies whether to create the application based on a specified AgenticDB branch.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ForkFromBranch")
        public Boolean forkFromBranch;

        /**
         * <p>The AgenticDB project ID.</p>
         * 
         * <strong>example:</strong>
         * <p>proj-d7849d0050664c758af795d468</p>
         */
        @NameInMap("ProjectId")
        public String projectId;

        /**
         * <p>The AgenticDB tenant ID.</p>
         * 
         * <strong>example:</strong>
         * <p>t-cfc2d7df0e59439681f0087f51</p>
         */
        @NameInMap("TenantId")
        public String tenantId;

        public static CreateApplicationRequestAgenticDBBranchSpec build(java.util.Map<String, ?> map) throws Exception {
            CreateApplicationRequestAgenticDBBranchSpec self = new CreateApplicationRequestAgenticDBBranchSpec();
            return TeaModel.build(map, self);
        }

        public CreateApplicationRequestAgenticDBBranchSpec setBranchId(String branchId) {
            this.branchId = branchId;
            return this;
        }
        public String getBranchId() {
            return this.branchId;
        }

        public CreateApplicationRequestAgenticDBBranchSpec setDBClusterId(String DBClusterId) {
            this.DBClusterId = DBClusterId;
            return this;
        }
        public String getDBClusterId() {
            return this.DBClusterId;
        }

        public CreateApplicationRequestAgenticDBBranchSpec setForkFromApplicationId(String forkFromApplicationId) {
            this.forkFromApplicationId = forkFromApplicationId;
            return this;
        }
        public String getForkFromApplicationId() {
            return this.forkFromApplicationId;
        }

        public CreateApplicationRequestAgenticDBBranchSpec setForkFromBranch(Boolean forkFromBranch) {
            this.forkFromBranch = forkFromBranch;
            return this;
        }
        public Boolean getForkFromBranch() {
            return this.forkFromBranch;
        }

        public CreateApplicationRequestAgenticDBBranchSpec setProjectId(String projectId) {
            this.projectId = projectId;
            return this;
        }
        public String getProjectId() {
            return this.projectId;
        }

        public CreateApplicationRequestAgenticDBBranchSpec setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

    }

    public static class CreateApplicationRequestComponents extends TeaModel {
        /**
         * <p>The specifications of the application subcomponent.</p>
         * 
         * <strong>example:</strong>
         * <p>polar.app.g2.medium</p>
         */
        @NameInMap("ComponentClass")
        public String componentClass;

        /**
         * <p>The maximum number of application subcomponents of the same specifications. Default value: the value of ComponentReplica.</p>
         * <p>This parameter is supported only for raycluster.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ComponentMaxReplica")
        public Long componentMaxReplica;

        /**
         * <p>The number of replicas for the application subcomponent. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ComponentReplica")
        public Long componentReplica;

        /**
         * <p>The type of the application subcomponent.</p>
         * <p>Valid values for supabase:</p>
         * <ul>
         * <li>gateway</li>
         * <li>backend</li>
         * </ul>
         * <p>Valid values for raycluster:</p>
         * <ul>
         * <li>head</li>
         * <li>worker</li>
         * <li>gpuworker</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>gateway</p>
         */
        @NameInMap("ComponentType")
        public String componentType;

        /**
         * <p>The maximum number of instances for component scaling.</p>
         * 
         * <strong>example:</strong>
         * <p>16</p>
         */
        @NameInMap("ScaleMax")
        public String scaleMax;

        /**
         * <p>The minimum number of instances for component scaling.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ScaleMin")
        public String scaleMin;

        /**
         * <p>The security groups of the application subcomponent. Separate multiple security group IDs with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>sg-********************</p>
         */
        @NameInMap("SecurityGroups")
        public String securityGroups;

        /**
         * <p>The name of the IP address whitelist group for the application subcomponent. Default value: default.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("SecurityIPArrayName")
        public String securityIPArrayName;

        /**
         * <p>The IP addresses in the whitelist of the application subcomponent. Separate multiple IP addresses with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>127.0.0.1</p>
         */
        @NameInMap("SecurityIPList")
        public String securityIPList;

        /**
         * <p>The type of the IP addresses in the whitelist of the application subcomponent. Default value: ipv4.</p>
         * 
         * <strong>example:</strong>
         * <p>ipv4</p>
         */
        @NameInMap("SecurityIPType")
        public String securityIPType;

        public static CreateApplicationRequestComponents build(java.util.Map<String, ?> map) throws Exception {
            CreateApplicationRequestComponents self = new CreateApplicationRequestComponents();
            return TeaModel.build(map, self);
        }

        public CreateApplicationRequestComponents setComponentClass(String componentClass) {
            this.componentClass = componentClass;
            return this;
        }
        public String getComponentClass() {
            return this.componentClass;
        }

        public CreateApplicationRequestComponents setComponentMaxReplica(Long componentMaxReplica) {
            this.componentMaxReplica = componentMaxReplica;
            return this;
        }
        public Long getComponentMaxReplica() {
            return this.componentMaxReplica;
        }

        public CreateApplicationRequestComponents setComponentReplica(Long componentReplica) {
            this.componentReplica = componentReplica;
            return this;
        }
        public Long getComponentReplica() {
            return this.componentReplica;
        }

        public CreateApplicationRequestComponents setComponentType(String componentType) {
            this.componentType = componentType;
            return this;
        }
        public String getComponentType() {
            return this.componentType;
        }

        public CreateApplicationRequestComponents setScaleMax(String scaleMax) {
            this.scaleMax = scaleMax;
            return this;
        }
        public String getScaleMax() {
            return this.scaleMax;
        }

        public CreateApplicationRequestComponents setScaleMin(String scaleMin) {
            this.scaleMin = scaleMin;
            return this;
        }
        public String getScaleMin() {
            return this.scaleMin;
        }

        public CreateApplicationRequestComponents setSecurityGroups(String securityGroups) {
            this.securityGroups = securityGroups;
            return this;
        }
        public String getSecurityGroups() {
            return this.securityGroups;
        }

        public CreateApplicationRequestComponents setSecurityIPArrayName(String securityIPArrayName) {
            this.securityIPArrayName = securityIPArrayName;
            return this;
        }
        public String getSecurityIPArrayName() {
            return this.securityIPArrayName;
        }

        public CreateApplicationRequestComponents setSecurityIPList(String securityIPList) {
            this.securityIPList = securityIPList;
            return this;
        }
        public String getSecurityIPList() {
            return this.securityIPList;
        }

        public CreateApplicationRequestComponents setSecurityIPType(String securityIPType) {
            this.securityIPType = securityIPType;
            return this;
        }
        public String getSecurityIPType() {
            return this.securityIPType;
        }

    }

    public static class CreateApplicationRequestDnatEntries extends TeaModel {
        /**
         * <p>The frontend port. This parameter is optional. By default, the system automatically assigns a port and avoids ports already occupied by the gateway. You can query the assigned port by calling the DescribeApplicationAttribute operation.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("FrontPort")
        public Integer frontPort;

        /**
         * <p>The port name. Valid values: webui, hermesagent, dashboard, and ssh.</p>
         * 
         * <strong>example:</strong>
         * <p>webui</p>
         */
        @NameInMap("PortName")
        public String portName;

        public static CreateApplicationRequestDnatEntries build(java.util.Map<String, ?> map) throws Exception {
            CreateApplicationRequestDnatEntries self = new CreateApplicationRequestDnatEntries();
            return TeaModel.build(map, self);
        }

        public CreateApplicationRequestDnatEntries setFrontPort(Integer frontPort) {
            this.frontPort = frontPort;
            return this;
        }
        public Integer getFrontPort() {
            return this.frontPort;
        }

        public CreateApplicationRequestDnatEntries setPortName(String portName) {
            this.portName = portName;
            return this;
        }
        public String getPortName() {
            return this.portName;
        }

    }

    public static class CreateApplicationRequestEndpoints extends TeaModel {
        /**
         * <p>The description of the service endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>my_endpoint</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The service endpoint type. Set the value to Primary.</p>
         * 
         * <strong>example:</strong>
         * <p>Primary</p>
         */
        @NameInMap("EndpointType")
        public String endpointType;

        public static CreateApplicationRequestEndpoints build(java.util.Map<String, ?> map) throws Exception {
            CreateApplicationRequestEndpoints self = new CreateApplicationRequestEndpoints();
            return TeaModel.build(map, self);
        }

        public CreateApplicationRequestEndpoints setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateApplicationRequestEndpoints setEndpointType(String endpointType) {
            this.endpointType = endpointType;
            return this;
        }
        public String getEndpointType() {
            return this.endpointType;
        }

    }

    public static class CreateApplicationRequestKnowledgeApplicationSpec extends TeaModel {
        /**
         * <p>The password for the dashboard.</p>
         * 
         * <strong>example:</strong>
         * <p>test-dashboard-password</p>
         */
        @NameInMap("DashboardPassword")
        public String dashboardPassword;

        /**
         * <p>The password.</p>
         * 
         * <strong>example:</strong>
         * <p>test-user-password</p>
         */
        @NameInMap("DbPassword")
        public String dbPassword;

        /**
         * <p>The name of the LLM model, such as qwen3-max. This parameter is required for knowledge applications.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-max</p>
         */
        @NameInMap("LlmModel")
        public String llmModel;

        /**
         * <p>The instance ID of the PolarAI embedding model.</p>
         * 
         * <strong>example:</strong>
         * <p>pm-xxxxxx</p>
         */
        @NameInMap("PolarAIEmbedderInstanceId")
        public String polarAIEmbedderInstanceId;

        /**
         * <p>The instance ID of the PolarAI LLM model.</p>
         * 
         * <strong>example:</strong>
         * <p>pm-xxxxxx</p>
         */
        @NameInMap("PolarAILlmInstanceId")
        public String polarAILlmInstanceId;

        /**
         * <p>The instance ID of the PolarAI reranker model.</p>
         * 
         * <strong>example:</strong>
         * <p>pm-xxxxxx</p>
         */
        @NameInMap("PolarAIRerankerInstanceId")
        public String polarAIRerankerInstanceId;

        /**
         * <p>The instance ID of the PolarAI vision-language model.</p>
         * 
         * <strong>example:</strong>
         * <p>pm-xxxxxx</p>
         */
        @NameInMap("PolarAIVlInstanceId")
        public String polarAIVlInstanceId;

        public static CreateApplicationRequestKnowledgeApplicationSpec build(java.util.Map<String, ?> map) throws Exception {
            CreateApplicationRequestKnowledgeApplicationSpec self = new CreateApplicationRequestKnowledgeApplicationSpec();
            return TeaModel.build(map, self);
        }

        public CreateApplicationRequestKnowledgeApplicationSpec setDashboardPassword(String dashboardPassword) {
            this.dashboardPassword = dashboardPassword;
            return this;
        }
        public String getDashboardPassword() {
            return this.dashboardPassword;
        }

        public CreateApplicationRequestKnowledgeApplicationSpec setDbPassword(String dbPassword) {
            this.dbPassword = dbPassword;
            return this;
        }
        public String getDbPassword() {
            return this.dbPassword;
        }

        public CreateApplicationRequestKnowledgeApplicationSpec setLlmModel(String llmModel) {
            this.llmModel = llmModel;
            return this;
        }
        public String getLlmModel() {
            return this.llmModel;
        }

        public CreateApplicationRequestKnowledgeApplicationSpec setPolarAIEmbedderInstanceId(String polarAIEmbedderInstanceId) {
            this.polarAIEmbedderInstanceId = polarAIEmbedderInstanceId;
            return this;
        }
        public String getPolarAIEmbedderInstanceId() {
            return this.polarAIEmbedderInstanceId;
        }

        public CreateApplicationRequestKnowledgeApplicationSpec setPolarAILlmInstanceId(String polarAILlmInstanceId) {
            this.polarAILlmInstanceId = polarAILlmInstanceId;
            return this;
        }
        public String getPolarAILlmInstanceId() {
            return this.polarAILlmInstanceId;
        }

        public CreateApplicationRequestKnowledgeApplicationSpec setPolarAIRerankerInstanceId(String polarAIRerankerInstanceId) {
            this.polarAIRerankerInstanceId = polarAIRerankerInstanceId;
            return this;
        }
        public String getPolarAIRerankerInstanceId() {
            return this.polarAIRerankerInstanceId;
        }

        public CreateApplicationRequestKnowledgeApplicationSpec setPolarAIVlInstanceId(String polarAIVlInstanceId) {
            this.polarAIVlInstanceId = polarAIVlInstanceId;
            return this;
        }
        public String getPolarAIVlInstanceId() {
            return this.polarAIVlInstanceId;
        }

    }

    public static class CreateApplicationRequestMemApplicationSpec extends TeaModel {
        /**
         * <p>The name of the database.</p>
         * 
         * <strong>example:</strong>
         * <p>test-database-name</p>
         */
        @NameInMap("DbName")
        public String dbName;

        /**
         * <p>The password.</p>
         * 
         * <strong>example:</strong>
         * <p>test-user-password</p>
         */
        @NameInMap("DbPassword")
        public String dbPassword;

        /**
         * <p>The username.</p>
         * 
         * <strong>example:</strong>
         * <p>test-user</p>
         */
        @NameInMap("DbUser")
        public String dbUser;

        /**
         * <p>The name of the embedder model, such as text-embedding-v4. This parameter is required for mem0 applications.</p>
         * 
         * <strong>example:</strong>
         * <p>text-embedding-v4</p>
         */
        @NameInMap("EmbedderModel")
        public String embedderModel;

        /**
         * <p>The vector dimensions.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("EmbedderModelDimension")
        public Integer embedderModelDimension;

        /**
         * <p>The graph LLM model.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen-plus</p>
         */
        @NameInMap("GraphLlmModel")
        public String graphLlmModel;

        /**
         * <p>The name of the LLM model, such as qwen3-max. This parameter is required for mem0 applications.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-max</p>
         */
        @NameInMap("LlmModel")
        public String llmModel;

        /**
         * <p>The memory type, such as multimodal.</p>
         * 
         * <strong>example:</strong>
         * <p>MULTIMODAL_TEXT</p>
         */
        @NameInMap("MemoryType")
        public String memoryType;

        /**
         * <p>The instance ID of the PolarAI embedding model.</p>
         * 
         * <strong>example:</strong>
         * <p>pm-xxx</p>
         */
        @NameInMap("PolarAIEmbedderInstanceId")
        public String polarAIEmbedderInstanceId;

        /**
         * <p>The instance ID of the PolarAI graph LLM model.</p>
         * 
         * <strong>example:</strong>
         * <p>pm-xxx</p>
         */
        @NameInMap("PolarAIGraphLlmInstanceId")
        public String polarAIGraphLlmInstanceId;

        /**
         * <p>The instance ID of the PolarAI LLM model.</p>
         * 
         * <strong>example:</strong>
         * <p>pm-xxx</p>
         */
        @NameInMap("PolarAILlmInstanceId")
        public String polarAILlmInstanceId;

        /**
         * <p>The instance ID of the PolarAI reranker model.</p>
         * 
         * <strong>example:</strong>
         * <p>pm-xxx</p>
         */
        @NameInMap("PolarAIRerankerInstanceId")
        public String polarAIRerankerInstanceId;

        /**
         * <p>The name of the project, which corresponds to the schema used to store project data in the database.</p>
         * 
         * <strong>example:</strong>
         * <p>test-project-name</p>
         */
        @NameInMap("ProjectName")
        public String projectName;

        /**
         * <p>The name of the reranker model, such as qwen3-rerank. This parameter is required for mem0 applications.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-rerank</p>
         */
        @NameInMap("RerankerModel")
        public String rerankerModel;

        /**
         * <p>The number of table shards.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Shard")
        public Integer shard;

        /**
         * <p>The name of the visual embedder model.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3.7-text-embedding</p>
         */
        @NameInMap("VisualEmbedderModel")
        public String visualEmbedderModel;

        /**
         * <p>The vector dimensions of the visual embedder model.</p>
         * 
         * <strong>example:</strong>
         * <p>2560</p>
         */
        @NameInMap("VisualEmbedderModelDimension")
        public Integer visualEmbedderModelDimension;

        /**
         * <p>The list of visual LLM modalities, such as image.</p>
         */
        @NameInMap("VisualLlmModalities")
        public java.util.List<String> visualLlmModalities;

        /**
         * <p>The name of the visual LLM model.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3.6-flash</p>
         */
        @NameInMap("VisualLlmModel")
        public String visualLlmModel;

        public static CreateApplicationRequestMemApplicationSpec build(java.util.Map<String, ?> map) throws Exception {
            CreateApplicationRequestMemApplicationSpec self = new CreateApplicationRequestMemApplicationSpec();
            return TeaModel.build(map, self);
        }

        public CreateApplicationRequestMemApplicationSpec setDbName(String dbName) {
            this.dbName = dbName;
            return this;
        }
        public String getDbName() {
            return this.dbName;
        }

        public CreateApplicationRequestMemApplicationSpec setDbPassword(String dbPassword) {
            this.dbPassword = dbPassword;
            return this;
        }
        public String getDbPassword() {
            return this.dbPassword;
        }

        public CreateApplicationRequestMemApplicationSpec setDbUser(String dbUser) {
            this.dbUser = dbUser;
            return this;
        }
        public String getDbUser() {
            return this.dbUser;
        }

        public CreateApplicationRequestMemApplicationSpec setEmbedderModel(String embedderModel) {
            this.embedderModel = embedderModel;
            return this;
        }
        public String getEmbedderModel() {
            return this.embedderModel;
        }

        public CreateApplicationRequestMemApplicationSpec setEmbedderModelDimension(Integer embedderModelDimension) {
            this.embedderModelDimension = embedderModelDimension;
            return this;
        }
        public Integer getEmbedderModelDimension() {
            return this.embedderModelDimension;
        }

        public CreateApplicationRequestMemApplicationSpec setGraphLlmModel(String graphLlmModel) {
            this.graphLlmModel = graphLlmModel;
            return this;
        }
        public String getGraphLlmModel() {
            return this.graphLlmModel;
        }

        public CreateApplicationRequestMemApplicationSpec setLlmModel(String llmModel) {
            this.llmModel = llmModel;
            return this;
        }
        public String getLlmModel() {
            return this.llmModel;
        }

        public CreateApplicationRequestMemApplicationSpec setMemoryType(String memoryType) {
            this.memoryType = memoryType;
            return this;
        }
        public String getMemoryType() {
            return this.memoryType;
        }

        public CreateApplicationRequestMemApplicationSpec setPolarAIEmbedderInstanceId(String polarAIEmbedderInstanceId) {
            this.polarAIEmbedderInstanceId = polarAIEmbedderInstanceId;
            return this;
        }
        public String getPolarAIEmbedderInstanceId() {
            return this.polarAIEmbedderInstanceId;
        }

        public CreateApplicationRequestMemApplicationSpec setPolarAIGraphLlmInstanceId(String polarAIGraphLlmInstanceId) {
            this.polarAIGraphLlmInstanceId = polarAIGraphLlmInstanceId;
            return this;
        }
        public String getPolarAIGraphLlmInstanceId() {
            return this.polarAIGraphLlmInstanceId;
        }

        public CreateApplicationRequestMemApplicationSpec setPolarAILlmInstanceId(String polarAILlmInstanceId) {
            this.polarAILlmInstanceId = polarAILlmInstanceId;
            return this;
        }
        public String getPolarAILlmInstanceId() {
            return this.polarAILlmInstanceId;
        }

        public CreateApplicationRequestMemApplicationSpec setPolarAIRerankerInstanceId(String polarAIRerankerInstanceId) {
            this.polarAIRerankerInstanceId = polarAIRerankerInstanceId;
            return this;
        }
        public String getPolarAIRerankerInstanceId() {
            return this.polarAIRerankerInstanceId;
        }

        public CreateApplicationRequestMemApplicationSpec setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public CreateApplicationRequestMemApplicationSpec setRerankerModel(String rerankerModel) {
            this.rerankerModel = rerankerModel;
            return this;
        }
        public String getRerankerModel() {
            return this.rerankerModel;
        }

        public CreateApplicationRequestMemApplicationSpec setShard(Integer shard) {
            this.shard = shard;
            return this;
        }
        public Integer getShard() {
            return this.shard;
        }

        public CreateApplicationRequestMemApplicationSpec setVisualEmbedderModel(String visualEmbedderModel) {
            this.visualEmbedderModel = visualEmbedderModel;
            return this;
        }
        public String getVisualEmbedderModel() {
            return this.visualEmbedderModel;
        }

        public CreateApplicationRequestMemApplicationSpec setVisualEmbedderModelDimension(Integer visualEmbedderModelDimension) {
            this.visualEmbedderModelDimension = visualEmbedderModelDimension;
            return this;
        }
        public Integer getVisualEmbedderModelDimension() {
            return this.visualEmbedderModelDimension;
        }

        public CreateApplicationRequestMemApplicationSpec setVisualLlmModalities(java.util.List<String> visualLlmModalities) {
            this.visualLlmModalities = visualLlmModalities;
            return this;
        }
        public java.util.List<String> getVisualLlmModalities() {
            return this.visualLlmModalities;
        }

        public CreateApplicationRequestMemApplicationSpec setVisualLlmModel(String visualLlmModel) {
            this.visualLlmModel = visualLlmModel;
            return this;
        }
        public String getVisualLlmModel() {
            return this.visualLlmModel;
        }

    }

    public static class CreateApplicationRequestParameters extends TeaModel {
        /**
         * <p>The parameter name.</p>
         * 
         * <strong>example:</strong>
         * <p>secret.gateway.auth.token</p>
         */
        @NameInMap("ParameterName")
        public String parameterName;

        /**
         * <p>The parameter value.</p>
         * 
         * <strong>example:</strong>
         * <p>TK***</p>
         */
        @NameInMap("ParameterValue")
        public String parameterValue;

        public static CreateApplicationRequestParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateApplicationRequestParameters self = new CreateApplicationRequestParameters();
            return TeaModel.build(map, self);
        }

        public CreateApplicationRequestParameters setParameterName(String parameterName) {
            this.parameterName = parameterName;
            return this;
        }
        public String getParameterName() {
            return this.parameterName;
        }

        public CreateApplicationRequestParameters setParameterValue(String parameterValue) {
            this.parameterValue = parameterValue;
            return this;
        }
        public String getParameterValue() {
            return this.parameterValue;
        }

    }

    public static class CreateApplicationRequestStorages extends TeaModel {
        /**
         * <p>The mount path in the container.</p>
         * 
         * <strong>example:</strong>
         * <p>/data/container</p>
         */
        @NameInMap("ContainerMountPath")
        public String containerMountPath;

        /**
         * <p>The storage endpoint ID.</p>
         * 
         * <strong>example:</strong>
         * <p>pe-xxxx</p>
         */
        @NameInMap("EndpointId")
        public String endpointId;

        /**
         * <p>The storage mount path.</p>
         * 
         * <strong>example:</strong>
         * <p>/data/source</p>
         */
        @NameInMap("MountPath")
        public String mountPath;

        /**
         * <p>The storage capacity.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("StorageCapacity")
        public String storageCapacity;

        /**
         * <p>The storage access endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>polarfs.example.com</p>
         */
        @NameInMap("StorageEndpoint")
        public String storageEndpoint;

        /**
         * <p>The storage instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>pfs-xxxx</p>
         */
        @NameInMap("StorageInstanceId")
        public String storageInstanceId;

        /**
         * <p>The storage performance level.</p>
         * 
         * <strong>example:</strong>
         * <p>PL1</p>
         */
        @NameInMap("StoragePerformanceLevel")
        public String storagePerformanceLevel;

        /**
         * <p>The storage type.</p>
         * 
         * <strong>example:</strong>
         * <p>oss</p>
         */
        @NameInMap("StorageType")
        public String storageType;

        public static CreateApplicationRequestStorages build(java.util.Map<String, ?> map) throws Exception {
            CreateApplicationRequestStorages self = new CreateApplicationRequestStorages();
            return TeaModel.build(map, self);
        }

        public CreateApplicationRequestStorages setContainerMountPath(String containerMountPath) {
            this.containerMountPath = containerMountPath;
            return this;
        }
        public String getContainerMountPath() {
            return this.containerMountPath;
        }

        public CreateApplicationRequestStorages setEndpointId(String endpointId) {
            this.endpointId = endpointId;
            return this;
        }
        public String getEndpointId() {
            return this.endpointId;
        }

        public CreateApplicationRequestStorages setMountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }
        public String getMountPath() {
            return this.mountPath;
        }

        public CreateApplicationRequestStorages setStorageCapacity(String storageCapacity) {
            this.storageCapacity = storageCapacity;
            return this;
        }
        public String getStorageCapacity() {
            return this.storageCapacity;
        }

        public CreateApplicationRequestStorages setStorageEndpoint(String storageEndpoint) {
            this.storageEndpoint = storageEndpoint;
            return this;
        }
        public String getStorageEndpoint() {
            return this.storageEndpoint;
        }

        public CreateApplicationRequestStorages setStorageInstanceId(String storageInstanceId) {
            this.storageInstanceId = storageInstanceId;
            return this;
        }
        public String getStorageInstanceId() {
            return this.storageInstanceId;
        }

        public CreateApplicationRequestStorages setStoragePerformanceLevel(String storagePerformanceLevel) {
            this.storagePerformanceLevel = storagePerformanceLevel;
            return this;
        }
        public String getStoragePerformanceLevel() {
            return this.storagePerformanceLevel;
        }

        public CreateApplicationRequestStorages setStorageType(String storageType) {
            this.storageType = storageType;
            return this;
        }
        public String getStorageType() {
            return this.storageType;
        }

    }

    public static class CreateApplicationRequestTag extends TeaModel {
        /**
         * <p>The tag key.</p>
         * 
         * <strong>example:</strong>
         * <p>testKey</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value.</p>
         * 
         * <strong>example:</strong>
         * <p>testValue</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateApplicationRequestTag build(java.util.Map<String, ?> map) throws Exception {
            CreateApplicationRequestTag self = new CreateApplicationRequestTag();
            return TeaModel.build(map, self);
        }

        public CreateApplicationRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateApplicationRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
