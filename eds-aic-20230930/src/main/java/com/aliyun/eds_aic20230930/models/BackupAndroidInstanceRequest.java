// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_aic20230930.models;

import com.aliyun.tea.*;

public class BackupAndroidInstanceRequest extends TeaModel {
    /**
     * <p>The list of instance IDs.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("AndroidInstanceIdList")
    public java.util.List<String> androidInstanceIdList;

    /**
     * <p>The name of the backup file.</p>
     * 
     * <strong>example:</strong>
     * <p>abc</p>
     */
    @NameInMap("BackupFileName")
    public String backupFileName;

    /**
     * <p>The upload URL of the backup file.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("BackupFilePath")
    public String backupFilePath;

    /**
     * <p>The full instance backup mode. This parameter is optional and specifies the backup method used for the full instance backup. Different methods have different instance version requirements. PARTIAL_FILE (default): if not specified, the system selects the method based on existing policies. FULL_FILE: full instance backup, which requires an image version later than 26.04 and Android 12, 14, or 17. FILE_SYSTEM: block-level file system image backup, which fully retains file system data to resolve application compatibility issues and requires an image version of 26.09 or later and Android 12 or 14. If the corresponding version requirements are not met, the default method is used. This parameter takes effect only for full instance backups of VM instances.</p>
     * 
     * <strong>example:</strong>
     * <p>PARTIAL_FILE</p>
     */
    @NameInMap("BackupType")
    public String backupType;

    /**
     * <p>The description of the full instance backup.</p>
     * 
     * <strong>example:</strong>
     * <p>this is a backup android instance</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The list of excluded application package names for full instance backup. Matched applications skip APK collection while user data is backed up as usual. If this parameter is not specified, no applications are excluded.</p>
     */
    @NameInMap("ExcludeAppList")
    public java.util.List<String> excludeAppList;

    /**
     * <p>The backup region.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>oss-cn-hangzhou-internal.aliyuncs.com</p>
     */
    @NameInMap("UploadEndpoint")
    public String uploadEndpoint;

    public static BackupAndroidInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        BackupAndroidInstanceRequest self = new BackupAndroidInstanceRequest();
        return TeaModel.build(map, self);
    }

    public BackupAndroidInstanceRequest setAndroidInstanceIdList(java.util.List<String> androidInstanceIdList) {
        this.androidInstanceIdList = androidInstanceIdList;
        return this;
    }
    public java.util.List<String> getAndroidInstanceIdList() {
        return this.androidInstanceIdList;
    }

    public BackupAndroidInstanceRequest setBackupFileName(String backupFileName) {
        this.backupFileName = backupFileName;
        return this;
    }
    public String getBackupFileName() {
        return this.backupFileName;
    }

    public BackupAndroidInstanceRequest setBackupFilePath(String backupFilePath) {
        this.backupFilePath = backupFilePath;
        return this;
    }
    public String getBackupFilePath() {
        return this.backupFilePath;
    }

    public BackupAndroidInstanceRequest setBackupType(String backupType) {
        this.backupType = backupType;
        return this;
    }
    public String getBackupType() {
        return this.backupType;
    }

    public BackupAndroidInstanceRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public BackupAndroidInstanceRequest setExcludeAppList(java.util.List<String> excludeAppList) {
        this.excludeAppList = excludeAppList;
        return this;
    }
    public java.util.List<String> getExcludeAppList() {
        return this.excludeAppList;
    }

    public BackupAndroidInstanceRequest setUploadEndpoint(String uploadEndpoint) {
        this.uploadEndpoint = uploadEndpoint;
        return this;
    }
    public String getUploadEndpoint() {
        return this.uploadEndpoint;
    }

}
