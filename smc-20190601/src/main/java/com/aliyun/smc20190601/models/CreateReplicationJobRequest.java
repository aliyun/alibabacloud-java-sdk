// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.smc20190601.models;

import com.aliyun.tea.*;

public class CreateReplicationJobRequest extends TeaModel {
    /**
     * <p>Ensures the idempotence of the request. You can generate a parameter value of up to 64 ASCII characters from the client and assign the value to ClientToken to ensure the idempotence of retried requests. For more information, see <a href="https://help.aliyun.com/document_detail/25693.html">How to ensure idempotence</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>123e4567-e89b-12d3-a456-426655440000</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The namespace of Docker. For more information about Docker container images, see <a href="https://help.aliyun.com/document_detail/60744.html">Container Registry</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>testNamespace</p>
     */
    @NameInMap("ContainerNamespace")
    public String containerNamespace;

    /**
     * <p>The image repository of Docker. For more information about Docker container images, see <a href="https://help.aliyun.com/document_detail/60744.html">Container Registry</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>testRepository</p>
     */
    @NameInMap("ContainerRepository")
    public String containerRepository;

    /**
     * <p>The image tag of Docker. For more information about Docker container images, see <a href="https://help.aliyun.com/document_detail/60744.html">Container Registry</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>CentOS:v1</p>
     */
    @NameInMap("ContainerTag")
    public String containerTag;

    /**
     * <p>The list of data cloud disk information.</p>
     */
    @NameInMap("DataDisk")
    public java.util.List<CreateReplicationJobRequestDataDisk> dataDisk;

    /**
     * <p>The description of the migration task.</p>
     * <p>The description must be 2 to 128 characters in length, and must start with a letter or a Chinese character. It cannot start with <code>http://</code> or <code>https://</code>. It can contain digits, colons (:), underscores (_), and hyphens (-).</p>
     * 
     * <strong>example:</strong>
     * <p>This_is_a_migration_task</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The disk information.</p>
     */
    @NameInMap("Disks")
    public CreateReplicationJobRequestDisks disks;

    /**
     * <p>The time interval at which the incremental migration task runs. Unit: hours. Valid values: 1 to 168.</p>
     * <p>This parameter is required when the RunOnce parameter is set to false.</p>
     * <p>Default value: none.</p>
     * 
     * <strong>example:</strong>
     * <p>12</p>
     */
    @NameInMap("Frequency")
    public Integer frequency;

    /**
     * <p>The name of the destination Alibaba Cloud image delivered by the migration task. The name of the destination image must meet the following requirements:</p>
     * <ul>
     * <li>The image name must be unique within the same Alibaba Cloud region.</li>
     * <li>The name must be 2 to 128 characters in length, and must start with a letter or a Chinese character. It cannot start with <code>http://</code> or <code>https://</code>. It can contain digits, colons (:), underscores (_), and hyphens (-).</li>
     * </ul>
     * <blockquote>
     * <p>During the execution of the migration task, if an image with the same name already exists in the current region, the system automatically appends the migration task ID (JobId) to the image name as a suffix. Example: ImageName_j-2zexxxxxxxxxxxxx.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>testAliCloudImageName</p>
     */
    @NameInMap("ImageName")
    public String imageName;

    /**
     * <p>The ID of the target instance.</p>
     * 
     * <strong>example:</strong>
     * <p>i-bp1f1dvfto1sigz5****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The name of the instance RAM role.</p>
     * 
     * <strong>example:</strong>
     * <p>SMCAdmin</p>
     */
    @NameInMap("InstanceRamRole")
    public String instanceRamRole;

    /**
     * <p>The instance type of the intermediate instance.</p>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/25620.html">DescribeInstanceTypes</a> operation to query the instance types provided by ECS servers.</p>
     * <ul>
     * <li>If you specify this parameter, the system uses this instance type to create the intermediate instance. If the inventory of this instance type is insufficient, the creation of the migration task fails.</li>
     * <li>If you do not specify this parameter, the system selects an instance type in a specific order to create the intermediate instance by default. For more information, see <a href="https://help.aliyun.com/document_detail/121707.html">What are the instance types of intermediate instances?</a> in the SMC FAQ.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ecs.c6.large</p>
     */
    @NameInMap("InstanceType")
    public String instanceType;

    /**
     * <p>The type of the migration task. Valid values:</p>
     * <ul>
     * <li>0: server migration.</li>
     * <li>1: operating system migration.</li>
     * <li>2: cross-zone migration.</li>
     * <li>3: VMware agentless migration.</li>
     * <li>8: scale-in migration.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("JobType")
    public Integer jobType;

    /**
     * <p>The launch parameters. This parameter is required when TargetType is set to NewInstance.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample parameter configuration: {     &quot;regionId&quot;: &quot;cn-hangzhou&quot;,     &quot;zoneId&quot;: &quot;cn-hangzhou-i&quot;,     &quot;instanceType&quot;: &quot;ecs.c5.large&quot;,     &quot;diskCategory&quot;: &quot;cloud_essd&quot;,     &quot;diskPerformanceLevel&quot;: &quot;PL0&quot;,     &quot;diskEncrypted&quot;: true,     &quot;vpcId&quot;: &quot;vpc-xxx&quot;,     &quot;vSwitchId&quot;: &quot;vsw-xxx&quot;,     &quot;securityGroupId&quot;: &quot;sg-xxx&quot;,     &quot;internetMaxBandwidthOut&quot;: 10,     &quot;ipStrategy&quot;:&quot;auto&quot;,     &quot;autoStart&quot;: true }</p>
     */
    @NameInMap("LaunchParameters")
    public String launchParameters;

    /**
     * <p>The ID of the instance launch template.</p>
     * 
     * <strong>example:</strong>
     * <p>lt-bp16jovvln1cgaaq****</p>
     */
    @NameInMap("LaunchTemplateId")
    public String launchTemplateId;

    /**
     * <p>The version of the instance launch template.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("LaunchTemplateVersion")
    public String launchTemplateVersion;

    /**
     * <p>The license type. Valid values:</p>
     * <ul>
     * <li>Empty value: no license.</li>
     * <li>BYOL: Bring Your Own License.</li>
     * </ul>
     * <p>For more information, see <a href="https://help.aliyun.com/document_detail/121707.html">SMC FAQ</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>BYOL</p>
     */
    @NameInMap("LicenseType")
    public String licenseType;

    /**
     * <p>The maximum number of images retained by default for the incremental migration task. Valid values: 1 to 10.</p>
     * <p>This parameter is required when the RunOnce parameter is set to false.</p>
     * <p>Default value: none.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxNumberOfImageToKeep")
    public Integer maxNumberOfImageToKeep;

    /**
     * <p>The name of the migration task. The name must meet the following requirements:</p>
     * <ul>
     * <li>The task name must be unique.</li>
     * <li>The name must be 2 to 128 characters in length, and must start with a letter or a Chinese character. It cannot start with <code>http://</code> or <code>https://</code>. It can contain digits, colons (:), underscores (_), and hyphens (-).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>testMigrationTaskName</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The network mode for data transmission. Valid values:</p>
     * <ul>
     * <li>0: Internet transmission mode. In this mode, your source server must be able to access the Internet, and the migration data is transmitted over the Internet.</li>
     * <li>2: Internal network transmission mode. If you select this mode, you must set the VSwitchId parameter. The VpcId parameter is optional because the service can query it internally through an API operation.</li>
     * </ul>
     * <p>Default value: 0.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("NetMode")
    public Integer netMode;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The ID of the destination Alibaba Cloud region to which the migration source is migrated.</p>
     * <p>For example, if you want to migrate the source server to Hangzhou, the corresponding Alibaba Cloud region ID is <code>cn-hangzhou</code>. You can call the <a href="https://help.aliyun.com/document_detail/25609.html">DescribeRegions</a> operation to query the latest list of Alibaba Cloud regions.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The parameter information of the replication driver. The parameter information is in the JSON format and consists of fixed key-value pairs. Maximum length: 2,048 characters.</p>
     * <p>A replication driver is a tool used to replicate data from the source server to the intermediate instance. Different replication drivers may support different parameters. The SMT replication driver currently supports the following parameters:</p>
     * <ul>
     * <li>bandwidth_limit: the bandwidth limit for the transmission speed.</li>
     * <li>compress_level: the compression ratio for the transmission.</li>
     * <li>checksum: specifies whether to enable checksum verification.</li>
     * </ul>
     * <p>For the valid values of the replication driver, see the SourceServers.ReplicationDriver response parameter in <a href="https://help.aliyun.com/document_detail/121818.html">DescribeSourceServers</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;bandwidth_limit&quot;:0,&quot;compress_level&quot;:1,&quot;checksum&quot;:true}</p>
     */
    @NameInMap("ReplicationParameters")
    public String replicationParameters;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfmw3ty5y7****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    /**
     * <p>Specifies whether to create a one-time migration task or an incremental migration task. Valid values:</p>
     * <ul>
     * <li><p>true: one-time migration task. After the task is created, it is executed only once. This is the default value.</p>
     * </li>
     * <li><p>false: incremental migration task. After the task is created, it is automatically executed on a periodic basis based on the value of the Frequency parameter. You can use an incremental migration task to synchronize incremental data from the source server to Alibaba Cloud without interrupting your business, and generate a full data image of the source server at the time the task runs.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p>You can specify this parameter only when you create a migration task. After the parameter is specified, it cannot be changed.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("RunOnce")
    public Boolean runOnce;

    /**
     * <p>The execution time of the migration task. The value of this parameter must meet the following requirements:</p>
     * <ul>
     * <li>The time must follow the ISO 8601 standard and use the UTC+0 time zone. The format is YYYY-MM-DDThh:mm:ssZ. For example, 2018-01-01T12:00:00Z specifies 20:00:00 on January 1, 2018 (UTC+8).</li>
     * <li>The time must be later than the current time and within 30 days.</li>
     * </ul>
     * <blockquote>
     * <p>If this parameter is left empty, SMC does not start the migration task. You must call the <a href="https://help.aliyun.com/document_detail/121823.html">StartReplicationJob</a> operation to start the task.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>2019-06-04T13:35:00Z</p>
     */
    @NameInMap("ScheduledStartTime")
    public String scheduledStartTime;

    /**
     * <p>The ID of the migration source.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>s-bp1e2fsl57knvuug****</p>
     */
    @NameInMap("SourceId")
    public String sourceId;

    /**
     * <p>The partition information of the system cloud disk.</p>
     */
    @NameInMap("SystemDiskPart")
    public java.util.List<CreateReplicationJobRequestSystemDiskPart> systemDiskPart;

    /**
     * <p>The size of the system cloud disk of the target ECS server. Unit: GiB. Valid values: 20 to 2048.</p>
     * <blockquote>
     * <p>The value of this parameter must be greater than the actual used space of the system cloud disk on the migration source. For example, if the size of the source system cloud disk is 500 GiB and the actual used space is 100 GiB, the value of this parameter must be greater than 100 GiB.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>80</p>
     */
    @NameInMap("SystemDiskSize")
    public Integer systemDiskSize;

    /**
     * <p>The list of tags.</p>
     */
    @NameInMap("Tag")
    public java.util.List<CreateReplicationJobRequestTag> tag;

    /**
     * <p>The type of the migration target delivered by the migration task. Valid values:</p>
     * <ul>
     * <li>Image: After the migration succeeds, Server Migration Center (SMC) generates an Alibaba Cloud image for your migration source.</li>
     * <li>ContainerImage: After the migration succeeds, SMC generates a Docker container image for your migration source.</li>
     * <li>TargetInstance: After the migration succeeds, SMC migrates your migration source directly to the target instance. When you specify the value for this parameter, you must also specify the InstanceId parameter.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Image</p>
     */
    @NameInMap("TargetType")
    public String targetType;

    /**
     * <p>The ID of the vSwitch in the specified VPC.</p>
     * <p>This parameter is required when you migrate data over a VPC internal network.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1ddbrxdlrcbim46****</p>
     */
    @NameInMap("VSwitchId")
    public String vSwitchId;

    /**
     * <p>The expiration time of the migration task. Valid values: 7 days to 90 days after the migration task is created.</p>
     * <ul>
     * <li>The expiration time must follow the ISO 8601 standard and use the UTC+0 time zone. The format is YYYY-MM-DDThh:mm:ssZ. For example, 2018-01-01T12:00:00Z specifies 20:00:00 on January 1, 2018 (UTC+8).</li>
     * <li>If the expiration time is left empty, the task is valid indefinitely.</li>
     * <li>After a task expires, it is marked as Expired and retained for 7 days. The system automatically cleans up the task after 7 days.</li>
     * </ul>
     * <p>Default value: 30 days after the migration task is created. This indicates that the default validity period of the migration task is 30 days after creation.</p>
     * 
     * <strong>example:</strong>
     * <p>2019-06-04T13:35:00Z</p>
     */
    @NameInMap("ValidTime")
    public String validTime;

    /**
     * <p>The ID of the virtual private cloud (VPC) that is configured with Express Connect or a VPN gateway.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-bp1vwnn14rqpyiczj****</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    public static CreateReplicationJobRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateReplicationJobRequest self = new CreateReplicationJobRequest();
        return TeaModel.build(map, self);
    }

    public CreateReplicationJobRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateReplicationJobRequest setContainerNamespace(String containerNamespace) {
        this.containerNamespace = containerNamespace;
        return this;
    }
    public String getContainerNamespace() {
        return this.containerNamespace;
    }

    public CreateReplicationJobRequest setContainerRepository(String containerRepository) {
        this.containerRepository = containerRepository;
        return this;
    }
    public String getContainerRepository() {
        return this.containerRepository;
    }

    public CreateReplicationJobRequest setContainerTag(String containerTag) {
        this.containerTag = containerTag;
        return this;
    }
    public String getContainerTag() {
        return this.containerTag;
    }

    public CreateReplicationJobRequest setDataDisk(java.util.List<CreateReplicationJobRequestDataDisk> dataDisk) {
        this.dataDisk = dataDisk;
        return this;
    }
    public java.util.List<CreateReplicationJobRequestDataDisk> getDataDisk() {
        return this.dataDisk;
    }

    public CreateReplicationJobRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateReplicationJobRequest setDisks(CreateReplicationJobRequestDisks disks) {
        this.disks = disks;
        return this;
    }
    public CreateReplicationJobRequestDisks getDisks() {
        return this.disks;
    }

    public CreateReplicationJobRequest setFrequency(Integer frequency) {
        this.frequency = frequency;
        return this;
    }
    public Integer getFrequency() {
        return this.frequency;
    }

    public CreateReplicationJobRequest setImageName(String imageName) {
        this.imageName = imageName;
        return this;
    }
    public String getImageName() {
        return this.imageName;
    }

    public CreateReplicationJobRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public CreateReplicationJobRequest setInstanceRamRole(String instanceRamRole) {
        this.instanceRamRole = instanceRamRole;
        return this;
    }
    public String getInstanceRamRole() {
        return this.instanceRamRole;
    }

    public CreateReplicationJobRequest setInstanceType(String instanceType) {
        this.instanceType = instanceType;
        return this;
    }
    public String getInstanceType() {
        return this.instanceType;
    }

    public CreateReplicationJobRequest setJobType(Integer jobType) {
        this.jobType = jobType;
        return this;
    }
    public Integer getJobType() {
        return this.jobType;
    }

    public CreateReplicationJobRequest setLaunchParameters(String launchParameters) {
        this.launchParameters = launchParameters;
        return this;
    }
    public String getLaunchParameters() {
        return this.launchParameters;
    }

    public CreateReplicationJobRequest setLaunchTemplateId(String launchTemplateId) {
        this.launchTemplateId = launchTemplateId;
        return this;
    }
    public String getLaunchTemplateId() {
        return this.launchTemplateId;
    }

    public CreateReplicationJobRequest setLaunchTemplateVersion(String launchTemplateVersion) {
        this.launchTemplateVersion = launchTemplateVersion;
        return this;
    }
    public String getLaunchTemplateVersion() {
        return this.launchTemplateVersion;
    }

    public CreateReplicationJobRequest setLicenseType(String licenseType) {
        this.licenseType = licenseType;
        return this;
    }
    public String getLicenseType() {
        return this.licenseType;
    }

    public CreateReplicationJobRequest setMaxNumberOfImageToKeep(Integer maxNumberOfImageToKeep) {
        this.maxNumberOfImageToKeep = maxNumberOfImageToKeep;
        return this;
    }
    public Integer getMaxNumberOfImageToKeep() {
        return this.maxNumberOfImageToKeep;
    }

    public CreateReplicationJobRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateReplicationJobRequest setNetMode(Integer netMode) {
        this.netMode = netMode;
        return this;
    }
    public Integer getNetMode() {
        return this.netMode;
    }

    public CreateReplicationJobRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public CreateReplicationJobRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateReplicationJobRequest setReplicationParameters(String replicationParameters) {
        this.replicationParameters = replicationParameters;
        return this;
    }
    public String getReplicationParameters() {
        return this.replicationParameters;
    }

    public CreateReplicationJobRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public CreateReplicationJobRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public CreateReplicationJobRequest setRunOnce(Boolean runOnce) {
        this.runOnce = runOnce;
        return this;
    }
    public Boolean getRunOnce() {
        return this.runOnce;
    }

    public CreateReplicationJobRequest setScheduledStartTime(String scheduledStartTime) {
        this.scheduledStartTime = scheduledStartTime;
        return this;
    }
    public String getScheduledStartTime() {
        return this.scheduledStartTime;
    }

    public CreateReplicationJobRequest setSourceId(String sourceId) {
        this.sourceId = sourceId;
        return this;
    }
    public String getSourceId() {
        return this.sourceId;
    }

    public CreateReplicationJobRequest setSystemDiskPart(java.util.List<CreateReplicationJobRequestSystemDiskPart> systemDiskPart) {
        this.systemDiskPart = systemDiskPart;
        return this;
    }
    public java.util.List<CreateReplicationJobRequestSystemDiskPart> getSystemDiskPart() {
        return this.systemDiskPart;
    }

    public CreateReplicationJobRequest setSystemDiskSize(Integer systemDiskSize) {
        this.systemDiskSize = systemDiskSize;
        return this;
    }
    public Integer getSystemDiskSize() {
        return this.systemDiskSize;
    }

    public CreateReplicationJobRequest setTag(java.util.List<CreateReplicationJobRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<CreateReplicationJobRequestTag> getTag() {
        return this.tag;
    }

    public CreateReplicationJobRequest setTargetType(String targetType) {
        this.targetType = targetType;
        return this;
    }
    public String getTargetType() {
        return this.targetType;
    }

    public CreateReplicationJobRequest setVSwitchId(String vSwitchId) {
        this.vSwitchId = vSwitchId;
        return this;
    }
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    public CreateReplicationJobRequest setValidTime(String validTime) {
        this.validTime = validTime;
        return this;
    }
    public String getValidTime() {
        return this.validTime;
    }

    public CreateReplicationJobRequest setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

    public static class CreateReplicationJobRequestDataDiskPart extends TeaModel {
        /**
         * <p>Specifies whether to enable block replication for partition N on data cloud disk N. Valid values:</p>
         * <ul>
         * <li>true</li>
         * <li>false</li>
         * </ul>
         * <p>Default value: true.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Block")
        public Boolean block;

        /**
         * <p>The device identifier of partition N on destination data cloud disk N. For the actual value of N, refer to the partition device identifier of the migration source.</p>
         * <blockquote>
         * <p>When DataDisk.N.Part.N.SizeBytes is not empty, this parameter cannot be empty.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0_1</p>
         */
        @NameInMap("Device")
        public String device;

        /**
         * <p>The size of partition N on destination data cloud disk N. Unit: bytes. Default value: the size of the source data cloud disk partition.</p>
         * <blockquote>
         * <ul>
         * <li>The size of a partition cannot exceed the size of the data cloud disk, and the sum of the sizes of all partitions on the same data cloud disk cannot exceed the size of the data cloud disk.</li>
         * </ul>
         * </blockquote>
         * <ul>
         * <li>When DataDisk.N.Part.N.Device is not empty, this parameter cannot be empty.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>254803968</p>
         */
        @NameInMap("SizeBytes")
        public Long sizeBytes;

        public static CreateReplicationJobRequestDataDiskPart build(java.util.Map<String, ?> map) throws Exception {
            CreateReplicationJobRequestDataDiskPart self = new CreateReplicationJobRequestDataDiskPart();
            return TeaModel.build(map, self);
        }

        public CreateReplicationJobRequestDataDiskPart setBlock(Boolean block) {
            this.block = block;
            return this;
        }
        public Boolean getBlock() {
            return this.block;
        }

        public CreateReplicationJobRequestDataDiskPart setDevice(String device) {
            this.device = device;
            return this;
        }
        public String getDevice() {
            return this.device;
        }

        public CreateReplicationJobRequestDataDiskPart setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

    }

    public static class CreateReplicationJobRequestDataDisk extends TeaModel {
        /**
         * <p>The sequence number of the data cloud disk of the target ECS server. The initial value is 1. Valid values: 1 to 16.</p>
         * <blockquote>
         * <p>You can only create target data cloud disks for the data cloud disks that exist on the migration source.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Index")
        public Integer index;

        /**
         * <p>The list of partitions.</p>
         */
        @NameInMap("Part")
        public java.util.List<CreateReplicationJobRequestDataDiskPart> part;

        /**
         * <p>The size of the data cloud disk of the target ECS server. Unit: GiB. Valid values: 20 to 32768.</p>
         * <blockquote>
         * <p>The value of this parameter must be greater than the actual used space of the data cloud disk on the migration source. For example, if the size of the source data cloud disk is 500 GiB and the actual used space is 100 GiB, the value of this parameter must be greater than 100 GiB.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Size")
        public Integer size;

        public static CreateReplicationJobRequestDataDisk build(java.util.Map<String, ?> map) throws Exception {
            CreateReplicationJobRequestDataDisk self = new CreateReplicationJobRequestDataDisk();
            return TeaModel.build(map, self);
        }

        public CreateReplicationJobRequestDataDisk setIndex(Integer index) {
            this.index = index;
            return this;
        }
        public Integer getIndex() {
            return this.index;
        }

        public CreateReplicationJobRequestDataDisk setPart(java.util.List<CreateReplicationJobRequestDataDiskPart> part) {
            this.part = part;
            return this;
        }
        public java.util.List<CreateReplicationJobRequestDataDiskPart> getPart() {
            return this.part;
        }

        public CreateReplicationJobRequestDataDisk setSize(Integer size) {
            this.size = size;
            return this;
        }
        public Integer getSize() {
            return this.size;
        }

    }

    public static class CreateReplicationJobRequestDisksDataPart extends TeaModel {
        /**
         * <p>Specifies whether to enable block replication for the data cloud disk partition. Valid values:</p>
         * <ul>
         * <li>true: enables block replication for the data cloud disk partition.</li>
         * <li>false: disables block replication for the data cloud disk partition.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Block")
        public Boolean block;

        /**
         * <p>The path of the data cloud disk partition.</p>
         * 
         * <strong>example:</strong>
         * <p>/home/date</p>
         */
        @NameInMap("Path")
        public String path;

        /**
         * <p>The size of the data cloud disk partition. Unit: bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>21474836480</p>
         */
        @NameInMap("SizeBytes")
        public Long sizeBytes;

        public static CreateReplicationJobRequestDisksDataPart build(java.util.Map<String, ?> map) throws Exception {
            CreateReplicationJobRequestDisksDataPart self = new CreateReplicationJobRequestDisksDataPart();
            return TeaModel.build(map, self);
        }

        public CreateReplicationJobRequestDisksDataPart setBlock(Boolean block) {
            this.block = block;
            return this;
        }
        public Boolean getBlock() {
            return this.block;
        }

        public CreateReplicationJobRequestDisksDataPart setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public CreateReplicationJobRequestDisksDataPart setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

    }

    public static class CreateReplicationJobRequestDisksData extends TeaModel {
        /**
         * <p>The ID of the data cloud disk.</p>
         * 
         * <strong>example:</strong>
         * <p>d-2ze8hyowhdgd6ou2m5z6</p>
         */
        @NameInMap("DiskId")
        public String diskId;

        /**
         * <p>Specifies whether to use LVM for the data cloud disk. Valid values:</p>
         * <ul>
         * <li><p>true: uses LVM.</p>
         * </li>
         * <li><p>false: does not use LVM.</p>
         * </li>
         * </ul>
         */
        @NameInMap("LVM")
        public Boolean LVM;

        /**
         * <p>The partition information of the data cloud disk.</p>
         */
        @NameInMap("Part")
        public java.util.List<CreateReplicationJobRequestDisksDataPart> part;

        /**
         * <p>The size of the data cloud disk on the migration source. Unit: GiB.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("Size")
        public Integer size;

        public static CreateReplicationJobRequestDisksData build(java.util.Map<String, ?> map) throws Exception {
            CreateReplicationJobRequestDisksData self = new CreateReplicationJobRequestDisksData();
            return TeaModel.build(map, self);
        }

        public CreateReplicationJobRequestDisksData setDiskId(String diskId) {
            this.diskId = diskId;
            return this;
        }
        public String getDiskId() {
            return this.diskId;
        }

        public CreateReplicationJobRequestDisksData setLVM(Boolean LVM) {
            this.LVM = LVM;
            return this;
        }
        public Boolean getLVM() {
            return this.LVM;
        }

        public CreateReplicationJobRequestDisksData setPart(java.util.List<CreateReplicationJobRequestDisksDataPart> part) {
            this.part = part;
            return this;
        }
        public java.util.List<CreateReplicationJobRequestDisksDataPart> getPart() {
            return this.part;
        }

        public CreateReplicationJobRequestDisksData setSize(Integer size) {
            this.size = size;
            return this;
        }
        public Integer getSize() {
            return this.size;
        }

    }

    public static class CreateReplicationJobRequestDisksSystemPart extends TeaModel {
        /**
         * <p>Specifies whether to enable block replication for the system cloud disk partition.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Block")
        public Boolean block;

        /**
         * <p>The path of the system cloud disk partition.</p>
         * 
         * <strong>example:</strong>
         * <p>/boot</p>
         */
        @NameInMap("Path")
        public String path;

        /**
         * <p>The size of the system cloud disk partition. Unit: bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>254803968</p>
         */
        @NameInMap("SizeBytes")
        public Long sizeBytes;

        public static CreateReplicationJobRequestDisksSystemPart build(java.util.Map<String, ?> map) throws Exception {
            CreateReplicationJobRequestDisksSystemPart self = new CreateReplicationJobRequestDisksSystemPart();
            return TeaModel.build(map, self);
        }

        public CreateReplicationJobRequestDisksSystemPart setBlock(Boolean block) {
            this.block = block;
            return this;
        }
        public Boolean getBlock() {
            return this.block;
        }

        public CreateReplicationJobRequestDisksSystemPart setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public CreateReplicationJobRequestDisksSystemPart setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

    }

    public static class CreateReplicationJobRequestDisksSystem extends TeaModel {
        /**
         * <p>Specifies whether to use Logical Volume Manager (LVM). Valid values:</p>
         * <ul>
         * <li><p>true: uses LVM.</p>
         * </li>
         * <li><p>false: does not use LVM.</p>
         * </li>
         * </ul>
         * <p>LVM is not supported in the following scenarios:</p>
         * <ul>
         * <li>The migration source runs a Windows operating system.</li>
         * <li>The system cloud disk does not have a boot partition.</li>
         * </ul>
         * <p>If LVM is enabled, this feature does not take effect in the following scenarios:</p>
         * <ul>
         * <li><p>The migration source does not support lvm2 or the lvm2 package is not installed.</p>
         * </li>
         * <li><p>The migration source runs a Debian operating system with a kernel version of 3.x or earlier, and a disk mounted with the XFS file system.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("LVM")
        public Boolean LVM;

        /**
         * <p>The partition information of the system cloud disk.</p>
         */
        @NameInMap("Part")
        public java.util.List<CreateReplicationJobRequestDisksSystemPart> part;

        /**
         * <p>The size of the system cloud disk on the migration source. Unit: GiB. Valid values: 20 to 32768.</p>
         * <blockquote>
         * <p>The value of this parameter must be greater than the actual used space of the system cloud disk on the source server. For example, if the size of the source system cloud disk is 500 GiB and the actual used space is 100 GiB, the value of this parameter must be greater than 100 GiB.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Size")
        public Integer size;

        public static CreateReplicationJobRequestDisksSystem build(java.util.Map<String, ?> map) throws Exception {
            CreateReplicationJobRequestDisksSystem self = new CreateReplicationJobRequestDisksSystem();
            return TeaModel.build(map, self);
        }

        public CreateReplicationJobRequestDisksSystem setLVM(Boolean LVM) {
            this.LVM = LVM;
            return this;
        }
        public Boolean getLVM() {
            return this.LVM;
        }

        public CreateReplicationJobRequestDisksSystem setPart(java.util.List<CreateReplicationJobRequestDisksSystemPart> part) {
            this.part = part;
            return this;
        }
        public java.util.List<CreateReplicationJobRequestDisksSystemPart> getPart() {
            return this.part;
        }

        public CreateReplicationJobRequestDisksSystem setSize(Integer size) {
            this.size = size;
            return this;
        }
        public Integer getSize() {
            return this.size;
        }

    }

    public static class CreateReplicationJobRequestDisks extends TeaModel {
        /**
         * <p>The partition information of the data cloud disk.</p>
         */
        @NameInMap("Data")
        public java.util.List<CreateReplicationJobRequestDisksData> data;

        /**
         * <p>The system cloud disk information.</p>
         */
        @NameInMap("System")
        public CreateReplicationJobRequestDisksSystem system;

        public static CreateReplicationJobRequestDisks build(java.util.Map<String, ?> map) throws Exception {
            CreateReplicationJobRequestDisks self = new CreateReplicationJobRequestDisks();
            return TeaModel.build(map, self);
        }

        public CreateReplicationJobRequestDisks setData(java.util.List<CreateReplicationJobRequestDisksData> data) {
            this.data = data;
            return this;
        }
        public java.util.List<CreateReplicationJobRequestDisksData> getData() {
            return this.data;
        }

        public CreateReplicationJobRequestDisks setSystem(CreateReplicationJobRequestDisksSystem system) {
            this.system = system;
            return this;
        }
        public CreateReplicationJobRequestDisksSystem getSystem() {
            return this.system;
        }

    }

    public static class CreateReplicationJobRequestSystemDiskPart extends TeaModel {
        /**
         * <p>Specifies whether to enable block replication for system cloud disk partition N. Valid values:</p>
         * <ul>
         * <li>true</li>
         * <li>false</li>
         * </ul>
         * <p>Default value: true.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Block")
        public Boolean block;

        /**
         * <p>The device identifier of destination system cloud disk partition N. For the actual value of N, refer to the partition device identifier of the migration source.</p>
         * <blockquote>
         * <p>When SystemDiskPart.N.SizeBytes is not empty, this parameter cannot be empty.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0_1</p>
         */
        @NameInMap("Device")
        public String device;

        /**
         * <p>The size of system cloud disk partition N. Unit: bytes. Default value: the size of the source system cloud disk partition.</p>
         * <blockquote>
         * <ul>
         * <li>The size of a partition cannot exceed the size of the system cloud disk, and the sum of the sizes of all partitions on the system cloud disk cannot exceed the size of the system cloud disk.</li>
         * </ul>
         * </blockquote>
         * <ul>
         * <li>When SystemDiskPart.N.Device is not empty, this parameter cannot be empty.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>254803968</p>
         */
        @NameInMap("SizeBytes")
        public Long sizeBytes;

        public static CreateReplicationJobRequestSystemDiskPart build(java.util.Map<String, ?> map) throws Exception {
            CreateReplicationJobRequestSystemDiskPart self = new CreateReplicationJobRequestSystemDiskPart();
            return TeaModel.build(map, self);
        }

        public CreateReplicationJobRequestSystemDiskPart setBlock(Boolean block) {
            this.block = block;
            return this;
        }
        public Boolean getBlock() {
            return this.block;
        }

        public CreateReplicationJobRequestSystemDiskPart setDevice(String device) {
            this.device = device;
            return this;
        }
        public String getDevice() {
            return this.device;
        }

        public CreateReplicationJobRequestSystemDiskPart setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

    }

    public static class CreateReplicationJobRequestTag extends TeaModel {
        /**
         * <p>The tag key of the migration task. Valid values of N: 1 to 20.</p>
         * <p>Once specified, this value cannot be an empty string. It can be up to 128 characters in length and cannot start with <code>aliyun</code>, <code>acs:</code>, <code>http://</code>, or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>TestKey</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value of the migration task. Valid values of N: 1 to 20.</p>
         * <p>Once specified, this value can be an empty string. It can be up to 128 characters in length and cannot start with <code>aliyun</code>, <code>acs:</code>, <code>http://</code>, or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>TestValue</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateReplicationJobRequestTag build(java.util.Map<String, ?> map) throws Exception {
            CreateReplicationJobRequestTag self = new CreateReplicationJobRequestTag();
            return TeaModel.build(map, self);
        }

        public CreateReplicationJobRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateReplicationJobRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
