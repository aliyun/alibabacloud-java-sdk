// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_aic20230930.models;

import com.aliyun.tea.*;

public class RecoveryFileRequest extends TeaModel {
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
     * <p>The ID of the backup file.</p>
     * 
     * <strong>example:</strong>
     * <p>bf-azhps4rdyi2th****</p>
     */
    @NameInMap("BackupFileId")
    public String backupFileId;

    /**
     * <p>The OSS address where the backup file is uploaded.
     * <notice>Call the DescribeBuckets operation to obtain the bucket name, and select ossObjectList to obtain the key. The key is the path of the backup file. Concatenate them into the format &quot;oss://${bucketName}/${key}&quot;.</notice></p>
     */
    @NameInMap("BackupFilePath")
    public String backupFilePath;

    /**
     * <p>The custom restoration scripts. This parameter is optional. If this parameter is not specified, all instances use the built-in scripts of the platform, and the behavior remains exactly the same as before. Each item represents a script. If TestInstanceIds is specified, only the instances in the list use the script, which must be a subset of AndroidInstanceIdList. If TestInstanceIds is not specified, the script serves as the fallback script for all instances in the current task. A task can have at most one item without TestInstanceIds. The maximum array size is 11.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;OssBucket&quot;:&quot;my-bucket&quot;,&quot;OssObjectKey&quot;:&quot;script/recover.sh&quot;,&quot;OssEndpoint&quot;:&quot;oss-cn-hangzhou-internal.aliyuncs.com&quot;,&quot;OssRegion&quot;:&quot;cn-hangzhou&quot;}]</p>
     */
    @NameInMap("CustomScripts")
    public java.util.List<RecoveryFileRequestCustomScripts> customScripts;

    /**
     * <p>The list of excluded app package names for full-device restoration. Matched apps are not uninstalled and their APKs are not installed (compatible with legacy backups containing APKs), and only user data is replaced. Empty shells must be installed by the customer by running the pm install command. If this parameter is not specified, no apps are excluded.</p>
     */
    @NameInMap("ExcludeAppList")
    public java.util.List<String> excludeAppList;

    /**
     * <p>The domain name of the backup address.
     * <notice>Call the DescribeBuckets operation to obtain the bucket. If the cloud phone and the bucket are in the same region, obtain the IntranetEndpoint field. If they are in different regions, obtain the ExtranetEndpoint field.</notice></p>
     * 
     * <strong>example:</strong>
     * <p>oss-cn-hangzhou-internal.aliyuncs.com</p>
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

    public static RecoveryFileRequest build(java.util.Map<String, ?> map) throws Exception {
        RecoveryFileRequest self = new RecoveryFileRequest();
        return TeaModel.build(map, self);
    }

    public RecoveryFileRequest setAndroidInstanceIdList(java.util.List<String> androidInstanceIdList) {
        this.androidInstanceIdList = androidInstanceIdList;
        return this;
    }
    public java.util.List<String> getAndroidInstanceIdList() {
        return this.androidInstanceIdList;
    }

    public RecoveryFileRequest setBackupAll(Boolean backupAll) {
        this.backupAll = backupAll;
        return this;
    }
    public Boolean getBackupAll() {
        return this.backupAll;
    }

    public RecoveryFileRequest setBackupFileId(String backupFileId) {
        this.backupFileId = backupFileId;
        return this;
    }
    public String getBackupFileId() {
        return this.backupFileId;
    }

    public RecoveryFileRequest setBackupFilePath(String backupFilePath) {
        this.backupFilePath = backupFilePath;
        return this;
    }
    public String getBackupFilePath() {
        return this.backupFilePath;
    }

    public RecoveryFileRequest setCustomScripts(java.util.List<RecoveryFileRequestCustomScripts> customScripts) {
        this.customScripts = customScripts;
        return this;
    }
    public java.util.List<RecoveryFileRequestCustomScripts> getCustomScripts() {
        return this.customScripts;
    }

    public RecoveryFileRequest setExcludeAppList(java.util.List<String> excludeAppList) {
        this.excludeAppList = excludeAppList;
        return this;
    }
    public java.util.List<String> getExcludeAppList() {
        return this.excludeAppList;
    }

    public RecoveryFileRequest setUploadEndpoint(String uploadEndpoint) {
        this.uploadEndpoint = uploadEndpoint;
        return this;
    }
    public String getUploadEndpoint() {
        return this.uploadEndpoint;
    }

    public RecoveryFileRequest setUploadType(String uploadType) {
        this.uploadType = uploadType;
        return this;
    }
    public String getUploadType() {
        return this.uploadType;
    }

    public static class RecoveryFileRequestCustomScripts extends TeaModel {
        /**
         * <p>The name of the user OSS bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>my-bucket</p>
         */
        @NameInMap("OssBucket")
        public String ossBucket;

        /**
         * <p>The internal endpoint of the user OSS. The endpoint must end with -internal.aliyuncs.com.</p>
         * 
         * <strong>example:</strong>
         * <p>oss-cn-hangzhou-internal.aliyuncs.com</p>
         */
        @NameInMap("OssEndpoint")
        public String ossEndpoint;

        /**
         * <p>The object key of the user OSS, which is the path of the script in the bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>script/recover.sh</p>
         */
        @NameInMap("OssObjectKey")
        public String ossObjectKey;

        /**
         * <p>The region of the user OSS bucket. The region must be the same as the region of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("OssRegion")
        public String ossRegion;

        /**
         * <p>The list of instance IDs bound to the script. This parameter is optional. The IDs must be a subset of AndroidInstanceIdList. If this parameter is not specified, the script serves as the fallback script for all instances in the current task. You can specify up to 100 instance IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;acp-0n4k52uiyon472rq0&quot;]</p>
         */
        @NameInMap("TestInstanceIds")
        public java.util.List<String> testInstanceIds;

        public static RecoveryFileRequestCustomScripts build(java.util.Map<String, ?> map) throws Exception {
            RecoveryFileRequestCustomScripts self = new RecoveryFileRequestCustomScripts();
            return TeaModel.build(map, self);
        }

        public RecoveryFileRequestCustomScripts setOssBucket(String ossBucket) {
            this.ossBucket = ossBucket;
            return this;
        }
        public String getOssBucket() {
            return this.ossBucket;
        }

        public RecoveryFileRequestCustomScripts setOssEndpoint(String ossEndpoint) {
            this.ossEndpoint = ossEndpoint;
            return this;
        }
        public String getOssEndpoint() {
            return this.ossEndpoint;
        }

        public RecoveryFileRequestCustomScripts setOssObjectKey(String ossObjectKey) {
            this.ossObjectKey = ossObjectKey;
            return this;
        }
        public String getOssObjectKey() {
            return this.ossObjectKey;
        }

        public RecoveryFileRequestCustomScripts setOssRegion(String ossRegion) {
            this.ossRegion = ossRegion;
            return this;
        }
        public String getOssRegion() {
            return this.ossRegion;
        }

        public RecoveryFileRequestCustomScripts setTestInstanceIds(java.util.List<String> testInstanceIds) {
            this.testInstanceIds = testInstanceIds;
            return this;
        }
        public java.util.List<String> getTestInstanceIds() {
            return this.testInstanceIds;
        }

    }

}
