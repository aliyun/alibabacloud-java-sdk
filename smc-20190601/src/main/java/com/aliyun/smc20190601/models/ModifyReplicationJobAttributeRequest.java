// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.smc20190601.models;

import com.aliyun.tea.*;

public class ModifyReplicationJobAttributeRequest extends TeaModel {
    /**
     * <p>The Docker namespace. For more information about Docker container images, see <a href="https://help.aliyun.com/document_detail/60744.html">Container Registry</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>testNamespace</p>
     */
    @NameInMap("ContainerNamespace")
    public String containerNamespace;

    /**
     * <p>The Docker image repository. For more information about Docker container images, see <a href="https://help.aliyun.com/document_detail/60744.html">Container Registry</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>testRepository</p>
     */
    @NameInMap("ContainerRepository")
    public String containerRepository;

    /**
     * <p>The Docker image tag. For more information about Docker container images, see <a href="https://help.aliyun.com/document_detail/60744.html">Container Registry</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>CentOS:v1</p>
     */
    @NameInMap("ContainerTag")
    public String containerTag;

    /**
     * <p>The list of data cloud disks.</p>
     */
    @NameInMap("DataDisk")
    public java.util.List<ModifyReplicationJobAttributeRequestDataDisk> dataDisk;

    /**
     * <p>The description of the migration task. The description must be 2 to 128 characters in length and start with a letter or a Chinese character. It cannot start with <code>http://</code> or <code>https://</code>. It can contain digits, colons (:), underscores (_), and hyphens (-).</p>
     * 
     * <strong>example:</strong>
     * <p>This_is_my_migration_task</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The interval at which the incremental migration task runs. Unit: hours. Valid values: 1 to 168.</p>
     * <p>This parameter is required when the <code>RunOnce</code> parameter is set to false.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("Frequency")
    public Integer frequency;

    /**
     * <p>The name of the destination image delivered by the migration task. The name of the destination image must meet the following requirements:</p>
     * <ul>
     * <li>The image name must be unique within the same Alibaba Cloud region.</li>
     * <li>It must be 2 to 128 characters in length, must start with a letter or a Chinese character, and cannot start with <code>http://</code> or <code>https://</code>. It can contain digits, half-width colons (:), underscores (_), and hyphens (-).</li>
     * </ul>
     * <blockquote>
     * <p>If an image with the same name already exists in the current region when the migration task is running, the system automatically appends the migration task ID (JobId) to the image name as a suffix, such as ImageName-JobId.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>testAliCloudImageName</p>
     */
    @NameInMap("ImageName")
    public String imageName;

    /**
     * <p>The target instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>i-bp1f1dvfto1sigz5****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The name of the RAM role for the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>SMCAdmin</p>
     */
    @NameInMap("InstanceRamRole")
    public String instanceRamRole;

    /**
     * <p>The instance type of the intermediate instance.</p>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/25620.html">DescribeInstanceTypes</a> operation to query the instance types provided by Elastic Compute Service (ECS) servers.</p>
     * <ul>
     * <li>If you specify this parameter, the system uses this instance type to create the intermediate instance. If the inventory of this instance type is insufficient, the migration task fails to be created.</li>
     * <li>If you do not specify this parameter, the system by default selects an instance type in a specific order to create the intermediate instance. For more information, see <a href="https://help.aliyun.com/document_detail/121707.html">SMC FAQ: What are the instance types of intermediate instances?</a>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ecs.c5.large</p>
     */
    @NameInMap("InstanceType")
    public String instanceType;

    /**
     * <p>The ID of the migration task.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>j-bp19vlwm0tyigbmj****</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>The LaunchParameters parameter takes effect only when TargetType is set to NewInstance.</p>
     * 
     * <strong>example:</strong>
     * <p>{     &quot;regionId&quot;: &quot;cn-hangzhou&quot;,     &quot;zoneId&quot;: &quot;cn-hangzhou-i&quot;,     &quot;instanceType&quot;: &quot;ecs.c5.large&quot;,     &quot;diskCategory&quot;: &quot;cloud_essd&quot;,     &quot;diskPerformanceLevel&quot;: &quot;PL0&quot;,     &quot;diskEncrypted&quot;: true,     &quot;vpcId&quot;: &quot;vpc-xxx&quot;,     &quot;vSwitchId&quot;: &quot;vsw-xxx&quot;,     &quot;securityGroupId&quot;: &quot;sg-xxx&quot;,     &quot;internetMaxBandwidthOut&quot;: 10,     &quot;ipStrategy&quot;:&quot;auto&quot;,     &quot;autoStart&quot;: true }</p>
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
     * <p>Latest</p>
     */
    @NameInMap("LaunchTemplateVersion")
    public String launchTemplateVersion;

    /**
     * <p>The maximum number of images retained by default for the incremental migration task. Valid values: 1 to 10.</p>
     * <p>This parameter is required when the <code>RunOnce</code> parameter is set to false.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("MaxNumberOfImageToKeep")
    public Integer maxNumberOfImageToKeep;

    /**
     * <p>The name of the migration task. The name must meet the following requirements:</p>
     * <ul>
     * <li>The task name must be unique.</li>
     * <li>The name must be 2 to 128 characters in length. It must start with a letter or a Chinese character and cannot start with <code>http://</code> or <code>https://</code>. It can contain digits, colons (:), underscores (_), and hyphens (-).</li>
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
     * <li>0: Internet transmission mode. This mode requires that your source server can access the Internet. Migration data is transmitted over the Internet.</li>
     * <li>2: Internal network transmission mode. If you select this mode, you must specify the VSwitchId parameter. The VpcId parameter is optional because the service can query it internally through an API operation.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("NetMode")
    public Integer netMode;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The parameter information of the replication driver. The parameter information is a JSON-formatted key-value pair with fixed keys. Maximum length: 2,048 characters.</p>
     * <p>A replication driver is a tool used to replicate data from the source server to the intermediate instance. Different replication drivers may support different parameters. The SMT replication driver currently supports the following parameters:</p>
     * <ul>
     * <li>bandwidth_limit: the bandwidth limit for transmission speed.</li>
     * <li>compress_level: the compression ratio for transmission.</li>
     * <li>checksum: specifies whether to enable checksum verification.</li>
     * </ul>
     * <p>For the values of the replication driver, see the <code>SourceServers.ReplicationDriver</code> response parameter in <a href="https://help.aliyun.com/document_detail/2402126.html">DescribeSourceServers</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;bandwidth_limit&quot;:0,&quot;compress_level&quot;:1,&quot;checksum&quot;:true}</p>
     */
    @NameInMap("ReplicationParameters")
    public String replicationParameters;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    /**
     * <p>The scheduled start time of the migration task. SMC automatically starts the migration task at the specified time.</p>
     * <p>The time must follow the ISO 8601 standard and use UTC. The format is YYYY-MM-DDThh:mm:ssZ. For example, 2018-01-01T12:00:00Z indicates 20:00:00 on January 1, 2018 (UTC+8).</p>
     * <blockquote>
     * <p>If the start time is left empty, SMC does not automatically start the migration task. You must call the <a href="https://help.aliyun.com/document_detail/121823.html">StartReplicationJob</a> operation to start the task.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>2019-06-04T13:35:00Z</p>
     */
    @NameInMap("ScheduledStartTime")
    public String scheduledStartTime;

    /**
     * <p>The partition list of the system cloud disk.</p>
     */
    @NameInMap("SystemDiskPart")
    public java.util.List<ModifyReplicationJobAttributeRequestSystemDiskPart> systemDiskPart;

    /**
     * <p>The size of the system cloud disk on the target ECS instance. Unit: GiB. Valid values: 20 to 500.</p>
     * <blockquote>
     * <p>The value of this parameter must be greater than the actual used space of the system cloud disk on the source server. For example, if the source system cloud disk is 500 GiB in size and 100 GiB is actually used, the value of this parameter must be greater than 100 GiB.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("SystemDiskSize")
    public Integer systemDiskSize;

    /**
     * <p>The target type for migration delivery. This parameter can only be modified before the migration task is started. Valid values:</p>
     * <ul>
     * <li>Image: After the migration succeeds, Server Migration Center (SMC) generates an Alibaba Cloud image for your source server. You can use this image to create an ECS instance to complete the migration to Alibaba Cloud.</li>
     * <li>ContainerImage: After the migration succeeds, SMC generates a container image for your source server. You can use this image in Container Registry.</li>
     * <li>TargetInstance: After the migration succeeds, SMC migrates your migration source directly to the target instance. When you set this parameter to TargetInstance, you must also specify the <code>InstanceId</code> parameter.</li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>The value of this parameter is not case-sensitive.</li>
     * </ul>
     * </blockquote>
     * <ul>
     * <li>Windows and ARM-based operating systems do not support migration to container images.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Image</p>
     */
    @NameInMap("TargetType")
    public String targetType;

    /**
     * <p>The ID of the vSwitch in the specified VPC.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1ddbrxdlrcbim46****</p>
     */
    @NameInMap("VSwitchId")
    public String vSwitchId;

    /**
     * <p>The expiration time of the migration task. Valid values: 7 days to 90 days after the migration task is created.</p>
     * <ul>
     * <li>The expiration time can only be modified when the migration task is in the Ready, Running, Stopped, InError, or Waiting state.</li>
     * <li>The expiration time must follow the ISO 8601 standard and use UTC. The format is <code>YYYY-MM-DDThh:mm:ssZ</code>. For example, 2018-01-01T12:00:00Z indicates 20:00:00 on January 1, 2018 (UTC+8).</li>
     * <li>If the expiration time is left empty, the task is valid indefinitely.</li>
     * <li>After the task expires, it is marked as expired and retained for 7 days. The system automatically cleans it up after 7 days.</li>
     * </ul>
     * <p>Default value: 30 days after the migration task is created, which means the default validity period of the migration task is 30 days after creation.</p>
     * 
     * <strong>example:</strong>
     * <p>2019-06-04T13:35:00Z</p>
     */
    @NameInMap("ValidTime")
    public String validTime;

    /**
     * <p>The ID of the VPC that is configured with Express Connect or a VPN gateway.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-bp1vwnn14rqpyiczj****</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    public static ModifyReplicationJobAttributeRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyReplicationJobAttributeRequest self = new ModifyReplicationJobAttributeRequest();
        return TeaModel.build(map, self);
    }

    public ModifyReplicationJobAttributeRequest setContainerNamespace(String containerNamespace) {
        this.containerNamespace = containerNamespace;
        return this;
    }
    public String getContainerNamespace() {
        return this.containerNamespace;
    }

    public ModifyReplicationJobAttributeRequest setContainerRepository(String containerRepository) {
        this.containerRepository = containerRepository;
        return this;
    }
    public String getContainerRepository() {
        return this.containerRepository;
    }

    public ModifyReplicationJobAttributeRequest setContainerTag(String containerTag) {
        this.containerTag = containerTag;
        return this;
    }
    public String getContainerTag() {
        return this.containerTag;
    }

    public ModifyReplicationJobAttributeRequest setDataDisk(java.util.List<ModifyReplicationJobAttributeRequestDataDisk> dataDisk) {
        this.dataDisk = dataDisk;
        return this;
    }
    public java.util.List<ModifyReplicationJobAttributeRequestDataDisk> getDataDisk() {
        return this.dataDisk;
    }

    public ModifyReplicationJobAttributeRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public ModifyReplicationJobAttributeRequest setFrequency(Integer frequency) {
        this.frequency = frequency;
        return this;
    }
    public Integer getFrequency() {
        return this.frequency;
    }

    public ModifyReplicationJobAttributeRequest setImageName(String imageName) {
        this.imageName = imageName;
        return this;
    }
    public String getImageName() {
        return this.imageName;
    }

    public ModifyReplicationJobAttributeRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ModifyReplicationJobAttributeRequest setInstanceRamRole(String instanceRamRole) {
        this.instanceRamRole = instanceRamRole;
        return this;
    }
    public String getInstanceRamRole() {
        return this.instanceRamRole;
    }

    public ModifyReplicationJobAttributeRequest setInstanceType(String instanceType) {
        this.instanceType = instanceType;
        return this;
    }
    public String getInstanceType() {
        return this.instanceType;
    }

    public ModifyReplicationJobAttributeRequest setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public ModifyReplicationJobAttributeRequest setLaunchParameters(String launchParameters) {
        this.launchParameters = launchParameters;
        return this;
    }
    public String getLaunchParameters() {
        return this.launchParameters;
    }

    public ModifyReplicationJobAttributeRequest setLaunchTemplateId(String launchTemplateId) {
        this.launchTemplateId = launchTemplateId;
        return this;
    }
    public String getLaunchTemplateId() {
        return this.launchTemplateId;
    }

    public ModifyReplicationJobAttributeRequest setLaunchTemplateVersion(String launchTemplateVersion) {
        this.launchTemplateVersion = launchTemplateVersion;
        return this;
    }
    public String getLaunchTemplateVersion() {
        return this.launchTemplateVersion;
    }

    public ModifyReplicationJobAttributeRequest setMaxNumberOfImageToKeep(Integer maxNumberOfImageToKeep) {
        this.maxNumberOfImageToKeep = maxNumberOfImageToKeep;
        return this;
    }
    public Integer getMaxNumberOfImageToKeep() {
        return this.maxNumberOfImageToKeep;
    }

    public ModifyReplicationJobAttributeRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ModifyReplicationJobAttributeRequest setNetMode(Integer netMode) {
        this.netMode = netMode;
        return this;
    }
    public Integer getNetMode() {
        return this.netMode;
    }

    public ModifyReplicationJobAttributeRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public ModifyReplicationJobAttributeRequest setReplicationParameters(String replicationParameters) {
        this.replicationParameters = replicationParameters;
        return this;
    }
    public String getReplicationParameters() {
        return this.replicationParameters;
    }

    public ModifyReplicationJobAttributeRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public ModifyReplicationJobAttributeRequest setScheduledStartTime(String scheduledStartTime) {
        this.scheduledStartTime = scheduledStartTime;
        return this;
    }
    public String getScheduledStartTime() {
        return this.scheduledStartTime;
    }

    public ModifyReplicationJobAttributeRequest setSystemDiskPart(java.util.List<ModifyReplicationJobAttributeRequestSystemDiskPart> systemDiskPart) {
        this.systemDiskPart = systemDiskPart;
        return this;
    }
    public java.util.List<ModifyReplicationJobAttributeRequestSystemDiskPart> getSystemDiskPart() {
        return this.systemDiskPart;
    }

    public ModifyReplicationJobAttributeRequest setSystemDiskSize(Integer systemDiskSize) {
        this.systemDiskSize = systemDiskSize;
        return this;
    }
    public Integer getSystemDiskSize() {
        return this.systemDiskSize;
    }

    public ModifyReplicationJobAttributeRequest setTargetType(String targetType) {
        this.targetType = targetType;
        return this;
    }
    public String getTargetType() {
        return this.targetType;
    }

    public ModifyReplicationJobAttributeRequest setVSwitchId(String vSwitchId) {
        this.vSwitchId = vSwitchId;
        return this;
    }
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    public ModifyReplicationJobAttributeRequest setValidTime(String validTime) {
        this.validTime = validTime;
        return this;
    }
    public String getValidTime() {
        return this.validTime;
    }

    public ModifyReplicationJobAttributeRequest setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

    public static class ModifyReplicationJobAttributeRequestDataDiskPart extends TeaModel {
        /**
         * <p>Specifies whether to enable block replication for partition N on target data cloud disk N. Valid values:</p>
         * <ul>
         * <li>true</li>
         * <li>false</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Block")
        public Boolean block;

        /**
         * <p>The device identifier of partition N on target data cloud disk N.</p>
         * <blockquote>
         * <p>For the actual value of N, refer to the partition device identifier of the migration source.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0_1</p>
         */
        @NameInMap("Device")
        public String device;

        /**
         * <p>The size of partition N on target data cloud disk N. Unit: bytes. Default value: the size of the corresponding partition on the source data cloud disk.</p>
         * <blockquote>
         * <p>The size of a partition cannot exceed the size of the data cloud disk, and the total size of all partitions on the same data cloud disk cannot exceed the size of the data cloud disk.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>254803968</p>
         */
        @NameInMap("SizeBytes")
        public Long sizeBytes;

        public static ModifyReplicationJobAttributeRequestDataDiskPart build(java.util.Map<String, ?> map) throws Exception {
            ModifyReplicationJobAttributeRequestDataDiskPart self = new ModifyReplicationJobAttributeRequestDataDiskPart();
            return TeaModel.build(map, self);
        }

        public ModifyReplicationJobAttributeRequestDataDiskPart setBlock(Boolean block) {
            this.block = block;
            return this;
        }
        public Boolean getBlock() {
            return this.block;
        }

        public ModifyReplicationJobAttributeRequestDataDiskPart setDevice(String device) {
            this.device = device;
            return this;
        }
        public String getDevice() {
            return this.device;
        }

        public ModifyReplicationJobAttributeRequestDataDiskPart setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

    }

    public static class ModifyReplicationJobAttributeRequestDataDisk extends TeaModel {
        /**
         * <p>The index of the data cloud disk on the target ECS instance. Valid values: 1 to 16.</p>
         * <p>The initial value is 1.</p>
         * <blockquote>
         * <p>You can only create target data cloud disks for data cloud disks that exist on the source server.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Index")
        public Integer index;

        /**
         * <p>The partition list.</p>
         */
        @NameInMap("Part")
        public java.util.List<ModifyReplicationJobAttributeRequestDataDiskPart> part;

        /**
         * <p>The size of the data cloud disk on the target ECS instance. Unit: GiB. Valid values: 20 to 32768.</p>
         * <blockquote>
         * <p>The value of this parameter must be greater than the actual used space of the data cloud disk on the source server. For example, if the source data cloud disk is 500 GiB in size and 100 GiB is actually used, the value of this parameter must be greater than 100 GiB.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Size")
        public Integer size;

        public static ModifyReplicationJobAttributeRequestDataDisk build(java.util.Map<String, ?> map) throws Exception {
            ModifyReplicationJobAttributeRequestDataDisk self = new ModifyReplicationJobAttributeRequestDataDisk();
            return TeaModel.build(map, self);
        }

        public ModifyReplicationJobAttributeRequestDataDisk setIndex(Integer index) {
            this.index = index;
            return this;
        }
        public Integer getIndex() {
            return this.index;
        }

        public ModifyReplicationJobAttributeRequestDataDisk setPart(java.util.List<ModifyReplicationJobAttributeRequestDataDiskPart> part) {
            this.part = part;
            return this;
        }
        public java.util.List<ModifyReplicationJobAttributeRequestDataDiskPart> getPart() {
            return this.part;
        }

        public ModifyReplicationJobAttributeRequestDataDisk setSize(Integer size) {
            this.size = size;
            return this;
        }
        public Integer getSize() {
            return this.size;
        }

    }

    public static class ModifyReplicationJobAttributeRequestSystemDiskPart extends TeaModel {
        /**
         * <p>Specifies whether to enable block replication for partition N on the target system cloud disk. Valid values:</p>
         * <ul>
         * <li>true</li>
         * <li>false</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Block")
        public Boolean block;

        /**
         * <p>The device identifier of partition N on the target system cloud disk.</p>
         * <blockquote>
         * <p>For the actual value of N, refer to the partition device identifier of the migration source.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0_1</p>
         */
        @NameInMap("Device")
        public String device;

        /**
         * <p>The size of partition N on the target system cloud disk. Unit: bytes. Default value: the size of the corresponding partition on the source system cloud disk.</p>
         * <blockquote>
         * <p>The size of a partition cannot exceed the size of the system cloud disk, and the total size of all partitions on the system cloud disk cannot exceed the size of the system cloud disk.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>254803968</p>
         */
        @NameInMap("SizeBytes")
        public Long sizeBytes;

        public static ModifyReplicationJobAttributeRequestSystemDiskPart build(java.util.Map<String, ?> map) throws Exception {
            ModifyReplicationJobAttributeRequestSystemDiskPart self = new ModifyReplicationJobAttributeRequestSystemDiskPart();
            return TeaModel.build(map, self);
        }

        public ModifyReplicationJobAttributeRequestSystemDiskPart setBlock(Boolean block) {
            this.block = block;
            return this;
        }
        public Boolean getBlock() {
            return this.block;
        }

        public ModifyReplicationJobAttributeRequestSystemDiskPart setDevice(String device) {
            this.device = device;
            return this;
        }
        public String getDevice() {
            return this.device;
        }

        public ModifyReplicationJobAttributeRequestSystemDiskPart setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

    }

}
