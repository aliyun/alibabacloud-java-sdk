// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eflo_controller20221215.models;

import com.aliyun.tea.*;

public class ReimageNodesRequest extends TeaModel {
    /**
     * <p>The cluster ID.</p>
     * 
     * <strong>example:</strong>
     * <p>i15dfa12e8f27c44f4a006c2c8bb</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>Specifies whether to skip failed nodes. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IgnoreFailedNodeTasks")
    public Boolean ignoreFailedNodeTasks;

    /**
     * <p>The list of nodes. The node IDs must belong to created Lingjun nodes. You can obtain the node IDs by calling the ListClusterNodes or ListFreeNodes operation.</p>
     */
    @NameInMap("Nodes")
    public java.util.List<ReimageNodesRequestNodes> nodes;

    /**
     * <p>The custom executable shell script. The script must be Base64-encoded. The maximum size of the raw data is 16 KB.</p>
     * 
     * <strong>example:</strong>
     * <p>ZWNobyBoZWxsbyBlY3Mh</p>
     */
    @NameInMap("UserData")
    public String userData;

    public static ReimageNodesRequest build(java.util.Map<String, ?> map) throws Exception {
        ReimageNodesRequest self = new ReimageNodesRequest();
        return TeaModel.build(map, self);
    }

    public ReimageNodesRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public ReimageNodesRequest setIgnoreFailedNodeTasks(Boolean ignoreFailedNodeTasks) {
        this.ignoreFailedNodeTasks = ignoreFailedNodeTasks;
        return this;
    }
    public Boolean getIgnoreFailedNodeTasks() {
        return this.ignoreFailedNodeTasks;
    }

    public ReimageNodesRequest setNodes(java.util.List<ReimageNodesRequestNodes> nodes) {
        this.nodes = nodes;
        return this;
    }
    public java.util.List<ReimageNodesRequestNodes> getNodes() {
        return this.nodes;
    }

    public ReimageNodesRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

    public static class ReimageNodesRequestNodesSystemDisk extends TeaModel {
        /**
         * <p>The disk category.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud_essd</p>
         */
        @NameInMap("Category")
        public String category;

        /**
         * <p>Specifies whether to encrypt the system cloud disk. Valid values:</p>
         * <ul>
         * <li>true: Encrypts the system cloud disk.</li>
         * <li>false: Does not encrypt the system cloud disk.</li>
         * </ul>
         * <p>Default value: false.</p>
         * <blockquote>
         * <p>Notice: When you use a shared encrypted image to create a cloud disk based on an encrypted snapshot, you must specify the request parameter Encrypted=true for the cloud disk. This ensures that the created cloud disk is encrypted by using the key of the shared image recipient.</p>
         * </blockquote>
         * <blockquote>
         * <p>System cloud disk encryption during instance creation is not supported in Hong Kong (China) zone D and Singapore zone A.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Encrypted")
        public Boolean encrypted;

        /**
         * <p>The KMS key ID of the system cloud disk.</p>
         * <p>If Encrypted is set to true but KMSKeyId is not specified, the default key is used for encryption, and the KMSKeyId value is returned after the instance is created.</p>
         * <ul>
         * <li>If the cloud disk is created from a non-shared encrypted snapshot, the encryption key used for the snapshot is used by default.</li>
         * <li>If the cloud disk is created from a shared encrypted snapshot, the service key is used by default.</li>
         * <li>If the cloud disk is created in a region where account-level default encryption for block storage is enabled, the specified account-level key is used by default.</li>
         * <li>In other cases, the service key is used by default.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>5b21a1c4-e2e8-43b2-a982-720fa9e6b9d7</p>
         */
        @NameInMap("KMSKeyId")
        public String KMSKeyId;

        /**
         * <p>The performance level.</p>
         * 
         * <strong>example:</strong>
         * <p>PL0</p>
         */
        @NameInMap("PerformanceLevel")
        public String performanceLevel;

        /**
         * <p>The size of the cloud disk.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Size")
        public Long size;

        public static ReimageNodesRequestNodesSystemDisk build(java.util.Map<String, ?> map) throws Exception {
            ReimageNodesRequestNodesSystemDisk self = new ReimageNodesRequestNodesSystemDisk();
            return TeaModel.build(map, self);
        }

        public ReimageNodesRequestNodesSystemDisk setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public ReimageNodesRequestNodesSystemDisk setEncrypted(Boolean encrypted) {
            this.encrypted = encrypted;
            return this;
        }
        public Boolean getEncrypted() {
            return this.encrypted;
        }

        public ReimageNodesRequestNodesSystemDisk setKMSKeyId(String KMSKeyId) {
            this.KMSKeyId = KMSKeyId;
            return this;
        }
        public String getKMSKeyId() {
            return this.KMSKeyId;
        }

        public ReimageNodesRequestNodesSystemDisk setPerformanceLevel(String performanceLevel) {
            this.performanceLevel = performanceLevel;
            return this;
        }
        public String getPerformanceLevel() {
            return this.performanceLevel;
        }

        public ReimageNodesRequestNodesSystemDisk setSize(Long size) {
            this.size = size;
            return this;
        }
        public Long getSize() {
            return this.size;
        }

    }

    public static class ReimageNodesRequestNodes extends TeaModel {
        /**
         * <p>The hostname.</p>
         * 
         * <strong>example:</strong>
         * <p>457db5ca-241d-11ed-9fd7-acde48001122</p>
         */
        @NameInMap("Hostname")
        public String hostname;

        /**
         * <p>The system image ID.</p>
         * 
         * <strong>example:</strong>
         * <p>m-8vbf8rpv2nn14y7oybjy</p>
         */
        @NameInMap("ImageId")
        public String imageId;

        /**
         * <p>The logon password.</p>
         * 
         * <strong>example:</strong>
         * <p>Demo****123!</p>
         */
        @NameInMap("LoginPassword")
        public String loginPassword;

        /**
         * <p>The node ID.</p>
         * 
         * <strong>example:</strong>
         * <p>e01-cn-zvp2tgykr0b</p>
         */
        @NameInMap("NodeId")
        public String nodeId;

        /**
         * <p>The system cloud disk configuration.</p>
         */
        @NameInMap("SystemDisk")
        public ReimageNodesRequestNodesSystemDisk systemDisk;

        public static ReimageNodesRequestNodes build(java.util.Map<String, ?> map) throws Exception {
            ReimageNodesRequestNodes self = new ReimageNodesRequestNodes();
            return TeaModel.build(map, self);
        }

        public ReimageNodesRequestNodes setHostname(String hostname) {
            this.hostname = hostname;
            return this;
        }
        public String getHostname() {
            return this.hostname;
        }

        public ReimageNodesRequestNodes setImageId(String imageId) {
            this.imageId = imageId;
            return this;
        }
        public String getImageId() {
            return this.imageId;
        }

        public ReimageNodesRequestNodes setLoginPassword(String loginPassword) {
            this.loginPassword = loginPassword;
            return this;
        }
        public String getLoginPassword() {
            return this.loginPassword;
        }

        public ReimageNodesRequestNodes setNodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }
        public String getNodeId() {
            return this.nodeId;
        }

        public ReimageNodesRequestNodes setSystemDisk(ReimageNodesRequestNodesSystemDisk systemDisk) {
            this.systemDisk = systemDisk;
            return this;
        }
        public ReimageNodesRequestNodesSystemDisk getSystemDisk() {
            return this.systemDisk;
        }

    }

}
