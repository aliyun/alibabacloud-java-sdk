// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class CreateAIDBClusterShrinkRequest extends TeaModel {
    /**
     * <p>Specifies whether the cluster is managed by an ACK cluster.</p>
     * 
     * <strong>example:</strong>
     * <p>yes</p>
     */
    @NameInMap("AckAdmin")
    public String ackAdmin;

    /**
     * <p>Specifies whether to enable auto-renewal. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: enables auto-renewal.</li>
     * <li><strong>false</strong>: disables auto-renewal.</li>
     * </ul>
     * <p>Default value: <strong>false</strong>.</p>
     * <blockquote>
     * <p>This parameter takes effect only when the <strong>PayType</strong> parameter is set to <strong>Prepaid</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AutoRenew")
    public String autoRenew;

    /**
     * <p>Specifies whether to automatically use a coupon. Valid values:</p>
     * <ul>
     * <li>true (default): uses a coupon.</li>
     * <li>false: does not use a coupon.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AutoUseCoupon")
    public Boolean autoUseCoupon;

    /**
     * <p>The initial model capacity of the instance. It must be a positive integer. A capacity unit of 1000 is equivalent to one L20N GPU.</p>
     * 
     * <strong>example:</strong>
     * <p>4000</p>
     */
    @NameInMap("Capacity")
    public Long capacity;

    /**
     * <p>The client token that is used to ensure the idempotence of the request and prevent duplicate submissions. You can generate the token on the client side. Ensure that the token is unique across different requests. The token is case-sensitive and can be up to 64 ASCII characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>6000170000591aed949d0f54a343f1a4233c1e7d1c5c******</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The container environment variables for the dedicated model, configured based on the desired state.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;MODE&quot;:&quot;fast&quot;}</p>
     */
    @NameInMap("ContainerEnv")
    public String containerEnvShrink;

    /**
     * <p>Specifies whether to create a public endpoint.</p>
     * 
     * <strong>example:</strong>
     * <p>ON</p>
     */
    @NameInMap("CreatePublicEndpoint")
    public String createPublicEndpoint;

    /**
     * <p>The description of the cluster. Fuzzy match is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("DBClusterDescription")
    public String DBClusterDescription;

    /**
     * <p>The PolarDB instance ID on which the application depends.</p>
     * 
     * <strong>example:</strong>
     * <p>pc-******************</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    /**
     * <p>The node specifications. It must be active and available for sale in the target region, and compatible with the selected model (ModelName) and GPU type. Example: polar.pg.g8.8xlarge.gu30 (the actual specification used by AI clusters of the same product, and you must still confirm its availability in the target region and compatibility with the ModelName and GPU type before invoking the API). If the specification is not active, the P_ILLEGAL_CUSTOM_SPEC error is returned. For custom models, you can invoke DescribeAvailableModels to query the model list. The DBInstanceClass field in Items indicates the deployment specification registered for the custom model. For built-in models, this field may currently return a null value and cannot be used as the sole basis for specification discovery.</p>
     * 
     * <strong>example:</strong>
     * <p>polar.pg.g8.8xlarge.gu30</p>
     */
    @NameInMap("DBNodeClass")
    public String DBNodeClass;

    /**
     * <p>The deployment mode. Valid values: shared and dedicated. If this parameter is not specified, the existing configuration is used.</p>
     * 
     * <strong>example:</strong>
     * <p>dedicated</p>
     */
    @NameInMap("DeployForm")
    public String deployForm;

    /**
     * <p>The complete startup command for the dedicated model.</p>
     * 
     * <strong>example:</strong>
     * <p>serve --model qwen</p>
     */
    @NameInMap("DirectCommand")
    public String directCommand;

    /**
     * <p>The model invocation name for clients.</p>
     * 
     * <strong>example:</strong>
     * <p>my-chat</p>
     */
    @NameInMap("DisplayModelName")
    public String displayModelName;

    /**
     * <p>The extension.</p>
     * 
     * <strong>example:</strong>
     * <p>maas</p>
     */
    @NameInMap("Extension")
    public String extension;

    /**
     * <p>The inference engine.</p>
     * 
     * <strong>example:</strong>
     * <p>sglang</p>
     */
    @NameInMap("InferenceEngine")
    public String inferenceEngine;

    /**
     * <p>The ACK cluster ID.</p>
     * 
     * <strong>example:</strong>
     * <p>c1234567890abcdef</p>
     */
    @NameInMap("KubeClusterId")
    public String kubeClusterId;

    /**
     * <p>The Kubernetes configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>apiVersion: v1
     * clusters: []
     * contexts: []
     * kind: Config
     * users: []</p>
     */
    @NameInMap("KubeConfig")
    public String kubeConfig;

    /**
     * <p>The Kubernetes cluster management mode.</p>
     * 
     * <strong>example:</strong>
     * <p>self_k8s</p>
     */
    @NameInMap("KubeManagement")
    public String kubeManagement;

    /**
     * <p>The deployment type.</p>
     * 
     * <strong>example:</strong>
     * <p>aideploy</p>
     */
    @NameInMap("KubeType")
    public String kubeType;

    /**
     * <p>The Kubernetes configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;namespace&quot;:&quot;default&quot;}</p>
     */
    @NameInMap("KubernetesConfig")
    public String kubernetesConfig;

    /**
     * <p>The management mode.</p>
     * 
     * <strong>example:</strong>
     * <p>ack</p>
     */
    @NameInMap("ManagementMode")
    public String managementMode;

    /**
     * <p>The model name.</p>
     * 
     * <strong>example:</strong>
     * <p>Qwen3-30B-A3B</p>
     */
    @NameInMap("ModelName")
    public String modelName;

    /**
     * <p>The model operator space.</p>
     * 
     * <strong>example:</strong>
     * <p>pms-xxx</p>
     */
    @NameInMap("ModelSpace")
    public String modelSpace;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The password.</p>
     * 
     * <strong>example:</strong>
     * <p>Example@123</p>
     */
    @NameInMap("Password")
    public String password;

    /**
     * <p>The billing method. Valid values: </p>
     * <ul>
     * <li><strong>Postpaid</strong>: pay-as-you-go.</li>
     * <li><strong>Prepaid</strong>: subscription.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Postpaid</p>
     */
    @NameInMap("PayType")
    public String payType;

    /**
     * <p>The subscription period. This parameter is required when the billing method is <strong>Prepaid</strong>. Specifies whether the subscription cluster is billed on a yearly or monthly basis. </p>
     * <ul>
     * <li><strong>Year</strong>: yearly.</li>
     * <li><strong>Month</strong>: monthly.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("Period")
    public String period;

    /**
     * <p>The coupon code. If this parameter is not specified, the default coupon is used.</p>
     * 
     * <strong>example:</strong>
     * <p>727xxxxxx934</p>
     */
    @NameInMap("PromotionCode")
    public String promotionCode;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The security group ID. This parameter is actually required. If it is not provided, the server may return errors such as InternalError (500). Make sure to specify this parameter. You can call the ECS DescribeSecurityGroups operation to obtain the security group ID.</p>
     * 
     * <strong>example:</strong>
     * <p>sg-bp**************</p>
     */
    @NameInMap("SecurityGroupId")
    public String securityGroupId;

    /**
     * <p>The storage space.</p>
     * 
     * <strong>example:</strong>
     * <p>1024</p>
     */
    @NameInMap("StorageSpace")
    public Integer storageSpace;

    /**
     * <p>The storage type.</p>
     * 
     * <strong>example:</strong>
     * <p>essdpl0</p>
     */
    @NameInMap("StorageType")
    public String storageType;

    /**
     * <p>The pay-as-you-go time ranges.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("TimeSlices")
    public java.util.List<CreateAIDBClusterShrinkRequestTimeSlices> timeSlices;

    /**
     * <p>The subscription duration. This parameter is required when the billing method is <strong>Prepaid</strong>.</p>
     * <ul>
     * <li>When <strong>Period</strong> is set to <strong>Month</strong>, <strong>UsedTime</strong> must be an integer in the range of <code>[1-9]</code>.</li>
     * <li>When <strong>Period</strong> is set to <strong>Year</strong>, <strong>UsedTime</strong> must be an integer in the range of <code>[1-3]</code>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("UsedTime")
    public String usedTime;

    /**
     * <p>The VPC ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-*******************</p>
     */
    @NameInMap("VPCId")
    public String VPCId;

    /**
     * <p>The vSwitch ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-**********</p>
     */
    @NameInMap("VSwitchId")
    public String vSwitchId;

    /**
     * <p>The zone ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing-i</p>
     */
    @NameInMap("ZoneId")
    public String zoneId;

    public static CreateAIDBClusterShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAIDBClusterShrinkRequest self = new CreateAIDBClusterShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateAIDBClusterShrinkRequest setAckAdmin(String ackAdmin) {
        this.ackAdmin = ackAdmin;
        return this;
    }
    public String getAckAdmin() {
        return this.ackAdmin;
    }

    public CreateAIDBClusterShrinkRequest setAutoRenew(String autoRenew) {
        this.autoRenew = autoRenew;
        return this;
    }
    public String getAutoRenew() {
        return this.autoRenew;
    }

    public CreateAIDBClusterShrinkRequest setAutoUseCoupon(Boolean autoUseCoupon) {
        this.autoUseCoupon = autoUseCoupon;
        return this;
    }
    public Boolean getAutoUseCoupon() {
        return this.autoUseCoupon;
    }

    public CreateAIDBClusterShrinkRequest setCapacity(Long capacity) {
        this.capacity = capacity;
        return this;
    }
    public Long getCapacity() {
        return this.capacity;
    }

    public CreateAIDBClusterShrinkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateAIDBClusterShrinkRequest setContainerEnvShrink(String containerEnvShrink) {
        this.containerEnvShrink = containerEnvShrink;
        return this;
    }
    public String getContainerEnvShrink() {
        return this.containerEnvShrink;
    }

    public CreateAIDBClusterShrinkRequest setCreatePublicEndpoint(String createPublicEndpoint) {
        this.createPublicEndpoint = createPublicEndpoint;
        return this;
    }
    public String getCreatePublicEndpoint() {
        return this.createPublicEndpoint;
    }

    public CreateAIDBClusterShrinkRequest setDBClusterDescription(String DBClusterDescription) {
        this.DBClusterDescription = DBClusterDescription;
        return this;
    }
    public String getDBClusterDescription() {
        return this.DBClusterDescription;
    }

    public CreateAIDBClusterShrinkRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public CreateAIDBClusterShrinkRequest setDBNodeClass(String DBNodeClass) {
        this.DBNodeClass = DBNodeClass;
        return this;
    }
    public String getDBNodeClass() {
        return this.DBNodeClass;
    }

    public CreateAIDBClusterShrinkRequest setDeployForm(String deployForm) {
        this.deployForm = deployForm;
        return this;
    }
    public String getDeployForm() {
        return this.deployForm;
    }

    public CreateAIDBClusterShrinkRequest setDirectCommand(String directCommand) {
        this.directCommand = directCommand;
        return this;
    }
    public String getDirectCommand() {
        return this.directCommand;
    }

    public CreateAIDBClusterShrinkRequest setDisplayModelName(String displayModelName) {
        this.displayModelName = displayModelName;
        return this;
    }
    public String getDisplayModelName() {
        return this.displayModelName;
    }

    public CreateAIDBClusterShrinkRequest setExtension(String extension) {
        this.extension = extension;
        return this;
    }
    public String getExtension() {
        return this.extension;
    }

    public CreateAIDBClusterShrinkRequest setInferenceEngine(String inferenceEngine) {
        this.inferenceEngine = inferenceEngine;
        return this;
    }
    public String getInferenceEngine() {
        return this.inferenceEngine;
    }

    public CreateAIDBClusterShrinkRequest setKubeClusterId(String kubeClusterId) {
        this.kubeClusterId = kubeClusterId;
        return this;
    }
    public String getKubeClusterId() {
        return this.kubeClusterId;
    }

    public CreateAIDBClusterShrinkRequest setKubeConfig(String kubeConfig) {
        this.kubeConfig = kubeConfig;
        return this;
    }
    public String getKubeConfig() {
        return this.kubeConfig;
    }

    public CreateAIDBClusterShrinkRequest setKubeManagement(String kubeManagement) {
        this.kubeManagement = kubeManagement;
        return this;
    }
    public String getKubeManagement() {
        return this.kubeManagement;
    }

    public CreateAIDBClusterShrinkRequest setKubeType(String kubeType) {
        this.kubeType = kubeType;
        return this;
    }
    public String getKubeType() {
        return this.kubeType;
    }

    public CreateAIDBClusterShrinkRequest setKubernetesConfig(String kubernetesConfig) {
        this.kubernetesConfig = kubernetesConfig;
        return this;
    }
    public String getKubernetesConfig() {
        return this.kubernetesConfig;
    }

    public CreateAIDBClusterShrinkRequest setManagementMode(String managementMode) {
        this.managementMode = managementMode;
        return this;
    }
    public String getManagementMode() {
        return this.managementMode;
    }

    public CreateAIDBClusterShrinkRequest setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }
    public String getModelName() {
        return this.modelName;
    }

    public CreateAIDBClusterShrinkRequest setModelSpace(String modelSpace) {
        this.modelSpace = modelSpace;
        return this;
    }
    public String getModelSpace() {
        return this.modelSpace;
    }

    public CreateAIDBClusterShrinkRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public CreateAIDBClusterShrinkRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public CreateAIDBClusterShrinkRequest setPassword(String password) {
        this.password = password;
        return this;
    }
    public String getPassword() {
        return this.password;
    }

    public CreateAIDBClusterShrinkRequest setPayType(String payType) {
        this.payType = payType;
        return this;
    }
    public String getPayType() {
        return this.payType;
    }

    public CreateAIDBClusterShrinkRequest setPeriod(String period) {
        this.period = period;
        return this;
    }
    public String getPeriod() {
        return this.period;
    }

    public CreateAIDBClusterShrinkRequest setPromotionCode(String promotionCode) {
        this.promotionCode = promotionCode;
        return this;
    }
    public String getPromotionCode() {
        return this.promotionCode;
    }

    public CreateAIDBClusterShrinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateAIDBClusterShrinkRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public CreateAIDBClusterShrinkRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public CreateAIDBClusterShrinkRequest setSecurityGroupId(String securityGroupId) {
        this.securityGroupId = securityGroupId;
        return this;
    }
    public String getSecurityGroupId() {
        return this.securityGroupId;
    }

    public CreateAIDBClusterShrinkRequest setStorageSpace(Integer storageSpace) {
        this.storageSpace = storageSpace;
        return this;
    }
    public Integer getStorageSpace() {
        return this.storageSpace;
    }

    public CreateAIDBClusterShrinkRequest setStorageType(String storageType) {
        this.storageType = storageType;
        return this;
    }
    public String getStorageType() {
        return this.storageType;
    }

    public CreateAIDBClusterShrinkRequest setTimeSlices(java.util.List<CreateAIDBClusterShrinkRequestTimeSlices> timeSlices) {
        this.timeSlices = timeSlices;
        return this;
    }
    public java.util.List<CreateAIDBClusterShrinkRequestTimeSlices> getTimeSlices() {
        return this.timeSlices;
    }

    public CreateAIDBClusterShrinkRequest setUsedTime(String usedTime) {
        this.usedTime = usedTime;
        return this;
    }
    public String getUsedTime() {
        return this.usedTime;
    }

    public CreateAIDBClusterShrinkRequest setVPCId(String VPCId) {
        this.VPCId = VPCId;
        return this;
    }
    public String getVPCId() {
        return this.VPCId;
    }

    public CreateAIDBClusterShrinkRequest setVSwitchId(String vSwitchId) {
        this.vSwitchId = vSwitchId;
        return this;
    }
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    public CreateAIDBClusterShrinkRequest setZoneId(String zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public String getZoneId() {
        return this.zoneId;
    }

    public static class CreateAIDBClusterShrinkRequestTimeSlices extends TeaModel {
        /**
         * <p>The start time of the task. Specify the time in the <code>YYYY-MM-DDThh:mm:ssZ</code> format. The time must be in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>1758729600</p>
         */
        @NameInMap("BeginTime")
        public Long beginTime;

        /**
         * <p>The end time of the query. The end time must be later than the start time. Specify the time in the <code>YYYY-MM-DDThh:mmZ</code> format. The time must be in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>1758733200</p>
         */
        @NameInMap("EndTime")
        public Long endTime;

        public static CreateAIDBClusterShrinkRequestTimeSlices build(java.util.Map<String, ?> map) throws Exception {
            CreateAIDBClusterShrinkRequestTimeSlices self = new CreateAIDBClusterShrinkRequestTimeSlices();
            return TeaModel.build(map, self);
        }

        public CreateAIDBClusterShrinkRequestTimeSlices setBeginTime(Long beginTime) {
            this.beginTime = beginTime;
            return this;
        }
        public Long getBeginTime() {
            return this.beginTime;
        }

        public CreateAIDBClusterShrinkRequestTimeSlices setEndTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }
        public Long getEndTime() {
            return this.endTime;
        }

    }

}
