// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class UpdatePolicyBindingRequest extends TeaModel {
    /**
     * <p>The advanced options.</p>
     */
    @NameInMap("AdvancedOptions")
    public UpdatePolicyBindingRequestAdvancedOptions advancedOptions;

    /**
     * <p>The data source ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>i-bp1************dtv</p>
     */
    @NameInMap("DataSourceId")
    public String dataSourceId;

    /**
     * <p>Specifies whether the policy is suspended for the data source. Valid values:</p>
     * <ul>
     * <li>true: Suspended.</li>
     * <li>false: Not suspended.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Disabled")
    public Boolean disabled;

    /**
     * <p>The file types to back up. This parameter is available when <strong>SourceType</strong> is set to <strong>ECS_FILE</strong>, <strong>File</strong>, <strong>NAS</strong>, <strong>COMMON_NAS</strong>, <strong>COMMON_FILE_SYSTEM</strong>, or <strong>CPFS</strong>. All files of the specified types are backed up. The value can be up to 255 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;<em>.doc&quot;,&quot;</em>.xltm&quot;]</p>
     */
    @NameInMap("Exclude")
    public String exclude;

    /**
     * <p>The file types to back up. This parameter is available when <strong>SourceType</strong> is set to <strong>ECS_FILE</strong>, <strong>File</strong>, <strong>NAS</strong>, <strong>COMMON_NAS</strong>, <strong>COMMON_FILE_SYSTEM</strong>, or <strong>CPFS</strong>. All files of the specified types are backed up. The value can be up to 255 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;<em>.doc&quot;,&quot;</em>.xltm&quot;]</p>
     */
    @NameInMap("Include")
    public String include;

    /**
     * <p>The description of the policy binding.</p>
     * 
     * <strong>example:</strong>
     * <p>po-000<strong><strong><strong><strong><strong><strong>5xx-i-2ze</strong></strong></strong></strong></strong></strong>nw4</p>
     */
    @NameInMap("PolicyBindingDescription")
    public String policyBindingDescription;

    /**
     * <p>The policy ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>po-000************ky9</p>
     */
    @NameInMap("PolicyId")
    public String policyId;

    /**
     * <p>The source path or object to back up. The meaning varies based on the value of SourceType.</p>
     * <ul>
     * <li><strong>OSS</strong>: The prefix to back up. If not specified, the entire root directory of the bucket is backed up. Only a single prefix is supported. To back up objects with the data prefix, enter data instead of /data.</li>
     * <li><strong>ECS_FILE</strong>: The file directories to back up. If not specified, all directories are backed up. Multiple directories can be specified at the same time. To back up files in the /a and /b directories, enter [&quot;/a&quot;, &quot;/b&quot;].</li>
     * <li><strong>File</strong>: The file directories to back up. If not specified, all directories are backed up. Multiple directories can be specified at the same time. To back up files in the /a and /b directories, enter [&quot;/a&quot;, &quot;/b&quot;].</li>
     * <li><strong>COMMON_FILE_SYSTEM</strong>: Required. The backup paths. Multiple paths can be specified at the same time. To back up the /a and /b paths, enter [&quot;/a&quot;, &quot;/b&quot;]. To back up the root path, enter [&quot;/&quot;].</li>
     * <li><strong>COMMON_NAS</strong>: Required. The backup path. Only a single path is supported. To back up the /a path, enter [&quot;/a&quot;]. To back up the root path, enter [&quot;/&quot;].</li>
     * <li><strong>NAS</strong>: Required. The backup path. Only a single path is supported. To back up the /a path, enter /a. To back up the root path, enter /.</li>
     * <li><strong>OTS</strong>: The data tables to back up. If not specified, all data tables are backed up. Multiple data tables can be specified at the same time. To back up data table a and data table b, enter [&quot;a&quot;, &quot;b&quot;].</li>
     * <li><strong>CPFS</strong>: Required. The backup paths. Multiple paths can be specified at the same time. To back up the /a and /b paths, enter [&quot;/a&quot;, &quot;/b&quot;]. To back up the root path, enter [&quot;/&quot;].</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>/src</p>
     */
    @NameInMap("Source")
    public String source;

    /**
     * <p>The data source type. Valid values:</p>
     * <ul>
     * <li><strong>UDM_ECS</strong>: ECS instance backup.</li>
     * <li><strong>OSS</strong>: OSS backup.</li>
     * <li><strong>NAS</strong>: Alibaba Cloud NAS backup.</li>
     * <li><strong>COMMON_NAS</strong>: On-premises NAS backup.</li>
     * <li><strong>ECS_FILE</strong>: ECS File Backup Standard Edition.</li>
     * <li><strong>File</strong>: On-premises file backup.</li>
     * <li><strong>COMMON_FILE_SYSTEM</strong>: CPFS agent-based backup.</li>
     * <li><strong>OTS</strong>: Tablestore backup.</li>
     * <li><strong>CPFS</strong>: CPFS agentless backup.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>UDM_ECS</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    /**
     * <p>The backup traffic throttling. This parameter is required when <strong>SourceType</strong> is set to <strong>ECS_FILE</strong> or <strong>File</strong>. The format is <code>{start}{end}{bandwidth}</code>. Multiple traffic throttling configurations are separated by commas, and the configured time periods cannot overlap.</p>
     * <ul>
     * <li><strong>start</strong>: The start hour.</li>
     * <li><strong>end</strong>: The end hour.</li>
     * <li><strong>bandwidth</strong>: The bandwidth limit. Unit: KB/s.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0:24:5120</p>
     */
    @NameInMap("SpeedLimit")
    public String speedLimit;

    public static UpdatePolicyBindingRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdatePolicyBindingRequest self = new UpdatePolicyBindingRequest();
        return TeaModel.build(map, self);
    }

    public UpdatePolicyBindingRequest setAdvancedOptions(UpdatePolicyBindingRequestAdvancedOptions advancedOptions) {
        this.advancedOptions = advancedOptions;
        return this;
    }
    public UpdatePolicyBindingRequestAdvancedOptions getAdvancedOptions() {
        return this.advancedOptions;
    }

    public UpdatePolicyBindingRequest setDataSourceId(String dataSourceId) {
        this.dataSourceId = dataSourceId;
        return this;
    }
    public String getDataSourceId() {
        return this.dataSourceId;
    }

    public UpdatePolicyBindingRequest setDisabled(Boolean disabled) {
        this.disabled = disabled;
        return this;
    }
    public Boolean getDisabled() {
        return this.disabled;
    }

    public UpdatePolicyBindingRequest setExclude(String exclude) {
        this.exclude = exclude;
        return this;
    }
    public String getExclude() {
        return this.exclude;
    }

    public UpdatePolicyBindingRequest setInclude(String include) {
        this.include = include;
        return this;
    }
    public String getInclude() {
        return this.include;
    }

    public UpdatePolicyBindingRequest setPolicyBindingDescription(String policyBindingDescription) {
        this.policyBindingDescription = policyBindingDescription;
        return this;
    }
    public String getPolicyBindingDescription() {
        return this.policyBindingDescription;
    }

    public UpdatePolicyBindingRequest setPolicyId(String policyId) {
        this.policyId = policyId;
        return this;
    }
    public String getPolicyId() {
        return this.policyId;
    }

    public UpdatePolicyBindingRequest setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public UpdatePolicyBindingRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public UpdatePolicyBindingRequest setSpeedLimit(String speedLimit) {
        this.speedLimit = speedLimit;
        return this;
    }
    public String getSpeedLimit() {
        return this.speedLimit;
    }

    public static class UpdatePolicyBindingRequestAdvancedOptionsCommonFileSystemDetail extends TeaModel {
        /**
         * <p>The sub-task slice size. Unit: number of files.</p>
         * 
         * <strong>example:</strong>
         * <p>100000</p>
         */
        @NameInMap("FetchSliceSize")
        public Long fetchSliceSize;

        /**
         * <p>Specifies whether to switch to a full backup when an incremental backup fails. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Switches to a full backup upon failure.</li>
         * <li><strong>false</strong>: Does not switch to a full backup upon failure.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("FullOnIncrementFail")
        public Boolean fullOnIncrementFail;

        public static UpdatePolicyBindingRequestAdvancedOptionsCommonFileSystemDetail build(java.util.Map<String, ?> map) throws Exception {
            UpdatePolicyBindingRequestAdvancedOptionsCommonFileSystemDetail self = new UpdatePolicyBindingRequestAdvancedOptionsCommonFileSystemDetail();
            return TeaModel.build(map, self);
        }

        public UpdatePolicyBindingRequestAdvancedOptionsCommonFileSystemDetail setFetchSliceSize(Long fetchSliceSize) {
            this.fetchSliceSize = fetchSliceSize;
            return this;
        }
        public Long getFetchSliceSize() {
            return this.fetchSliceSize;
        }

        public UpdatePolicyBindingRequestAdvancedOptionsCommonFileSystemDetail setFullOnIncrementFail(Boolean fullOnIncrementFail) {
            this.fullOnIncrementFail = fullOnIncrementFail;
            return this;
        }
        public Boolean getFullOnIncrementFail() {
            return this.fullOnIncrementFail;
        }

    }

    public static class UpdatePolicyBindingRequestAdvancedOptionsOssDetail extends TeaModel {
        /**
         * <p>Specifies whether to exclude archive objects from task statistics and failed file lists.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IgnoreArchiveObject")
        public Boolean ignoreArchiveObject;

        /**
         * <p>Specifies whether to delete the inventory file after the backup. This parameter is valid only when an OSS inventory is used. Valid values:</p>
         * <ul>
         * <li><strong>NO_CLEANUP</strong>: Does not delete the file.</li>
         * <li><strong>DELETE_CURRENT</strong>: Deletes the current file.</li>
         * <li><strong>DELETE_CURRENT_AND_PREVIOUS</strong>: Deletes all files.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>NO_CLEANUP</p>
         */
        @NameInMap("InventoryCleanupPolicy")
        public String inventoryCleanupPolicy;

        /**
         * <p>The name of the OSS inventory. If this value is not empty, the OSS inventory is used for performance tuning.</p>
         * <ul>
         * <li>Use an inventory to improve incremental backup performance when backing up more than 100 million OSS objects. Storage fees generated by inventory files are charged separately by OSS.</li>
         * <li>Generating an OSS inventory file takes time. Backups may fail before the inventory file is generated. Wait for the next backup cycle.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>30663060</p>
         */
        @NameInMap("InventoryId")
        public String inventoryId;

        public static UpdatePolicyBindingRequestAdvancedOptionsOssDetail build(java.util.Map<String, ?> map) throws Exception {
            UpdatePolicyBindingRequestAdvancedOptionsOssDetail self = new UpdatePolicyBindingRequestAdvancedOptionsOssDetail();
            return TeaModel.build(map, self);
        }

        public UpdatePolicyBindingRequestAdvancedOptionsOssDetail setIgnoreArchiveObject(Boolean ignoreArchiveObject) {
            this.ignoreArchiveObject = ignoreArchiveObject;
            return this;
        }
        public Boolean getIgnoreArchiveObject() {
            return this.ignoreArchiveObject;
        }

        public UpdatePolicyBindingRequestAdvancedOptionsOssDetail setInventoryCleanupPolicy(String inventoryCleanupPolicy) {
            this.inventoryCleanupPolicy = inventoryCleanupPolicy;
            return this;
        }
        public String getInventoryCleanupPolicy() {
            return this.inventoryCleanupPolicy;
        }

        public UpdatePolicyBindingRequestAdvancedOptionsOssDetail setInventoryId(String inventoryId) {
            this.inventoryId = inventoryId;
            return this;
        }
        public String getInventoryId() {
            return this.inventoryId;
        }

    }

    public static class UpdatePolicyBindingRequestAdvancedOptionsUdmDetail extends TeaModel {
        /**
         * <p>Specifies whether to enable application consistency. Application-consistent snapshots are supported only when all cloud disks are ESSDs.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("AppConsistent")
        public Boolean appConsistent;

        /**
         * <p>The IDs of the cloud disks to be protected. This value is empty when all cloud disks are protected.</p>
         */
        @NameInMap("DiskIdList")
        public java.util.List<String> diskIdList;

        /**
         * <p>Specifies whether to use the Linux FsFreeze mechanism to ensure read consistency of the file system before creating an application-consistent snapshot. This parameter is required when <strong>AppConsistent</strong> is set to <strong>true</strong>. Default value: true.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EnableFsFreeze")
        public Boolean enableFsFreeze;

        /**
         * <p>Specifies whether to configure application-consistent snapshots. This parameter is required when <strong>AppConsistent</strong> is set to <strong>true</strong>. Valid values:</p>
         * <ul>
         * <li>true: Creates application-consistent snapshots.</li>
         * <li>false: Creates file system-consistent snapshots.</li>
         * </ul>
         * <p>Default value: true.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EnableWriters")
        public Boolean enableWriters;

        /**
         * <p>The IDs of the cloud disks that do not need to be protected. This parameter is ignored if DiskIdList is not empty.</p>
         */
        @NameInMap("ExcludeDiskIdList")
        public java.util.List<String> excludeDiskIdList;

        /**
         * <p>The path of the post-thaw script to execute after creating an application-consistent snapshot. This parameter is required when <strong>AppConsistent</strong> is set to <strong>true</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>/tmp/postscript.sh</p>
         */
        @NameInMap("PostScriptPath")
        public String postScriptPath;

        /**
         * <p>The path of the pre-freeze script to execute before creating an application-consistent snapshot. This parameter is required when <strong>AppConsistent</strong> is set to <strong>true</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>/tmp/prescript.sh</p>
         */
        @NameInMap("PreScriptPath")
        public String preScriptPath;

        /**
         * <p>The name of the RAM role configured for creating application-consistent snapshots. This parameter is required when <strong>AppConsistent</strong> is set to <strong>true</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>AliyunECSInstanceForHbrRole</p>
         */
        @NameInMap("RamRoleName")
        public String ramRoleName;

        /**
         * <p>Specifies whether to create a snapshot-consistent group. Snapshot-consistent groups are supported only when all cloud disks are ESSDs.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SnapshotGroup")
        public Boolean snapshotGroup;

        /**
         * <p>The I/O freeze timeout period. Unit: seconds. This parameter is required when <strong>AppConsistent</strong> is set to <strong>true</strong>. Default value: 30.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("TimeoutInSeconds")
        public Long timeoutInSeconds;

        public static UpdatePolicyBindingRequestAdvancedOptionsUdmDetail build(java.util.Map<String, ?> map) throws Exception {
            UpdatePolicyBindingRequestAdvancedOptionsUdmDetail self = new UpdatePolicyBindingRequestAdvancedOptionsUdmDetail();
            return TeaModel.build(map, self);
        }

        public UpdatePolicyBindingRequestAdvancedOptionsUdmDetail setAppConsistent(Boolean appConsistent) {
            this.appConsistent = appConsistent;
            return this;
        }
        public Boolean getAppConsistent() {
            return this.appConsistent;
        }

        public UpdatePolicyBindingRequestAdvancedOptionsUdmDetail setDiskIdList(java.util.List<String> diskIdList) {
            this.diskIdList = diskIdList;
            return this;
        }
        public java.util.List<String> getDiskIdList() {
            return this.diskIdList;
        }

        public UpdatePolicyBindingRequestAdvancedOptionsUdmDetail setEnableFsFreeze(Boolean enableFsFreeze) {
            this.enableFsFreeze = enableFsFreeze;
            return this;
        }
        public Boolean getEnableFsFreeze() {
            return this.enableFsFreeze;
        }

        public UpdatePolicyBindingRequestAdvancedOptionsUdmDetail setEnableWriters(Boolean enableWriters) {
            this.enableWriters = enableWriters;
            return this;
        }
        public Boolean getEnableWriters() {
            return this.enableWriters;
        }

        public UpdatePolicyBindingRequestAdvancedOptionsUdmDetail setExcludeDiskIdList(java.util.List<String> excludeDiskIdList) {
            this.excludeDiskIdList = excludeDiskIdList;
            return this;
        }
        public java.util.List<String> getExcludeDiskIdList() {
            return this.excludeDiskIdList;
        }

        public UpdatePolicyBindingRequestAdvancedOptionsUdmDetail setPostScriptPath(String postScriptPath) {
            this.postScriptPath = postScriptPath;
            return this;
        }
        public String getPostScriptPath() {
            return this.postScriptPath;
        }

        public UpdatePolicyBindingRequestAdvancedOptionsUdmDetail setPreScriptPath(String preScriptPath) {
            this.preScriptPath = preScriptPath;
            return this;
        }
        public String getPreScriptPath() {
            return this.preScriptPath;
        }

        public UpdatePolicyBindingRequestAdvancedOptionsUdmDetail setRamRoleName(String ramRoleName) {
            this.ramRoleName = ramRoleName;
            return this;
        }
        public String getRamRoleName() {
            return this.ramRoleName;
        }

        public UpdatePolicyBindingRequestAdvancedOptionsUdmDetail setSnapshotGroup(Boolean snapshotGroup) {
            this.snapshotGroup = snapshotGroup;
            return this;
        }
        public Boolean getSnapshotGroup() {
            return this.snapshotGroup;
        }

        public UpdatePolicyBindingRequestAdvancedOptionsUdmDetail setTimeoutInSeconds(Long timeoutInSeconds) {
            this.timeoutInSeconds = timeoutInSeconds;
            return this;
        }
        public Long getTimeoutInSeconds() {
            return this.timeoutInSeconds;
        }

    }

    public static class UpdatePolicyBindingRequestAdvancedOptions extends TeaModel {
        /**
         * <p>The details of the large-scale file system backup.</p>
         */
        @NameInMap("CommonFileSystemDetail")
        public UpdatePolicyBindingRequestAdvancedOptionsCommonFileSystemDetail commonFileSystemDetail;

        /**
         * <p>The details of the OSS backup.</p>
         */
        @NameInMap("OssDetail")
        public UpdatePolicyBindingRequestAdvancedOptionsOssDetail ossDetail;

        /**
         * <p>The details of the ECS instance backup.</p>
         */
        @NameInMap("UdmDetail")
        public UpdatePolicyBindingRequestAdvancedOptionsUdmDetail udmDetail;

        public static UpdatePolicyBindingRequestAdvancedOptions build(java.util.Map<String, ?> map) throws Exception {
            UpdatePolicyBindingRequestAdvancedOptions self = new UpdatePolicyBindingRequestAdvancedOptions();
            return TeaModel.build(map, self);
        }

        public UpdatePolicyBindingRequestAdvancedOptions setCommonFileSystemDetail(UpdatePolicyBindingRequestAdvancedOptionsCommonFileSystemDetail commonFileSystemDetail) {
            this.commonFileSystemDetail = commonFileSystemDetail;
            return this;
        }
        public UpdatePolicyBindingRequestAdvancedOptionsCommonFileSystemDetail getCommonFileSystemDetail() {
            return this.commonFileSystemDetail;
        }

        public UpdatePolicyBindingRequestAdvancedOptions setOssDetail(UpdatePolicyBindingRequestAdvancedOptionsOssDetail ossDetail) {
            this.ossDetail = ossDetail;
            return this;
        }
        public UpdatePolicyBindingRequestAdvancedOptionsOssDetail getOssDetail() {
            return this.ossDetail;
        }

        public UpdatePolicyBindingRequestAdvancedOptions setUdmDetail(UpdatePolicyBindingRequestAdvancedOptionsUdmDetail udmDetail) {
            this.udmDetail = udmDetail;
            return this;
        }
        public UpdatePolicyBindingRequestAdvancedOptionsUdmDetail getUdmDetail() {
            return this.udmDetail;
        }

    }

}
