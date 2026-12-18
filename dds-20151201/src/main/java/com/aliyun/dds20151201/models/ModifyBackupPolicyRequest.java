// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dds20151201.models;

import com.aliyun.tea.*;

public class ModifyBackupPolicyRequest extends TeaModel {
    /**
     * <p>The backup frequency of high-frequency backups. Valid values:</p>
     * <ul>
     * <li><strong>-1</strong>: disables high-frequency backup.</li>
     * <li><strong>30</strong>: every 30 minutes.</li>
     * <li><strong>60</strong>: every 1 hour.</li>
     * <li><strong>120</strong>: every 2 hours.</li>
     * <li><strong>180</strong>: every 3 hours.</li>
     * <li><strong>240</strong>: every 4 hours.</li>
     * <li><strong>360</strong>: every 6 hours.</li>
     * <li><strong>480</strong>: every 8 hours.</li>
     * <li><strong>720</strong>: every 12 hours.</li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>If <strong>SnapshotBackupType</strong> is set to <strong>Standard</strong>, this parameter must be set to <strong>-1</strong>.</li>
     * <li>If <strong>SnapshotBackupType</strong> is set to <strong>Flash</strong> and this parameter is set to a value greater than 0, high-frequency backup takes effect.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>-1</p>
     */
    @NameInMap("BackupInterval")
    public String backupInterval;

    /**
     * <p>The number of days for which full backups are retained.</p>
     * <blockquote>
     * <ul>
     * <li>For users who registered before September 10, 2021, the default retention period is 7 days.</li>
     * <li>For users who registered on or after September 10, 2021, the default retention period is 30 days.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("BackupRetentionPeriod")
    public Long backupRetentionPeriod;

    /**
     * <p>The data retention policy for backups. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: deletes all backup sets of the instance immediately after the instance is released.</li>
     * <li><strong>1</strong>: automatically creates a backup when the instance is released and retains the backup set for long-term retention (LTR).</li>
     * <li><strong>2</strong>: automatically creates a backup when the instance is released and retains all backup sets of the cluster for long-term retention (LTR).</li>
     * </ul>
     * <p>For more information, see <a href="https://help.aliyun.com/document_detail/2779111.html">Long-term retention backup</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("BackupRetentionPolicyOnClusterDeletion")
    public Integer backupRetentionPolicyOnClusterDeletion;

    /**
     * <p>The backup cycle for cross-region backup. Valid values:</p>
     * <ol>
     * <li>Monday: Monday.</li>
     * <li>Tuesday: Tuesday.</li>
     * <li>Wednesday: Wednesday.</li>
     * <li>Thursday: Thursday.</li>
     * <li>Friday: Friday.</li>
     * <li>Saturday: Saturday.</li>
     * <li>Sunday: Sunday.</li>
     * </ol>
     * <blockquote>
     * <p>This parameter is required for cross-region backup.</p>
     * <ul>
     * <li>Separate multiple values with commas (,).</li>
     * <li>If the backup is set to standard backup, this value must be a subset of the backup cycle specified by PreferredBackupPeriod.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>Monday,Tuesday,Wednesday,Thursday,Friday,Saturday,Sunday</p>
     */
    @NameInMap("CrossBackupPeriod")
    public String crossBackupPeriod;

    /**
     * <p>The operation policy for cross-region backup. Valid values:</p>
     * <ul>
     * <li><strong>update</strong>: modifies the cross-region backup policy.</li>
     * <li><strong>delete</strong>: deletes the cross-region backup policy.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is required for cross-region backup.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>update</p>
     */
    @NameInMap("CrossBackupType")
    public String crossBackupType;

    /**
     * <p>The retention type for cross-region log backups. Valid values:</p>
     * <ul>
     * <li><strong>delay</strong>: retains backups for a specified period.</li>
     * <li><strong>never</strong>: never expires.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is required for cross-region backup.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>delay</p>
     */
    @NameInMap("CrossLogRetentionType")
    public String crossLogRetentionType;

    /**
     * <p>The retention period for cross-region log backups. Valid values: 3 to 1825 days. The value must be less than or equal to the value of CrossRetentionValue.</p>
     * <blockquote>
     * <p>This parameter is required for cross-region backup.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("CrossLogRetentionValue")
    public Integer crossLogRetentionValue;

    /**
     * <p>The retention type for cross-region backup. Valid values:</p>
     * <ul>
     * <li><strong>delay</strong>: retains backups for a specified period.</li>
     * <li><strong>never</strong>: never expires.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is required for cross-region backup.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>delay</p>
     */
    @NameInMap("CrossRetentionType")
    public String crossRetentionType;

    /**
     * <p>The retention period for cross-region backup. Valid values: 3 to 1825 days.</p>
     * <blockquote>
     * <ul>
     * <li>This parameter is required for cross-region backup.</li>
     * <li>This parameter is required and must be specified when CrossRetentionType is set to delay.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>7</p>
     */
    @NameInMap("CrossRetentionValue")
    public Integer crossRetentionValue;

    /**
     * <p>The instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dds-bp16cb162771****</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>The region where backups are stored.</p>
     * <blockquote>
     * <p>This parameter is required for cross-region backup.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("DestRegion")
    public String destRegion;

    /**
     * <p>Specifies whether to enable log backup. Valid values:</p>
     * <ul>
     * <li><p><strong>0</strong>: disables log backup. This is the default value.</p>
     * </li>
     * <li><p><strong>1</strong>: enables log backup.</p>
     * <blockquote>
     * <p>Notice: You cannot disable log backup for sharded cluster instances.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("EnableBackupLog")
    public Long enableBackupLog;

    /**
     * <p>Specifies whether to enable cross-region log backup.</p>
     * <blockquote>
     * <p>This parameter is required for cross-region backup.</p>
     * <ul>
     * <li>1: enables cross-region log backup. For sharded cluster instances, this parameter must be set to 1. For replica set instances, this parameter must be set to 1 if you want to support cross-region point-in-time recovery.</li>
     * <li>0: disables cross-region log backup.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("EnableCrossLogBackup")
    public Integer enableCrossLogBackup;

    /**
     * <p>The number of days for which high-frequency backups are retained. Before you use this parameter, make sure that the BackupInterval parameter is specified. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("HighFrequencyBackupRetention")
    public Long highFrequencyBackupRetention;

    /**
     * <p>The instance type. Valid values:</p>
     * <ul>
     * <li><strong>replicate</strong>: replica set instance.</li>
     * <li><strong>sharding</strong>: sharded cluster instance.</li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>This parameter is required when the backup recovery type is set to rebuilding a deleted instance.</li>
     * <li>This parameter is required when the backup recovery type is set to cloning from a cross-region backup.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>replicate</p>
     */
    @NameInMap("InstanceType")
    public String instanceType;

    /**
     * <p>The number of days for which log backups are retained. Default value: 7.</p>
     * <p>Valid values: 7 to 730.</p>
     * 
     * <strong>example:</strong>
     * <p>7</p>
     */
    @NameInMap("LogBackupRetentionPeriod")
    public Long logBackupRetentionPeriod;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The backup cycle. Valid values:</p>
     * <ul>
     * <li><strong>Monday</strong>: Monday.</li>
     * <li><strong>Tuesday</strong>: Tuesday.</li>
     * <li><strong>Wednesday</strong>: Wednesday.</li>
     * <li><strong>Thursday</strong>: Thursday.</li>
     * <li><strong>Friday</strong>: Friday.</li>
     * <li><strong>Saturday</strong>: Saturday.</li>
     * <li><strong>Sunday</strong>: Sunday.</li>
     * </ul>
     * <blockquote>
     * <p>Notice: To ensure data security, back up your MongoDB instance at least twice a week.</p>
     * </blockquote>
     * <blockquote>
     * <p>Separate multiple values with commas (,).</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>Monday,Wednesday,Friday,Sunday</p>
     */
    @NameInMap("PreferredBackupPeriod")
    public String preferredBackupPeriod;

    /**
     * <p>The time period during which backups are performed. The format is <i>HH:mm</i>Z-<i>HH:mm</i>Z (UTC).</p>
     * <blockquote>
     * <p>The time window is limited to 1 hour.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>03:00Z-04:00Z</p>
     */
    @NameInMap("PreferredBackupTime")
    public String preferredBackupTime;

    /**
     * <p>Specifies whether to enable hourly sparse backup. Valid values:</p>
     * <ul>
     * <li><p>true: If the backup frequency is set to minutes, all snapshots taken within 1 hour before the current time are retained. For snapshots taken more than 1 hour but within 24 hours before the current time, only the first snapshot taken after each hour is retained.</p>
     * </li>
     * <li><p>false: All snapshots taken within the high-frequency backup retention period are retained.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("PreserveOneEachHour")
    public Boolean preserveOneEachHour;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The snapshot backup type. Valid values:</p>
     * <ul>
     * <li><strong>Flash</strong>: backup within seconds.</li>
     * <li><strong>Standard</strong>: standard backup. This is the default value.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Standard</p>
     */
    @NameInMap("SnapshotBackupType")
    public String snapshotBackupType;

    /**
     * <p>The region where the instance resides.</p>
     * <blockquote>
     * <ul>
     * <li>This parameter is required to recover a deleted instance.</li>
     * <li>This parameter is required for cross-region backup.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("SrcRegion")
    public String srcRegion;

    public static ModifyBackupPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyBackupPolicyRequest self = new ModifyBackupPolicyRequest();
        return TeaModel.build(map, self);
    }

    public ModifyBackupPolicyRequest setBackupInterval(String backupInterval) {
        this.backupInterval = backupInterval;
        return this;
    }
    public String getBackupInterval() {
        return this.backupInterval;
    }

    public ModifyBackupPolicyRequest setBackupRetentionPeriod(Long backupRetentionPeriod) {
        this.backupRetentionPeriod = backupRetentionPeriod;
        return this;
    }
    public Long getBackupRetentionPeriod() {
        return this.backupRetentionPeriod;
    }

    public ModifyBackupPolicyRequest setBackupRetentionPolicyOnClusterDeletion(Integer backupRetentionPolicyOnClusterDeletion) {
        this.backupRetentionPolicyOnClusterDeletion = backupRetentionPolicyOnClusterDeletion;
        return this;
    }
    public Integer getBackupRetentionPolicyOnClusterDeletion() {
        return this.backupRetentionPolicyOnClusterDeletion;
    }

    public ModifyBackupPolicyRequest setCrossBackupPeriod(String crossBackupPeriod) {
        this.crossBackupPeriod = crossBackupPeriod;
        return this;
    }
    public String getCrossBackupPeriod() {
        return this.crossBackupPeriod;
    }

    public ModifyBackupPolicyRequest setCrossBackupType(String crossBackupType) {
        this.crossBackupType = crossBackupType;
        return this;
    }
    public String getCrossBackupType() {
        return this.crossBackupType;
    }

    public ModifyBackupPolicyRequest setCrossLogRetentionType(String crossLogRetentionType) {
        this.crossLogRetentionType = crossLogRetentionType;
        return this;
    }
    public String getCrossLogRetentionType() {
        return this.crossLogRetentionType;
    }

    public ModifyBackupPolicyRequest setCrossLogRetentionValue(Integer crossLogRetentionValue) {
        this.crossLogRetentionValue = crossLogRetentionValue;
        return this;
    }
    public Integer getCrossLogRetentionValue() {
        return this.crossLogRetentionValue;
    }

    public ModifyBackupPolicyRequest setCrossRetentionType(String crossRetentionType) {
        this.crossRetentionType = crossRetentionType;
        return this;
    }
    public String getCrossRetentionType() {
        return this.crossRetentionType;
    }

    public ModifyBackupPolicyRequest setCrossRetentionValue(Integer crossRetentionValue) {
        this.crossRetentionValue = crossRetentionValue;
        return this;
    }
    public Integer getCrossRetentionValue() {
        return this.crossRetentionValue;
    }

    public ModifyBackupPolicyRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public ModifyBackupPolicyRequest setDestRegion(String destRegion) {
        this.destRegion = destRegion;
        return this;
    }
    public String getDestRegion() {
        return this.destRegion;
    }

    public ModifyBackupPolicyRequest setEnableBackupLog(Long enableBackupLog) {
        this.enableBackupLog = enableBackupLog;
        return this;
    }
    public Long getEnableBackupLog() {
        return this.enableBackupLog;
    }

    public ModifyBackupPolicyRequest setEnableCrossLogBackup(Integer enableCrossLogBackup) {
        this.enableCrossLogBackup = enableCrossLogBackup;
        return this;
    }
    public Integer getEnableCrossLogBackup() {
        return this.enableCrossLogBackup;
    }

    public ModifyBackupPolicyRequest setHighFrequencyBackupRetention(Long highFrequencyBackupRetention) {
        this.highFrequencyBackupRetention = highFrequencyBackupRetention;
        return this;
    }
    public Long getHighFrequencyBackupRetention() {
        return this.highFrequencyBackupRetention;
    }

    public ModifyBackupPolicyRequest setInstanceType(String instanceType) {
        this.instanceType = instanceType;
        return this;
    }
    public String getInstanceType() {
        return this.instanceType;
    }

    public ModifyBackupPolicyRequest setLogBackupRetentionPeriod(Long logBackupRetentionPeriod) {
        this.logBackupRetentionPeriod = logBackupRetentionPeriod;
        return this;
    }
    public Long getLogBackupRetentionPeriod() {
        return this.logBackupRetentionPeriod;
    }

    public ModifyBackupPolicyRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public ModifyBackupPolicyRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public ModifyBackupPolicyRequest setPreferredBackupPeriod(String preferredBackupPeriod) {
        this.preferredBackupPeriod = preferredBackupPeriod;
        return this;
    }
    public String getPreferredBackupPeriod() {
        return this.preferredBackupPeriod;
    }

    public ModifyBackupPolicyRequest setPreferredBackupTime(String preferredBackupTime) {
        this.preferredBackupTime = preferredBackupTime;
        return this;
    }
    public String getPreferredBackupTime() {
        return this.preferredBackupTime;
    }

    public ModifyBackupPolicyRequest setPreserveOneEachHour(Boolean preserveOneEachHour) {
        this.preserveOneEachHour = preserveOneEachHour;
        return this;
    }
    public Boolean getPreserveOneEachHour() {
        return this.preserveOneEachHour;
    }

    public ModifyBackupPolicyRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public ModifyBackupPolicyRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public ModifyBackupPolicyRequest setSnapshotBackupType(String snapshotBackupType) {
        this.snapshotBackupType = snapshotBackupType;
        return this;
    }
    public String getSnapshotBackupType() {
        return this.snapshotBackupType;
    }

    public ModifyBackupPolicyRequest setSrcRegion(String srcRegion) {
        this.srcRegion = srcRegion;
        return this;
    }
    public String getSrcRegion() {
        return this.srcRegion;
    }

}
