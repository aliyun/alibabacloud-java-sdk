// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_aic20230930.models;

import com.aliyun.tea.*;

public class BackupFileRequest extends TeaModel {
    /**
     * <p>The list of instance IDs.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("AndroidInstanceIdList")
    public java.util.List<String> androidInstanceIdList;

    /**
     * <p>Specifies whether to perform a full-device backup.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("BackupAll")
    public Boolean backupAll;

    /**
     * <p>The name of the backup file.</p>
     * 
     * <strong>example:</strong>
     * <p>MyBackup</p>
     */
    @NameInMap("BackupFileName")
    public String backupFileName;

    /**
     * <p>The upload address of the backup file.</p>
     * <blockquote>
     * <p>If you upload the file to an OSS bucket, call the describeBuckets operation to obtain the bucketName, and select ossObjectList to obtain the key. The key is the folder path in the OSS bucket. Concatenate them into <code>oss://${bucketName}/${key}</code>.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     */
    @NameInMap("BackupFilePath")
    public String backupFilePath;

    /**
     * <p>The full-device backup link mode (optional). Specifies the backup method used for full-device backup. Different methods have different instance version requirements. PARTIAL_FILE (default): if not specified, the system selects based on the existing policy. FULL_FILE: full-device backup, which requires image version &gt; 26.04 and Android system version 12, 14, or 17. FILE_SYSTEM: block-level file system image backup (fully retains file system data to resolve some app compatibility issues), which requires image version &gt;= 26.09 and Android system version 12 or 14. If the corresponding version requirements are not met, the default method is used. This parameter takes effect only for full-device backup of VM instances.</p>
     * 
     * <strong>example:</strong>
     * <p>PARTIAL_FILE</p>
     */
    @NameInMap("BackupType")
    public String backupType;

    /**
     * <p>The user-defined backup scripts (optional). If this parameter is not specified, all instances use the built-in scripts of the platform, and the behavior remains exactly the same as before. Each item represents a script: if TestInstanceIds is specified, only the instances in the list use this script (which must be a subset of AndroidInstanceIdList); if not specified, the script serves as the full fallback script for this task (a task can have at most one item without TestInstanceIds). The array limit is 11. Contact Wuying technical support to use this field.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;OssBucket&quot;:&quot;my-bucket&quot;,&quot;OssObjectKey&quot;:&quot;script/backup.sh&quot;,&quot;OssEndpoint&quot;:&quot;oss-cn-hangzhou-internal.aliyuncs.com&quot;,&quot;OssRegion&quot;:&quot;cn-hangzhou&quot;}]</p>
     */
    @NameInMap("CustomScripts")
    public java.util.List<BackupFileRequestCustomScripts> customScripts;

    /**
     * <p>The description of the backup file.</p>
     * 
     * <strong>example:</strong>
     * <p>This is a request to back up /data</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The list of application package names excluded from full-device backup. For matched applications, only APK collection is skipped, and user data is backed up as usual. If this parameter is not specified, no applications are excluded.</p>
     */
    @NameInMap("ExcludeAppList")
    public java.util.List<String> excludeAppList;

    /**
     * <p>The list of file paths in the Android container to exclude during backup.</p>
     */
    @NameInMap("ExcludeSourceFilePathList")
    public java.util.List<String> excludeSourceFilePathList;

    /**
     * <p>The list of application package names to back up.</p>
     */
    @NameInMap("SourceAppList")
    public java.util.List<String> sourceAppList;

    /**
     * <p>The list of file paths to back up.</p>
     */
    @NameInMap("SourceFilePathList")
    public java.util.List<String> sourceFilePathList;

    /**
     * <p>The domain name of the backup address.</p>
     * <blockquote>
     * <p>If you upload the file to an OSS bucket, call the describeBuckets operation to obtain the bucket. If the cloud phone and the bucket are in the same region, obtain the intranetEndpoint field. If they are in different regions, obtain the extranetEndpoint field.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>oss-cn-shanghai-internal.aliyuncs.com</p>
     */
    @NameInMap("UploadEndpoint")
    public String uploadEndpoint;

    /**
     * <p>The backup type.</p>
     * 
     * <strong>example:</strong>
     * <p>OSS</p>
     */
    @NameInMap("UploadType")
    public String uploadType;

    public static BackupFileRequest build(java.util.Map<String, ?> map) throws Exception {
        BackupFileRequest self = new BackupFileRequest();
        return TeaModel.build(map, self);
    }

    public BackupFileRequest setAndroidInstanceIdList(java.util.List<String> androidInstanceIdList) {
        this.androidInstanceIdList = androidInstanceIdList;
        return this;
    }
    public java.util.List<String> getAndroidInstanceIdList() {
        return this.androidInstanceIdList;
    }

    public BackupFileRequest setBackupAll(Boolean backupAll) {
        this.backupAll = backupAll;
        return this;
    }
    public Boolean getBackupAll() {
        return this.backupAll;
    }

    public BackupFileRequest setBackupFileName(String backupFileName) {
        this.backupFileName = backupFileName;
        return this;
    }
    public String getBackupFileName() {
        return this.backupFileName;
    }

    public BackupFileRequest setBackupFilePath(String backupFilePath) {
        this.backupFilePath = backupFilePath;
        return this;
    }
    public String getBackupFilePath() {
        return this.backupFilePath;
    }

    public BackupFileRequest setBackupType(String backupType) {
        this.backupType = backupType;
        return this;
    }
    public String getBackupType() {
        return this.backupType;
    }

    public BackupFileRequest setCustomScripts(java.util.List<BackupFileRequestCustomScripts> customScripts) {
        this.customScripts = customScripts;
        return this;
    }
    public java.util.List<BackupFileRequestCustomScripts> getCustomScripts() {
        return this.customScripts;
    }

    public BackupFileRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public BackupFileRequest setExcludeAppList(java.util.List<String> excludeAppList) {
        this.excludeAppList = excludeAppList;
        return this;
    }
    public java.util.List<String> getExcludeAppList() {
        return this.excludeAppList;
    }

    public BackupFileRequest setExcludeSourceFilePathList(java.util.List<String> excludeSourceFilePathList) {
        this.excludeSourceFilePathList = excludeSourceFilePathList;
        return this;
    }
    public java.util.List<String> getExcludeSourceFilePathList() {
        return this.excludeSourceFilePathList;
    }

    public BackupFileRequest setSourceAppList(java.util.List<String> sourceAppList) {
        this.sourceAppList = sourceAppList;
        return this;
    }
    public java.util.List<String> getSourceAppList() {
        return this.sourceAppList;
    }

    public BackupFileRequest setSourceFilePathList(java.util.List<String> sourceFilePathList) {
        this.sourceFilePathList = sourceFilePathList;
        return this;
    }
    public java.util.List<String> getSourceFilePathList() {
        return this.sourceFilePathList;
    }

    public BackupFileRequest setUploadEndpoint(String uploadEndpoint) {
        this.uploadEndpoint = uploadEndpoint;
        return this;
    }
    public String getUploadEndpoint() {
        return this.uploadEndpoint;
    }

    public BackupFileRequest setUploadType(String uploadType) {
        this.uploadType = uploadType;
        return this;
    }
    public String getUploadType() {
        return this.uploadType;
    }

    public static class BackupFileRequestCustomScripts extends TeaModel {
        /**
         * <p>The name of the user OSS bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>my-bucket</p>
         */
        @NameInMap("OssBucket")
        public String ossBucket;

        /**
         * <p>The internal endpoint of the user OSS (must end with -internal.aliyuncs.com).</p>
         * 
         * <strong>example:</strong>
         * <p>oss-cn-hangzhou-internal.aliyuncs.com</p>
         */
        @NameInMap("OssEndpoint")
        public String ossEndpoint;

        /**
         * <p>The objectKey of the user OSS (the path of the script in the bucket).</p>
         * 
         * <strong>example:</strong>
         * <p>script/backup.sh</p>
         */
        @NameInMap("OssObjectKey")
        public String ossObjectKey;

        /**
         * <p>The region of the user OSS bucket (must be the same as the instance region).</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("OssRegion")
        public String ossRegion;

        /**
         * <p>Optional. The list of instance IDs bound to this script, which must be a subset of the current AndroidInstanceIdList. If this parameter is not specified, the script serves as the full fallback script for this task. Maximum 100.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;acp-0n4k52uiyon472rq0&quot;]</p>
         */
        @NameInMap("TestInstanceIds")
        public java.util.List<String> testInstanceIds;

        public static BackupFileRequestCustomScripts build(java.util.Map<String, ?> map) throws Exception {
            BackupFileRequestCustomScripts self = new BackupFileRequestCustomScripts();
            return TeaModel.build(map, self);
        }

        public BackupFileRequestCustomScripts setOssBucket(String ossBucket) {
            this.ossBucket = ossBucket;
            return this;
        }
        public String getOssBucket() {
            return this.ossBucket;
        }

        public BackupFileRequestCustomScripts setOssEndpoint(String ossEndpoint) {
            this.ossEndpoint = ossEndpoint;
            return this;
        }
        public String getOssEndpoint() {
            return this.ossEndpoint;
        }

        public BackupFileRequestCustomScripts setOssObjectKey(String ossObjectKey) {
            this.ossObjectKey = ossObjectKey;
            return this;
        }
        public String getOssObjectKey() {
            return this.ossObjectKey;
        }

        public BackupFileRequestCustomScripts setOssRegion(String ossRegion) {
            this.ossRegion = ossRegion;
            return this;
        }
        public String getOssRegion() {
            return this.ossRegion;
        }

        public BackupFileRequestCustomScripts setTestInstanceIds(java.util.List<String> testInstanceIds) {
            this.testInstanceIds = testInstanceIds;
            return this;
        }
        public java.util.List<String> getTestInstanceIds() {
            return this.testInstanceIds;
        }

    }

}
