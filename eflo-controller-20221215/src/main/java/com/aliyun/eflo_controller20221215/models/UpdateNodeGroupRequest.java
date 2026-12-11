// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eflo_controller20221215.models;

import com.aliyun.tea.*;

public class UpdateNodeGroupRequest extends TeaModel {
    /**
     * <p>Specifies whether file storage mounting is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("FileSystemMountEnabled")
    public Boolean fileSystemMountEnabled;

    /**
     * <p>The ID of the default image for the node group. If you do not specify this parameter, the image remains unchanged.</p>
     * 
     * <strong>example:</strong>
     * <p>i1232142432432</p>
     */
    @NameInMap("ImageId")
    public String imageId;

    /**
     * <p>The name of the key pair.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("KeyPairName")
    public String keyPairName;

    /**
     * <p>The logon password for the machines in the node group.</p>
     * 
     * <strong>example:</strong>
     * <p>Password</p>
     */
    @NameInMap("LoginPassword")
    public String loginPassword;

    /**
     * <p>The name of the node group.</p>
     * 
     * <strong>example:</strong>
     * <p>test-update</p>
     */
    @NameInMap("NewNodeGroupName")
    public String newNodeGroupName;

    /**
     * <p>The ID of the node group.</p>
     * 
     * <strong>example:</strong>
     * <p>i120021051733814190732</p>
     */
    @NameInMap("NodeGroupId")
    public String nodeGroupId;

    /**
     * <p>The name of the RAM role for the node. You can call the ListRoles operation of Resource Access Management (RAM) to query the RAM roles that you have created. The trusted entity of the specified role must be Lingjun AI Computing Service.
     * <warning>Submitting an empty string &quot;&quot; clears the RAM role of the node group.</warning></p>
     * 
     * <strong>example:</strong>
     * <p>xianwen-test-ram-role</p>
     */
    @NameInMap("RamRoleName")
    public String ramRoleName;

    /**
     * <p>The configuration of the system cloud disk.</p>
     */
    @NameInMap("SystemDisk")
    public UpdateNodeGroupRequestSystemDisk systemDisk;

    /**
     * <p>The custom executable shell script. The script must be Base64-encoded. The maximum size of the raw data is 16 KB.</p>
     * 
     * <strong>example:</strong>
     * <p>ZWNobyBoZWxsbyBlY3Mh</p>
     */
    @NameInMap("UserData")
    public String userData;

    public static UpdateNodeGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateNodeGroupRequest self = new UpdateNodeGroupRequest();
        return TeaModel.build(map, self);
    }

    public UpdateNodeGroupRequest setFileSystemMountEnabled(Boolean fileSystemMountEnabled) {
        this.fileSystemMountEnabled = fileSystemMountEnabled;
        return this;
    }
    public Boolean getFileSystemMountEnabled() {
        return this.fileSystemMountEnabled;
    }

    public UpdateNodeGroupRequest setImageId(String imageId) {
        this.imageId = imageId;
        return this;
    }
    public String getImageId() {
        return this.imageId;
    }

    public UpdateNodeGroupRequest setKeyPairName(String keyPairName) {
        this.keyPairName = keyPairName;
        return this;
    }
    public String getKeyPairName() {
        return this.keyPairName;
    }

    public UpdateNodeGroupRequest setLoginPassword(String loginPassword) {
        this.loginPassword = loginPassword;
        return this;
    }
    public String getLoginPassword() {
        return this.loginPassword;
    }

    public UpdateNodeGroupRequest setNewNodeGroupName(String newNodeGroupName) {
        this.newNodeGroupName = newNodeGroupName;
        return this;
    }
    public String getNewNodeGroupName() {
        return this.newNodeGroupName;
    }

    public UpdateNodeGroupRequest setNodeGroupId(String nodeGroupId) {
        this.nodeGroupId = nodeGroupId;
        return this;
    }
    public String getNodeGroupId() {
        return this.nodeGroupId;
    }

    public UpdateNodeGroupRequest setRamRoleName(String ramRoleName) {
        this.ramRoleName = ramRoleName;
        return this;
    }
    public String getRamRoleName() {
        return this.ramRoleName;
    }

    public UpdateNodeGroupRequest setSystemDisk(UpdateNodeGroupRequestSystemDisk systemDisk) {
        this.systemDisk = systemDisk;
        return this;
    }
    public UpdateNodeGroupRequestSystemDisk getSystemDisk() {
        return this.systemDisk;
    }

    public UpdateNodeGroupRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

    public static class UpdateNodeGroupRequestSystemDisk extends TeaModel {
        /**
         * <p>The type of the system cloud disk.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud_essd</p>
         */
        @NameInMap("Category")
        public String category;

        /**
         * <p>Specifies whether the system cloud disk is encrypted. Valid values:</p>
         * <ul>
         * <li>true: Encrypted.</li>
         * <li>false: Not encrypted.</li>
         * </ul>
         * <p>Default value: false.</p>
         * <blockquote>
         * <p>Notice: When you use a shared encrypted image to create a cloud disk based on an encrypted snapshot, you must set the Encrypted request parameter to true for the cloud disk to ensure that the created cloud disk uses the recipient&quot;s own key.</p>
         * </blockquote>
         * <blockquote>
         * <p>Encrypting the system cloud disk during instance creation is not supported in Hong Kong (China) Zone D or Singapore Zone A.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Encrypted")
        public Boolean encrypted;

        /**
         * <p>The KMS key ID for the system cloud disk.</p>
         * <p>If the Encrypted Settings is true and KMSKeyId is not specified, the default key is used for encryption, and the KMSKeyId value is returned after the instance is created.</p>
         * <ul>
         * <li>If the cloud disk is created from an unshared encrypted snapshot, the encryption key used for the snapshot is used by default.</li>
         * <li>If the cloud disk is created from a shared encrypted snapshot, the service key is used by default.</li>
         * <li>If the cloud disk is created in a region where account-level default encryption for Elastic Block Storage (EBS) is enabled, the specified account-level key is used by default.</li>
         * <li>In other cases, the service key is used by default.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>de1a73c4-9590-45da-8859-d39b5ec4751e</p>
         */
        @NameInMap("KMSKeyId")
        public String KMSKeyId;

        /**
         * <p>The performance level of the cloud disk.</p>
         * 
         * <strong>example:</strong>
         * <p>PL1</p>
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

        public static UpdateNodeGroupRequestSystemDisk build(java.util.Map<String, ?> map) throws Exception {
            UpdateNodeGroupRequestSystemDisk self = new UpdateNodeGroupRequestSystemDisk();
            return TeaModel.build(map, self);
        }

        public UpdateNodeGroupRequestSystemDisk setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public UpdateNodeGroupRequestSystemDisk setEncrypted(Boolean encrypted) {
            this.encrypted = encrypted;
            return this;
        }
        public Boolean getEncrypted() {
            return this.encrypted;
        }

        public UpdateNodeGroupRequestSystemDisk setKMSKeyId(String KMSKeyId) {
            this.KMSKeyId = KMSKeyId;
            return this;
        }
        public String getKMSKeyId() {
            return this.KMSKeyId;
        }

        public UpdateNodeGroupRequestSystemDisk setPerformanceLevel(String performanceLevel) {
            this.performanceLevel = performanceLevel;
            return this;
        }
        public String getPerformanceLevel() {
            return this.performanceLevel;
        }

        public UpdateNodeGroupRequestSystemDisk setSize(Long size) {
            this.size = size;
            return this;
        }
        public Long getSize() {
            return this.size;
        }

    }

}
