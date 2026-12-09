// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class CreateHanaRestoreRequest extends TeaModel {
    /**
     * <p>The ID of the backup.</p>
     * 
     * <strong>example:</strong>
     * <p>1645628400235</p>
     */
    @NameInMap("BackupId")
    public Long backupId;

    /**
     * <p>The backup prefix.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>COMPLETE_DATA_BACKUP_2022_05_02_15_39</p>
     */
    @NameInMap("BackupPrefix")
    public String backupPrefix;

    /**
     * <p>Specifies whether to check the availability of differential and log backups. If you enable this option, the system checks whether the required differential and log backups are available at the beginning of the restore job. If a differential or log backup is missing, the restore job stops before any data is changed.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("CheckAccess")
    public Boolean checkAccess;

    /**
     * <p>Specifies whether to initialize the log area. If you do not want to restore the log segments that reside in the log area, set this parameter to false. After the restore job is complete, log entries are deleted from the log area.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ClearLog")
    public Boolean clearLog;

    /**
     * <p>The instance ID of the SAP HANA instance to be recovered.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cl-000fbrs5******ka9w</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The name of the database to be restored.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TS2</p>
     */
    @NameInMap("DatabaseName")
    public String databaseName;

    /**
     * <p>The log position. This parameter is valid only when the Mode parameter is set to <strong>RECOVERY_TO_LOG_POSITION</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("LogPosition")
    public Long logPosition;

    /**
     * <p>The client ID of the primary HANA node.</p>
     * 
     * <strong>example:</strong>
     * <p>c-000ii8tzv**********</p>
     */
    @NameInMap("MasterClientId")
    public String masterClientId;

    /**
     * <p>The restore mode. Valid values:</p>
     * <ul>
     * <li><strong>RECOVERY_TO_MOST_RECENT</strong>: Most recent time. Restores the database to the most recent available state from backups.</li>
     * <li><strong>RECOVERY_TO_POINT_IN_TIME</strong>: Point in time. Restores the database to a specific point in time.</li>
     * <li><strong>RECOVERY_TO_SPECIFIC_BACKUP</strong>: Specific backup. Restores the database to a specific database backup.</li>
     * <li><strong>RECOVERY_TO_LOG_POSITION</strong>: Log position. Restores the database to a specific log position.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>RECOVERY_TO_POINT_IN_TIME</p>
     */
    @NameInMap("Mode")
    public String mode;

    /**
     * <p>The point in time to which you want to restore the database. This parameter is valid only when the Mode parameter is set to <strong>RECOVERY_TO_POINT_IN_TIME</strong>. The system restores the database to the state closest to this time.</p>
     * 
     * <strong>example:</strong>
     * <p>1635315505</p>
     */
    @NameInMap("RecoveryPointInTime")
    public Long recoveryPointInTime;

    /**
     * <p>The SIDAdmin account, which is a system account created by SAP HANA.</p>
     * 
     * <strong>example:</strong>
     * <p>DB</p>
     */
    @NameInMap("SidAdmin")
    public String sidAdmin;

    /**
     * <p>The name of the source system. This parameter specifies the name of the source database to be restored. The format is <code>Source database name@SID</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>HNP@HNP</p>
     */
    @NameInMap("Source")
    public String source;

    /**
     * <p>The source SAP HANA instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cl-000ii8tzv******xm0t</p>
     */
    @NameInMap("SourceClusterId")
    public String sourceClusterId;

    /**
     * <p>Specifies whether to perform a cross-instance restore.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("SystemCopy")
    public Boolean systemCopy;

    /**
     * <p>Specifies whether to search for backups from the catalog. This parameter is valid only when the Mode parameter is set to <strong>RECOVERY_TO_SPECIFIC_BACKUP</strong>. If you do not use the catalog, you must specify a backup prefix. Cloud Backup restores the database based on the backup prefix.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("UseCatalog")
    public Boolean useCatalog;

    /**
     * <p>Specifies whether to use differential backups. Select this option if you want to use differential or incremental backups for the restore job. If you choose to perform the restore job without using differential or incremental backups, log backups are used.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("UseDelta")
    public Boolean useDelta;

    /**
     * <p>The ID of the backup vault.</p>
     * 
     * <strong>example:</strong>
     * <p>v-000************yqr</p>
     */
    @NameInMap("VaultId")
    public String vaultId;

    /**
     * <p>The ID of the volume to be restored. This parameter is valid only when the Mode parameter is set to <strong>RECOVERY_TO_LOG_POSITION</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("VolumeId")
    public Integer volumeId;

    public static CreateHanaRestoreRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateHanaRestoreRequest self = new CreateHanaRestoreRequest();
        return TeaModel.build(map, self);
    }

    public CreateHanaRestoreRequest setBackupId(Long backupId) {
        this.backupId = backupId;
        return this;
    }
    public Long getBackupId() {
        return this.backupId;
    }

    public CreateHanaRestoreRequest setBackupPrefix(String backupPrefix) {
        this.backupPrefix = backupPrefix;
        return this;
    }
    public String getBackupPrefix() {
        return this.backupPrefix;
    }

    public CreateHanaRestoreRequest setCheckAccess(Boolean checkAccess) {
        this.checkAccess = checkAccess;
        return this;
    }
    public Boolean getCheckAccess() {
        return this.checkAccess;
    }

    public CreateHanaRestoreRequest setClearLog(Boolean clearLog) {
        this.clearLog = clearLog;
        return this;
    }
    public Boolean getClearLog() {
        return this.clearLog;
    }

    public CreateHanaRestoreRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public CreateHanaRestoreRequest setDatabaseName(String databaseName) {
        this.databaseName = databaseName;
        return this;
    }
    public String getDatabaseName() {
        return this.databaseName;
    }

    public CreateHanaRestoreRequest setLogPosition(Long logPosition) {
        this.logPosition = logPosition;
        return this;
    }
    public Long getLogPosition() {
        return this.logPosition;
    }

    public CreateHanaRestoreRequest setMasterClientId(String masterClientId) {
        this.masterClientId = masterClientId;
        return this;
    }
    public String getMasterClientId() {
        return this.masterClientId;
    }

    public CreateHanaRestoreRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }
    public String getMode() {
        return this.mode;
    }

    public CreateHanaRestoreRequest setRecoveryPointInTime(Long recoveryPointInTime) {
        this.recoveryPointInTime = recoveryPointInTime;
        return this;
    }
    public Long getRecoveryPointInTime() {
        return this.recoveryPointInTime;
    }

    public CreateHanaRestoreRequest setSidAdmin(String sidAdmin) {
        this.sidAdmin = sidAdmin;
        return this;
    }
    public String getSidAdmin() {
        return this.sidAdmin;
    }

    public CreateHanaRestoreRequest setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public CreateHanaRestoreRequest setSourceClusterId(String sourceClusterId) {
        this.sourceClusterId = sourceClusterId;
        return this;
    }
    public String getSourceClusterId() {
        return this.sourceClusterId;
    }

    public CreateHanaRestoreRequest setSystemCopy(Boolean systemCopy) {
        this.systemCopy = systemCopy;
        return this;
    }
    public Boolean getSystemCopy() {
        return this.systemCopy;
    }

    public CreateHanaRestoreRequest setUseCatalog(Boolean useCatalog) {
        this.useCatalog = useCatalog;
        return this;
    }
    public Boolean getUseCatalog() {
        return this.useCatalog;
    }

    public CreateHanaRestoreRequest setUseDelta(Boolean useDelta) {
        this.useDelta = useDelta;
        return this;
    }
    public Boolean getUseDelta() {
        return this.useDelta;
    }

    public CreateHanaRestoreRequest setVaultId(String vaultId) {
        this.vaultId = vaultId;
        return this;
    }
    public String getVaultId() {
        return this.vaultId;
    }

    public CreateHanaRestoreRequest setVolumeId(Integer volumeId) {
        this.volumeId = volumeId;
        return this;
    }
    public Integer getVolumeId() {
        return this.volumeId;
    }

}
