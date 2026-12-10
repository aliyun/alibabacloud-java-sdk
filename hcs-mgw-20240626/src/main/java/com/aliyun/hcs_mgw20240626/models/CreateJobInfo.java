// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hcs_mgw20240626.models;

import com.aliyun.tea.*;

public class CreateJobInfo extends TeaModel {
    /**
     * <p>Specifies whether to migrate appendable files as normal or multipart files. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AppendableToNormal")
    public Boolean appendableToNormal;

    /**
     * <p>The audit method.</p>
     */
    @NameInMap("Audit")
    public Audit audit;

    /**
     * <p>Specifies whether to convert the symbolic link target. When the source and destination data addresses are OSS to local, local to OSS, or local to local, you can specify this parameter to convert the symbolic link target so that the migrated symbolic links can be accessed normally.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ConvertSymlinkTarget")
    public Boolean convertSymlinkTarget;

    /**
     * <p>Specifies whether to create a migration report.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("CreateReport")
    public Boolean createReport;

    /**
     * <p>The destination data address name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test_dest_address</p>
     */
    @NameInMap("DestAddress")
    public String destAddress;

    /**
     * <p>Specifies whether the task is an incremental synchronization task. Set this parameter to true for synchronization tasks. If this is an incremental task, the source data address must have QueueConfig configured. Default value: false.</p>
     */
    @NameInMap("EnableIncrement")
    public Boolean enableIncrement;

    /**
     * <p>Specifies whether to migrate multiple versions. Multi-version migration is not supported.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("EnableMultiVersioning")
    public Boolean enableMultiVersioning;

    /**
     * <p>The filter rule.</p>
     */
    @NameInMap("FilterRule")
    public FilterRule filterRule;

    /**
     * <p>The task throttling.</p>
     */
    @NameInMap("ImportQos")
    public ImportQos importQos;

    /**
     * <p>The task name. Valid values: lowercase letters, digits, and special characters such as hyphens (-) and underscores (<em>). The name must be 3 to 63 characters in length, case-sensitive, and UTF-8 encoded. It cannot start with a hyphen (-) or an underscore (</em>), and cannot be empty.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test_name</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The file overwrite mode. Valid values:</p>
     * <ul>
     * <li>never: Do not overwrite.</li>
     * <li>always: Overwrite.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>always</p>
     */
    @NameInMap("OverwriteMode")
    public String overwriteMode;

    /**
     * <p>The parent task ID. You can specify the parent task ID when you create a subtask to retry failed files.</p>
     * 
     * <strong>example:</strong>
     * <p>6af62558-970d-4f44-8663-4e297170fd6a</p>
     */
    @NameInMap("ParentVersion")
    public String parentVersion;

    /**
     * <p>The scheduling rule.</p>
     */
    @NameInMap("ScheduleRule")
    public ScheduleRule scheduleRule;

    /**
     * <p>The source data address name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test_src_address</p>
     */
    @NameInMap("SrcAddress")
    public String srcAddress;

    /**
     * <p>The tags in key-value format. Allowed characters: uppercase and lowercase letters, digits, and special characters such as hyphens (-), underscores (_), and commas (,). Maximum length: 1,024 characters.</p>
     * 
     * <strong>example:</strong>
     * <p>K1:V1,K2:V2</p>
     */
    @NameInMap("Tags")
    public String tags;

    /**
     * <p>The storage class of the destination file. The destination address must be OSS. Valid values: Standard, IA, Archive, ColdArchive, and DeepColdArchive.</p>
     * 
     * <strong>example:</strong>
     * <p>Standard</p>
     */
    @NameInMap("TargetStorageClass")
    public String targetStorageClass;

    /**
     * <p>The file transfer mode. Valid values:</p>
     * <ul>
     * <li>all: Full transfer.</li>
     * <li>lastmodified: Incremental transfer.
     * You can combine OverwriteMode and TransferMode as follows:</li>
     * <li>always and all: Force overwrite.</li>
     * <li>always and lastmodified: Overwrite based on the last modified time of the file.</li>
     * <li>never and empty value: Do not overwrite files with the same name.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>all</p>
     */
    @NameInMap("TransferMode")
    public String transferMode;

    /**
     * <p>Specifies whether to retain the last modified time. Default value: true.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("WithLastModifyTime")
    public Boolean withLastModifyTime;

    /**
     * <p>Specifies whether to migrate the storage class property. This is only allowed for OSS-to-OSS migration.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("WithStorageClass")
    public Boolean withStorageClass;

    public static CreateJobInfo build(java.util.Map<String, ?> map) throws Exception {
        CreateJobInfo self = new CreateJobInfo();
        return TeaModel.build(map, self);
    }

    public CreateJobInfo setAppendableToNormal(Boolean appendableToNormal) {
        this.appendableToNormal = appendableToNormal;
        return this;
    }
    public Boolean getAppendableToNormal() {
        return this.appendableToNormal;
    }

    public CreateJobInfo setAudit(Audit audit) {
        this.audit = audit;
        return this;
    }
    public Audit getAudit() {
        return this.audit;
    }

    public CreateJobInfo setConvertSymlinkTarget(Boolean convertSymlinkTarget) {
        this.convertSymlinkTarget = convertSymlinkTarget;
        return this;
    }
    public Boolean getConvertSymlinkTarget() {
        return this.convertSymlinkTarget;
    }

    public CreateJobInfo setCreateReport(Boolean createReport) {
        this.createReport = createReport;
        return this;
    }
    public Boolean getCreateReport() {
        return this.createReport;
    }

    public CreateJobInfo setDestAddress(String destAddress) {
        this.destAddress = destAddress;
        return this;
    }
    public String getDestAddress() {
        return this.destAddress;
    }

    public CreateJobInfo setEnableIncrement(Boolean enableIncrement) {
        this.enableIncrement = enableIncrement;
        return this;
    }
    public Boolean getEnableIncrement() {
        return this.enableIncrement;
    }

    public CreateJobInfo setEnableMultiVersioning(Boolean enableMultiVersioning) {
        this.enableMultiVersioning = enableMultiVersioning;
        return this;
    }
    public Boolean getEnableMultiVersioning() {
        return this.enableMultiVersioning;
    }

    public CreateJobInfo setFilterRule(FilterRule filterRule) {
        this.filterRule = filterRule;
        return this;
    }
    public FilterRule getFilterRule() {
        return this.filterRule;
    }

    public CreateJobInfo setImportQos(ImportQos importQos) {
        this.importQos = importQos;
        return this;
    }
    public ImportQos getImportQos() {
        return this.importQos;
    }

    public CreateJobInfo setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateJobInfo setOverwriteMode(String overwriteMode) {
        this.overwriteMode = overwriteMode;
        return this;
    }
    public String getOverwriteMode() {
        return this.overwriteMode;
    }

    public CreateJobInfo setParentVersion(String parentVersion) {
        this.parentVersion = parentVersion;
        return this;
    }
    public String getParentVersion() {
        return this.parentVersion;
    }

    public CreateJobInfo setScheduleRule(ScheduleRule scheduleRule) {
        this.scheduleRule = scheduleRule;
        return this;
    }
    public ScheduleRule getScheduleRule() {
        return this.scheduleRule;
    }

    public CreateJobInfo setSrcAddress(String srcAddress) {
        this.srcAddress = srcAddress;
        return this;
    }
    public String getSrcAddress() {
        return this.srcAddress;
    }

    public CreateJobInfo setTags(String tags) {
        this.tags = tags;
        return this;
    }
    public String getTags() {
        return this.tags;
    }

    public CreateJobInfo setTargetStorageClass(String targetStorageClass) {
        this.targetStorageClass = targetStorageClass;
        return this;
    }
    public String getTargetStorageClass() {
        return this.targetStorageClass;
    }

    public CreateJobInfo setTransferMode(String transferMode) {
        this.transferMode = transferMode;
        return this;
    }
    public String getTransferMode() {
        return this.transferMode;
    }

    public CreateJobInfo setWithLastModifyTime(Boolean withLastModifyTime) {
        this.withLastModifyTime = withLastModifyTime;
        return this;
    }
    public Boolean getWithLastModifyTime() {
        return this.withLastModifyTime;
    }

    public CreateJobInfo setWithStorageClass(Boolean withStorageClass) {
        this.withStorageClass = withStorageClass;
        return this;
    }
    public Boolean getWithStorageClass() {
        return this.withStorageClass;
    }

}
