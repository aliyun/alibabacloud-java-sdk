// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class CreateBackupJobShrinkRequest extends TeaModel {
    /**
     * <p>The backup type. This parameter is required when SourceType is set to UDM_ECS. Valid values:</p>
     * <ul>
     * <li><strong>COMPLETE</strong>: full backup.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>COMPLETE</p>
     */
    @NameInMap("BackupType")
    public String backupType;

    /**
     * <p>Not required.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>Not required.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("ContainerClusterId")
    public String containerClusterId;

    /**
     * <p>Not required.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("ContainerResources")
    public String containerResources;

    /**
     * <p>The name of the RAM role created in the original account for the cross-account backup managed by the current account.</p>
     * 
     * <strong>example:</strong>
     * <p>BackupRole</p>
     */
    @NameInMap("CrossAccountRoleName")
    public String crossAccountRoleName;

    /**
     * <p>The cross-account backup type. Valid values: </p>
     * <ul>
     * <li>SELF_ACCOUNT: backup within the current account.</li>
     * <li>CROSS_ACCOUNT: cross-account backup.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>SELF_ACCOUNT</p>
     */
    @NameInMap("CrossAccountType")
    public String crossAccountType;

    /**
     * <p>The ID of the original account for the cross-account backup managed by the current account.</p>
     * 
     * <strong>example:</strong>
     * <p>158975xxxxxx4625</p>
     */
    @NameInMap("CrossAccountUserId")
    public Long crossAccountUserId;

    /**
     * <p>The details of the backup job. This parameter is required when <strong>SourceType</strong> is set to <strong>UDM_ECS</strong>.
     * The value is a JSON character string.</p>
     * <ul>
     * <li>doCopy: Specifies whether to enable cross-region replication.</li>
     * <li>destinationRegionId: The destination region for cross-region replication.</li>
     * <li>destinationRetention: The retention period of copy backup points for cross-region replication.</li>
     * <li>diskIdList: The IDs of the cloud disks to be backed up. If this parameter is left empty, all cloud disks are backed up.</li>
     * <li>snapshotGroup: Specifies whether to use a consistent snapshot group. This takes effect only when all cloud disks of the instance are ESSDs.</li>
     * <li>appConsistent: Specifies whether to enable application consistency. This parameter must be used together with the preScriptPath and postScriptPath parameters.</li>
     * <li>preScriptPath: The path of the pre-freeze script.</li>
     * <li>postScriptPath: The path of the post-thaw script.</li>
     * <li>enableWriters: This parameter is required only when <strong>AppConsistent</strong> is set to <strong>true</strong>. Specifies whether to configure the Settings for application-consistent snapshots. Default value: true.<ul>
     * <li>true: creates an application-consistent snapshot.</li>
     * <li>false: creates a file system-consistent snapshot.</li>
     * </ul>
     * </li>
     * <li>enableFsFreeze: This parameter is required only when <strong>AppConsistent</strong> is set to <strong>true</strong>. Specifies whether to use the FsFreeze mechanism of Linux to ensure read consistency of the file system before an application-consistent snapshot is created. Default value: true.</li>
     * <li>timeoutSeconds: This parameter is required only when <strong>AppConsistent</strong> is set to <strong>true</strong>. The I/O freeze timeout period. Default value: 30. Unit: seconds.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;doCopy&quot;: false,
     *     &quot;destinationRegionId&quot;: &quot;&quot;,
     *     &quot;destinationRetention&quot;: null,
     *     &quot;diskIdList&quot;: [],
     *     &quot;snapshotGroup&quot;: false,
     *     &quot;appConsistent&quot;: false,
     *     &quot;enableWriters&quot;: true,
     *     &quot;preScriptPath&quot;: &quot;&quot;,
     *     &quot;postScriptPath&quot;: &quot;&quot;,
     *     &quot;enableFsFreeze&quot;: true,
     *     &quot;timeoutInSeconds&quot;: 60
     * }</p>
     */
    @NameInMap("Detail")
    public String detailShrink;

    /**
     * <p>The paths to be excluded from the backup. All files in the specified paths are not backed up. This parameter does not take effect when <strong>SourceType</strong> is set to <strong>UDM_ECS</strong>. The value can be up to 255 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;/var&quot;, &quot;/proc&quot;]</p>
     */
    @NameInMap("Exclude")
    public String exclude;

    /**
     * <p>The paths to be backed up. All files in the specified paths are backed up. This parameter does not take effect when <strong>SourceType</strong> is set to <strong>UDM_ECS</strong>. The value can be up to 255 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;/home/alice/<em>.pdf&quot;, &quot;/home/bob/</em>.txt&quot;]</p>
     */
    @NameInMap("Include")
    public String include;

    /**
     * <p>Set this parameter to false or leave it empty.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("InitiatedByAck")
    public Boolean initiatedByAck;

    /**
     * <p>The ECS instance ID. This parameter is required when <strong>SourceType</strong> is set to <strong>UDM_ECS</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>i-bp1xxxxxxxxxxxxxxysm</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The name of the backup job.</p>
     * 
     * <strong>example:</strong>
     * <p>k8s-backup-infra-20220131150046-hbr</p>
     */
    @NameInMap("JobName")
    public String jobName;

    /**
     * <p>Not required.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("Options")
    public String options;

    /**
     * <p>The retention period of the backup. Unit: days. Valid values: 1 to 364635, which is approximately 999 years. A value of -1 indicates that the backup never expires. If you set this parameter to 0 or other invalid values, the request is rejected and a BadRequest error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>15</p>
     */
    @NameInMap("Retention")
    public Long retention;

    /**
     * <p>The type of the data source. Valid values:</p>
     * <ul>
     * <li><strong>UDM_ECS</strong>: full backup of an ECS instance.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>UDM_ECS</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    /**
     * <p>The throttling for backup traffic. This parameter does not take effect when <strong>SourceType</strong> is set to <strong>UDM_ECS</strong>. The format is <code>{start}|{end}|{bandwidth}</code>. Separate multiple throttling configurations with vertical bars (|). The time periods of different configurations cannot overlap.</p>
     * <ul>
     * <li><strong>start</strong>: The start hour.</li>
     * <li><strong>end</strong>: The end hour.</li>
     * <li><strong>bandwidth</strong>: The bandwidth limit. Unit: KB/s.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0|24|1024</p>
     */
    @NameInMap("SpeedLimit")
    public String speedLimit;

    /**
     * <p>The ID of the backup vault.
     * This parameter is not required when SourceType is set to UDM_ECS.</p>
     * 
     * <strong>example:</strong>
     * <p>v-000xxxxxxxxxxxxxxy1v</p>
     */
    @NameInMap("VaultId")
    public String vaultId;

    public static CreateBackupJobShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateBackupJobShrinkRequest self = new CreateBackupJobShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateBackupJobShrinkRequest setBackupType(String backupType) {
        this.backupType = backupType;
        return this;
    }
    public String getBackupType() {
        return this.backupType;
    }

    public CreateBackupJobShrinkRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public CreateBackupJobShrinkRequest setContainerClusterId(String containerClusterId) {
        this.containerClusterId = containerClusterId;
        return this;
    }
    public String getContainerClusterId() {
        return this.containerClusterId;
    }

    public CreateBackupJobShrinkRequest setContainerResources(String containerResources) {
        this.containerResources = containerResources;
        return this;
    }
    public String getContainerResources() {
        return this.containerResources;
    }

    public CreateBackupJobShrinkRequest setCrossAccountRoleName(String crossAccountRoleName) {
        this.crossAccountRoleName = crossAccountRoleName;
        return this;
    }
    public String getCrossAccountRoleName() {
        return this.crossAccountRoleName;
    }

    public CreateBackupJobShrinkRequest setCrossAccountType(String crossAccountType) {
        this.crossAccountType = crossAccountType;
        return this;
    }
    public String getCrossAccountType() {
        return this.crossAccountType;
    }

    public CreateBackupJobShrinkRequest setCrossAccountUserId(Long crossAccountUserId) {
        this.crossAccountUserId = crossAccountUserId;
        return this;
    }
    public Long getCrossAccountUserId() {
        return this.crossAccountUserId;
    }

    public CreateBackupJobShrinkRequest setDetailShrink(String detailShrink) {
        this.detailShrink = detailShrink;
        return this;
    }
    public String getDetailShrink() {
        return this.detailShrink;
    }

    public CreateBackupJobShrinkRequest setExclude(String exclude) {
        this.exclude = exclude;
        return this;
    }
    public String getExclude() {
        return this.exclude;
    }

    public CreateBackupJobShrinkRequest setInclude(String include) {
        this.include = include;
        return this;
    }
    public String getInclude() {
        return this.include;
    }

    public CreateBackupJobShrinkRequest setInitiatedByAck(Boolean initiatedByAck) {
        this.initiatedByAck = initiatedByAck;
        return this;
    }
    public Boolean getInitiatedByAck() {
        return this.initiatedByAck;
    }

    public CreateBackupJobShrinkRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public CreateBackupJobShrinkRequest setJobName(String jobName) {
        this.jobName = jobName;
        return this;
    }
    public String getJobName() {
        return this.jobName;
    }

    public CreateBackupJobShrinkRequest setOptions(String options) {
        this.options = options;
        return this;
    }
    public String getOptions() {
        return this.options;
    }

    public CreateBackupJobShrinkRequest setRetention(Long retention) {
        this.retention = retention;
        return this;
    }
    public Long getRetention() {
        return this.retention;
    }

    public CreateBackupJobShrinkRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public CreateBackupJobShrinkRequest setSpeedLimit(String speedLimit) {
        this.speedLimit = speedLimit;
        return this;
    }
    public String getSpeedLimit() {
        return this.speedLimit;
    }

    public CreateBackupJobShrinkRequest setVaultId(String vaultId) {
        this.vaultId = vaultId;
        return this;
    }
    public String getVaultId() {
        return this.vaultId;
    }

}
