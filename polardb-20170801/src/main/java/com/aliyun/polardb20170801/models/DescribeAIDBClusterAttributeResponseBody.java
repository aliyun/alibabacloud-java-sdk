// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class DescribeAIDBClusterAttributeResponseBody extends TeaModel {
    /**
     * <p>The node type. Valid values:</p>
     * <ul>
     * <li><strong>vnode</strong>: ACK-managed.</li>
     * <li><strong>container</strong>: logon-enabled container.</li>
     * <li><strong>maas</strong>: model service.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>vnode</p>
     */
    @NameInMap("AiNodeType")
    public String aiNodeType;

    /**
     * <p>The API key.</p>
     * 
     * <strong>example:</strong>
     * <p>example-api-key-123456</p>
     */
    @NameInMap("ApiKey")
    public String apiKey;

    /**
     * <p>The name of the registered foundation model.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen3-32b</p>
     */
    @NameInMap("BaseModelName")
    public String baseModelName;

    /**
     * <p>The startup command currently used by the model service.</p>
     * 
     * <strong>example:</strong>
     * <p>python -m vllm.entrypoints.openai.api_server</p>
     */
    @NameInMap("Command")
    public String command;

    /**
     * <p>The container environment variable dictionary. The case of business keys and the nested JSON value types are preserved.</p>
     */
    @NameInMap("ContainerEnv")
    public java.util.Map<String, String> containerEnv;

    /**
     * <p>The time when the cluster was created. The time is displayed in ISO 8601 format in UTC (YYYY-MM-DDTHH:mm:ssZ).</p>
     * 
     * <strong>example:</strong>
     * <p>2020-08-14T05:58:42Z</p>
     */
    @NameInMap("CreationTime")
    public String creationTime;

    /**
     * <p>The current measured model capacity of the instance. The abstract capacity unit is 1000, which is equivalent to one L20N card.</p>
     * 
     * <strong>example:</strong>
     * <p>8000</p>
     */
    @NameInMap("CurrentCapacity")
    public Long currentCapacity;

    /**
     * <p>The registered asset name of the custom model.</p>
     * 
     * <strong>example:</strong>
     * <p>Qwen3-32B</p>
     */
    @NameInMap("CustomModelName")
    public String customModelName;

    /**
     * <p>The name of the OSS bucket for weights.</p>
     * 
     * <strong>example:</strong>
     * <p>model-bucket</p>
     */
    @NameInMap("CustomOssBucketName")
    public String customOssBucketName;

    /**
     * <p>The path within the OSS bucket for weights.</p>
     * 
     * <strong>example:</strong>
     * <p>/models/qwen3</p>
     */
    @NameInMap("CustomOssBucketPath")
    public String customOssBucketPath;

    /**
     * <p>The custom model OSS path currently used by the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>/my-model-bucket/models/qwen3</p>
     */
    @NameInMap("CustomOssPath")
    public String customOssPath;

    /**
     * <p>The cluster description. Fuzzy match is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("DBClusterDescription")
    public String DBClusterDescription;

    /**
     * <p>The cluster ID.</p>
     * 
     * <strong>example:</strong>
     * <p>pc-**************</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    /**
     * <p>The cluster status. Valid values:</p>
     * <ul>
     * <li><strong>Creating</strong>: The cluster is being created.</li>
     * <li><strong>Running</strong>: The cluster is running.</li>
     * <li><strong>Deleting</strong>: The cluster is being released.</li>
     * <li><strong>DBNodeCreating</strong>: Nodes are being added.</li>
     * <li><strong>DBNodeDeleting</strong>: Nodes are being deleted.</li>
     * <li><strong>ClassChanging</strong>: The node specifications are being changed. </li>
     * <li><strong>Deleted</strong>: The cluster is released.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Running</p>
     */
    @NameInMap("DBClusterStatus")
    public String DBClusterStatus;

    /**
     * <p>The database instance status description. ACTIVATION indicates that the instance is running.</p>
     * 
     * <strong>example:</strong>
     * <p>ACTIVATION</p>
     */
    @NameInMap("DBInstanceStatusDesc")
    public String DBInstanceStatusDesc;

    /**
     * <p>The details of the node information.</p>
     */
    @NameInMap("DBNodes")
    public java.util.List<DescribeAIDBClusterAttributeResponseBodyDBNodes> DBNodes;

    /**
     * <p>The cluster version. Valid values:</p>
     * <ul>
     * <li><strong>1.0</strong></li>
     * <li><strong>2.0</strong></li>
     * <li><strong>3.0</strong></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1.0</p>
     */
    @NameInMap("DBVersion")
    public String DBVersion;

    /**
     * <p>Indicates whether the dedicated host mode is used.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("DedicatedHostModel")
    public Boolean dedicatedHostModel;

    /**
     * <p>The deployment mode. Valid values: shared or dedicated. This field is independent of the ModelType asset type.</p>
     * 
     * <strong>example:</strong>
     * <p>dedicated</p>
     */
    @NameInMap("DeployForm")
    public String deployForm;

    /**
     * <p>The direct startup command registered for the dedicated model.</p>
     * 
     * <strong>example:</strong>
     * <p>python -m vllm.entrypoints.openai.api_server</p>
     */
    @NameInMap("DirectCommand")
    public String directCommand;

    /**
     * <p>The current client-facing invocation name of the model instance.</p>
     * 
     * <strong>example:</strong>
     * <p>PFC</p>
     */
    @NameInMap("DisplayModelName")
    public String displayModelName;

    /**
     * <p>The ID of the security group.</p>
     * 
     * <strong>example:</strong>
     * <p>sg-xxxxxx</p>
     */
    @NameInMap("EcsSecurityGroupId")
    public String ecsSecurityGroupId;

    /**
     * <p>The list of network endpoint addresses of the instance.</p>
     */
    @NameInMap("EndpointList")
    public java.util.List<DescribeAIDBClusterAttributeResponseBodyEndpointList> endpointList;

    /**
     * <p>Indicates whether engine metric collection is enabled. This field is not returned if the status is unknown.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("EngineMetricCollectEnabled")
    public Boolean engineMetricCollectEnabled;

    /**
     * <p>The expiration time of the cluster.</p>
     * <blockquote>
     * <p>A specific value is returned only for clusters whose billing method is <strong>Prepaid</strong> (subscription). For <strong>Postpaid</strong> (pay-as-you-go) clusters, an empty value is returned.</p>
     * </blockquote>
     * <p>The time is displayed in ISO 8601 format in UTC (YYYY-MM-DDTHH:mm:ssZ).</p>
     * 
     * <strong>example:</strong>
     * <p>2020-11-14T16:00:00Z</p>
     */
    @NameInMap("ExpireTime")
    public String expireTime;

    /**
     * <p>Indicates whether the cluster has expired. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong></p>
     * </li>
     * <li><p><strong>false</strong></p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Expired")
    public Boolean expired;

    /**
     * <p>The AI gateway instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>pg-2ze24rr575j5b18cg</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    /**
     * <p>Indicates whether GPU metric collection is enabled. This field is not returned if the status is unknown.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("GpuMetricCollectEnabled")
    public Boolean gpuMetricCollectEnabled;

    /**
     * <p>The current running image of the single model. This field is empty if the image cannot be determined.</p>
     * 
     * <strong>example:</strong>
     * <p>registry.example.com/customer/model:v1</p>
     */
    @NameInMap("ImageName")
    public String imageName;

    /**
     * <p>The model inference engine.</p>
     * 
     * <strong>example:</strong>
     * <p>sglang</p>
     */
    @NameInMap("InferenceEngine")
    public String inferenceEngine;

    /**
     * <p>The internal IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>10.<em>.</em>.72</p>
     */
    @NameInMap("InternalIp")
    public String internalIp;

    /**
     * <p>The list of models returned in the space view, or the list of worker nodes returned in the single model view.</p>
     */
    @NameInMap("Items")
    public java.util.List<DescribeAIDBClusterAttributeResponseBodyItems> items;

    /**
     * <p>The ID of the KVCache instance.</p>
     * 
     * <strong>example:</strong>
     * <p>pkv-xxxxx</p>
     */
    @NameInMap("KVCacheInstanceId")
    public String KVCacheInstanceId;

    /**
     * <p>The ACK cluster ID.</p>
     * 
     * <strong>example:</strong>
     * <p>ack-example-cluster-id</p>
     */
    @NameInMap("KubeClusterId")
    public String kubeClusterId;

    /**
     * <p>The lock mode of the instance. Valid value: <strong>lock</strong>, which indicates that the instance has automatically expired or has an overdue payment.</p>
     * 
     * <strong>example:</strong>
     * <p>Unlock</p>
     */
    @NameInMap("LockMode")
    public String lockMode;

    /**
     * <p>The maximum number of requests per minute.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxQPM")
    public String maxQPM;

    /**
     * <p>The maximum number of tokens allowed per minute.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("MaxTPM")
    public String maxTPM;

    /**
     * <p>The valid registration ID of the custom model. This parameter is empty for public models or when the ID is unknown.</p>
     * 
     * <strong>example:</strong>
     * <p>35</p>
     */
    @NameInMap("ModelId")
    public Object modelId;

    /**
     * <p>The model name.</p>
     * 
     * <strong>example:</strong>
     * <p>Qwen3-Embedding-8B</p>
     */
    @NameInMap("ModelName")
    public String modelName;

    /**
     * <p>The model parameter dictionary. The case of business keys and the nested JSON value types are preserved.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;--context-length&quot;:&quot;32768&quot;}</p>
     */
    @NameInMap("ModelParams")
    public java.util.Map<String, ?> modelParams;

    /**
     * <p>The name of the space to which the model belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>my-model-space</p>
     */
    @NameInMap("ModelSpaceName")
    public String modelSpaceName;

    /**
     * <p>The model type.</p>
     * 
     * <strong>example:</strong>
     * <p>custom</p>
     */
    @NameInMap("ModelType")
    public String modelType;

    /**
     * <p>The OSS weight path of the model.</p>
     * 
     * <strong>example:</strong>
     * <p>/model-bucket/models/qwen3</p>
     */
    @NameInMap("OssPath")
    public String ossPath;

    /**
     * <p>The billing method. Valid values:</p>
     * <ul>
     * <li><strong>Postpaid</strong>: pay-as-you-go.</li>
     * <li><strong>Prepaid</strong>: subscription.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Postpaid</p>
     */
    @NameInMap("PayType")
    public String payType;

    /**
     * <p>The ID of the PFS instance for the weight source.</p>
     * 
     * <strong>example:</strong>
     * <p>pfs-example</p>
     */
    @NameInMap("PfsInstanceId")
    public String pfsInstanceId;

    /**
     * <p>The absolute path of the weights in PFS.</p>
     * 
     * <strong>example:</strong>
     * <p>/weights/qwen3</p>
     */
    @NameInMap("PfsPath")
    public String pfsPath;

    /**
     * <p>The custom model OSS path used before the last change.</p>
     * 
     * <strong>example:</strong>
     * <p>/my-model-bucket/models/qwen2</p>
     */
    @NameInMap("PreviousCustomOssPath")
    public String previousCustomOssPath;

    /**
     * <p>The public IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>8.xxx.xxx.xxx</p>
     */
    @NameInMap("PublicIp")
    public String publicIp;

    /**
     * <p>The identifier of the public weight model.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen3-32b</p>
     */
    @NameInMap("PublicWeightId")
    public String publicWeightId;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>EBEAA83D-1734-42E3-85E3-E25F6E******</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The architecture type. Valid values:</p>
     * <ul>
     * <li><strong>container</strong>: AI container.</li>
     * <li><strong>ainode</strong>: AI node.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>container</p>
     */
    @NameInMap("RunType")
    public String runType;

    /**
     * <p>The IP address whitelist groups of the model instance.</p>
     */
    @NameInMap("SecurityIPGroups")
    public java.util.List<DescribeAIDBClusterAttributeResponseBodySecurityIPGroups> securityIPGroups;

    /**
     * <p>The weight source. Valid values: oss, pfs, or public.</p>
     * 
     * <strong>example:</strong>
     * <p>pfs</p>
     */
    @NameInMap("Source")
    public String source;

    /**
     * <p>The storage type. Valid values for Enterprise Edition:</p>
     * <ul>
     * <li><strong>PSL5</strong></li>
     * <li><strong>PSL4</strong></li>
     * </ul>
     * <p>Valid values for Standard Edition:</p>
     * <ul>
     * <li><strong>ESSDPL0</strong></li>
     * <li><strong>ESSDPL1</strong></li>
     * <li><strong>ESSDPL2</strong></li>
     * <li><strong>ESSDPL3</strong></li>
     * <li><strong>ESSDAUTOPL</strong></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>essdpl1</p>
     */
    @NameInMap("StorageType")
    public String storageType;

    /**
     * <p>The list of APIs supported by the model.</p>
     */
    @NameInMap("SupportedApis")
    public java.util.List<DescribeAIDBClusterAttributeResponseBodySupportedApis> supportedApis;

    /**
     * <p>The time slice configuration for pay-as-you-go billing.</p>
     */
    @NameInMap("TimeSlicesInfo")
    public DescribeAIDBClusterAttributeResponseBodyTimeSlicesInfo timeSlicesInfo;

    /**
     * <p>The cycle type of the time slice configuration, such as daily. This field represents the name of the cycle type, not a date or timestamp, and is not subject to time zones or time formats.</p>
     * 
     * <strong>example:</strong>
     * <p>daily</p>
     */
    @NameInMap("TimeSlicesType")
    public String timeSlicesType;

    /**
     * <p>The ID of the virtual private cloud (VPC) specified for zone switching.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-*******************</p>
     */
    @NameInMap("VPCId")
    public String VPCId;

    /**
     * <p>The vSwitch ID.</p>
     * <blockquote>
     * <p>If VPCId is specified, VSwitchId is required.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>vsw-*********************</p>
     */
    @NameInMap("VSwitchId")
    public String vSwitchId;

    /**
     * <p>The Kubernetes configuration of the virtual node.</p>
     */
    @NameInMap("VnodeKubernetesConfig")
    public DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfig vnodeKubernetesConfig;

    /**
     * <p>The list of data cloud disks.</p>
     */
    @NameInMap("Volumes")
    public java.util.List<DescribeAIDBClusterAttributeResponseBodyVolumes> volumes;

    /**
     * <p>The zone ID of the PolarDB cluster node.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou-d</p>
     */
    @NameInMap("ZoneId")
    public String zoneId;

    /**
     * <p>The zone ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou-i,cn-hangzhou-g</p>
     */
    @NameInMap("ZoneIds")
    public String zoneIds;

    public static DescribeAIDBClusterAttributeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeAIDBClusterAttributeResponseBody self = new DescribeAIDBClusterAttributeResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeAIDBClusterAttributeResponseBody setAiNodeType(String aiNodeType) {
        this.aiNodeType = aiNodeType;
        return this;
    }
    public String getAiNodeType() {
        return this.aiNodeType;
    }

    public DescribeAIDBClusterAttributeResponseBody setApiKey(String apiKey) {
        this.apiKey = apiKey;
        return this;
    }
    public String getApiKey() {
        return this.apiKey;
    }

    public DescribeAIDBClusterAttributeResponseBody setBaseModelName(String baseModelName) {
        this.baseModelName = baseModelName;
        return this;
    }
    public String getBaseModelName() {
        return this.baseModelName;
    }

    public DescribeAIDBClusterAttributeResponseBody setCommand(String command) {
        this.command = command;
        return this;
    }
    public String getCommand() {
        return this.command;
    }

    public DescribeAIDBClusterAttributeResponseBody setContainerEnv(java.util.Map<String, String> containerEnv) {
        this.containerEnv = containerEnv;
        return this;
    }
    public java.util.Map<String, String> getContainerEnv() {
        return this.containerEnv;
    }

    public DescribeAIDBClusterAttributeResponseBody setCreationTime(String creationTime) {
        this.creationTime = creationTime;
        return this;
    }
    public String getCreationTime() {
        return this.creationTime;
    }

    public DescribeAIDBClusterAttributeResponseBody setCurrentCapacity(Long currentCapacity) {
        this.currentCapacity = currentCapacity;
        return this;
    }
    public Long getCurrentCapacity() {
        return this.currentCapacity;
    }

    public DescribeAIDBClusterAttributeResponseBody setCustomModelName(String customModelName) {
        this.customModelName = customModelName;
        return this;
    }
    public String getCustomModelName() {
        return this.customModelName;
    }

    public DescribeAIDBClusterAttributeResponseBody setCustomOssBucketName(String customOssBucketName) {
        this.customOssBucketName = customOssBucketName;
        return this;
    }
    public String getCustomOssBucketName() {
        return this.customOssBucketName;
    }

    public DescribeAIDBClusterAttributeResponseBody setCustomOssBucketPath(String customOssBucketPath) {
        this.customOssBucketPath = customOssBucketPath;
        return this;
    }
    public String getCustomOssBucketPath() {
        return this.customOssBucketPath;
    }

    public DescribeAIDBClusterAttributeResponseBody setCustomOssPath(String customOssPath) {
        this.customOssPath = customOssPath;
        return this;
    }
    public String getCustomOssPath() {
        return this.customOssPath;
    }

    public DescribeAIDBClusterAttributeResponseBody setDBClusterDescription(String DBClusterDescription) {
        this.DBClusterDescription = DBClusterDescription;
        return this;
    }
    public String getDBClusterDescription() {
        return this.DBClusterDescription;
    }

    public DescribeAIDBClusterAttributeResponseBody setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public DescribeAIDBClusterAttributeResponseBody setDBClusterStatus(String DBClusterStatus) {
        this.DBClusterStatus = DBClusterStatus;
        return this;
    }
    public String getDBClusterStatus() {
        return this.DBClusterStatus;
    }

    public DescribeAIDBClusterAttributeResponseBody setDBInstanceStatusDesc(String DBInstanceStatusDesc) {
        this.DBInstanceStatusDesc = DBInstanceStatusDesc;
        return this;
    }
    public String getDBInstanceStatusDesc() {
        return this.DBInstanceStatusDesc;
    }

    public DescribeAIDBClusterAttributeResponseBody setDBNodes(java.util.List<DescribeAIDBClusterAttributeResponseBodyDBNodes> DBNodes) {
        this.DBNodes = DBNodes;
        return this;
    }
    public java.util.List<DescribeAIDBClusterAttributeResponseBodyDBNodes> getDBNodes() {
        return this.DBNodes;
    }

    public DescribeAIDBClusterAttributeResponseBody setDBVersion(String DBVersion) {
        this.DBVersion = DBVersion;
        return this;
    }
    public String getDBVersion() {
        return this.DBVersion;
    }

    public DescribeAIDBClusterAttributeResponseBody setDedicatedHostModel(Boolean dedicatedHostModel) {
        this.dedicatedHostModel = dedicatedHostModel;
        return this;
    }
    public Boolean getDedicatedHostModel() {
        return this.dedicatedHostModel;
    }

    public DescribeAIDBClusterAttributeResponseBody setDeployForm(String deployForm) {
        this.deployForm = deployForm;
        return this;
    }
    public String getDeployForm() {
        return this.deployForm;
    }

    public DescribeAIDBClusterAttributeResponseBody setDirectCommand(String directCommand) {
        this.directCommand = directCommand;
        return this;
    }
    public String getDirectCommand() {
        return this.directCommand;
    }

    public DescribeAIDBClusterAttributeResponseBody setDisplayModelName(String displayModelName) {
        this.displayModelName = displayModelName;
        return this;
    }
    public String getDisplayModelName() {
        return this.displayModelName;
    }

    public DescribeAIDBClusterAttributeResponseBody setEcsSecurityGroupId(String ecsSecurityGroupId) {
        this.ecsSecurityGroupId = ecsSecurityGroupId;
        return this;
    }
    public String getEcsSecurityGroupId() {
        return this.ecsSecurityGroupId;
    }

    public DescribeAIDBClusterAttributeResponseBody setEndpointList(java.util.List<DescribeAIDBClusterAttributeResponseBodyEndpointList> endpointList) {
        this.endpointList = endpointList;
        return this;
    }
    public java.util.List<DescribeAIDBClusterAttributeResponseBodyEndpointList> getEndpointList() {
        return this.endpointList;
    }

    public DescribeAIDBClusterAttributeResponseBody setEngineMetricCollectEnabled(Boolean engineMetricCollectEnabled) {
        this.engineMetricCollectEnabled = engineMetricCollectEnabled;
        return this;
    }
    public Boolean getEngineMetricCollectEnabled() {
        return this.engineMetricCollectEnabled;
    }

    public DescribeAIDBClusterAttributeResponseBody setExpireTime(String expireTime) {
        this.expireTime = expireTime;
        return this;
    }
    public String getExpireTime() {
        return this.expireTime;
    }

    public DescribeAIDBClusterAttributeResponseBody setExpired(Boolean expired) {
        this.expired = expired;
        return this;
    }
    public Boolean getExpired() {
        return this.expired;
    }

    public DescribeAIDBClusterAttributeResponseBody setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public DescribeAIDBClusterAttributeResponseBody setGpuMetricCollectEnabled(Boolean gpuMetricCollectEnabled) {
        this.gpuMetricCollectEnabled = gpuMetricCollectEnabled;
        return this;
    }
    public Boolean getGpuMetricCollectEnabled() {
        return this.gpuMetricCollectEnabled;
    }

    public DescribeAIDBClusterAttributeResponseBody setImageName(String imageName) {
        this.imageName = imageName;
        return this;
    }
    public String getImageName() {
        return this.imageName;
    }

    public DescribeAIDBClusterAttributeResponseBody setInferenceEngine(String inferenceEngine) {
        this.inferenceEngine = inferenceEngine;
        return this;
    }
    public String getInferenceEngine() {
        return this.inferenceEngine;
    }

    public DescribeAIDBClusterAttributeResponseBody setInternalIp(String internalIp) {
        this.internalIp = internalIp;
        return this;
    }
    public String getInternalIp() {
        return this.internalIp;
    }

    public DescribeAIDBClusterAttributeResponseBody setItems(java.util.List<DescribeAIDBClusterAttributeResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<DescribeAIDBClusterAttributeResponseBodyItems> getItems() {
        return this.items;
    }

    public DescribeAIDBClusterAttributeResponseBody setKVCacheInstanceId(String KVCacheInstanceId) {
        this.KVCacheInstanceId = KVCacheInstanceId;
        return this;
    }
    public String getKVCacheInstanceId() {
        return this.KVCacheInstanceId;
    }

    public DescribeAIDBClusterAttributeResponseBody setKubeClusterId(String kubeClusterId) {
        this.kubeClusterId = kubeClusterId;
        return this;
    }
    public String getKubeClusterId() {
        return this.kubeClusterId;
    }

    public DescribeAIDBClusterAttributeResponseBody setLockMode(String lockMode) {
        this.lockMode = lockMode;
        return this;
    }
    public String getLockMode() {
        return this.lockMode;
    }

    public DescribeAIDBClusterAttributeResponseBody setMaxQPM(String maxQPM) {
        this.maxQPM = maxQPM;
        return this;
    }
    public String getMaxQPM() {
        return this.maxQPM;
    }

    public DescribeAIDBClusterAttributeResponseBody setMaxTPM(String maxTPM) {
        this.maxTPM = maxTPM;
        return this;
    }
    public String getMaxTPM() {
        return this.maxTPM;
    }

    public DescribeAIDBClusterAttributeResponseBody setModelId(Object modelId) {
        this.modelId = modelId;
        return this;
    }
    public Object getModelId() {
        return this.modelId;
    }

    public DescribeAIDBClusterAttributeResponseBody setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }
    public String getModelName() {
        return this.modelName;
    }

    public DescribeAIDBClusterAttributeResponseBody setModelParams(java.util.Map<String, ?> modelParams) {
        this.modelParams = modelParams;
        return this;
    }
    public java.util.Map<String, ?> getModelParams() {
        return this.modelParams;
    }

    public DescribeAIDBClusterAttributeResponseBody setModelSpaceName(String modelSpaceName) {
        this.modelSpaceName = modelSpaceName;
        return this;
    }
    public String getModelSpaceName() {
        return this.modelSpaceName;
    }

    public DescribeAIDBClusterAttributeResponseBody setModelType(String modelType) {
        this.modelType = modelType;
        return this;
    }
    public String getModelType() {
        return this.modelType;
    }

    public DescribeAIDBClusterAttributeResponseBody setOssPath(String ossPath) {
        this.ossPath = ossPath;
        return this;
    }
    public String getOssPath() {
        return this.ossPath;
    }

    public DescribeAIDBClusterAttributeResponseBody setPayType(String payType) {
        this.payType = payType;
        return this;
    }
    public String getPayType() {
        return this.payType;
    }

    public DescribeAIDBClusterAttributeResponseBody setPfsInstanceId(String pfsInstanceId) {
        this.pfsInstanceId = pfsInstanceId;
        return this;
    }
    public String getPfsInstanceId() {
        return this.pfsInstanceId;
    }

    public DescribeAIDBClusterAttributeResponseBody setPfsPath(String pfsPath) {
        this.pfsPath = pfsPath;
        return this;
    }
    public String getPfsPath() {
        return this.pfsPath;
    }

    public DescribeAIDBClusterAttributeResponseBody setPreviousCustomOssPath(String previousCustomOssPath) {
        this.previousCustomOssPath = previousCustomOssPath;
        return this;
    }
    public String getPreviousCustomOssPath() {
        return this.previousCustomOssPath;
    }

    public DescribeAIDBClusterAttributeResponseBody setPublicIp(String publicIp) {
        this.publicIp = publicIp;
        return this;
    }
    public String getPublicIp() {
        return this.publicIp;
    }

    public DescribeAIDBClusterAttributeResponseBody setPublicWeightId(String publicWeightId) {
        this.publicWeightId = publicWeightId;
        return this;
    }
    public String getPublicWeightId() {
        return this.publicWeightId;
    }

    public DescribeAIDBClusterAttributeResponseBody setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeAIDBClusterAttributeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeAIDBClusterAttributeResponseBody setRunType(String runType) {
        this.runType = runType;
        return this;
    }
    public String getRunType() {
        return this.runType;
    }

    public DescribeAIDBClusterAttributeResponseBody setSecurityIPGroups(java.util.List<DescribeAIDBClusterAttributeResponseBodySecurityIPGroups> securityIPGroups) {
        this.securityIPGroups = securityIPGroups;
        return this;
    }
    public java.util.List<DescribeAIDBClusterAttributeResponseBodySecurityIPGroups> getSecurityIPGroups() {
        return this.securityIPGroups;
    }

    public DescribeAIDBClusterAttributeResponseBody setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public DescribeAIDBClusterAttributeResponseBody setStorageType(String storageType) {
        this.storageType = storageType;
        return this;
    }
    public String getStorageType() {
        return this.storageType;
    }

    public DescribeAIDBClusterAttributeResponseBody setSupportedApis(java.util.List<DescribeAIDBClusterAttributeResponseBodySupportedApis> supportedApis) {
        this.supportedApis = supportedApis;
        return this;
    }
    public java.util.List<DescribeAIDBClusterAttributeResponseBodySupportedApis> getSupportedApis() {
        return this.supportedApis;
    }

    public DescribeAIDBClusterAttributeResponseBody setTimeSlicesInfo(DescribeAIDBClusterAttributeResponseBodyTimeSlicesInfo timeSlicesInfo) {
        this.timeSlicesInfo = timeSlicesInfo;
        return this;
    }
    public DescribeAIDBClusterAttributeResponseBodyTimeSlicesInfo getTimeSlicesInfo() {
        return this.timeSlicesInfo;
    }

    public DescribeAIDBClusterAttributeResponseBody setTimeSlicesType(String timeSlicesType) {
        this.timeSlicesType = timeSlicesType;
        return this;
    }
    public String getTimeSlicesType() {
        return this.timeSlicesType;
    }

    public DescribeAIDBClusterAttributeResponseBody setVPCId(String VPCId) {
        this.VPCId = VPCId;
        return this;
    }
    public String getVPCId() {
        return this.VPCId;
    }

    public DescribeAIDBClusterAttributeResponseBody setVSwitchId(String vSwitchId) {
        this.vSwitchId = vSwitchId;
        return this;
    }
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    public DescribeAIDBClusterAttributeResponseBody setVnodeKubernetesConfig(DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfig vnodeKubernetesConfig) {
        this.vnodeKubernetesConfig = vnodeKubernetesConfig;
        return this;
    }
    public DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfig getVnodeKubernetesConfig() {
        return this.vnodeKubernetesConfig;
    }

    public DescribeAIDBClusterAttributeResponseBody setVolumes(java.util.List<DescribeAIDBClusterAttributeResponseBodyVolumes> volumes) {
        this.volumes = volumes;
        return this;
    }
    public java.util.List<DescribeAIDBClusterAttributeResponseBodyVolumes> getVolumes() {
        return this.volumes;
    }

    public DescribeAIDBClusterAttributeResponseBody setZoneId(String zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public String getZoneId() {
        return this.zoneId;
    }

    public DescribeAIDBClusterAttributeResponseBody setZoneIds(String zoneIds) {
        this.zoneIds = zoneIds;
        return this;
    }
    public String getZoneIds() {
        return this.zoneIds;
    }

    public static class DescribeAIDBClusterAttributeResponseBodyDBNodesChildVolumes extends TeaModel {
        /**
         * <p>The actual mount path.</p>
         * 
         * <strong>example:</strong>
         * <p>/tmp/CrowdStrike</p>
         */
        @NameInMap("MountPath")
        public String mountPath;

        /**
         * <p>The name of the cloud disk.</p>
         * 
         * <strong>example:</strong>
         * <p>jueming</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The size of the cloud disk.</p>
         * 
         * <strong>example:</strong>
         * <p>8192</p>
         */
        @NameInMap("SizeGB")
        public String sizeGB;

        /**
         * <p>The storage type.</p>
         * 
         * <strong>example:</strong>
         * <p>PolarFs</p>
         */
        @NameInMap("StorageCategory")
        public String storageCategory;

        /**
         * <p>The storage class.</p>
         * 
         * <strong>example:</strong>
         * <p>PL1</p>
         */
        @NameInMap("StorageType")
        public String storageType;

        public static DescribeAIDBClusterAttributeResponseBodyDBNodesChildVolumes build(java.util.Map<String, ?> map) throws Exception {
            DescribeAIDBClusterAttributeResponseBodyDBNodesChildVolumes self = new DescribeAIDBClusterAttributeResponseBodyDBNodesChildVolumes();
            return TeaModel.build(map, self);
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodesChildVolumes setMountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }
        public String getMountPath() {
            return this.mountPath;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodesChildVolumes setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodesChildVolumes setSizeGB(String sizeGB) {
            this.sizeGB = sizeGB;
            return this;
        }
        public String getSizeGB() {
            return this.sizeGB;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodesChildVolumes setStorageCategory(String storageCategory) {
            this.storageCategory = storageCategory;
            return this;
        }
        public String getStorageCategory() {
            return this.storageCategory;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodesChildVolumes setStorageType(String storageType) {
            this.storageType = storageType;
            return this;
        }
        public String getStorageType() {
            return this.storageType;
        }

    }

    public static class DescribeAIDBClusterAttributeResponseBodyDBNodesSupportedApis extends TeaModel {
        /**
         * <p>The name of the API supported by the database node.</p>
         * 
         * <strong>example:</strong>
         * <p>Completions</p>
         */
        @NameInMap("ApiName")
        public String apiName;

        /**
         * <p>The generation mode of the API.</p>
         * 
         * <strong>example:</strong>
         * <p>stream</p>
         */
        @NameInMap("GenerationMode")
        public String generationMode;

        /**
         * <p>The path of the supported API.</p>
         * 
         * <strong>example:</strong>
         * <p>/v1/chat/completions</p>
         */
        @NameInMap("Path")
        public String path;

        /**
         * <p>The protocol type of the supported API.</p>
         * 
         * <strong>example:</strong>
         * <p>HTTP</p>
         */
        @NameInMap("Protocol")
        public String protocol;

        public static DescribeAIDBClusterAttributeResponseBodyDBNodesSupportedApis build(java.util.Map<String, ?> map) throws Exception {
            DescribeAIDBClusterAttributeResponseBodyDBNodesSupportedApis self = new DescribeAIDBClusterAttributeResponseBodyDBNodesSupportedApis();
            return TeaModel.build(map, self);
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodesSupportedApis setApiName(String apiName) {
            this.apiName = apiName;
            return this;
        }
        public String getApiName() {
            return this.apiName;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodesSupportedApis setGenerationMode(String generationMode) {
            this.generationMode = generationMode;
            return this;
        }
        public String getGenerationMode() {
            return this.generationMode;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodesSupportedApis setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodesSupportedApis setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

    }

    public static class DescribeAIDBClusterAttributeResponseBodyDBNodes extends TeaModel {
        /**
         * <p>The list of data cloud disks.</p>
         */
        @NameInMap("ChildVolumes")
        public java.util.List<DescribeAIDBClusterAttributeResponseBodyDBNodesChildVolumes> childVolumes;

        /**
         * <p>The startup command currently used by the model. This field is an empty string if no record exists.</p>
         * 
         * <strong>example:</strong>
         * <p>python -m vllm.entrypoints.openai.api_server</p>
         */
        @NameInMap("Command")
        public String command;

        /**
         * <p>The container environment variable dictionary. The case of business keys and the nested JSON value types are preserved.</p>
         */
        @NameInMap("ContainerEnv")
        public java.util.Map<String, String> containerEnv;

        /**
         * <p>The number of CPU cores of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("CpuCores")
        public String cpuCores;

        /**
         * <p>The creation time.</p>
         * <p>The time follows the ISO 8601 standard in the yyyy-MM-ddTHH:mm:ssZ format. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2020-08-14T05:58:42Z</p>
         */
        @NameInMap("CreationTime")
        public String creationTime;

        /**
         * <p>The capacity of the model instance. This field is not returned if the read operation fails.</p>
         * 
         * <strong>example:</strong>
         * <p>8000</p>
         */
        @NameInMap("CurrentCapacity")
        public Long currentCapacity;

        /**
         * <p>The registered asset name of the custom model.</p>
         * 
         * <strong>example:</strong>
         * <p>Qwen3-32B</p>
         */
        @NameInMap("CustomModelName")
        public String customModelName;

        /**
         * <p>The specification code of the model instance. This parameter is empty when the code cannot be determined.</p>
         * 
         * <strong>example:</strong>
         * <p>polar.ai.g8.2xlarge</p>
         */
        @NameInMap("DBInstanceClass")
        public String DBInstanceClass;

        /**
         * <p>The model instance status. This uses the same criteria as the single-instance view.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("DBInstanceStatus")
        public String DBInstanceStatus;

        /**
         * <p>The description of the model instance status.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("DBInstanceStatusDesc")
        public String DBInstanceStatusDesc;

        /**
         * <p>The cluster specifications.</p>
         * 
         * <strong>example:</strong>
         * <p>polar.pg.g8.8xlarge.gu30</p>
         */
        @NameInMap("DBNodeClass")
        public String DBNodeClass;

        /**
         * <p>The node description.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("DBNodeDescription")
        public String DBNodeDescription;

        /**
         * <p>The node ID.</p>
         * 
         * <strong>example:</strong>
         * <p>pi-****************</p>
         */
        @NameInMap("DBNodeId")
        public String DBNodeId;

        /**
         * <p>The node status. Valid values:</p>
         * <ul>
         * <li><strong>Creating</strong>: The node is being created. </li>
         * <li><strong>Running</strong>: The node is running. </li>
         * <li><strong>Deleting</strong>: The node is being deleted.  </li>
         * <li><strong>Rebooting</strong>: The node is being restarted.  </li>
         * <li><strong>DBNodeCreating</strong>: Nodes are being added.  </li>
         * <li><strong>DBNodeDeleting</strong>: Nodes are being deleted. </li>
         * <li><strong>ClassChanging</strong>: The node specifications are being modified.  </li>
         * <li><strong>MinorVersionUpgrading</strong>: The minor version is being upgraded.</li>
         * <li><strong>Maintaining</strong>: The instance is being maintained.  </li>
         * <li><strong>Switching</strong>: The node is being switched.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("DBNodeStatus")
        public String DBNodeStatus;

        /**
         * <p>The collection gating identifier of the dedicated model. For the deployment form, see DeployForm. This parameter is not returned when the identifier is unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DedicatedHostModel")
        public Boolean dedicatedHostModel;

        /**
         * <p>The deployment form. Valid values: shared and dedicated. This value is not inferred from DedicatedHostModel.</p>
         * 
         * <strong>example:</strong>
         * <p>dedicated</p>
         */
        @NameInMap("DeployForm")
        public String deployForm;

        /**
         * <p>The direct startup command registered for the dedicated model.</p>
         * 
         * <strong>example:</strong>
         * <p>python -m vllm.entrypoints.openai.api_server</p>
         */
        @NameInMap("DirectCommand")
        public String directCommand;

        /**
         * <p>The current client-facing invocation name of the model instance.</p>
         * 
         * <strong>example:</strong>
         * <p>PFC</p>
         */
        @NameInMap("DisplayModelName")
        public String displayModelName;

        /**
         * <p>The number of GPUs.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("GPU")
        public String GPU;

        /**
         * <p>The current running image of the single model. This parameter is empty when the image is unknown, and no fallback image is registered.</p>
         * 
         * <strong>example:</strong>
         * <p>registry.example.com/customer/model:v1</p>
         */
        @NameInMap("ImageName")
        public String imageName;

        /**
         * <p>The private IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>10.*.*12</p>
         */
        @NameInMap("LinkIP")
        public String linkIP;

        /**
         * <p>The log indexing of the worker node.</p>
         * 
         * <strong>example:</strong>
         * <p>worker-0</p>
         */
        @NameInMap("LogIndex")
        public String logIndex;

        /**
         * <p>The memory size of the node. Unit: MB.</p>
         * 
         * <strong>example:</strong>
         * <p>8192</p>
         */
        @NameInMap("MemorySize")
        public String memorySize;

        /**
         * <p>The valid registration ID of the custom model. This parameter is empty for public models or when the ID is unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>35</p>
         */
        @NameInMap("ModelId")
        public Object modelId;

        /**
         * <p>The model name.</p>
         * 
         * <strong>example:</strong>
         * <p>Qwen3-Embedding-8B</p>
         */
        @NameInMap("ModelName")
        public String modelName;

        /**
         * <p>The model parameter dictionary. The case of business keys and the nested JSON value types are preserved.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;--context-length&quot;:&quot;32768&quot;}</p>
         */
        @NameInMap("ModelParams")
        public java.util.Map<String, ?> modelParams;

        /**
         * <p>The name of the space to which the model belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>my-model-space</p>
         */
        @NameInMap("ModelSpaceName")
        public String modelSpaceName;

        /**
         * <p>The model type.</p>
         * 
         * <strong>example:</strong>
         * <p>custom</p>
         */
        @NameInMap("ModelType")
        public String modelType;

        /**
         * <p>The public IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>101.101.101.101</p>
         */
        @NameInMap("PublicIp")
        public String publicIp;

        /**
         * <p>The supported APIs.</p>
         */
        @NameInMap("SupportedApis")
        public java.util.List<DescribeAIDBClusterAttributeResponseBodyDBNodesSupportedApis> supportedApis;

        /**
         * <p>The ID of the Kubernetes virtual node.</p>
         * 
         * <strong>example:</strong>
         * <p>vn-***************</p>
         */
        @NameInMap("VNodeId")
        public String VNodeId;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-*******************</p>
         */
        @NameInMap("VPCId")
        public String VPCId;

        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-*********************</p>
         */
        @NameInMap("VSwitchId")
        public String vSwitchId;

        /**
         * <p>The zone.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-d</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        public static DescribeAIDBClusterAttributeResponseBodyDBNodes build(java.util.Map<String, ?> map) throws Exception {
            DescribeAIDBClusterAttributeResponseBodyDBNodes self = new DescribeAIDBClusterAttributeResponseBodyDBNodes();
            return TeaModel.build(map, self);
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setChildVolumes(java.util.List<DescribeAIDBClusterAttributeResponseBodyDBNodesChildVolumes> childVolumes) {
            this.childVolumes = childVolumes;
            return this;
        }
        public java.util.List<DescribeAIDBClusterAttributeResponseBodyDBNodesChildVolumes> getChildVolumes() {
            return this.childVolumes;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setCommand(String command) {
            this.command = command;
            return this;
        }
        public String getCommand() {
            return this.command;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setContainerEnv(java.util.Map<String, String> containerEnv) {
            this.containerEnv = containerEnv;
            return this;
        }
        public java.util.Map<String, String> getContainerEnv() {
            return this.containerEnv;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setCpuCores(String cpuCores) {
            this.cpuCores = cpuCores;
            return this;
        }
        public String getCpuCores() {
            return this.cpuCores;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setCreationTime(String creationTime) {
            this.creationTime = creationTime;
            return this;
        }
        public String getCreationTime() {
            return this.creationTime;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setCurrentCapacity(Long currentCapacity) {
            this.currentCapacity = currentCapacity;
            return this;
        }
        public Long getCurrentCapacity() {
            return this.currentCapacity;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setCustomModelName(String customModelName) {
            this.customModelName = customModelName;
            return this;
        }
        public String getCustomModelName() {
            return this.customModelName;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setDBInstanceClass(String DBInstanceClass) {
            this.DBInstanceClass = DBInstanceClass;
            return this;
        }
        public String getDBInstanceClass() {
            return this.DBInstanceClass;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setDBInstanceStatus(String DBInstanceStatus) {
            this.DBInstanceStatus = DBInstanceStatus;
            return this;
        }
        public String getDBInstanceStatus() {
            return this.DBInstanceStatus;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setDBInstanceStatusDesc(String DBInstanceStatusDesc) {
            this.DBInstanceStatusDesc = DBInstanceStatusDesc;
            return this;
        }
        public String getDBInstanceStatusDesc() {
            return this.DBInstanceStatusDesc;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setDBNodeClass(String DBNodeClass) {
            this.DBNodeClass = DBNodeClass;
            return this;
        }
        public String getDBNodeClass() {
            return this.DBNodeClass;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setDBNodeDescription(String DBNodeDescription) {
            this.DBNodeDescription = DBNodeDescription;
            return this;
        }
        public String getDBNodeDescription() {
            return this.DBNodeDescription;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setDBNodeId(String DBNodeId) {
            this.DBNodeId = DBNodeId;
            return this;
        }
        public String getDBNodeId() {
            return this.DBNodeId;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setDBNodeStatus(String DBNodeStatus) {
            this.DBNodeStatus = DBNodeStatus;
            return this;
        }
        public String getDBNodeStatus() {
            return this.DBNodeStatus;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setDedicatedHostModel(Boolean dedicatedHostModel) {
            this.dedicatedHostModel = dedicatedHostModel;
            return this;
        }
        public Boolean getDedicatedHostModel() {
            return this.dedicatedHostModel;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setDeployForm(String deployForm) {
            this.deployForm = deployForm;
            return this;
        }
        public String getDeployForm() {
            return this.deployForm;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setDirectCommand(String directCommand) {
            this.directCommand = directCommand;
            return this;
        }
        public String getDirectCommand() {
            return this.directCommand;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setDisplayModelName(String displayModelName) {
            this.displayModelName = displayModelName;
            return this;
        }
        public String getDisplayModelName() {
            return this.displayModelName;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setGPU(String GPU) {
            this.GPU = GPU;
            return this;
        }
        public String getGPU() {
            return this.GPU;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setImageName(String imageName) {
            this.imageName = imageName;
            return this;
        }
        public String getImageName() {
            return this.imageName;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setLinkIP(String linkIP) {
            this.linkIP = linkIP;
            return this;
        }
        public String getLinkIP() {
            return this.linkIP;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setLogIndex(String logIndex) {
            this.logIndex = logIndex;
            return this;
        }
        public String getLogIndex() {
            return this.logIndex;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setMemorySize(String memorySize) {
            this.memorySize = memorySize;
            return this;
        }
        public String getMemorySize() {
            return this.memorySize;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setModelId(Object modelId) {
            this.modelId = modelId;
            return this;
        }
        public Object getModelId() {
            return this.modelId;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setModelParams(java.util.Map<String, ?> modelParams) {
            this.modelParams = modelParams;
            return this;
        }
        public java.util.Map<String, ?> getModelParams() {
            return this.modelParams;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setModelSpaceName(String modelSpaceName) {
            this.modelSpaceName = modelSpaceName;
            return this;
        }
        public String getModelSpaceName() {
            return this.modelSpaceName;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setModelType(String modelType) {
            this.modelType = modelType;
            return this;
        }
        public String getModelType() {
            return this.modelType;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setPublicIp(String publicIp) {
            this.publicIp = publicIp;
            return this;
        }
        public String getPublicIp() {
            return this.publicIp;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setSupportedApis(java.util.List<DescribeAIDBClusterAttributeResponseBodyDBNodesSupportedApis> supportedApis) {
            this.supportedApis = supportedApis;
            return this;
        }
        public java.util.List<DescribeAIDBClusterAttributeResponseBodyDBNodesSupportedApis> getSupportedApis() {
            return this.supportedApis;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setVNodeId(String VNodeId) {
            this.VNodeId = VNodeId;
            return this;
        }
        public String getVNodeId() {
            return this.VNodeId;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setVPCId(String VPCId) {
            this.VPCId = VPCId;
            return this;
        }
        public String getVPCId() {
            return this.VPCId;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public DescribeAIDBClusterAttributeResponseBodyDBNodes setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

    public static class DescribeAIDBClusterAttributeResponseBodyEndpointListNetInfoItems extends TeaModel {
        /**
         * <p>The database endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>pc-**********.rwlb.rds.aliyuncs.com</p>
         */
        @NameInMap("ConnectionString")
        public String connectionString;

        /**
         * <p>The network type of the connection string. Valid values:</p>
         * <ul>
         * <li><strong>Public</strong>: public endpoint.</li>
         * <li><strong>Private</strong>: private endpoint.</li>
         * <li><strong>Inner</strong>: private endpoint (classic network).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Public</p>
         */
        @NameInMap("NetType")
        public String netType;

        /**
         * <p>The port number.</p>
         * 
         * <strong>example:</strong>
         * <p>3306</p>
         */
        @NameInMap("Port")
        public String port;

        public static DescribeAIDBClusterAttributeResponseBodyEndpointListNetInfoItems build(java.util.Map<String, ?> map) throws Exception {
            DescribeAIDBClusterAttributeResponseBodyEndpointListNetInfoItems self = new DescribeAIDBClusterAttributeResponseBodyEndpointListNetInfoItems();
            return TeaModel.build(map, self);
        }

        public DescribeAIDBClusterAttributeResponseBodyEndpointListNetInfoItems setConnectionString(String connectionString) {
            this.connectionString = connectionString;
            return this;
        }
        public String getConnectionString() {
            return this.connectionString;
        }

        public DescribeAIDBClusterAttributeResponseBodyEndpointListNetInfoItems setNetType(String netType) {
            this.netType = netType;
            return this;
        }
        public String getNetType() {
            return this.netType;
        }

        public DescribeAIDBClusterAttributeResponseBodyEndpointListNetInfoItems setPort(String port) {
            this.port = port;
            return this;
        }
        public String getPort() {
            return this.port;
        }

    }

    public static class DescribeAIDBClusterAttributeResponseBodyEndpointList extends TeaModel {
        /**
         * <p>The list of network information of the instance.</p>
         */
        @NameInMap("NetInfoItems")
        public java.util.List<DescribeAIDBClusterAttributeResponseBodyEndpointListNetInfoItems> netInfoItems;

        public static DescribeAIDBClusterAttributeResponseBodyEndpointList build(java.util.Map<String, ?> map) throws Exception {
            DescribeAIDBClusterAttributeResponseBodyEndpointList self = new DescribeAIDBClusterAttributeResponseBodyEndpointList();
            return TeaModel.build(map, self);
        }

        public DescribeAIDBClusterAttributeResponseBodyEndpointList setNetInfoItems(java.util.List<DescribeAIDBClusterAttributeResponseBodyEndpointListNetInfoItems> netInfoItems) {
            this.netInfoItems = netInfoItems;
            return this;
        }
        public java.util.List<DescribeAIDBClusterAttributeResponseBodyEndpointListNetInfoItems> getNetInfoItems() {
            return this.netInfoItems;
        }

    }

    public static class DescribeAIDBClusterAttributeResponseBodyItemsChildVolumes extends TeaModel {
        /**
         * <p>The actual mount path.</p>
         * 
         * <strong>example:</strong>
         * <p>/tmp/CrowdStrike</p>
         */
        @NameInMap("MountPath")
        public String mountPath;

        /**
         * <p>The name of the cloud disk.</p>
         * 
         * <strong>example:</strong>
         * <p>jueming</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The size of the cloud disk.</p>
         * 
         * <strong>example:</strong>
         * <p>8192</p>
         */
        @NameInMap("SizeGB")
        public String sizeGB;

        /**
         * <p>The storage type.</p>
         * 
         * <strong>example:</strong>
         * <p>PolarFs</p>
         */
        @NameInMap("StorageCategory")
        public String storageCategory;

        /**
         * <p>The storage class.</p>
         * 
         * <strong>example:</strong>
         * <p>PL1</p>
         */
        @NameInMap("StorageType")
        public String storageType;

        public static DescribeAIDBClusterAttributeResponseBodyItemsChildVolumes build(java.util.Map<String, ?> map) throws Exception {
            DescribeAIDBClusterAttributeResponseBodyItemsChildVolumes self = new DescribeAIDBClusterAttributeResponseBodyItemsChildVolumes();
            return TeaModel.build(map, self);
        }

        public DescribeAIDBClusterAttributeResponseBodyItemsChildVolumes setMountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }
        public String getMountPath() {
            return this.mountPath;
        }

        public DescribeAIDBClusterAttributeResponseBodyItemsChildVolumes setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeAIDBClusterAttributeResponseBodyItemsChildVolumes setSizeGB(String sizeGB) {
            this.sizeGB = sizeGB;
            return this;
        }
        public String getSizeGB() {
            return this.sizeGB;
        }

        public DescribeAIDBClusterAttributeResponseBodyItemsChildVolumes setStorageCategory(String storageCategory) {
            this.storageCategory = storageCategory;
            return this;
        }
        public String getStorageCategory() {
            return this.storageCategory;
        }

        public DescribeAIDBClusterAttributeResponseBodyItemsChildVolumes setStorageType(String storageType) {
            this.storageType = storageType;
            return this;
        }
        public String getStorageType() {
            return this.storageType;
        }

    }

    public static class DescribeAIDBClusterAttributeResponseBodyItemsSupportedApis extends TeaModel {
        /**
         * <p>The name of the API supported by the database node.</p>
         * 
         * <strong>example:</strong>
         * <p>Completions</p>
         */
        @NameInMap("ApiName")
        public String apiName;

        /**
         * <p>The generation mode of the API.</p>
         * 
         * <strong>example:</strong>
         * <p>stream</p>
         */
        @NameInMap("GenerationMode")
        public String generationMode;

        /**
         * <p>The path of the supported API.</p>
         * 
         * <strong>example:</strong>
         * <p>/v1/chat/completions</p>
         */
        @NameInMap("Path")
        public String path;

        /**
         * <p>The protocol type of the supported API.</p>
         * 
         * <strong>example:</strong>
         * <p>HTTP</p>
         */
        @NameInMap("Protocol")
        public String protocol;

        public static DescribeAIDBClusterAttributeResponseBodyItemsSupportedApis build(java.util.Map<String, ?> map) throws Exception {
            DescribeAIDBClusterAttributeResponseBodyItemsSupportedApis self = new DescribeAIDBClusterAttributeResponseBodyItemsSupportedApis();
            return TeaModel.build(map, self);
        }

        public DescribeAIDBClusterAttributeResponseBodyItemsSupportedApis setApiName(String apiName) {
            this.apiName = apiName;
            return this;
        }
        public String getApiName() {
            return this.apiName;
        }

        public DescribeAIDBClusterAttributeResponseBodyItemsSupportedApis setGenerationMode(String generationMode) {
            this.generationMode = generationMode;
            return this;
        }
        public String getGenerationMode() {
            return this.generationMode;
        }

        public DescribeAIDBClusterAttributeResponseBodyItemsSupportedApis setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public DescribeAIDBClusterAttributeResponseBodyItemsSupportedApis setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

    }

    public static class DescribeAIDBClusterAttributeResponseBodyItems extends TeaModel {
        /**
         * <p>The list of data cloud disks.</p>
         */
        @NameInMap("ChildVolumes")
        public java.util.List<DescribeAIDBClusterAttributeResponseBodyItemsChildVolumes> childVolumes;

        /**
         * <p>The startup command currently used by the model. This field is an empty string if no record exists.</p>
         * 
         * <strong>example:</strong>
         * <p>python -m vllm.entrypoints.openai.api_server</p>
         */
        @NameInMap("Command")
        public String command;

        /**
         * <p>The container environment variable dictionary. The case of business keys and the nested JSON value types are preserved.</p>
         */
        @NameInMap("ContainerEnv")
        public java.util.Map<String, String> containerEnv;

        /**
         * <p>The number of CPU cores of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("CpuCores")
        public String cpuCores;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2020-08-14T05:58:42Z</p>
         */
        @NameInMap("CreationTime")
        public String creationTime;

        /**
         * <p>The capacity of the model instance. This field is not returned if the read operation fails.</p>
         * 
         * <strong>example:</strong>
         * <p>8000</p>
         */
        @NameInMap("CurrentCapacity")
        public Long currentCapacity;

        /**
         * <p>The registered asset name of the custom model.</p>
         * 
         * <strong>example:</strong>
         * <p>Qwen3-32B</p>
         */
        @NameInMap("CustomModelName")
        public String customModelName;

        /**
         * <p>The specification code of the model instance. This parameter is empty when the code cannot be determined.</p>
         * 
         * <strong>example:</strong>
         * <p>polar.ai.g8.2xlarge</p>
         */
        @NameInMap("DBInstanceClass")
        public String DBInstanceClass;

        /**
         * <p>The instance status of the model. This field uses the same criteria as the single instance view.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("DBInstanceStatus")
        public String DBInstanceStatus;

        /**
         * <p>The description of the model instance status.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("DBInstanceStatusDesc")
        public String DBInstanceStatusDesc;

        /**
         * <p>The cluster specifications.</p>
         * 
         * <strong>example:</strong>
         * <p>polar.pg.g8.8xlarge.gu30</p>
         */
        @NameInMap("DBNodeClass")
        public String DBNodeClass;

        /**
         * <p>The node description.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("DBNodeDescription")
        public String DBNodeDescription;

        /**
         * <p>The node ID.</p>
         * 
         * <strong>example:</strong>
         * <p>pi-****************</p>
         */
        @NameInMap("DBNodeId")
        public String DBNodeId;

        /**
         * <p>The node status. Valid values:</p>
         * <ul>
         * <li><strong>Creating</strong>: The node is being created. </li>
         * <li><strong>Running</strong>: The node is running. </li>
         * <li><strong>Deleting</strong>: The node is being deleted.  </li>
         * <li><strong>Rebooting</strong>: The node is being restarted.  </li>
         * <li><strong>DBNodeCreating</strong>: Nodes are being added.  </li>
         * <li><strong>DBNodeDeleting</strong>: Nodes are being deleted. </li>
         * <li><strong>ClassChanging</strong>: The node specifications are being modified.  </li>
         * <li><strong>MinorVersionUpgrading</strong>: The minor version is being upgraded.</li>
         * <li><strong>Maintaining</strong>: The instance is being maintained.  </li>
         * <li><strong>Switching</strong>: The node is being switched.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("DBNodeStatus")
        public String DBNodeStatus;

        /**
         * <p>The collection gating identifier of the dedicated model. For the deployment form, see DeployForm. This parameter is not returned when the identifier is unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DedicatedHostModel")
        public Boolean dedicatedHostModel;

        /**
         * <p>The deployment form. Valid values: shared and dedicated. This value is not inferred from DedicatedHostModel.</p>
         * 
         * <strong>example:</strong>
         * <p>dedicated</p>
         */
        @NameInMap("DeployForm")
        public String deployForm;

        /**
         * <p>The direct startup command registered for the dedicated model.</p>
         * 
         * <strong>example:</strong>
         * <p>python -m vllm.entrypoints.openai.api_server</p>
         */
        @NameInMap("DirectCommand")
        public String directCommand;

        /**
         * <p>The current client-facing invocation name of the model instance.</p>
         * 
         * <strong>example:</strong>
         * <p>PFC</p>
         */
        @NameInMap("DisplayModelName")
        public String displayModelName;

        /**
         * <p>The number of GPUs.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("GPU")
        public String GPU;

        /**
         * <p>The current running image of the single model. This parameter is empty when the image is unknown, and no fallback image is registered.</p>
         * 
         * <strong>example:</strong>
         * <p>registry.example.com/customer/model:v1</p>
         */
        @NameInMap("ImageName")
        public String imageName;

        /**
         * <p>The private IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>10.*.*12</p>
         */
        @NameInMap("LinkIP")
        public String linkIP;

        /**
         * <p>The worker node log indexing.</p>
         * 
         * <strong>example:</strong>
         * <p>worker-0</p>
         */
        @NameInMap("LogIndex")
        public String logIndex;

        /**
         * <p>The memory size of the node. Unit: MB.</p>
         * 
         * <strong>example:</strong>
         * <p>8192</p>
         */
        @NameInMap("MemorySize")
        public String memorySize;

        /**
         * <p>The valid registration ID of the custom model. This parameter is empty for public models or when the ID is unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>35</p>
         */
        @NameInMap("ModelId")
        public Object modelId;

        /**
         * <p>The original name of the model asset. For the invocation name, refer to DisplayModelName.</p>
         * 
         * <strong>example:</strong>
         * <p>Qwen3-Embedding-8B</p>
         */
        @NameInMap("ModelName")
        public String modelName;

        /**
         * <p>The model parameter dictionary. The case of business keys and the nested JSON value types are preserved.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;--context-length&quot;:&quot;32768&quot;}</p>
         */
        @NameInMap("ModelParams")
        public java.util.Map<String, ?> modelParams;

        /**
         * <p>The name of the space to which the model belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>my-model-space</p>
         */
        @NameInMap("ModelSpaceName")
        public String modelSpaceName;

        /**
         * <p>The model type.</p>
         * 
         * <strong>example:</strong>
         * <p>custom</p>
         */
        @NameInMap("ModelType")
        public String modelType;

        /**
         * <p>The public IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>101.101.101.101</p>
         */
        @NameInMap("PublicIp")
        public String publicIp;

        /**
         * <p>The supported APIs.</p>
         */
        @NameInMap("SupportedApis")
        public java.util.List<DescribeAIDBClusterAttributeResponseBodyItemsSupportedApis> supportedApis;

        /**
         * <p>The ID of the Kubernetes virtual node.</p>
         * 
         * <strong>example:</strong>
         * <p>vn-***************</p>
         */
        @NameInMap("VNodeId")
        public String VNodeId;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-*******************</p>
         */
        @NameInMap("VPCId")
        public String VPCId;

        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-*********************</p>
         */
        @NameInMap("VSwitchId")
        public String vSwitchId;

        /**
         * <p>The zone.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-d</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        public static DescribeAIDBClusterAttributeResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            DescribeAIDBClusterAttributeResponseBodyItems self = new DescribeAIDBClusterAttributeResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setChildVolumes(java.util.List<DescribeAIDBClusterAttributeResponseBodyItemsChildVolumes> childVolumes) {
            this.childVolumes = childVolumes;
            return this;
        }
        public java.util.List<DescribeAIDBClusterAttributeResponseBodyItemsChildVolumes> getChildVolumes() {
            return this.childVolumes;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setCommand(String command) {
            this.command = command;
            return this;
        }
        public String getCommand() {
            return this.command;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setContainerEnv(java.util.Map<String, String> containerEnv) {
            this.containerEnv = containerEnv;
            return this;
        }
        public java.util.Map<String, String> getContainerEnv() {
            return this.containerEnv;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setCpuCores(String cpuCores) {
            this.cpuCores = cpuCores;
            return this;
        }
        public String getCpuCores() {
            return this.cpuCores;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setCreationTime(String creationTime) {
            this.creationTime = creationTime;
            return this;
        }
        public String getCreationTime() {
            return this.creationTime;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setCurrentCapacity(Long currentCapacity) {
            this.currentCapacity = currentCapacity;
            return this;
        }
        public Long getCurrentCapacity() {
            return this.currentCapacity;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setCustomModelName(String customModelName) {
            this.customModelName = customModelName;
            return this;
        }
        public String getCustomModelName() {
            return this.customModelName;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setDBInstanceClass(String DBInstanceClass) {
            this.DBInstanceClass = DBInstanceClass;
            return this;
        }
        public String getDBInstanceClass() {
            return this.DBInstanceClass;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setDBInstanceStatus(String DBInstanceStatus) {
            this.DBInstanceStatus = DBInstanceStatus;
            return this;
        }
        public String getDBInstanceStatus() {
            return this.DBInstanceStatus;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setDBInstanceStatusDesc(String DBInstanceStatusDesc) {
            this.DBInstanceStatusDesc = DBInstanceStatusDesc;
            return this;
        }
        public String getDBInstanceStatusDesc() {
            return this.DBInstanceStatusDesc;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setDBNodeClass(String DBNodeClass) {
            this.DBNodeClass = DBNodeClass;
            return this;
        }
        public String getDBNodeClass() {
            return this.DBNodeClass;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setDBNodeDescription(String DBNodeDescription) {
            this.DBNodeDescription = DBNodeDescription;
            return this;
        }
        public String getDBNodeDescription() {
            return this.DBNodeDescription;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setDBNodeId(String DBNodeId) {
            this.DBNodeId = DBNodeId;
            return this;
        }
        public String getDBNodeId() {
            return this.DBNodeId;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setDBNodeStatus(String DBNodeStatus) {
            this.DBNodeStatus = DBNodeStatus;
            return this;
        }
        public String getDBNodeStatus() {
            return this.DBNodeStatus;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setDedicatedHostModel(Boolean dedicatedHostModel) {
            this.dedicatedHostModel = dedicatedHostModel;
            return this;
        }
        public Boolean getDedicatedHostModel() {
            return this.dedicatedHostModel;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setDeployForm(String deployForm) {
            this.deployForm = deployForm;
            return this;
        }
        public String getDeployForm() {
            return this.deployForm;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setDirectCommand(String directCommand) {
            this.directCommand = directCommand;
            return this;
        }
        public String getDirectCommand() {
            return this.directCommand;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setDisplayModelName(String displayModelName) {
            this.displayModelName = displayModelName;
            return this;
        }
        public String getDisplayModelName() {
            return this.displayModelName;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setGPU(String GPU) {
            this.GPU = GPU;
            return this;
        }
        public String getGPU() {
            return this.GPU;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setImageName(String imageName) {
            this.imageName = imageName;
            return this;
        }
        public String getImageName() {
            return this.imageName;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setLinkIP(String linkIP) {
            this.linkIP = linkIP;
            return this;
        }
        public String getLinkIP() {
            return this.linkIP;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setLogIndex(String logIndex) {
            this.logIndex = logIndex;
            return this;
        }
        public String getLogIndex() {
            return this.logIndex;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setMemorySize(String memorySize) {
            this.memorySize = memorySize;
            return this;
        }
        public String getMemorySize() {
            return this.memorySize;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setModelId(Object modelId) {
            this.modelId = modelId;
            return this;
        }
        public Object getModelId() {
            return this.modelId;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setModelParams(java.util.Map<String, ?> modelParams) {
            this.modelParams = modelParams;
            return this;
        }
        public java.util.Map<String, ?> getModelParams() {
            return this.modelParams;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setModelSpaceName(String modelSpaceName) {
            this.modelSpaceName = modelSpaceName;
            return this;
        }
        public String getModelSpaceName() {
            return this.modelSpaceName;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setModelType(String modelType) {
            this.modelType = modelType;
            return this;
        }
        public String getModelType() {
            return this.modelType;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setPublicIp(String publicIp) {
            this.publicIp = publicIp;
            return this;
        }
        public String getPublicIp() {
            return this.publicIp;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setSupportedApis(java.util.List<DescribeAIDBClusterAttributeResponseBodyItemsSupportedApis> supportedApis) {
            this.supportedApis = supportedApis;
            return this;
        }
        public java.util.List<DescribeAIDBClusterAttributeResponseBodyItemsSupportedApis> getSupportedApis() {
            return this.supportedApis;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setVNodeId(String VNodeId) {
            this.VNodeId = VNodeId;
            return this;
        }
        public String getVNodeId() {
            return this.VNodeId;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setVPCId(String VPCId) {
            this.VPCId = VPCId;
            return this;
        }
        public String getVPCId() {
            return this.VPCId;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public DescribeAIDBClusterAttributeResponseBodyItems setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

    public static class DescribeAIDBClusterAttributeResponseBodySecurityIPGroups extends TeaModel {
        /**
         * <p>The attribute of the whitelist group.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("DBInstanceIPArrayAttribute")
        public String DBInstanceIPArrayAttribute;

        /**
         * <p>The name of the whitelist group.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("DBInstanceIPArrayName")
        public String DBInstanceIPArrayName;

        /**
         * <p>The list of IP addresses in the whitelist.</p>
         * 
         * <strong>example:</strong>
         * <p>127.0.0.1</p>
         */
        @NameInMap("SecurityIps")
        public String securityIps;

        public static DescribeAIDBClusterAttributeResponseBodySecurityIPGroups build(java.util.Map<String, ?> map) throws Exception {
            DescribeAIDBClusterAttributeResponseBodySecurityIPGroups self = new DescribeAIDBClusterAttributeResponseBodySecurityIPGroups();
            return TeaModel.build(map, self);
        }

        public DescribeAIDBClusterAttributeResponseBodySecurityIPGroups setDBInstanceIPArrayAttribute(String DBInstanceIPArrayAttribute) {
            this.DBInstanceIPArrayAttribute = DBInstanceIPArrayAttribute;
            return this;
        }
        public String getDBInstanceIPArrayAttribute() {
            return this.DBInstanceIPArrayAttribute;
        }

        public DescribeAIDBClusterAttributeResponseBodySecurityIPGroups setDBInstanceIPArrayName(String DBInstanceIPArrayName) {
            this.DBInstanceIPArrayName = DBInstanceIPArrayName;
            return this;
        }
        public String getDBInstanceIPArrayName() {
            return this.DBInstanceIPArrayName;
        }

        public DescribeAIDBClusterAttributeResponseBodySecurityIPGroups setSecurityIps(String securityIps) {
            this.securityIps = securityIps;
            return this;
        }
        public String getSecurityIps() {
            return this.securityIps;
        }

    }

    public static class DescribeAIDBClusterAttributeResponseBodySupportedApis extends TeaModel {
        /**
         * <p>The name of the API supported by the database node.</p>
         * 
         * <strong>example:</strong>
         * <p>Completions</p>
         */
        @NameInMap("ApiName")
        public String apiName;

        /**
         * <p>The generation mode of the API.</p>
         * 
         * <strong>example:</strong>
         * <p>stream</p>
         */
        @NameInMap("GenerationMode")
        public String generationMode;

        /**
         * <p>The path of the supported API.</p>
         * 
         * <strong>example:</strong>
         * <p>/v1/chat/completions</p>
         */
        @NameInMap("Path")
        public String path;

        /**
         * <p>The protocol type of the supported API.</p>
         * 
         * <strong>example:</strong>
         * <p>HTTP</p>
         */
        @NameInMap("Protocol")
        public String protocol;

        public static DescribeAIDBClusterAttributeResponseBodySupportedApis build(java.util.Map<String, ?> map) throws Exception {
            DescribeAIDBClusterAttributeResponseBodySupportedApis self = new DescribeAIDBClusterAttributeResponseBodySupportedApis();
            return TeaModel.build(map, self);
        }

        public DescribeAIDBClusterAttributeResponseBodySupportedApis setApiName(String apiName) {
            this.apiName = apiName;
            return this;
        }
        public String getApiName() {
            return this.apiName;
        }

        public DescribeAIDBClusterAttributeResponseBodySupportedApis setGenerationMode(String generationMode) {
            this.generationMode = generationMode;
            return this;
        }
        public String getGenerationMode() {
            return this.generationMode;
        }

        public DescribeAIDBClusterAttributeResponseBodySupportedApis setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public DescribeAIDBClusterAttributeResponseBodySupportedApis setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

    }

    public static class DescribeAIDBClusterAttributeResponseBodyTimeSlicesInfoTimeSlices extends TeaModel {
        /**
         * <p>The start time of the time slice, in HH:mm format.</p>
         * 
         * <strong>example:</strong>
         * <p>08:00</p>
         */
        @NameInMap("BeginTime")
        public String beginTime;

        /**
         * <p>The end time of the time slice, in HH:mm format.</p>
         * 
         * <strong>example:</strong>
         * <p>18:00</p>
         */
        @NameInMap("EndTime")
        public String endTime;

        public static DescribeAIDBClusterAttributeResponseBodyTimeSlicesInfoTimeSlices build(java.util.Map<String, ?> map) throws Exception {
            DescribeAIDBClusterAttributeResponseBodyTimeSlicesInfoTimeSlices self = new DescribeAIDBClusterAttributeResponseBodyTimeSlicesInfoTimeSlices();
            return TeaModel.build(map, self);
        }

        public DescribeAIDBClusterAttributeResponseBodyTimeSlicesInfoTimeSlices setBeginTime(String beginTime) {
            this.beginTime = beginTime;
            return this;
        }
        public String getBeginTime() {
            return this.beginTime;
        }

        public DescribeAIDBClusterAttributeResponseBodyTimeSlicesInfoTimeSlices setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

    }

    public static class DescribeAIDBClusterAttributeResponseBodyTimeSlicesInfo extends TeaModel {
        /**
         * <p>The list of time slices for pay-as-you-go billing.</p>
         */
        @NameInMap("TimeSlices")
        public java.util.List<DescribeAIDBClusterAttributeResponseBodyTimeSlicesInfoTimeSlices> timeSlices;

        public static DescribeAIDBClusterAttributeResponseBodyTimeSlicesInfo build(java.util.Map<String, ?> map) throws Exception {
            DescribeAIDBClusterAttributeResponseBodyTimeSlicesInfo self = new DescribeAIDBClusterAttributeResponseBodyTimeSlicesInfo();
            return TeaModel.build(map, self);
        }

        public DescribeAIDBClusterAttributeResponseBodyTimeSlicesInfo setTimeSlices(java.util.List<DescribeAIDBClusterAttributeResponseBodyTimeSlicesInfoTimeSlices> timeSlices) {
            this.timeSlices = timeSlices;
            return this;
        }
        public java.util.List<DescribeAIDBClusterAttributeResponseBodyTimeSlicesInfoTimeSlices> getTimeSlices() {
            return this.timeSlices;
        }

    }

    public static class DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfigLabels extends TeaModel {
        /**
         * <p>The key of the node label.</p>
         * 
         * <strong>example:</strong>
         * <p>environment</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The value of the node label.</p>
         * 
         * <strong>example:</strong>
         * <p>production</p>
         */
        @NameInMap("Value")
        public String value;

        public static DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfigLabels build(java.util.Map<String, ?> map) throws Exception {
            DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfigLabels self = new DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfigLabels();
            return TeaModel.build(map, self);
        }

        public DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfigLabels setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfigLabels setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfigTaints extends TeaModel {
        /**
         * <p>The scheduling effect of the node taint.</p>
         * 
         * <strong>example:</strong>
         * <p>NoSchedule</p>
         */
        @NameInMap("Effect")
        public String effect;

        /**
         * <p>The key of the node taint.</p>
         * 
         * <strong>example:</strong>
         * <p>dedicated</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The value of the node taint.</p>
         * 
         * <strong>example:</strong>
         * <p>groupName</p>
         */
        @NameInMap("Value")
        public String value;

        public static DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfigTaints build(java.util.Map<String, ?> map) throws Exception {
            DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfigTaints self = new DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfigTaints();
            return TeaModel.build(map, self);
        }

        public DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfigTaints setEffect(String effect) {
            this.effect = effect;
            return this;
        }
        public String getEffect() {
            return this.effect;
        }

        public DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfigTaints setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfigTaints setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfig extends TeaModel {
        /**
         * <p>The list of Kubernetes node labels.</p>
         */
        @NameInMap("Labels")
        public java.util.List<DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfigLabels> labels;

        /**
         * <p>The list of Kubernetes node taints.</p>
         */
        @NameInMap("Taints")
        public java.util.List<DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfigTaints> taints;

        public static DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfig build(java.util.Map<String, ?> map) throws Exception {
            DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfig self = new DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfig();
            return TeaModel.build(map, self);
        }

        public DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfig setLabels(java.util.List<DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfigLabels> labels) {
            this.labels = labels;
            return this;
        }
        public java.util.List<DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfigLabels> getLabels() {
            return this.labels;
        }

        public DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfig setTaints(java.util.List<DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfigTaints> taints) {
            this.taints = taints;
            return this;
        }
        public java.util.List<DescribeAIDBClusterAttributeResponseBodyVnodeKubernetesConfigTaints> getTaints() {
            return this.taints;
        }

    }

    public static class DescribeAIDBClusterAttributeResponseBodyVolumes extends TeaModel {
        /**
         * <p>The mount path in the container.</p>
         * 
         * <strong>example:</strong>
         * <p>/var/run/secrets/kubernetes.io/serviceaccount</p>
         */
        @NameInMap("MountPath")
        public String mountPath;

        /**
         * <p>The name of the cloud disk.</p>
         * 
         * <strong>example:</strong>
         * <p>jueming</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The storage size.</p>
         * 
         * <strong>example:</strong>
         * <p>8192</p>
         */
        @NameInMap("SizeGB")
        public String sizeGB;

        /**
         * <p>The storage type.</p>
         * 
         * <strong>example:</strong>
         * <p>PL1</p>
         */
        @NameInMap("StorageCategory")
        public String storageCategory;

        /**
         * <p>The storage class.</p>
         * 
         * <strong>example:</strong>
         * <p>PolarFs</p>
         */
        @NameInMap("StorageType")
        public String storageType;

        public static DescribeAIDBClusterAttributeResponseBodyVolumes build(java.util.Map<String, ?> map) throws Exception {
            DescribeAIDBClusterAttributeResponseBodyVolumes self = new DescribeAIDBClusterAttributeResponseBodyVolumes();
            return TeaModel.build(map, self);
        }

        public DescribeAIDBClusterAttributeResponseBodyVolumes setMountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }
        public String getMountPath() {
            return this.mountPath;
        }

        public DescribeAIDBClusterAttributeResponseBodyVolumes setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeAIDBClusterAttributeResponseBodyVolumes setSizeGB(String sizeGB) {
            this.sizeGB = sizeGB;
            return this;
        }
        public String getSizeGB() {
            return this.sizeGB;
        }

        public DescribeAIDBClusterAttributeResponseBodyVolumes setStorageCategory(String storageCategory) {
            this.storageCategory = storageCategory;
            return this;
        }
        public String getStorageCategory() {
            return this.storageCategory;
        }

        public DescribeAIDBClusterAttributeResponseBodyVolumes setStorageType(String storageType) {
            this.storageType = storageType;
            return this;
        }
        public String getStorageType() {
            return this.storageType;
        }

    }

}
