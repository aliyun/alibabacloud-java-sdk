// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eflo_controller20221215.models;

import com.aliyun.tea.*;

public class DescribeNodeResponseBody extends TeaModel {
    /**
     * <p>The cluster ID.</p>
     * 
     * <strong>example:</strong>
     * <p>i116913051662373010974</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The cluster name.</p>
     * 
     * <strong>example:</strong>
     * <p>Standard_Cluster</p>
     */
    @NameInMap("ClusterName")
    public String clusterName;

    /**
     * <p>The creation time. The time follows the ISO 8601 standard. The Z in the example indicates UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2022-09-30T03:35:53Z</p>
     */
    @NameInMap("CreateTime")
    public String createTime;

    /**
     * <p>The list of disk information.</p>
     */
    @NameInMap("Disks")
    public java.util.List<DescribeNodeResponseBodyDisks> disks;

    /**
     * <p>The expiration time. The time follows the ISO 8601 standard. The Z in the example indicates UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2022-06-23T16:00:00Z</p>
     */
    @NameInMap("ExpiredTime")
    public String expiredTime;

    /**
     * <p>Specifies whether file storage mounting is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("FileSystemMountEnabled")
    public Boolean fileSystemMountEnabled;

    /**
     * <p>The hostname.</p>
     * 
     * <strong>example:</strong>
     * <p>31d38530-241e-11ed-bc63-acde48001122</p>
     */
    @NameInMap("Hostname")
    public String hostname;

    /**
     * <p>The cluster number.</p>
     * 
     * <strong>example:</strong>
     * <p>A1</p>
     */
    @NameInMap("HpnZone")
    public String hpnZone;

    /**
     * <p>The hypernode ID.</p>
     * 
     * <strong>example:</strong>
     * <p>e01-cn-zvp2tgykr08</p>
     */
    @NameInMap("HyperNodeId")
    public String hyperNodeId;

    /**
     * <p>The image ID.</p>
     * 
     * <strong>example:</strong>
     * <p>i190297201634099844192</p>
     */
    @NameInMap("ImageId")
    public String imageId;

    /**
     * <p>The image name.</p>
     * 
     * <strong>example:</strong>
     * <p>Centos7.9_all_0811</p>
     */
    @NameInMap("ImageName")
    public String imageName;

    /**
     * <p>The machine type.</p>
     * 
     * <strong>example:</strong>
     * <p>efg1.nvga1</p>
     */
    @NameInMap("MachineType")
    public String machineType;

    /**
     * <p>The network property configuration.</p>
     */
    @NameInMap("NetworkOptions")
    public DescribeNodeResponseBodyNetworkOptions networkOptions;

    /**
     * <p>The network information.</p>
     */
    @NameInMap("Networks")
    public java.util.List<DescribeNodeResponseBodyNetworks> networks;

    /**
     * <p>The node group ID.</p>
     * 
     * <strong>example:</strong>
     * <p>ng-ec3c96ff0aa4c60d</p>
     */
    @NameInMap("NodeGroupId")
    public String nodeGroupId;

    /**
     * <p>The node group name.</p>
     * 
     * <strong>example:</strong>
     * <p>emr-default</p>
     */
    @NameInMap("NodeGroupName")
    public String nodeGroupName;

    /**
     * <p>The node ID.</p>
     * 
     * <strong>example:</strong>
     * <p>e01-cn-zvp2tgykr08</p>
     */
    @NameInMap("NodeId")
    public String nodeId;

    /**
     * <p>The type of the current node. Valid values:</p>
     * <ul>
     * <li>cpfs-enhanced</li>
     * <li>ebs-enhanced</li>
     * <li>standard</li>
     * <li>standby</li>
     * <li>standard-v2</li>
     * <li>standby-v2</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>standard</p>
     */
    @NameInMap("NodeType")
    public String nodeType;

    /**
     * <p>The operating state of the node.</p>
     * 
     * <strong>example:</strong>
     * <p>Using</p>
     */
    @NameInMap("OperatingState")
    public String operatingState;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>AC4F0004-7BCE-52E0-891B-CAC7D64E3368</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The resource group ID.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfmywpvugkh7kq</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The savings plan ID.</p>
     * 
     * <strong>example:</strong>
     * <p>spn-25e985acAWbrwEBK</p>
     */
    @NameInMap("SavingsPlanId")
    public String savingsPlanId;

    /**
     * <p>The unique machine identifier.</p>
     * 
     * <strong>example:</strong>
     * <p>sag42ckf4jx</p>
     */
    @NameInMap("Sn")
    public String sn;

    /**
     * <p>The user-defined script.</p>
     * 
     * <strong>example:</strong>
     * <p>#!/bin/bash
     * uptime
     * echo &quot;aaaaaaa&quot; &gt;&gt; /tmp/ttttt20250110141010.sh</p>
     */
    @NameInMap("UserData")
    public String userData;

    /**
     * <p>The zone ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou-i</p>
     */
    @NameInMap("ZoneId")
    public String zoneId;

    public static DescribeNodeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeNodeResponseBody self = new DescribeNodeResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeNodeResponseBody setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public DescribeNodeResponseBody setClusterName(String clusterName) {
        this.clusterName = clusterName;
        return this;
    }
    public String getClusterName() {
        return this.clusterName;
    }

    public DescribeNodeResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public DescribeNodeResponseBody setDisks(java.util.List<DescribeNodeResponseBodyDisks> disks) {
        this.disks = disks;
        return this;
    }
    public java.util.List<DescribeNodeResponseBodyDisks> getDisks() {
        return this.disks;
    }

    public DescribeNodeResponseBody setExpiredTime(String expiredTime) {
        this.expiredTime = expiredTime;
        return this;
    }
    public String getExpiredTime() {
        return this.expiredTime;
    }

    public DescribeNodeResponseBody setFileSystemMountEnabled(Boolean fileSystemMountEnabled) {
        this.fileSystemMountEnabled = fileSystemMountEnabled;
        return this;
    }
    public Boolean getFileSystemMountEnabled() {
        return this.fileSystemMountEnabled;
    }

    public DescribeNodeResponseBody setHostname(String hostname) {
        this.hostname = hostname;
        return this;
    }
    public String getHostname() {
        return this.hostname;
    }

    public DescribeNodeResponseBody setHpnZone(String hpnZone) {
        this.hpnZone = hpnZone;
        return this;
    }
    public String getHpnZone() {
        return this.hpnZone;
    }

    public DescribeNodeResponseBody setHyperNodeId(String hyperNodeId) {
        this.hyperNodeId = hyperNodeId;
        return this;
    }
    public String getHyperNodeId() {
        return this.hyperNodeId;
    }

    public DescribeNodeResponseBody setImageId(String imageId) {
        this.imageId = imageId;
        return this;
    }
    public String getImageId() {
        return this.imageId;
    }

    public DescribeNodeResponseBody setImageName(String imageName) {
        this.imageName = imageName;
        return this;
    }
    public String getImageName() {
        return this.imageName;
    }

    public DescribeNodeResponseBody setMachineType(String machineType) {
        this.machineType = machineType;
        return this;
    }
    public String getMachineType() {
        return this.machineType;
    }

    public DescribeNodeResponseBody setNetworkOptions(DescribeNodeResponseBodyNetworkOptions networkOptions) {
        this.networkOptions = networkOptions;
        return this;
    }
    public DescribeNodeResponseBodyNetworkOptions getNetworkOptions() {
        return this.networkOptions;
    }

    public DescribeNodeResponseBody setNetworks(java.util.List<DescribeNodeResponseBodyNetworks> networks) {
        this.networks = networks;
        return this;
    }
    public java.util.List<DescribeNodeResponseBodyNetworks> getNetworks() {
        return this.networks;
    }

    public DescribeNodeResponseBody setNodeGroupId(String nodeGroupId) {
        this.nodeGroupId = nodeGroupId;
        return this;
    }
    public String getNodeGroupId() {
        return this.nodeGroupId;
    }

    public DescribeNodeResponseBody setNodeGroupName(String nodeGroupName) {
        this.nodeGroupName = nodeGroupName;
        return this;
    }
    public String getNodeGroupName() {
        return this.nodeGroupName;
    }

    public DescribeNodeResponseBody setNodeId(String nodeId) {
        this.nodeId = nodeId;
        return this;
    }
    public String getNodeId() {
        return this.nodeId;
    }

    public DescribeNodeResponseBody setNodeType(String nodeType) {
        this.nodeType = nodeType;
        return this;
    }
    public String getNodeType() {
        return this.nodeType;
    }

    public DescribeNodeResponseBody setOperatingState(String operatingState) {
        this.operatingState = operatingState;
        return this;
    }
    public String getOperatingState() {
        return this.operatingState;
    }

    public DescribeNodeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeNodeResponseBody setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public DescribeNodeResponseBody setSavingsPlanId(String savingsPlanId) {
        this.savingsPlanId = savingsPlanId;
        return this;
    }
    public String getSavingsPlanId() {
        return this.savingsPlanId;
    }

    public DescribeNodeResponseBody setSn(String sn) {
        this.sn = sn;
        return this;
    }
    public String getSn() {
        return this.sn;
    }

    public DescribeNodeResponseBody setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

    public DescribeNodeResponseBody setZoneId(String zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public String getZoneId() {
        return this.zoneId;
    }

    public static class DescribeNodeResponseBodyDisks extends TeaModel {
        /**
         * <p>The disk category. Valid values:</p>
         * <ul>
         * <li>cloud_essd: ESSD cloud disk.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cloud_essd</p>
         */
        @NameInMap("Category")
        public String category;

        /**
         * <p>The disk ID.</p>
         * 
         * <strong>example:</strong>
         * <p>d-2zeap7wkns2tdmbr11se</p>
         */
        @NameInMap("DiskId")
        public String diskId;

        /**
         * <p>Specifies whether the system cloud disk is encrypted. Valid values:</p>
         * <ul>
         * <li>true: The disk is encrypted.</li>
         * <li>false: The disk is not encrypted.</li>
         * </ul>
         * <p>Default value: false.</p>
         * <blockquote>
         * <p>Notice: When you create a cloud disk from an encrypted snapshot and use a shared encrypted image, you must specify the Encrypted request parameter as true for the cloud disk. This ensures that the created cloud disk uses the key of the user who receives the shared image.</p>
         * </blockquote>
         * <blockquote>
         * <p>System cloud disk encryption during instance creation is not supported in active zones such as Hong Kong (China) Zone D and Singapore Zone A.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Encrypted")
        public Boolean encrypted;

        /**
         * <p>The KMS key ID for the system cloud disk.</p>
         * <p>If the Encrypted Settings parameter is set to true and KMSKeyId is not specified, the default key is used for encryption, and the KMSKeyId value is returned after the instance is created.</p>
         * <ul>
         * <li>If the cloud disk is created from a non-shared encrypted snapshot, the encryption key used for the snapshot is used by default.</li>
         * <li>If the cloud disk is created from a shared encrypted snapshot, the service key is used by default.</li>
         * <li>If the cloud disk is created in a region where account-level default encryption for Block Storage is enabled, the specified account-level key is used by default.</li>
         * <li>In other cases, the service key is used by default.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>d76693f2-32db-483c-ad4a-d3139f42ced4</p>
         */
        @NameInMap("KMSKeyId")
        public String KMSKeyId;

        /**
         * <p>When you create an ESSD (standard SSD) cloud disk as the system cloud disk, set the performance level of the cloud disk. Valid values:</p>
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
         * <p>The disk size. Unit: GiB.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Size")
        public Integer size;

        /**
         * <p>The disk type. Valid values:</p>
         * <ul>
         * <li>system: system cloud disk.</li>
         * <li>data: data cloud disk.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>system</p>
         */
        @NameInMap("Type")
        public String type;

        public static DescribeNodeResponseBodyDisks build(java.util.Map<String, ?> map) throws Exception {
            DescribeNodeResponseBodyDisks self = new DescribeNodeResponseBodyDisks();
            return TeaModel.build(map, self);
        }

        public DescribeNodeResponseBodyDisks setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public DescribeNodeResponseBodyDisks setDiskId(String diskId) {
            this.diskId = diskId;
            return this;
        }
        public String getDiskId() {
            return this.diskId;
        }

        public DescribeNodeResponseBodyDisks setEncrypted(Boolean encrypted) {
            this.encrypted = encrypted;
            return this;
        }
        public Boolean getEncrypted() {
            return this.encrypted;
        }

        public DescribeNodeResponseBodyDisks setKMSKeyId(String KMSKeyId) {
            this.KMSKeyId = KMSKeyId;
            return this;
        }
        public String getKMSKeyId() {
            return this.KMSKeyId;
        }

        public DescribeNodeResponseBodyDisks setPerformanceLevel(String performanceLevel) {
            this.performanceLevel = performanceLevel;
            return this;
        }
        public String getPerformanceLevel() {
            return this.performanceLevel;
        }

        public DescribeNodeResponseBodyDisks setSize(Integer size) {
            this.size = size;
            return this;
        }
        public Integer getSize() {
            return this.size;
        }

        public DescribeNodeResponseBodyDisks setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class DescribeNodeResponseBodyNetworkOptions extends TeaModel {
        /**
         * <p>Indicates whether jumbo frames are enabled for the node. If the instance type supports jumbo frames, true or false is returned. If the instance type does not support jumbo frames, false is returned. You can call UpdateNodeAttribute to modify the jumbo frame settings of the node. When jumbo frames are enabled, the MTU of the node changes to 8500. When jumbo frames are disabled, the MTU reverts to 1500. Currently, only specific instance types support jumbo frames. You can call ListMachineNetworkInfo to query supported instance types.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EnableJumboFrame")
        public Boolean enableJumboFrame;

        public static DescribeNodeResponseBodyNetworkOptions build(java.util.Map<String, ?> map) throws Exception {
            DescribeNodeResponseBodyNetworkOptions self = new DescribeNodeResponseBodyNetworkOptions();
            return TeaModel.build(map, self);
        }

        public DescribeNodeResponseBodyNetworkOptions setEnableJumboFrame(Boolean enableJumboFrame) {
            this.enableJumboFrame = enableJumboFrame;
            return this;
        }
        public Boolean getEnableJumboFrame() {
            return this.enableJumboFrame;
        }

    }

    public static class DescribeNodeResponseBodyNetworks extends TeaModel {
        /**
         * <p>The network interface port information.</p>
         * 
         * <strong>example:</strong>
         * <p>Bond0</p>
         */
        @NameInMap("BondName")
        public String bondName;

        /**
         * <p>The IP address of the machine.</p>
         * 
         * <strong>example:</strong>
         * <p>47.254.235.44</p>
         */
        @NameInMap("Ip")
        public String ip;

        /**
         * <p>The security group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1d3dvbh9by7j5rujax</p>
         */
        @NameInMap("SecurityGroupId")
        public String securityGroupId;

        /**
         * <p>The cluster subnet ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-uf68v51fldm5egmui5a6k</p>
         */
        @NameInMap("SubnetId")
        public String subnetId;

        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-asjdfklj</p>
         */
        @NameInMap("VSwitchId")
        public String vSwitchId;

        /**
         * <p>The cluster network ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpd-xcuhjyrj</p>
         */
        @NameInMap("VpdId")
        public String vpdId;

        public static DescribeNodeResponseBodyNetworks build(java.util.Map<String, ?> map) throws Exception {
            DescribeNodeResponseBodyNetworks self = new DescribeNodeResponseBodyNetworks();
            return TeaModel.build(map, self);
        }

        public DescribeNodeResponseBodyNetworks setBondName(String bondName) {
            this.bondName = bondName;
            return this;
        }
        public String getBondName() {
            return this.bondName;
        }

        public DescribeNodeResponseBodyNetworks setIp(String ip) {
            this.ip = ip;
            return this;
        }
        public String getIp() {
            return this.ip;
        }

        public DescribeNodeResponseBodyNetworks setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public DescribeNodeResponseBodyNetworks setSubnetId(String subnetId) {
            this.subnetId = subnetId;
            return this;
        }
        public String getSubnetId() {
            return this.subnetId;
        }

        public DescribeNodeResponseBodyNetworks setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public DescribeNodeResponseBodyNetworks setVpdId(String vpdId) {
            this.vpdId = vpdId;
            return this;
        }
        public String getVpdId() {
            return this.vpdId;
        }

    }

}
