// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eflo_controller20221215.models;

import com.aliyun.tea.*;

public class CreateNodeGroupRequest extends TeaModel {
    /**
     * <p>The cluster ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>i118191731740041623425</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The node ID.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("NodeGroup")
    public CreateNodeGroupRequestNodeGroup nodeGroup;

    /**
     * <p>The node information.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;NodeUnitId&quot;:&quot;3c2999a8-2b95-4409-93c5-ad3985fc5c9f&quot;,&quot;ResourceGroupId&quot;:&quot;&quot;,&quot;MaxNodes&quot;:0,&quot;NodeUnitName&quot;:&quot;asi_cn-serverless-sale_e01-lingjun-psale&quot;}</p>
     */
    @NameInMap("NodeUnit")
    public java.util.Map<String, ?> nodeUnit;

    public static CreateNodeGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateNodeGroupRequest self = new CreateNodeGroupRequest();
        return TeaModel.build(map, self);
    }

    public CreateNodeGroupRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public CreateNodeGroupRequest setNodeGroup(CreateNodeGroupRequestNodeGroup nodeGroup) {
        this.nodeGroup = nodeGroup;
        return this;
    }
    public CreateNodeGroupRequestNodeGroup getNodeGroup() {
        return this.nodeGroup;
    }

    public CreateNodeGroupRequest setNodeUnit(java.util.Map<String, ?> nodeUnit) {
        this.nodeUnit = nodeUnit;
        return this;
    }
    public java.util.Map<String, ?> getNodeUnit() {
        return this.nodeUnit;
    }

    public static class CreateNodeGroupRequestNodeGroupNetworkInterface extends TeaModel {
        /**
         * <p>The traffic mode of the network interface. Valid values:</p>
         * <ul>
         * <li>Standard: Uses the TCP traffic mode. This is the default value.</li>
         * <li>HighPerformance: Enables the Elastic RDMA Interface (ERI) and uses the RDMA traffic mode.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Standard</p>
         */
        @NameInMap("NetworkInterfaceTrafficMode")
        public String networkInterfaceTrafficMode;

        /**
         * <p>The type of elastic network interfaces (ENIs). Valid value:</p>
         * <ul>
         * <li>Primary: Primary network interface controller (NIC).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Primary</p>
         */
        @NameInMap("NetworkInterfaceType")
        public String networkInterfaceType;

        /**
         * <p>The number of queue pairs for the RDMA network interface. If you want to attach multiple RDMA network interfaces to the instance, we recommend that you manually specify the QueuePairNumber for each network interface based on the maximum QueuePairNumber supported by the instance type and the planned number of network interfaces. Ensure that the total number of queue pairs for all network interfaces does not exceed the maximum value allowed for the instance type. You can call DescribeNodeType to view the upper limit of the instance type. Note: This parameter takes effect only when NetworkInterfaceTrafficMode is set to HighPerformance. If you do not specify this parameter, the primary network interface occupies the maximum number of queue pairs allowed for the instance type, which is 120.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("QueuePairNumber")
        public Integer queuePairNumber;

        public static CreateNodeGroupRequestNodeGroupNetworkInterface build(java.util.Map<String, ?> map) throws Exception {
            CreateNodeGroupRequestNodeGroupNetworkInterface self = new CreateNodeGroupRequestNodeGroupNetworkInterface();
            return TeaModel.build(map, self);
        }

        public CreateNodeGroupRequestNodeGroupNetworkInterface setNetworkInterfaceTrafficMode(String networkInterfaceTrafficMode) {
            this.networkInterfaceTrafficMode = networkInterfaceTrafficMode;
            return this;
        }
        public String getNetworkInterfaceTrafficMode() {
            return this.networkInterfaceTrafficMode;
        }

        public CreateNodeGroupRequestNodeGroupNetworkInterface setNetworkInterfaceType(String networkInterfaceType) {
            this.networkInterfaceType = networkInterfaceType;
            return this;
        }
        public String getNetworkInterfaceType() {
            return this.networkInterfaceType;
        }

        public CreateNodeGroupRequestNodeGroupNetworkInterface setQueuePairNumber(Integer queuePairNumber) {
            this.queuePairNumber = queuePairNumber;
            return this;
        }
        public Integer getQueuePairNumber() {
            return this.queuePairNumber;
        }

    }

    public static class CreateNodeGroupRequestNodeGroupNetworkOptions extends TeaModel {
        /**
         * <p>The jumbo frame setting at the node group level. If the machine type supports jumbo frames, you can choose to enable or disable them. Nodes are scaled out based on the group-level jumbo frame setting. If this setting is not configured for the group, the cluster-level jumbo frame configuration is used for scale-out. If the machine type does not support jumbo frames, explicitly passing true or false is rejected, and a 400 InvalidParameter error is returned. You can call ListMachineNetworkInfo to check whether the machine type supports jumbo frames.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EnableJumboFrame")
        public Boolean enableJumboFrame;

        public static CreateNodeGroupRequestNodeGroupNetworkOptions build(java.util.Map<String, ?> map) throws Exception {
            CreateNodeGroupRequestNodeGroupNetworkOptions self = new CreateNodeGroupRequestNodeGroupNetworkOptions();
            return TeaModel.build(map, self);
        }

        public CreateNodeGroupRequestNodeGroupNetworkOptions setEnableJumboFrame(Boolean enableJumboFrame) {
            this.enableJumboFrame = enableJumboFrame;
            return this;
        }
        public Boolean getEnableJumboFrame() {
            return this.enableJumboFrame;
        }

    }

    public static class CreateNodeGroupRequestNodeGroupSystemDisk extends TeaModel {
        /**
         * <p>The cloud disk type. Valid values:</p>
         * <ul>
         * <li>cloud_essd: ESSD (which provides higher performance than standard SSD).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>clou_essd</p>
         */
        @NameInMap("Category")
        public String category;

        /**
         * <p>Specifies whether to encrypt the system cloud disk. Valid values:</p>
         * <ul>
         * <li>true: Encrypts the cloud disk.</li>
         * <li>false: Does not encrypt the cloud disk.</li>
         * </ul>
         * <p>Default value: false.</p>
         * <blockquote>
         * <p>Notice: When you create a cloud disk from an encrypted snapshot that is shared with you, you must set the Encrypted request parameter to true to ensure that the created cloud disk is encrypted by using your own key.</notice></p>
         * </blockquote>
         * <blockquote>
         * <p>System cloud disk encryption during instance creation is not supported in Hong Kong (China) Zone D and Singapore Zone A (when the zone is active).</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Encrypted")
        public Boolean encrypted;

        /**
         * <p>The KMS key ID for the system cloud disk.</p>
         * <p>If the Encrypted Settings are set to true but you do not specify KMSKeyId, the default key is used for encryption, and the KMSKeyId value is returned after the instance is created.</p>
         * <ul>
         * <li>If the cloud disk is created from an unshared encrypted snapshot, the encryption key used for the snapshot is used by default.</li>
         * <li>If the cloud disk is created from a shared encrypted snapshot, the service key is used by default.</li>
         * <li>If the cloud disk is created in a region where account-level default encryption for Elastic Block Storage (EBS) is enabled, the specified account-level key is used by default.</li>
         * <li>In other cases, the service key is used by default.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2ae0a815-a877-4bce-b5ec-4becb8ab4d89</p>
         */
        @NameInMap("KMSKeyId")
        public String KMSKeyId;

        /**
         * <p>The performance level Settings of the ESSD (which provides higher performance than standard SSD) used as the system cloud disk. Valid values:</p>
         * <ul>
         * <li>PL0: A single disk can deliver up to 10,000 random read/write IOPS.</li>
         * <li>PL1: A single disk can deliver up to 50,000 random read/write IOPS.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PL1</p>
         */
        @NameInMap("PerformanceLevel")
        public String performanceLevel;

        /**
         * <p>The size of the cloud disk. Unit: GB.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("Size")
        public Integer size;

        public static CreateNodeGroupRequestNodeGroupSystemDisk build(java.util.Map<String, ?> map) throws Exception {
            CreateNodeGroupRequestNodeGroupSystemDisk self = new CreateNodeGroupRequestNodeGroupSystemDisk();
            return TeaModel.build(map, self);
        }

        public CreateNodeGroupRequestNodeGroupSystemDisk setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public CreateNodeGroupRequestNodeGroupSystemDisk setEncrypted(Boolean encrypted) {
            this.encrypted = encrypted;
            return this;
        }
        public Boolean getEncrypted() {
            return this.encrypted;
        }

        public CreateNodeGroupRequestNodeGroupSystemDisk setKMSKeyId(String KMSKeyId) {
            this.KMSKeyId = KMSKeyId;
            return this;
        }
        public String getKMSKeyId() {
            return this.KMSKeyId;
        }

        public CreateNodeGroupRequestNodeGroupSystemDisk setPerformanceLevel(String performanceLevel) {
            this.performanceLevel = performanceLevel;
            return this;
        }
        public String getPerformanceLevel() {
            return this.performanceLevel;
        }

        public CreateNodeGroupRequestNodeGroupSystemDisk setSize(Integer size) {
            this.size = size;
            return this;
        }
        public Integer getSize() {
            return this.size;
        }

    }

    public static class CreateNodeGroupRequestNodeGroup extends TeaModel {
        /**
         * <p>The zone.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-wulanchabu-b</p>
         */
        @NameInMap("Az")
        public String az;

        /**
         * <p>Specifies whether file system mounting is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("FileSystemMountEnabled")
        public Boolean fileSystemMountEnabled;

        /**
         * <p>The image ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>i191887641687336652616</p>
         */
        @NameInMap("ImageId")
        public String imageId;

        /**
         * <p>The name of the key pair. This parameter is optional. You can also set this parameter by calling UpdateNodeAttribute after the scale-out is complete. You must specify at least one of LoginPassword and KeyPairName. If neither is specified, the API returns InvalidParameter.</p>
         * 
         * <strong>example:</strong>
         * <p>test-keypair</p>
         */
        @NameInMap("KeyPairName")
        public String keyPairName;

        /**
         * <p>The logon password. This parameter is optional. You can also set this parameter by calling UpdateNodeAttribute after the scale-out is complete. You must specify at least one of LoginPassword and KeyPairName. If neither is specified, the API returns InvalidParameter.</p>
         * 
         * <strong>example:</strong>
         * <p>test-LoginPassword</p>
         */
        @NameInMap("LoginPassword")
        public String loginPassword;

        /**
         * <p>The machine type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>mock-machine-type3</p>
         */
        @NameInMap("MachineType")
        public String machineType;

        /**
         * <p>The network interface parameters.</p>
         */
        @NameInMap("NetworkInterface")
        public java.util.List<CreateNodeGroupRequestNodeGroupNetworkInterface> networkInterface;

        /**
         * <p>The network attribute settings.</p>
         */
        @NameInMap("NetworkOptions")
        public CreateNodeGroupRequestNodeGroupNetworkOptions networkOptions;

        /**
         * <p>The description of the node group.</p>
         * 
         * <strong>example:</strong>
         * <p>Node group description</p>
         */
        @NameInMap("NodeGroupDescription")
        public String nodeGroupDescription;

        /**
         * <p>The name of the node group.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>PAI-LINGJUN</p>
         */
        @NameInMap("NodeGroupName")
        public String nodeGroupName;

        /**
         * <p>The name of the Resource Access Management (RAM) role for the node. You can call the ListRoles API operation to query the RAM roles that you have created. The trusted entity of the role must be Lingjun AI Computing Service.
         * Note: You cannot clear an existing role.</p>
         * 
         * <strong>example:</strong>
         * <p>xianwen-test-ram-role</p>
         */
        @NameInMap("RamRoleName")
        public String ramRoleName;

        /**
         * <p>The system cloud disk configuration details.</p>
         */
        @NameInMap("SystemDisk")
        public CreateNodeGroupRequestNodeGroupSystemDisk systemDisk;

        /**
         * <p>The custom executable shell script. The script must be Base64-encoded. The maximum size of the raw data is 16 KB.</p>
         * 
         * <strong>example:</strong>
         * <p>ZWNobyBoZWxsbyBlY3Mh</p>
         */
        @NameInMap("UserData")
        public String userData;

        /**
         * <p>Specifies whether to enable GPU virtualization.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("VirtualGpuEnabled")
        public Boolean virtualGpuEnabled;

        public static CreateNodeGroupRequestNodeGroup build(java.util.Map<String, ?> map) throws Exception {
            CreateNodeGroupRequestNodeGroup self = new CreateNodeGroupRequestNodeGroup();
            return TeaModel.build(map, self);
        }

        public CreateNodeGroupRequestNodeGroup setAz(String az) {
            this.az = az;
            return this;
        }
        public String getAz() {
            return this.az;
        }

        public CreateNodeGroupRequestNodeGroup setFileSystemMountEnabled(Boolean fileSystemMountEnabled) {
            this.fileSystemMountEnabled = fileSystemMountEnabled;
            return this;
        }
        public Boolean getFileSystemMountEnabled() {
            return this.fileSystemMountEnabled;
        }

        public CreateNodeGroupRequestNodeGroup setImageId(String imageId) {
            this.imageId = imageId;
            return this;
        }
        public String getImageId() {
            return this.imageId;
        }

        public CreateNodeGroupRequestNodeGroup setKeyPairName(String keyPairName) {
            this.keyPairName = keyPairName;
            return this;
        }
        public String getKeyPairName() {
            return this.keyPairName;
        }

        public CreateNodeGroupRequestNodeGroup setLoginPassword(String loginPassword) {
            this.loginPassword = loginPassword;
            return this;
        }
        public String getLoginPassword() {
            return this.loginPassword;
        }

        public CreateNodeGroupRequestNodeGroup setMachineType(String machineType) {
            this.machineType = machineType;
            return this;
        }
        public String getMachineType() {
            return this.machineType;
        }

        public CreateNodeGroupRequestNodeGroup setNetworkInterface(java.util.List<CreateNodeGroupRequestNodeGroupNetworkInterface> networkInterface) {
            this.networkInterface = networkInterface;
            return this;
        }
        public java.util.List<CreateNodeGroupRequestNodeGroupNetworkInterface> getNetworkInterface() {
            return this.networkInterface;
        }

        public CreateNodeGroupRequestNodeGroup setNetworkOptions(CreateNodeGroupRequestNodeGroupNetworkOptions networkOptions) {
            this.networkOptions = networkOptions;
            return this;
        }
        public CreateNodeGroupRequestNodeGroupNetworkOptions getNetworkOptions() {
            return this.networkOptions;
        }

        public CreateNodeGroupRequestNodeGroup setNodeGroupDescription(String nodeGroupDescription) {
            this.nodeGroupDescription = nodeGroupDescription;
            return this;
        }
        public String getNodeGroupDescription() {
            return this.nodeGroupDescription;
        }

        public CreateNodeGroupRequestNodeGroup setNodeGroupName(String nodeGroupName) {
            this.nodeGroupName = nodeGroupName;
            return this;
        }
        public String getNodeGroupName() {
            return this.nodeGroupName;
        }

        public CreateNodeGroupRequestNodeGroup setRamRoleName(String ramRoleName) {
            this.ramRoleName = ramRoleName;
            return this;
        }
        public String getRamRoleName() {
            return this.ramRoleName;
        }

        public CreateNodeGroupRequestNodeGroup setSystemDisk(CreateNodeGroupRequestNodeGroupSystemDisk systemDisk) {
            this.systemDisk = systemDisk;
            return this;
        }
        public CreateNodeGroupRequestNodeGroupSystemDisk getSystemDisk() {
            return this.systemDisk;
        }

        public CreateNodeGroupRequestNodeGroup setUserData(String userData) {
            this.userData = userData;
            return this;
        }
        public String getUserData() {
            return this.userData;
        }

        public CreateNodeGroupRequestNodeGroup setVirtualGpuEnabled(Boolean virtualGpuEnabled) {
            this.virtualGpuEnabled = virtualGpuEnabled;
            return this;
        }
        public Boolean getVirtualGpuEnabled() {
            return this.virtualGpuEnabled;
        }

    }

}
