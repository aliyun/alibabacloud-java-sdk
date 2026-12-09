// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class UpdateBackupPlanShrinkRequest extends TeaModel {
    /**
     * <p>The configuration of the incremental file synchronization list. This parameter is required only for synchronization.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;dataSourceId&quot;: &quot;ds-123456789&quot;, &quot;path&quot;: &quot;/changelist&quot;}</p>
     */
    @NameInMap("ChangeListPath")
    public String changeListPath;

    /**
     * <p>The details of the ECS instance backup. The value is a JSON string.</p>
     * <ul>
     * <li>snapshotGroup: Specifies whether to use a consistent snapshot group. This is valid only when all cloud disks of the instance are ESSDs.</li>
     * <li>appConsistent: Specifies whether to use application consistency. This parameter must be used together with the preScriptPath and postScriptPath parameters.</li>
     * <li>preScriptPath: The path of the pre-freeze script.</li>
     * <li>postScriptPath: The path of the post-thaw script.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;EnableFsFreeze&quot;:true,&quot;appConsistent&quot;:false,&quot;postScriptPath&quot;:&quot;&quot;,&quot;preScriptPath&quot;:&quot;&quot;,&quot;snapshotGroup&quot;:true,&quot;timeoutInSeconds&quot;:60}</p>
     */
    @NameInMap("Detail")
    public String detailShrink;

    /**
     * <p>The edition type. Valid values: BASIC and STANDARD. Default value: STANDARD.</p>
     * 
     * <strong>example:</strong>
     * <p>STANDARD</p>
     */
    @NameInMap("Edition")
    public String edition;

    /**
     * <p>The paths to be excluded from backup. All files in the specified paths are not backed up. This parameter is required only when <strong>SourceType</strong> is set to <strong>ECS_FILE</strong>. The value can be up to 255 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;/var&quot;, &quot;/proc&quot;]</p>
     */
    @NameInMap("Exclude")
    public String exclude;

    /**
     * <p>The paths to be backed up. All files in the specified paths are backed up. This parameter is required only when <strong>SourceType</strong> is set to <strong>ECS_FILE</strong>. The value can be up to 255 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;/home/alice/<em>.pdf&quot;, &quot;/home/bob/</em>.txt&quot;]</p>
     */
    @NameInMap("Include")
    public String include;

    /**
     * <p>Specifies whether to retain at least one backup version. Valid values:</p>
     * <ul>
     * <li>0: does not retain.</li>
     * <li>1: retains.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("KeepLatestSnapshots")
    public Long keepLatestSnapshots;

    /**
     * <p>Specifies whether to use Volume Shadow Copy Service (VSS) to define backup paths for Windows. This parameter is required only when <strong>SourceType</strong> is set to <strong>ECS_FILE</strong>.</p>
     * <ul>
     * <li>This feature is supported only for Windows ECS instances.</li>
     * <li>If data in the backup source changes and you need to ensure consistency between the backup data and the source data, set this parameter to <code>[&quot;UseVSS&quot;:true]</code>.</li>
     * <li>If you use VSS, you cannot back up multiple file folders at the same time.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;UseVSS&quot;:false}</p>
     */
    @NameInMap("Options")
    public String options;

    /**
     * <p>The details of the Tablestore instance.</p>
     */
    @NameInMap("OtsDetail")
    public String otsDetailShrink;

    /**
     * <p>The backup path.</p>
     */
    @NameInMap("Path")
    public java.util.List<String> path;

    /**
     * <p>The ID of the backup plan.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>plan-20211***735</p>
     */
    @NameInMap("PlanId")
    public String planId;

    /**
     * <p>The name of the backup plan.</p>
     * 
     * <strong>example:</strong>
     * <p>planname</p>
     */
    @NameInMap("PlanName")
    public String planName;

    /**
     * <p>The backup prefix. This parameter is required only when <strong>SourceType</strong> is set to <strong>OSS</strong>. After this parameter is specified, only objects whose names match the prefix are backed up.</p>
     * 
     * <strong>example:</strong>
     * <p>oss-prefix</p>
     */
    @NameInMap("Prefix")
    public String prefix;

    /**
     * <p>The retention period of backups in days. The minimum value is 1.</p>
     * 
     * <strong>example:</strong>
     * <p>7</p>
     */
    @NameInMap("Retention")
    public Long retention;

    /**
     * <p>The rules of the backup plan.</p>
     */
    @NameInMap("Rule")
    public java.util.List<UpdateBackupPlanShrinkRequestRule> rule;

    /**
     * <p>The backup policy. Valid format: <code>I|{startTime}|{interval}</code>. This format specifies that a backup job is executed at an interval of <code>{interval}</code> starting from <code>{startTime}</code>. Backup jobs for past time are not compensated. If the previous backup job is not completed, the next backup job is not triggered. For example, <code>I|1631685600|P1D</code> specifies that a backup is performed every day starting from 2021-09-15 14:00:00.</p>
     * <ul>
     * <li><strong>startTime</strong>: The start time of the backup. The value is a UNIX timestamp in seconds.</li>
     * <li><strong>interval</strong>: The ISO 8601 time interval. For example, PT1H specifies an interval of one hour. P1D specifies an interval of one day.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>I|1602673264|P1D</p>
     */
    @NameInMap("Schedule")
    public String schedule;

    /**
     * <p>The type of the data source. Valid values:</p>
     * <ul>
     * <li><strong>ECS_FILE</strong>: ECS files.</li>
     * <li><strong>OSS</strong>: Alibaba Cloud OSS.</li>
     * <li><strong>NAS</strong>: Alibaba Cloud NAS.</li>
     * <li><strong>OTS</strong>: Alibaba Cloud Tablestore.</li>
     * <li><strong>UDM_ECS</strong>: ECS instances.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ECS_FILE</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    /**
     * <p>The throttling for backup traffic. This parameter is required only when <strong>SourceType</strong> is set to <strong>ECS_FILE</strong>. Throttling helps you control the traffic of backup files during peak hours to prevent impacts on normal business. The format is <code>{start}|{end}|{bandwidth}</code>. Multiple throttling configurations are separated by vertical bars (|), and the configured time periods cannot overlap.</p>
     * <ul>
     * <li><strong>start</strong>: The start hour.</li>
     * <li><strong>end</strong>: The end hour.</li>
     * <li><strong>bandwidth</strong>: The bandwidth limit in KB/s.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0:24:5120</p>
     */
    @NameInMap("SpeedLimit")
    public String speedLimit;

    /**
     * <p>Specifies whether to update the source paths when the source paths are empty. Valid values:</p>
     * <ul>
     * <li>true: updates the source paths based on the paths defined in this operation.</li>
     * <li>false: does not update the source paths. The backup continues based on the paths specified when the backup plan was created.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("UpdatePaths")
    public Boolean updatePaths;

    /**
     * <p>The ID of the backup vault.</p>
     * 
     * <strong>example:</strong>
     * <p>v-0006******q</p>
     */
    @NameInMap("VaultId")
    public String vaultId;

    public static UpdateBackupPlanShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateBackupPlanShrinkRequest self = new UpdateBackupPlanShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateBackupPlanShrinkRequest setChangeListPath(String changeListPath) {
        this.changeListPath = changeListPath;
        return this;
    }
    public String getChangeListPath() {
        return this.changeListPath;
    }

    public UpdateBackupPlanShrinkRequest setDetailShrink(String detailShrink) {
        this.detailShrink = detailShrink;
        return this;
    }
    public String getDetailShrink() {
        return this.detailShrink;
    }

    public UpdateBackupPlanShrinkRequest setEdition(String edition) {
        this.edition = edition;
        return this;
    }
    public String getEdition() {
        return this.edition;
    }

    public UpdateBackupPlanShrinkRequest setExclude(String exclude) {
        this.exclude = exclude;
        return this;
    }
    public String getExclude() {
        return this.exclude;
    }

    public UpdateBackupPlanShrinkRequest setInclude(String include) {
        this.include = include;
        return this;
    }
    public String getInclude() {
        return this.include;
    }

    public UpdateBackupPlanShrinkRequest setKeepLatestSnapshots(Long keepLatestSnapshots) {
        this.keepLatestSnapshots = keepLatestSnapshots;
        return this;
    }
    public Long getKeepLatestSnapshots() {
        return this.keepLatestSnapshots;
    }

    public UpdateBackupPlanShrinkRequest setOptions(String options) {
        this.options = options;
        return this;
    }
    public String getOptions() {
        return this.options;
    }

    public UpdateBackupPlanShrinkRequest setOtsDetailShrink(String otsDetailShrink) {
        this.otsDetailShrink = otsDetailShrink;
        return this;
    }
    public String getOtsDetailShrink() {
        return this.otsDetailShrink;
    }

    public UpdateBackupPlanShrinkRequest setPath(java.util.List<String> path) {
        this.path = path;
        return this;
    }
    public java.util.List<String> getPath() {
        return this.path;
    }

    public UpdateBackupPlanShrinkRequest setPlanId(String planId) {
        this.planId = planId;
        return this;
    }
    public String getPlanId() {
        return this.planId;
    }

    public UpdateBackupPlanShrinkRequest setPlanName(String planName) {
        this.planName = planName;
        return this;
    }
    public String getPlanName() {
        return this.planName;
    }

    public UpdateBackupPlanShrinkRequest setPrefix(String prefix) {
        this.prefix = prefix;
        return this;
    }
    public String getPrefix() {
        return this.prefix;
    }

    public UpdateBackupPlanShrinkRequest setRetention(Long retention) {
        this.retention = retention;
        return this;
    }
    public Long getRetention() {
        return this.retention;
    }

    public UpdateBackupPlanShrinkRequest setRule(java.util.List<UpdateBackupPlanShrinkRequestRule> rule) {
        this.rule = rule;
        return this;
    }
    public java.util.List<UpdateBackupPlanShrinkRequestRule> getRule() {
        return this.rule;
    }

    public UpdateBackupPlanShrinkRequest setSchedule(String schedule) {
        this.schedule = schedule;
        return this;
    }
    public String getSchedule() {
        return this.schedule;
    }

    public UpdateBackupPlanShrinkRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public UpdateBackupPlanShrinkRequest setSpeedLimit(String speedLimit) {
        this.speedLimit = speedLimit;
        return this;
    }
    public String getSpeedLimit() {
        return this.speedLimit;
    }

    public UpdateBackupPlanShrinkRequest setUpdatePaths(Boolean updatePaths) {
        this.updatePaths = updatePaths;
        return this;
    }
    public Boolean getUpdatePaths() {
        return this.updatePaths;
    }

    public UpdateBackupPlanShrinkRequest setVaultId(String vaultId) {
        this.vaultId = vaultId;
        return this;
    }
    public String getVaultId() {
        return this.vaultId;
    }

    public static class UpdateBackupPlanShrinkRequestRule extends TeaModel {
        /**
         * <p>The backup type. Valid value: <strong>COMPLETE</strong>, which specifies a full backup.</p>
         * 
         * <strong>example:</strong>
         * <p>COMPLETE</p>
         */
        @NameInMap("BackupType")
        public String backupType;

        /**
         * <p>The ID of the destination region for geo-redundant backups.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("DestinationRegionId")
        public String destinationRegionId;

        /**
         * <p>The retention period of geo-redundant backups in days.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        @NameInMap("DestinationRetention")
        public Long destinationRetention;

        /**
         * <p>Specifies whether the policy is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Disabled")
        public Boolean disabled;

        /**
         * <p>Specifies whether to enable cross-region replication.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("DoCopy")
        public Boolean doCopy;

        /**
         * <p>The retention period of backups in days. The minimum value is 1.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        @NameInMap("Retention")
        public Long retention;

        /**
         * <p>The policy name.</p>
         * 
         * <strong>example:</strong>
         * <p>rule-test-name</p>
         */
        @NameInMap("RuleName")
        public String ruleName;

        /**
         * <p>The backup policy. Valid format: I|{startTime}|{interval}. This format specifies that a backup job is executed at an interval of {interval} starting from {startTime}. Backup jobs for past time are not executed. If the previous backup job is not completed, the next backup job is not triggered. For example, I|1631685600|P1D specifies that a backup is performed every day starting from 2021-09-15 14:00:00.</p>
         * <p>startTime: The start time of the backup. The value is a UNIX timestamp in seconds. interval: The ISO 8601 time interval. For example, PT1H specifies an interval of one hour. P1D specifies an interval of one day.</p>
         * 
         * <strong>example:</strong>
         * <p>I|1631685600|P1D</p>
         */
        @NameInMap("Schedule")
        public String schedule;

        public static UpdateBackupPlanShrinkRequestRule build(java.util.Map<String, ?> map) throws Exception {
            UpdateBackupPlanShrinkRequestRule self = new UpdateBackupPlanShrinkRequestRule();
            return TeaModel.build(map, self);
        }

        public UpdateBackupPlanShrinkRequestRule setBackupType(String backupType) {
            this.backupType = backupType;
            return this;
        }
        public String getBackupType() {
            return this.backupType;
        }

        public UpdateBackupPlanShrinkRequestRule setDestinationRegionId(String destinationRegionId) {
            this.destinationRegionId = destinationRegionId;
            return this;
        }
        public String getDestinationRegionId() {
            return this.destinationRegionId;
        }

        public UpdateBackupPlanShrinkRequestRule setDestinationRetention(Long destinationRetention) {
            this.destinationRetention = destinationRetention;
            return this;
        }
        public Long getDestinationRetention() {
            return this.destinationRetention;
        }

        public UpdateBackupPlanShrinkRequestRule setDisabled(Boolean disabled) {
            this.disabled = disabled;
            return this;
        }
        public Boolean getDisabled() {
            return this.disabled;
        }

        public UpdateBackupPlanShrinkRequestRule setDoCopy(Boolean doCopy) {
            this.doCopy = doCopy;
            return this;
        }
        public Boolean getDoCopy() {
            return this.doCopy;
        }

        public UpdateBackupPlanShrinkRequestRule setRetention(Long retention) {
            this.retention = retention;
            return this;
        }
        public Long getRetention() {
            return this.retention;
        }

        public UpdateBackupPlanShrinkRequestRule setRuleName(String ruleName) {
            this.ruleName = ruleName;
            return this;
        }
        public String getRuleName() {
            return this.ruleName;
        }

        public UpdateBackupPlanShrinkRequestRule setSchedule(String schedule) {
            this.schedule = schedule;
            return this;
        }
        public String getSchedule() {
            return this.schedule;
        }

    }

}
