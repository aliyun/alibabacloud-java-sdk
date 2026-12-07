// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nas20170626.models;

import com.aliyun.tea.*;

public class CreateLifecyclePolicyRequest extends TeaModel {
    /**
     * <p>The file data expiration and deletion rules. You can configure up to one rule.</p>
     */
    @NameInMap("DeleteRules")
    public java.util.List<CreateLifecyclePolicyRequestDeleteRules> deleteRules;

    /**
     * <p>The description of the lifecycle policy.</p>
     * <p>Format:
     * The description must be 3 to 64 characters in length, and must start with a letter. It can contain letters, digits, underscores (_), and hyphens (-).</p>
     * <blockquote>
     * <p>This parameter is supported only by CPFS for Lingjun.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>Description</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The ID of the file system.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>31a8e4****</p>
     */
    @NameInMap("FileSystemId")
    public String fileSystemId;

    /**
     * <p>The lifecycle management policy name. The name must be 3 to 64 characters in length, and must start with an uppercase letter or a lowercase letter. It can contain letters, digits, underscores (_), and hyphens (-).</p>
     * <blockquote>
     * <p>This parameter is required for General-purpose NAS, but not required for CPFS for Lingjun.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>lifecyclepolicy_01</p>
     */
    @NameInMap("LifecyclePolicyName")
    public String lifecyclePolicyName;

    /**
     * <p>The policy type.</p>
     * <ul>
     * <li>Auto: Automatically executed. This is the default value.</li>
     * <li>OnDemand: Executed on demand.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Auto</p>
     */
    @NameInMap("LifecyclePolicyType")
    public String lifecyclePolicyType;

    /**
     * <p>The management rule associated with the lifecycle management policy. This parameter is supported only by General-purpose NAS.</p>
     * <p>Valid values:</p>
     * <ul>
     * <li>DEFAULT_ATIME_14: Files that have not been accessed for 14 days.</li>
     * <li>DEFAULT_ATIME_30: Files that have not been accessed for 30 days.</li>
     * <li>DEFAULT_ATIME_60: Files that have not been accessed for 60 days.</li>
     * <li>DEFAULT_ATIME_90: Files that have not been accessed for 90 days.</li>
     * <li>DEFAULT_ATIME_180: Files that have not been accessed for 180 days. DEFAULT_ATIME_180 is supported only when StorageType is set to Archive.<blockquote>
     * <ul>
     * <li>If an IA storage class policy is already configured for the directory, the time specified in the archive policy must be longer than that in the IA storage class policy when you configure an archive policy.</li>
     * <li>This parameter is supported only by General-purpose NAS.</li>
     * </ul>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>DEFAULT_ATIME_14</p>
     */
    @NameInMap("LifecycleRuleName")
    public String lifecycleRuleName;

    /**
     * <p>The absolute path of the directory associated with the lifecycle management policy. This parameter is supported only by General-purpose NAS.</p>
     * <ul>
     * <li>General-purpose NAS supports associating only a single directory. The path must start with a forward slash (/) and must be an existing path in the mount target.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is supported only by General-purpose NAS. For General-purpose NAS, we recommend that you configure Paths.N to associate multiple directories at the same time.</p>
     * <ul>
     * <li>You must specify either Path or Paths, but not both.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>/pathway/to/folder</p>
     */
    @NameInMap("Path")
    public String path;

    /**
     * <p>The absolute paths of the directories associated with the lifecycle management policy.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;/path1&quot;, &quot;/path2&quot;</p>
     */
    @NameInMap("Paths")
    public java.util.List<String> paths;

    /**
     * <p>The file data retrieval rules. You can configure up to one rule.</p>
     * <blockquote>
     * <p>This parameter is supported only by CPFS for Lingjun file systems.</p>
     * </blockquote>
     * <blockquote>
     * <p>If LifecyclePolicyType is set to OnDemand, you must specify at least one of the active transit rules (TransitRules) and retrieval rules (RetrieveRules).</p>
     * </blockquote>
     */
    @NameInMap("RetrieveRules")
    public java.util.List<CreateLifecyclePolicyRequestRetrieveRules> retrieveRules;

    /**
     * <p>The tiered storage class.</p>
     * <ul>
     * <li>InfrequentAccess: IA storage class.</li>
     * <li>Archive: Archive storage class.</li>
     * </ul>
     * <blockquote>
     * <p>General-purpose NAS supports both InfrequentAccess and Archive. CPFS for Lingjun supports only InfrequentAccess.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>InfrequentAccess</p>
     */
    @NameInMap("StorageType")
    public String storageType;

    /**
     * <p>The file data transit rules. You can configure up to one rule.</p>
     * <blockquote>
     * <p>This parameter is supported only when LifecyclePolicyType is set to Auto for CPFS for Lingjun file systems.</p>
     * </blockquote>
     */
    @NameInMap("TransitRules")
    public java.util.List<CreateLifecyclePolicyRequestTransitRules> transitRules;

    public static CreateLifecyclePolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateLifecyclePolicyRequest self = new CreateLifecyclePolicyRequest();
        return TeaModel.build(map, self);
    }

    public CreateLifecyclePolicyRequest setDeleteRules(java.util.List<CreateLifecyclePolicyRequestDeleteRules> deleteRules) {
        this.deleteRules = deleteRules;
        return this;
    }
    public java.util.List<CreateLifecyclePolicyRequestDeleteRules> getDeleteRules() {
        return this.deleteRules;
    }

    public CreateLifecyclePolicyRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateLifecyclePolicyRequest setFileSystemId(String fileSystemId) {
        this.fileSystemId = fileSystemId;
        return this;
    }
    public String getFileSystemId() {
        return this.fileSystemId;
    }

    public CreateLifecyclePolicyRequest setLifecyclePolicyName(String lifecyclePolicyName) {
        this.lifecyclePolicyName = lifecyclePolicyName;
        return this;
    }
    public String getLifecyclePolicyName() {
        return this.lifecyclePolicyName;
    }

    public CreateLifecyclePolicyRequest setLifecyclePolicyType(String lifecyclePolicyType) {
        this.lifecyclePolicyType = lifecyclePolicyType;
        return this;
    }
    public String getLifecyclePolicyType() {
        return this.lifecyclePolicyType;
    }

    public CreateLifecyclePolicyRequest setLifecycleRuleName(String lifecycleRuleName) {
        this.lifecycleRuleName = lifecycleRuleName;
        return this;
    }
    public String getLifecycleRuleName() {
        return this.lifecycleRuleName;
    }

    public CreateLifecyclePolicyRequest setPath(String path) {
        this.path = path;
        return this;
    }
    public String getPath() {
        return this.path;
    }

    public CreateLifecyclePolicyRequest setPaths(java.util.List<String> paths) {
        this.paths = paths;
        return this;
    }
    public java.util.List<String> getPaths() {
        return this.paths;
    }

    public CreateLifecyclePolicyRequest setRetrieveRules(java.util.List<CreateLifecyclePolicyRequestRetrieveRules> retrieveRules) {
        this.retrieveRules = retrieveRules;
        return this;
    }
    public java.util.List<CreateLifecyclePolicyRequestRetrieveRules> getRetrieveRules() {
        return this.retrieveRules;
    }

    public CreateLifecyclePolicyRequest setStorageType(String storageType) {
        this.storageType = storageType;
        return this;
    }
    public String getStorageType() {
        return this.storageType;
    }

    public CreateLifecyclePolicyRequest setTransitRules(java.util.List<CreateLifecyclePolicyRequestTransitRules> transitRules) {
        this.transitRules = transitRules;
        return this;
    }
    public java.util.List<CreateLifecyclePolicyRequestTransitRules> getTransitRules() {
        return this.transitRules;
    }

    public static class CreateLifecyclePolicyRequestDeleteRules extends TeaModel {
        /**
         * <p>The attribute of the rule.</p>
         * <p>Valid values:</p>
         * <ul>
         * <li>Atime: The access time of the file.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Atime</p>
         */
        @NameInMap("Attribute")
        public String attribute;

        /**
         * <p>The threshold of the rule.</p>
         * <p>Valid values:</p>
         * <ul>
         * <li>When Attribute is set to Atime, the value indicates the number of days a file has not been accessed. Valid values: 1 to 365.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Threshold")
        public String threshold;

        public static CreateLifecyclePolicyRequestDeleteRules build(java.util.Map<String, ?> map) throws Exception {
            CreateLifecyclePolicyRequestDeleteRules self = new CreateLifecyclePolicyRequestDeleteRules();
            return TeaModel.build(map, self);
        }

        public CreateLifecyclePolicyRequestDeleteRules setAttribute(String attribute) {
            this.attribute = attribute;
            return this;
        }
        public String getAttribute() {
            return this.attribute;
        }

        public CreateLifecyclePolicyRequestDeleteRules setThreshold(String threshold) {
            this.threshold = threshold;
            return this;
        }
        public String getThreshold() {
            return this.threshold;
        }

    }

    public static class CreateLifecyclePolicyRequestRetrieveRules extends TeaModel {
        /**
         * <p>The attribute of the rule. Valid values:</p>
         * <ul>
         * <li>RetrieveType: The retrieval method.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>RetrieveType</p>
         */
        @NameInMap("Attribute")
        public String attribute;

        /**
         * <p>The threshold of the rule. Valid values:</p>
         * <ul>
         * <li>RetrieveType<ul>
         * <li>AfterVisit: Supported when LifecyclePolicyType is set to Auto. It indicates best-effort recall on visit.</li>
         * <li>All: Supported when LifecyclePolicyType is set to OnDemand. It indicates retrieving all files.</li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>All</p>
         */
        @NameInMap("Threshold")
        public String threshold;

        public static CreateLifecyclePolicyRequestRetrieveRules build(java.util.Map<String, ?> map) throws Exception {
            CreateLifecyclePolicyRequestRetrieveRules self = new CreateLifecyclePolicyRequestRetrieveRules();
            return TeaModel.build(map, self);
        }

        public CreateLifecyclePolicyRequestRetrieveRules setAttribute(String attribute) {
            this.attribute = attribute;
            return this;
        }
        public String getAttribute() {
            return this.attribute;
        }

        public CreateLifecyclePolicyRequestRetrieveRules setThreshold(String threshold) {
            this.threshold = threshold;
            return this;
        }
        public String getThreshold() {
            return this.threshold;
        }

    }

    public static class CreateLifecyclePolicyRequestTransitRules extends TeaModel {
        /**
         * <p>The attribute of the rule.</p>
         * <p>Valid values:</p>
         * <ul>
         * <li>Atime: The access time of the file.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Atime</p>
         */
        @NameInMap("Attribute")
        public String attribute;

        /**
         * <p>The threshold of the rule.</p>
         * <p>Valid values:</p>
         * <ul>
         * <li>When Attribute is set to Atime, the value indicates the number of days a file has not been accessed. Valid values: 0 to 365.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Threshold")
        public String threshold;

        public static CreateLifecyclePolicyRequestTransitRules build(java.util.Map<String, ?> map) throws Exception {
            CreateLifecyclePolicyRequestTransitRules self = new CreateLifecyclePolicyRequestTransitRules();
            return TeaModel.build(map, self);
        }

        public CreateLifecyclePolicyRequestTransitRules setAttribute(String attribute) {
            this.attribute = attribute;
            return this;
        }
        public String getAttribute() {
            return this.attribute;
        }

        public CreateLifecyclePolicyRequestTransitRules setThreshold(String threshold) {
            this.threshold = threshold;
            return this;
        }
        public String getThreshold() {
            return this.threshold;
        }

    }

}
