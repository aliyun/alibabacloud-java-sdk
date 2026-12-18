// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eflo_controller20221215.models;

import com.aliyun.tea.*;

public class DescribeNodeGroupResponseBody extends TeaModel {
    /**
     * <p>The zone.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-wulanchabu-a</p>
     */
    @NameInMap("Az")
    public String az;

    /**
     * <p>The ID of the cluster.</p>
     * 
     * <strong>example:</strong>
     * <p>i111987311754895199538</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The name of the cluster.</p>
     * 
     * <strong>example:</strong>
     * <p>aliyun-basic-cluster</p>
     */
    @NameInMap("ClusterName")
    public String clusterName;

    /**
     * <p>The creation time. The time follows the ISO 8601 standard.</p>
     * 
     * <strong>example:</strong>
     * <p>2025-07-07T17:19:42.980000</p>
     */
    @NameInMap("CreateTime")
    public String createTime;

    /**
     * <p>Specifies whether file storage mounting is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("FileSystemMountEnabled")
    public Boolean fileSystemMountEnabled;

    /**
     * <p>The ID of the image.</p>
     * 
     * <strong>example:</strong>
     * <p>i190720111752146430748</p>
     */
    @NameInMap("ImageId")
    public String imageId;

    /**
     * <p>The name of the image.</p>
     * 
     * <strong>example:</strong>
     * <p>Alinux3_x86_5.10.134-16.3_NV_RunC_D3_E3C7_570.133.20_V1.0_250428</p>
     */
    @NameInMap("ImageName")
    public String imageName;

    /**
     * <p>The name of the key pair.</p>
     * 
     * <strong>example:</strong>
     * <p>k8s-key</p>
     */
    @NameInMap("KeyPairName")
    public String keyPairName;

    /**
     * <p>Valid values:</p>
     * <ul>
     * <li>password: The current group supports only password logon. </li>
     * <li>keypair: The current group supports only key pair logon. </li>
     * <li>both: The current group supports both password and key pair logon.</li>
     * </ul>
     * <p>If this parameter is empty, no logon method is configured for the group.</p>
     * 
     * <strong>example:</strong>
     * <p>password</p>
     */
    @NameInMap("LoginType")
    public String loginType;

    /**
     * <p>The machine type.</p>
     * 
     * <strong>example:</strong>
     * <p>efg2.NH2cn</p>
     */
    @NameInMap("MachineType")
    public String machineType;

    /**
     * <p>The network interface parameters.</p>
     */
    @NameInMap("NetworkInterface")
    public java.util.List<DescribeNodeGroupResponseBodyNetworkInterface> networkInterface;

    /**
     * <p>The network attribute configurations.</p>
     */
    @NameInMap("NetworkOptions")
    public DescribeNodeGroupResponseBodyNetworkOptions networkOptions;

    /**
     * <p>The number of nodes.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("NodeCount")
    public String nodeCount;

    /**
     * <p>The description of the node group.</p>
     * 
     * <strong>example:</strong>
     * <p>lingjun alinux node group</p>
     */
    @NameInMap("NodeGroupDescription")
    public String nodeGroupDescription;

    /**
     * <p>The ID of the node group.</p>
     * 
     * <strong>example:</strong>
     * <p>i120982301752461697971</p>
     */
    @NameInMap("NodeGroupId")
    public String nodeGroupId;

    /**
     * <p>The name of the node group.</p>
     * 
     * <strong>example:</strong>
     * <p>test-ack</p>
     */
    @NameInMap("NodeGroupName")
    public String nodeGroupName;

    /**
     * <p>The name of the node RAM role. You can call the ListRoles operation of Resource Access Management (RAM) to query the node RAM roles that you have created.</p>
     * 
     * <strong>example:</strong>
     * <p>xianwen-test-ram-role</p>
     */
    @NameInMap("RamRoleName")
    public String ramRoleName;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>83896080-59E3-5775-BDDC-8084691C3D96</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The system cloud disk information.</p>
     */
    @NameInMap("SystemDisk")
    public DescribeNodeGroupResponseBodySystemDisk systemDisk;

    /**
     * <p>The update time. The time follows the ISO 8601 standard.</p>
     * 
     * <strong>example:</strong>
     * <p>2025-08-20T11:18:11.164000</p>
     */
    @NameInMap("UpdateTime")
    public String updateTime;

    /**
     * <p>The custom user data script.</p>
     * 
     * <strong>example:</strong>
     * <p>#!/bin/bash
     * uptime
     * echo &quot;aaaaaaa&quot; &gt;&gt; /tmp/tttest.sh</p>
     */
    @NameInMap("UserData")
    public String userData;

    /**
     * <p>Specifies whether GPU virtualization and splitting are supported.</p>
     * 
     * <strong>example:</strong>
     * <p>False</p>
     */
    @NameInMap("VirtualGpuEnabled")
    public Boolean virtualGpuEnabled;

    public static DescribeNodeGroupResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeNodeGroupResponseBody self = new DescribeNodeGroupResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeNodeGroupResponseBody setAz(String az) {
        this.az = az;
        return this;
    }
    public String getAz() {
        return this.az;
    }

    public DescribeNodeGroupResponseBody setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public DescribeNodeGroupResponseBody setClusterName(String clusterName) {
        this.clusterName = clusterName;
        return this;
    }
    public String getClusterName() {
        return this.clusterName;
    }

    public DescribeNodeGroupResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public DescribeNodeGroupResponseBody setFileSystemMountEnabled(Boolean fileSystemMountEnabled) {
        this.fileSystemMountEnabled = fileSystemMountEnabled;
        return this;
    }
    public Boolean getFileSystemMountEnabled() {
        return this.fileSystemMountEnabled;
    }

    public DescribeNodeGroupResponseBody setImageId(String imageId) {
        this.imageId = imageId;
        return this;
    }
    public String getImageId() {
        return this.imageId;
    }

    public DescribeNodeGroupResponseBody setImageName(String imageName) {
        this.imageName = imageName;
        return this;
    }
    public String getImageName() {
        return this.imageName;
    }

    public DescribeNodeGroupResponseBody setKeyPairName(String keyPairName) {
        this.keyPairName = keyPairName;
        return this;
    }
    public String getKeyPairName() {
        return this.keyPairName;
    }

    public DescribeNodeGroupResponseBody setLoginType(String loginType) {
        this.loginType = loginType;
        return this;
    }
    public String getLoginType() {
        return this.loginType;
    }

    public DescribeNodeGroupResponseBody setMachineType(String machineType) {
        this.machineType = machineType;
        return this;
    }
    public String getMachineType() {
        return this.machineType;
    }

    public DescribeNodeGroupResponseBody setNetworkInterface(java.util.List<DescribeNodeGroupResponseBodyNetworkInterface> networkInterface) {
        this.networkInterface = networkInterface;
        return this;
    }
    public java.util.List<DescribeNodeGroupResponseBodyNetworkInterface> getNetworkInterface() {
        return this.networkInterface;
    }

    public DescribeNodeGroupResponseBody setNetworkOptions(DescribeNodeGroupResponseBodyNetworkOptions networkOptions) {
        this.networkOptions = networkOptions;
        return this;
    }
    public DescribeNodeGroupResponseBodyNetworkOptions getNetworkOptions() {
        return this.networkOptions;
    }

    public DescribeNodeGroupResponseBody setNodeCount(String nodeCount) {
        this.nodeCount = nodeCount;
        return this;
    }
    public String getNodeCount() {
        return this.nodeCount;
    }

    public DescribeNodeGroupResponseBody setNodeGroupDescription(String nodeGroupDescription) {
        this.nodeGroupDescription = nodeGroupDescription;
        return this;
    }
    public String getNodeGroupDescription() {
        return this.nodeGroupDescription;
    }

    public DescribeNodeGroupResponseBody setNodeGroupId(String nodeGroupId) {
        this.nodeGroupId = nodeGroupId;
        return this;
    }
    public String getNodeGroupId() {
        return this.nodeGroupId;
    }

    public DescribeNodeGroupResponseBody setNodeGroupName(String nodeGroupName) {
        this.nodeGroupName = nodeGroupName;
        return this;
    }
    public String getNodeGroupName() {
        return this.nodeGroupName;
    }

    public DescribeNodeGroupResponseBody setRamRoleName(String ramRoleName) {
        this.ramRoleName = ramRoleName;
        return this;
    }
    public String getRamRoleName() {
        return this.ramRoleName;
    }

    public DescribeNodeGroupResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeNodeGroupResponseBody setSystemDisk(DescribeNodeGroupResponseBodySystemDisk systemDisk) {
        this.systemDisk = systemDisk;
        return this;
    }
    public DescribeNodeGroupResponseBodySystemDisk getSystemDisk() {
        return this.systemDisk;
    }

    public DescribeNodeGroupResponseBody setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    public String getUpdateTime() {
        return this.updateTime;
    }

    public DescribeNodeGroupResponseBody setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

    public DescribeNodeGroupResponseBody setVirtualGpuEnabled(Boolean virtualGpuEnabled) {
        this.virtualGpuEnabled = virtualGpuEnabled;
        return this;
    }
    public Boolean getVirtualGpuEnabled() {
        return this.virtualGpuEnabled;
    }

    public static class DescribeNodeGroupResponseBodyNetworkInterface extends TeaModel {
        /**
         * <p>The communication mode of the network interface. Valid values: Standard: uses the TCP communication mode. HighPerformance: enables the Elastic RDMA Interface (ERI) and uses the RDMA communication mode.</p>
         * 
         * <strong>example:</strong>
         * <p>Standard</p>
         */
        @NameInMap("NetworkInterfaceTrafficMode")
        public String networkInterfaceTrafficMode;

        /**
         * <p>The type of the elastic network interface (ENI). Valid value: Primary: primary ENI.</p>
         * 
         * <strong>example:</strong>
         * <p>Primary</p>
         */
        @NameInMap("NetworkInterfaceType")
        public String networkInterfaceType;

        /**
         * <p>The number of queue pairs for the RDMA network interface. If you want to attach multiple RDMA network interfaces to the instance, we recommend that you manually specify the QueuePairNumber for each network interface based on the maximum QueuePairNumber supported by the instance type and the planned number of network interfaces. Ensure that the total number of queue pairs for all network interfaces does not exceed the maximum value allowed for the instance type. Call the DescribeNodeType operation to view the upper limit of the instance type.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("QueuePairNumber")
        public Integer queuePairNumber;

        public static DescribeNodeGroupResponseBodyNetworkInterface build(java.util.Map<String, ?> map) throws Exception {
            DescribeNodeGroupResponseBodyNetworkInterface self = new DescribeNodeGroupResponseBodyNetworkInterface();
            return TeaModel.build(map, self);
        }

        public DescribeNodeGroupResponseBodyNetworkInterface setNetworkInterfaceTrafficMode(String networkInterfaceTrafficMode) {
            this.networkInterfaceTrafficMode = networkInterfaceTrafficMode;
            return this;
        }
        public String getNetworkInterfaceTrafficMode() {
            return this.networkInterfaceTrafficMode;
        }

        public DescribeNodeGroupResponseBodyNetworkInterface setNetworkInterfaceType(String networkInterfaceType) {
            this.networkInterfaceType = networkInterfaceType;
            return this;
        }
        public String getNetworkInterfaceType() {
            return this.networkInterfaceType;
        }

        public DescribeNodeGroupResponseBodyNetworkInterface setQueuePairNumber(Integer queuePairNumber) {
            this.queuePairNumber = queuePairNumber;
            return this;
        }
        public Integer getQueuePairNumber() {
            return this.queuePairNumber;
        }

    }

    public static class DescribeNodeGroupResponseBodyNetworkOptions extends TeaModel {
        /**
         * <p>Specifies whether jumbo frames are enabled for the current group. If the machine type supports jumbo frames, the value is determined based on whether jumbo frames are enabled for the group. If jumbo frames are not configured for the group, the cluster configuration is returned. If the machine type does not support jumbo frames, false is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EnableJumboFrame")
        public Boolean enableJumboFrame;

        public static DescribeNodeGroupResponseBodyNetworkOptions build(java.util.Map<String, ?> map) throws Exception {
            DescribeNodeGroupResponseBodyNetworkOptions self = new DescribeNodeGroupResponseBodyNetworkOptions();
            return TeaModel.build(map, self);
        }

        public DescribeNodeGroupResponseBodyNetworkOptions setEnableJumboFrame(Boolean enableJumboFrame) {
            this.enableJumboFrame = enableJumboFrame;
            return this;
        }
        public Boolean getEnableJumboFrame() {
            return this.enableJumboFrame;
        }

    }

    public static class DescribeNodeGroupResponseBodySystemDisk extends TeaModel {
        /**
         * <p>The category of the cloud disk.</p>
         * 
         * <strong>example:</strong>
         * <p>system</p>
         */
        @NameInMap("Category")
        public String category;

        /**
         * <p>Specifies whether the system cloud disk is encrypted. Valid values:</p>
         * <ul>
         * <li>true: The system cloud disk is encrypted.</li>
         * <li>false: The system cloud disk is not encrypted.</li>
         * </ul>
         * <p>Default value: false.</p>
         * <blockquote>
         * <p>Notice: When you use a shared encrypted image to create a cloud disk based on an encrypted snapshot, you must set the Encrypted request parameter to true for the cloud disk. This ensures that the created cloud disk uses the key of the recipient account.</p>
         * </blockquote>
         * <blockquote>
         * <p>System cloud disk encryption during instance creation is not supported in Hong Kong (China) Zone D and Singapore Zone A.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Encrypted")
        public Boolean encrypted;

        /**
         * <p>The KMS key ID corresponding to the system cloud disk.</p>
         * <p>If Encrypted is set to true and KMSKeyId is not specified, the default key is used for encryption, and the KMSKeyId value is returned after the instance is created.</p>
         * <ul>
         * <li>If the cloud disk is created from a non-shared encrypted snapshot, the encryption key used by the snapshot is used by default.</li>
         * <li>If the cloud disk is created from a shared encrypted snapshot, the service key is used by default.</li>
         * <li>If the cloud disk is created in a region where account-level default encryption for Elastic Block Storage (EBS) is enabled, the specified account-level key is used by default.</li>
         * <li>In other cases, the service key is used by default.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2d504554-333a-47c8-8d98-de36a23a1a4f</p>
         */
        @NameInMap("KMSKeyId")
        public String KMSKeyId;

        /**
         * <p>The performance level settings when an ESSD is used as the system cloud disk. Valid values:</p>
         * <ul>
         * <li>PL0: A single ESSD can deliver up to 10,000 random read/write IOPS.</li>
         * <li>PL1: A single ESSD can deliver up to 50,000 random read/write IOPS.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PL0</p>
         */
        @NameInMap("PerformanceLevel")
        public String performanceLevel;

        /**
         * <p>The size of the system cloud disk. Unit: GiB. Valid values:</p>
         * <ul>
         * <li>Ultra disk: 20 to 500.</li>
         * <li>ESSD:<ul>
         * <li>PL0: 1 to 2048.</li>
         * <li>PL1: 20 to 2048.</li>
         * <li>PL2: 461 to 2048.</li>
         * <li>PL3: 1261 to 2048.</li>
         * </ul>
         * </li>
         * <li>ESSD AutoPL: 1 to 2048.</li>
         * <li>Other cloud disk types: 20 to 2048.</li>
         * </ul>
         * <p>Default value: the maximum value between 20 and the size of the image specified by the ImageId parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("Size")
        public Integer size;

        public static DescribeNodeGroupResponseBodySystemDisk build(java.util.Map<String, ?> map) throws Exception {
            DescribeNodeGroupResponseBodySystemDisk self = new DescribeNodeGroupResponseBodySystemDisk();
            return TeaModel.build(map, self);
        }

        public DescribeNodeGroupResponseBodySystemDisk setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public DescribeNodeGroupResponseBodySystemDisk setEncrypted(Boolean encrypted) {
            this.encrypted = encrypted;
            return this;
        }
        public Boolean getEncrypted() {
            return this.encrypted;
        }

        public DescribeNodeGroupResponseBodySystemDisk setKMSKeyId(String KMSKeyId) {
            this.KMSKeyId = KMSKeyId;
            return this;
        }
        public String getKMSKeyId() {
            return this.KMSKeyId;
        }

        public DescribeNodeGroupResponseBodySystemDisk setPerformanceLevel(String performanceLevel) {
            this.performanceLevel = performanceLevel;
            return this;
        }
        public String getPerformanceLevel() {
            return this.performanceLevel;
        }

        public DescribeNodeGroupResponseBodySystemDisk setSize(Integer size) {
            this.size = size;
            return this;
        }
        public Integer getSize() {
            return this.size;
        }

    }

}
