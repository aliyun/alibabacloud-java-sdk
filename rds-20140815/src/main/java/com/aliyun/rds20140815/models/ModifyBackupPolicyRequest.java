// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class ModifyBackupPolicyRequest extends TeaModel {
    /**
     * <p>The list of advanced data backup policies.</p>
     */
    @NameInMap("AdvancedDataPolicies")
    public java.util.List<ModifyBackupPolicyRequestAdvancedDataPolicies> advancedDataPolicies;

    /**
     * <p>The list of advanced log backup policies.</p>
     */
    @NameInMap("AdvancedLogPolicies")
    public java.util.List<ModifyBackupPolicyRequestAdvancedLogPolicies> advancedLogPolicies;

    /**
     * <p>The number of archive backups to retain. Default value: <strong>1</strong>. Valid values:</p>
     * <ul>
     * <li>If <strong>ArchiveBackupKeepPolicy</strong> is set to <strong>ByMonth</strong>, valid values are <strong>1</strong> to <strong>31</strong>.</li>
     * <li>If <strong>ArchiveBackupKeepPolicy</strong> is set to <strong>ByWeek</strong>, valid values are <strong>1</strong> to <strong>7</strong>.</li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>If <strong>ArchiveBackupKeepPolicy</strong> is set to <strong>KeepAll</strong>, you do not need to specify this parameter.</li>
     * <li>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ArchiveBackupKeepCount")
    public Integer archiveBackupKeepCount;

    /**
     * <p>The retention period of archive backups. The number of backups that can be retained within this period is determined by <strong>ArchiveBackupKeepCount</strong>. Default value: <strong>0</strong>. Valid values:</p>
     * <ul>
     * <li><strong>ByMonth</strong>: month</li>
     * <li><strong>ByWeek</strong>: week</li>
     * <li><strong>KeepAll</strong>: all</li>
     * </ul>
     * <blockquote>
     * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>ByMonth</p>
     */
    @NameInMap("ArchiveBackupKeepPolicy")
    public String archiveBackupKeepPolicy;

    /**
     * <p>The number of days for which archive backups are retained. Default value: <strong>0</strong>, which indicates that archive backup is disabled. Valid values: <strong>30</strong> to <strong>1095</strong>.</p>
     * <blockquote>
     * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>365</p>
     */
    @NameInMap("ArchiveBackupRetentionPeriod")
    public String archiveBackupRetentionPeriod;

    /**
     * <p>The snapshot backup frequency. Valid values:</p>
     * <ul>
     * <li><strong>15</strong>: 15 minutes.</li>
     * <li><strong>30</strong>: 30 minutes.</li>
     * <li><strong>60</strong>: 60 minutes.</li>
     * <li><strong>120</strong>: 120 minutes.</li>
     * <li><strong>180</strong>: 180 minutes.</li>
     * <li><strong>240</strong>: 240 minutes.</li>
     * <li><strong>360</strong>: 360 minutes.</li>
     * <li><strong>480</strong>: 480 minutes.</li>
     * <li><strong>720</strong>: 720 minutes.</li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>This parameter and the <strong>PreferredBackupPeriod</strong> parameter determine the backup policy together.</li>
     * <li>The ApsaraDB RDS for MySQL instance must be a cloud disk instance of the High-availability Edition or Cluster Edition running MySQL 5.7 or 8.0.</li>
     * <li>The ApsaraDB RDS for PostgreSQL instance must be a cloud disk instance.</li>
     * <li><a href="https://help.aliyun.com/document_detail/211143.html">Snapshot backup</a> must be <strong>enabled</strong> for the ApsaraDB RDS for SQL Server instance.</li>
     * <li>This parameter does not take effect when <strong>Category</strong> is set to <strong>Flash</strong>.</li>
     * <li>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("BackupInterval")
    public String backupInterval;

    /**
     * <p>Specifies whether to enable log backup. Valid values:</p>
     * <ul>
     * <li><strong>Enable</strong>: enables log backup.</li>
     * <li><strong>Disabled</strong>: disables log backup.</li>
     * </ul>
     * <p><strong>For ApsaraDB RDS for SQL Server instances</strong>, log backup is enabled by default and cannot be disabled. However, you can modify the log backup frequency as follows:</p>
     * <ul>
     * <li><strong>Every 5 minutes</strong>: Set BackupLog to Enable and leave LogBackupFrequency empty. For more information, see <a href="https://help.aliyun.com/document_detail/2861729.html">5-minute log backup</a>. <strong>This configuration is not supported when the secondary instance is prioritized for backup (BackupPriority is set to 1). Otherwise, an error is reported.</strong></li>
     * <li><strong>Every 30 minutes</strong>: Leave BackupLog empty and set LogBackupFrequency to LogInterval.</li>
     * <li><strong>Consistent with data backup</strong>: Leave both BackupLog and LogBackupFrequency empty.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>. It is used to enable or disable log backup.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>Enable</p>
     */
    @NameInMap("BackupLog")
    public String backupLog;

    /**
     * <p>The backup method for <strong>ApsaraDB RDS for SQL Server instances that use cloud disks</strong>. Valid values:</p>
     * <ul>
     * <li><strong>Physical</strong> (default): physical backup.</li>
     * <li><strong>Snapshot</strong>: snapshot backup.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>Physical</p>
     */
    @NameInMap("BackupMethod")
    public String backupMethod;

    /**
     * <p>The backup type. Valid values:</p>
     * <ul>
     * <li><strong>DataBackupPolicy</strong>: data backup</li>
     * <li><strong>LogBackupPolicy</strong>: log backup</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>DataBackupPolicy</p>
     */
    @NameInMap("BackupPolicyMode")
    public String backupPolicyMode;

    /**
     * <p>The setting for <a href="https://help.aliyun.com/document_detail/95717.html">secondary instance backup</a> of <strong>ApsaraDB RDS for SQL Server Cluster Edition</strong> instances. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: prioritizes the secondary instance.</li>
     * <li><strong>2</strong>: forces the primary instance.</li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>This parameter takes effect only when <strong>BackupMethod</strong> is set to <strong>Physical</strong>. If <strong>BackupMethod</strong> is set to <strong>Snapshot</strong>, ApsaraDB RDS for SQL Server Cluster Edition instances forcibly perform backups on the primary instance.</li>
     * <li>After you set <strong>BackupPriority</strong> to <strong>1</strong> to prioritize the secondary instance, the <strong>5-minute log backup</strong> policy (BackupLog is set to Enable and LogBackupFrequency is left empty) is not supported. Otherwise, an error is reported. Set the log backup frequency to every 30 minutes or consistent with data backup.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("BackupPriority")
    public Integer backupPriority;

    /**
     * <p>The number of days for which data backups are retained. Valid values: <strong>7</strong> to <strong>730</strong>.</p>
     * <blockquote>
     * <ul>
     * <li>This parameter is required when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</li>
     * <li>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>7</p>
     */
    @NameInMap("BackupRetentionPeriod")
    public String backupRetentionPeriod;

    /**
     * <p>Specifies whether to enable backup within seconds. Valid values:</p>
     * <ul>
     * <li><strong>Flash</strong>: enables backup within seconds.</li>
     * <li><strong>Standard</strong>: disables backup within seconds.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>Standard</p>
     */
    @NameInMap("Category")
    public String category;

    /**
     * <p>The backup compression method. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: no compression.</li>
     * <li><strong>1</strong>: zlib compression. The format is tar.gz.</li>
     * <li><strong>2</strong>: parallel zlib compression.</li>
     * <li><strong>4</strong>: QuickLZ compression. The format is xb.gz. This method is supported only for ApsaraDB RDS for MySQL 5.6 and 5.7, and ApsaraDB RDS for PostgreSQL. You can use this compression method for <a href="https://help.aliyun.com/document_detail/103175.html">restoration of individual databases and tables</a>.</li>
     * <li><strong>8</strong>: QuickLZ compression. The format is xb.gz. This method is supported only for ApsaraDB RDS for MySQL 8.0. Restoration of individual databases and tables is not supported.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("CompressType")
    public String compressType;

    /**
     * <p>Instance ID of the instance. You can call the DescribeDBInstances operation to query instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-uf6wjk5****</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>Specifies whether to disable the public download URL for backups. Valid values:</p>
     * <ul>
     * <li>True: yes.</li>
     * <li>False: no.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>False</p>
     */
    @NameInMap("DisablePublicAccess")
    public Boolean disablePublicAccess;

    /**
     * <p>Specifies whether to enable the advanced backup policy. If you set this parameter to 1, both the advanced data backup policy and the advanced log backup policy are configured.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("EnableAdvancedBackupPolicy")
    public Integer enableAdvancedBackupPolicy;

    /**
     * <p>Specifies whether to enable instance log backup for <strong>ApsaraDB RDS for MySQL</strong>, <strong>ApsaraDB RDS for PostgreSQL</strong>, and <strong>ApsaraDB RDS for MariaDB</strong> instances. Valid values:</p>
     * <ul>
     * <li><strong>True</strong> or <strong>1</strong>: enables instance log backup.</li>
     * <li><strong>False</strong> or <strong>0</strong>: shutdown.</li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>Instance log backup is enabled by default and cannot be shut down for <strong>ApsaraDB RDS for SQL Server</strong> instances. Therefore, you do not need to configure this parameter for ApsaraDB RDS for SQL Server instances.</li>
     * <li>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>LogBackupPolicy</strong>. It is used to enable or disable instance log backup.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("EnableBackupLog")
    public String enableBackupLog;

    /**
     * <ul>
     * <li><strong>Specifies whether to enable the immutable backup feature</strong><ul>
     * <li><strong>Valid values</strong>: Only <code>true</code> is supported. If you pass other values, an error is reported. <strong>If you do not pass this parameter, the feature remains disabled</strong>.</li>
     * <li><strong>Limits</strong>: This parameter is supported only for ApsaraDB RDS for PostgreSQL and takes effect only when <code>EnableAdvancedBackupPolicy</code> is set to 1.</li>
     * <li><strong>⚠️ Important</strong>: After this feature is enabled, it <strong>cannot be disabled</strong>. Carefully evaluate the impact on your business before you proceed.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     * 
     * <strong>if can be null:</strong>
     * <p>false</p>
     */
    @NameInMap("EnableImmutableBackup")
    public Boolean enableImmutableBackup;

    /**
     * <p>Specifies whether to enable incremental backup for <strong>ApsaraDB RDS for SQL Server instances that use cloud disks</strong> and <strong>ApsaraDB RDS for MySQL instances that use local SSDs</strong>. Valid values:</p>
     * <ul>
     * <li><strong>False</strong> (default): disables incremental backup.</li>
     * <li><strong>True</strong>: enables incremental backup.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>False</p>
     */
    @NameInMap("EnableIncrementDataBackup")
    public Boolean enableIncrementDataBackup;

    /**
     * <p>Specifies whether to enable point-in-time recovery (PITR) for <strong>ApsaraDB RDS for MySQL</strong> instances. Valid values:</p>
     * <ul>
     * <li><strong>True</strong>: enables PITR.</li>
     * <li><strong>False</strong>: disables PITR.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong> and <strong>BackupLog</strong> is set to <strong>Enable</strong>. For more information, see <a href="https://help.aliyun.com/document_detail/2666046.html">Configure a point-in-time recovery policy</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("EnablePitrProtection")
    public Boolean enablePitrProtection;

    /**
     * <p>The retention period of high-frequency backups. This parameter takes effect only when the sparse retention policy is enabled for ApsaraDB RDS for MySQL instances that use cloud disks.</p>
     * 
     * <strong>example:</strong>
     * <p>7</p>
     */
    @NameInMap("HighFrequencyBackupRetentionPeriod")
    public Integer highFrequencyBackupRetentionPeriod;

    /**
     * <p>Specifies whether to unconditionally delete binary log files when the storage usage of an <strong>ApsaraDB RDS for MySQL</strong> instance exceeds 80% or the remaining storage is less than 5 GB. Valid values: <strong>Enable</strong> and <strong>Disable</strong>. By default, this parameter is not modified.</p>
     * <blockquote>
     * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>LogBackupPolicy</strong>. In this case, this parameter is required.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>Enable</p>
     */
    @NameInMap("HighSpaceUsageProtection")
    public String highSpaceUsageProtection;

    /**
     * <p>The high-frequency incremental backup frequency for <strong>ApsaraDB RDS for MySQL instances that use local SSDs</strong>. Valid values:</p>
     * <ul>
     * <li><strong>60</strong>: 60 minutes.</li>
     * <li><strong>120</strong>: 120 minutes.</li>
     * <li><strong>240</strong>: 240 minutes.</li>
     * <li><strong>360</strong>: 360 minutes.</li>
     * <li><strong>720</strong>: 720 minutes.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter takes effect only when <strong>EnableIncrementDataBackup</strong> is set to <strong>True</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>120</p>
     */
    @NameInMap("IncBackupInterval")
    public Integer incBackupInterval;

    /**
     * <p>The retention period of incremental backups. This parameter takes effect only when the sparse retention policy is enabled for ApsaraDB RDS for MySQL instances that use local SSDs.</p>
     * 
     * <strong>example:</strong>
     * <p>7</p>
     */
    @NameInMap("IncrementBackupRetentionPeriod")
    public Integer incrementBackupRetentionPeriod;

    /**
     * <p>The number of hours for which instance log backups are retained for <strong>ApsaraDB RDS for MySQL</strong> instances. Valid values: <strong>0</strong> to <strong>168</strong> (7 × 24). A value of 0 indicates that instance log backups are not retained.</p>
     * <blockquote>
     * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>LogBackupPolicy</strong>. In this case, this parameter is required.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>18</p>
     */
    @NameInMap("LocalLogRetentionHours")
    public String localLogRetentionHours;

    /**
     * <p>The maximum usage of the local log circular space for <strong>ApsaraDB RDS for MySQL</strong> instances. If the usage exceeds this value, the earliest binary log files are deleted until the usage drops below this value. Valid values: <strong>0</strong> to <strong>50</strong>. By default, this parameter is not modified.</p>
     * <blockquote>
     * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>LogBackupPolicy</strong>. In this case, this parameter is required.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("LocalLogRetentionSpace")
    public String localLogRetentionSpace;

    /**
     * <p>The log backup frequency for <strong>ApsaraDB RDS for SQL Server</strong> instances. Valid values:</p>
     * <ul>
     * <li><strong>LogInterval</strong>: every 30 minutes.</li>
     * <li><strong>Empty</strong> (no value required): every 5 minutes or consistent with data backup.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>LogInterval</p>
     */
    @NameInMap("LogBackupFrequency")
    public String logBackupFrequency;

    /**
     * <p>The number of local binary log files to retain. Default value: <strong>60</strong>. Valid values: <strong>6</strong> to <strong>100</strong>.</p>
     * <blockquote>
     * <ul>
     * <li>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>LogBackupPolicy</strong>.</li>
     * <li>If the instance is an ApsaraDB RDS for MySQL instance, you can set this parameter to -1, which indicates that the number of local binary log files to retain is not limited.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>60</p>
     */
    @NameInMap("LogBackupLocalRetentionNumber")
    public Integer logBackupLocalRetentionNumber;

    /**
     * <p>The number of days for which log backups are retained. Valid values: <strong>7</strong> to <strong>730</strong>. The value cannot be greater than the number of days for which data backups are retained.</p>
     * <blockquote>
     * <ul>
     * <li>When log backup is enabled, you can specify the number of days for which log backup files are retained. This parameter is supported only for ApsaraDB RDS for MySQL and ApsaraDB RDS for PostgreSQL instances.</li>
     * <li>This parameter takes effect when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong> or <strong>LogBackupPolicy</strong>.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>7</p>
     */
    @NameInMap("LogBackupRetentionPeriod")
    public String logBackupRetentionPeriod;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The backup cycle. You must specify at least two days. Separate multiple values with commas (,). Valid values:</p>
     * <ul>
     * <li><strong>Monday</strong>: Monday</li>
     * <li><strong>Tuesday</strong>: Tuesday</li>
     * <li><strong>Wednesday</strong>: Wednesday</li>
     * <li><strong>Thursday</strong>: Thursday</li>
     * <li><strong>Friday</strong>: Friday</li>
     * <li><strong>Saturday</strong>: Saturday</li>
     * <li><strong>Sunday</strong>: Sunday</li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>This parameter and the <strong>BackupInterval</strong> parameter determine the backup policy together. For example, if this parameter is set to Saturday and Sunday, and the <strong>BackupInterval</strong> parameter is set to 30 minutes, a backup is executed every 30 minutes on Saturdays and Sundays.</li>
     * <li>This parameter is required when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</li>
     * <li>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>Monday</p>
     */
    @NameInMap("PreferredBackupPeriod")
    public String preferredBackupPeriod;

    /**
     * <p>The time when the backup task is executed. Format: <i>HH:mm</i>Z-<i>HH:mm</i>Z (UTC time).</p>
     * <blockquote>
     * <ul>
     * <li>This parameter is required when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</li>
     * <li>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>00:00Z-01:00Z</p>
     */
    @NameInMap("PreferredBackupTime")
    public String preferredBackupTime;

    /**
     * <p>The archive backup data retention policy for deleted <strong>ApsaraDB RDS for MySQL</strong> instances. Valid values:</p>
     * <ul>
     * <li><strong>None</strong>: does not retain backups.</li>
     * <li><strong>Lastest</strong>: retains the last backup.</li>
     * <li><strong>All</strong>: retains all backups.</li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</li>
     * <li>For an RDS MySQL cloud disk instance purchased on or after February 1, 2024, the default value of ReleasedKeepPolicy is <strong>Lastest</strong>. For an instance with Premium Local SSDs, the default value is <strong>None</strong>. For feature details, see <a href="https://help.aliyun.com/document_detail/2836955.html">Backups of deleted instances</a>.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("ReleasedKeepPolicy")
    public String releasedKeepPolicy;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static ModifyBackupPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyBackupPolicyRequest self = new ModifyBackupPolicyRequest();
        return TeaModel.build(map, self);
    }

    public ModifyBackupPolicyRequest setAdvancedDataPolicies(java.util.List<ModifyBackupPolicyRequestAdvancedDataPolicies> advancedDataPolicies) {
        this.advancedDataPolicies = advancedDataPolicies;
        return this;
    }
    public java.util.List<ModifyBackupPolicyRequestAdvancedDataPolicies> getAdvancedDataPolicies() {
        return this.advancedDataPolicies;
    }

    public ModifyBackupPolicyRequest setAdvancedLogPolicies(java.util.List<ModifyBackupPolicyRequestAdvancedLogPolicies> advancedLogPolicies) {
        this.advancedLogPolicies = advancedLogPolicies;
        return this;
    }
    public java.util.List<ModifyBackupPolicyRequestAdvancedLogPolicies> getAdvancedLogPolicies() {
        return this.advancedLogPolicies;
    }

    public ModifyBackupPolicyRequest setArchiveBackupKeepCount(Integer archiveBackupKeepCount) {
        this.archiveBackupKeepCount = archiveBackupKeepCount;
        return this;
    }
    public Integer getArchiveBackupKeepCount() {
        return this.archiveBackupKeepCount;
    }

    public ModifyBackupPolicyRequest setArchiveBackupKeepPolicy(String archiveBackupKeepPolicy) {
        this.archiveBackupKeepPolicy = archiveBackupKeepPolicy;
        return this;
    }
    public String getArchiveBackupKeepPolicy() {
        return this.archiveBackupKeepPolicy;
    }

    public ModifyBackupPolicyRequest setArchiveBackupRetentionPeriod(String archiveBackupRetentionPeriod) {
        this.archiveBackupRetentionPeriod = archiveBackupRetentionPeriod;
        return this;
    }
    public String getArchiveBackupRetentionPeriod() {
        return this.archiveBackupRetentionPeriod;
    }

    public ModifyBackupPolicyRequest setBackupInterval(String backupInterval) {
        this.backupInterval = backupInterval;
        return this;
    }
    public String getBackupInterval() {
        return this.backupInterval;
    }

    public ModifyBackupPolicyRequest setBackupLog(String backupLog) {
        this.backupLog = backupLog;
        return this;
    }
    public String getBackupLog() {
        return this.backupLog;
    }

    public ModifyBackupPolicyRequest setBackupMethod(String backupMethod) {
        this.backupMethod = backupMethod;
        return this;
    }
    public String getBackupMethod() {
        return this.backupMethod;
    }

    public ModifyBackupPolicyRequest setBackupPolicyMode(String backupPolicyMode) {
        this.backupPolicyMode = backupPolicyMode;
        return this;
    }
    public String getBackupPolicyMode() {
        return this.backupPolicyMode;
    }

    public ModifyBackupPolicyRequest setBackupPriority(Integer backupPriority) {
        this.backupPriority = backupPriority;
        return this;
    }
    public Integer getBackupPriority() {
        return this.backupPriority;
    }

    public ModifyBackupPolicyRequest setBackupRetentionPeriod(String backupRetentionPeriod) {
        this.backupRetentionPeriod = backupRetentionPeriod;
        return this;
    }
    public String getBackupRetentionPeriod() {
        return this.backupRetentionPeriod;
    }

    public ModifyBackupPolicyRequest setCategory(String category) {
        this.category = category;
        return this;
    }
    public String getCategory() {
        return this.category;
    }

    public ModifyBackupPolicyRequest setCompressType(String compressType) {
        this.compressType = compressType;
        return this;
    }
    public String getCompressType() {
        return this.compressType;
    }

    public ModifyBackupPolicyRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public ModifyBackupPolicyRequest setDisablePublicAccess(Boolean disablePublicAccess) {
        this.disablePublicAccess = disablePublicAccess;
        return this;
    }
    public Boolean getDisablePublicAccess() {
        return this.disablePublicAccess;
    }

    public ModifyBackupPolicyRequest setEnableAdvancedBackupPolicy(Integer enableAdvancedBackupPolicy) {
        this.enableAdvancedBackupPolicy = enableAdvancedBackupPolicy;
        return this;
    }
    public Integer getEnableAdvancedBackupPolicy() {
        return this.enableAdvancedBackupPolicy;
    }

    public ModifyBackupPolicyRequest setEnableBackupLog(String enableBackupLog) {
        this.enableBackupLog = enableBackupLog;
        return this;
    }
    public String getEnableBackupLog() {
        return this.enableBackupLog;
    }

    public ModifyBackupPolicyRequest setEnableImmutableBackup(Boolean enableImmutableBackup) {
        this.enableImmutableBackup = enableImmutableBackup;
        return this;
    }
    public Boolean getEnableImmutableBackup() {
        return this.enableImmutableBackup;
    }

    public ModifyBackupPolicyRequest setEnableIncrementDataBackup(Boolean enableIncrementDataBackup) {
        this.enableIncrementDataBackup = enableIncrementDataBackup;
        return this;
    }
    public Boolean getEnableIncrementDataBackup() {
        return this.enableIncrementDataBackup;
    }

    public ModifyBackupPolicyRequest setEnablePitrProtection(Boolean enablePitrProtection) {
        this.enablePitrProtection = enablePitrProtection;
        return this;
    }
    public Boolean getEnablePitrProtection() {
        return this.enablePitrProtection;
    }

    public ModifyBackupPolicyRequest setHighFrequencyBackupRetentionPeriod(Integer highFrequencyBackupRetentionPeriod) {
        this.highFrequencyBackupRetentionPeriod = highFrequencyBackupRetentionPeriod;
        return this;
    }
    public Integer getHighFrequencyBackupRetentionPeriod() {
        return this.highFrequencyBackupRetentionPeriod;
    }

    public ModifyBackupPolicyRequest setHighSpaceUsageProtection(String highSpaceUsageProtection) {
        this.highSpaceUsageProtection = highSpaceUsageProtection;
        return this;
    }
    public String getHighSpaceUsageProtection() {
        return this.highSpaceUsageProtection;
    }

    public ModifyBackupPolicyRequest setIncBackupInterval(Integer incBackupInterval) {
        this.incBackupInterval = incBackupInterval;
        return this;
    }
    public Integer getIncBackupInterval() {
        return this.incBackupInterval;
    }

    public ModifyBackupPolicyRequest setIncrementBackupRetentionPeriod(Integer incrementBackupRetentionPeriod) {
        this.incrementBackupRetentionPeriod = incrementBackupRetentionPeriod;
        return this;
    }
    public Integer getIncrementBackupRetentionPeriod() {
        return this.incrementBackupRetentionPeriod;
    }

    public ModifyBackupPolicyRequest setLocalLogRetentionHours(String localLogRetentionHours) {
        this.localLogRetentionHours = localLogRetentionHours;
        return this;
    }
    public String getLocalLogRetentionHours() {
        return this.localLogRetentionHours;
    }

    public ModifyBackupPolicyRequest setLocalLogRetentionSpace(String localLogRetentionSpace) {
        this.localLogRetentionSpace = localLogRetentionSpace;
        return this;
    }
    public String getLocalLogRetentionSpace() {
        return this.localLogRetentionSpace;
    }

    public ModifyBackupPolicyRequest setLogBackupFrequency(String logBackupFrequency) {
        this.logBackupFrequency = logBackupFrequency;
        return this;
    }
    public String getLogBackupFrequency() {
        return this.logBackupFrequency;
    }

    public ModifyBackupPolicyRequest setLogBackupLocalRetentionNumber(Integer logBackupLocalRetentionNumber) {
        this.logBackupLocalRetentionNumber = logBackupLocalRetentionNumber;
        return this;
    }
    public Integer getLogBackupLocalRetentionNumber() {
        return this.logBackupLocalRetentionNumber;
    }

    public ModifyBackupPolicyRequest setLogBackupRetentionPeriod(String logBackupRetentionPeriod) {
        this.logBackupRetentionPeriod = logBackupRetentionPeriod;
        return this;
    }
    public String getLogBackupRetentionPeriod() {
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

    public ModifyBackupPolicyRequest setReleasedKeepPolicy(String releasedKeepPolicy) {
        this.releasedKeepPolicy = releasedKeepPolicy;
        return this;
    }
    public String getReleasedKeepPolicy() {
        return this.releasedKeepPolicy;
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

    public static class ModifyBackupPolicyRequestAdvancedDataPolicies extends TeaModel {
        /**
         * <p>The operation on this sub-policy. Valid values:</p>
         * <ul>
         * <li>CREATE: creates a sub-policy.</li>
         * <li>UPDATE: updates a sub-policy.</li>
         * <li>DELETE: deletes a sub-policy.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>delete/update</p>
         */
        @NameInMap("ActionType")
        public String actionType;

        /**
         * <p>The backup type. Valid values:</p>
         * <ul>
         * <li>F: full backup.</li>
         * <li>L: log backup. This value takes effect only for ApsaraDB RDS for SQL Server.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>F</p>
         */
        @NameInMap("BakType")
        public String bakType;

        /**
         * <p>The region ID of the destination region for data backup.</p>
         * 
         * <strong>example:</strong>
         * <p>ap-northeast-1</p>
         */
        @NameInMap("DestRegion")
        public String destRegion;

        /**
         * <p>The type of the destination storage pool. Valid values:</p>
         * <ul>
         * <li>level1: level-1 storage.</li>
         * <li>level2Cross: cross-region backup.</li>
         * <li>level2: same-region backup.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>level1</p>
         */
        @NameInMap("DestType")
        public String destType;

        /**
         * <p>The filter option. Valid values:</p>
         * <ul>
         * <li>backupInterval: fixed interval.</li>
         * <li>dayOfWeek: fixed day of the week.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>dayOfWeek</p>
         */
        @NameInMap("FilterKey")
        public String filterKey;

        /**
         * <p>The filter type. Valid value: crontab, which indicates periodic backup.</p>
         * 
         * <strong>example:</strong>
         * <p>crontab</p>
         */
        @NameInMap("FilterType")
        public String filterType;

        /**
         * <p>The filter condition value for data backup. If the filter option is crontab, enter a cron expression.</p>
         * <ul>
         * <li>If FilterKey is set to backupInterval, this value specifies the backup interval in minutes.</li>
         * <li>If FilterKey is set to dayOfWeek, this value specifies the day of the week for backup.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0 2 * * 1-5</p>
         */
        @NameInMap("FilterValue")
        public String filterValue;

        /**
         * <p>Specifies whether to retain only one data backup per day.</p>
         */
        @NameInMap("OnlyPreserveOneEachDay")
        public Boolean onlyPreserveOneEachDay;

        /**
         * <p>Specifies whether to retain only one data backup per hour.</p>
         */
        @NameInMap("OnlyPreserveOneEachHour")
        public Boolean onlyPreserveOneEachHour;

        /**
         * <p>The retention type. Valid values:</p>
         * <ul>
         * <li>delay: fixed retention period.</li>
         * <li>never: long-term retention (LTR).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>delay</p>
         */
        @NameInMap("RetentionType")
        public String retentionType;

        /**
         * <p>The number of days for which data backups are retained. This parameter takes effect only when RetentionType is set to delay.</p>
         * 
         * <strong>example:</strong>
         * <p>365</p>
         */
        @NameInMap("RetentionValue")
        public Integer retentionValue;

        /**
         * <p>The region ID of the source region for data backup.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("SrcRegion")
        public String srcRegion;

        /**
         * <p>The type of the source storage pool.</p>
         * 
         * <strong>example:</strong>
         * <p>db</p>
         */
        @NameInMap("SrcType")
        public String srcType;

        /**
         * <p>The ID of the sub-backup policy.</p>
         * 
         * <strong>example:</strong>
         * <p>cb875ec7f9809b284f02b88a229061ce</p>
         */
        @NameInMap("StrategyId")
        public String strategyId;

        public static ModifyBackupPolicyRequestAdvancedDataPolicies build(java.util.Map<String, ?> map) throws Exception {
            ModifyBackupPolicyRequestAdvancedDataPolicies self = new ModifyBackupPolicyRequestAdvancedDataPolicies();
            return TeaModel.build(map, self);
        }

        public ModifyBackupPolicyRequestAdvancedDataPolicies setActionType(String actionType) {
            this.actionType = actionType;
            return this;
        }
        public String getActionType() {
            return this.actionType;
        }

        public ModifyBackupPolicyRequestAdvancedDataPolicies setBakType(String bakType) {
            this.bakType = bakType;
            return this;
        }
        public String getBakType() {
            return this.bakType;
        }

        public ModifyBackupPolicyRequestAdvancedDataPolicies setDestRegion(String destRegion) {
            this.destRegion = destRegion;
            return this;
        }
        public String getDestRegion() {
            return this.destRegion;
        }

        public ModifyBackupPolicyRequestAdvancedDataPolicies setDestType(String destType) {
            this.destType = destType;
            return this;
        }
        public String getDestType() {
            return this.destType;
        }

        public ModifyBackupPolicyRequestAdvancedDataPolicies setFilterKey(String filterKey) {
            this.filterKey = filterKey;
            return this;
        }
        public String getFilterKey() {
            return this.filterKey;
        }

        public ModifyBackupPolicyRequestAdvancedDataPolicies setFilterType(String filterType) {
            this.filterType = filterType;
            return this;
        }
        public String getFilterType() {
            return this.filterType;
        }

        public ModifyBackupPolicyRequestAdvancedDataPolicies setFilterValue(String filterValue) {
            this.filterValue = filterValue;
            return this;
        }
        public String getFilterValue() {
            return this.filterValue;
        }

        public ModifyBackupPolicyRequestAdvancedDataPolicies setOnlyPreserveOneEachDay(Boolean onlyPreserveOneEachDay) {
            this.onlyPreserveOneEachDay = onlyPreserveOneEachDay;
            return this;
        }
        public Boolean getOnlyPreserveOneEachDay() {
            return this.onlyPreserveOneEachDay;
        }

        public ModifyBackupPolicyRequestAdvancedDataPolicies setOnlyPreserveOneEachHour(Boolean onlyPreserveOneEachHour) {
            this.onlyPreserveOneEachHour = onlyPreserveOneEachHour;
            return this;
        }
        public Boolean getOnlyPreserveOneEachHour() {
            return this.onlyPreserveOneEachHour;
        }

        public ModifyBackupPolicyRequestAdvancedDataPolicies setRetentionType(String retentionType) {
            this.retentionType = retentionType;
            return this;
        }
        public String getRetentionType() {
            return this.retentionType;
        }

        public ModifyBackupPolicyRequestAdvancedDataPolicies setRetentionValue(Integer retentionValue) {
            this.retentionValue = retentionValue;
            return this;
        }
        public Integer getRetentionValue() {
            return this.retentionValue;
        }

        public ModifyBackupPolicyRequestAdvancedDataPolicies setSrcRegion(String srcRegion) {
            this.srcRegion = srcRegion;
            return this;
        }
        public String getSrcRegion() {
            return this.srcRegion;
        }

        public ModifyBackupPolicyRequestAdvancedDataPolicies setSrcType(String srcType) {
            this.srcType = srcType;
            return this;
        }
        public String getSrcType() {
            return this.srcType;
        }

        public ModifyBackupPolicyRequestAdvancedDataPolicies setStrategyId(String strategyId) {
            this.strategyId = strategyId;
            return this;
        }
        public String getStrategyId() {
            return this.strategyId;
        }

    }

    public static class ModifyBackupPolicyRequestAdvancedLogPolicies extends TeaModel {
        /**
         * <p>The operation on this sub-policy. Valid values:</p>
         * <ul>
         * <li>CREATE: creates a sub-policy.</li>
         * <li>UPDATE: updates a sub-policy.</li>
         * <li>DELETE: deletes a sub-policy.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>update</p>
         */
        @NameInMap("ActionType")
        public String actionType;

        /**
         * <p>The region ID of the destination region for log backup.</p>
         * 
         * <strong>example:</strong>
         * <p>ap-northeast-1</p>
         */
        @NameInMap("DestRegion")
        public String destRegion;

        /**
         * <p>The type of the destination storage pool. Valid values:</p>
         * <ul>
         * <li>level1: level-1 storage.</li>
         * <li>level2Cross: cross-region backup.</li>
         * <li>level2: same-region backup.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>level1</p>
         */
        @NameInMap("DestType")
        public String destType;

        /**
         * <p>The flag that indicates whether log backup is enabled. Pass an integer.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("EnableLogBackup")
        public Integer enableLogBackup;

        /**
         * <p>The filter option. Valid values:</p>
         * <ul>
         * <li>backupInterval: fixed interval.</li>
         * <li>dayOfWeek: fixed day of the week.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>dayOfWeek</p>
         */
        @NameInMap("FilterKey")
        public String filterKey;

        /**
         * <p>The filter condition value for log backup. If the filter option is crontab, enter a cron expression.</p>
         * <ul>
         * <li>If FilterKey is set to backupInterval, this value specifies the backup interval in minutes.</li>
         * <li>If FilterKey is set to dayOfWeek, this value specifies the day of the week for backup.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0 2 * * 1-5</p>
         */
        @NameInMap("FilterValue")
        public String filterValue;

        /**
         * <p>The log retention type. Valid values:</p>
         * <ul>
         * <li>delay: fixed retention period.</li>
         * <li>never: long-term retention (LTR).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>delay</p>
         */
        @NameInMap("LogRetentionType")
        public String logRetentionType;

        /**
         * <p>The number of days for which logs are retained. This parameter takes effect only when LogRetentionType is set to delay.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        @NameInMap("LogRetentionValue")
        public Integer logRetentionValue;

        /**
         * <p>The region ID of the source region for log backup.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("SrcRegion")
        public String srcRegion;

        /**
         * <p>The type of the source storage pool.</p>
         * 
         * <strong>example:</strong>
         * <p>db</p>
         */
        @NameInMap("SrcType")
        public String srcType;

        /**
         * <p>The ID of the sub-backup policy.</p>
         * 
         * <strong>example:</strong>
         * <p>cb875ec7f9809b284f02b88a229061ce</p>
         */
        @NameInMap("StrategyId")
        public String strategyId;

        public static ModifyBackupPolicyRequestAdvancedLogPolicies build(java.util.Map<String, ?> map) throws Exception {
            ModifyBackupPolicyRequestAdvancedLogPolicies self = new ModifyBackupPolicyRequestAdvancedLogPolicies();
            return TeaModel.build(map, self);
        }

        public ModifyBackupPolicyRequestAdvancedLogPolicies setActionType(String actionType) {
            this.actionType = actionType;
            return this;
        }
        public String getActionType() {
            return this.actionType;
        }

        public ModifyBackupPolicyRequestAdvancedLogPolicies setDestRegion(String destRegion) {
            this.destRegion = destRegion;
            return this;
        }
        public String getDestRegion() {
            return this.destRegion;
        }

        public ModifyBackupPolicyRequestAdvancedLogPolicies setDestType(String destType) {
            this.destType = destType;
            return this;
        }
        public String getDestType() {
            return this.destType;
        }

        public ModifyBackupPolicyRequestAdvancedLogPolicies setEnableLogBackup(Integer enableLogBackup) {
            this.enableLogBackup = enableLogBackup;
            return this;
        }
        public Integer getEnableLogBackup() {
            return this.enableLogBackup;
        }

        public ModifyBackupPolicyRequestAdvancedLogPolicies setFilterKey(String filterKey) {
            this.filterKey = filterKey;
            return this;
        }
        public String getFilterKey() {
            return this.filterKey;
        }

        public ModifyBackupPolicyRequestAdvancedLogPolicies setFilterValue(String filterValue) {
            this.filterValue = filterValue;
            return this;
        }
        public String getFilterValue() {
            return this.filterValue;
        }

        public ModifyBackupPolicyRequestAdvancedLogPolicies setLogRetentionType(String logRetentionType) {
            this.logRetentionType = logRetentionType;
            return this;
        }
        public String getLogRetentionType() {
            return this.logRetentionType;
        }

        public ModifyBackupPolicyRequestAdvancedLogPolicies setLogRetentionValue(Integer logRetentionValue) {
            this.logRetentionValue = logRetentionValue;
            return this;
        }
        public Integer getLogRetentionValue() {
            return this.logRetentionValue;
        }

        public ModifyBackupPolicyRequestAdvancedLogPolicies setSrcRegion(String srcRegion) {
            this.srcRegion = srcRegion;
            return this;
        }
        public String getSrcRegion() {
            return this.srcRegion;
        }

        public ModifyBackupPolicyRequestAdvancedLogPolicies setSrcType(String srcType) {
            this.srcType = srcType;
            return this;
        }
        public String getSrcType() {
            return this.srcType;
        }

        public ModifyBackupPolicyRequestAdvancedLogPolicies setStrategyId(String strategyId) {
            this.strategyId = strategyId;
            return this;
        }
        public String getStrategyId() {
            return this.strategyId;
        }

    }

}
