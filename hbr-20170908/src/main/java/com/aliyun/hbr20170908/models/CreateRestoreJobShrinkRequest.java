// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class CreateRestoreJobShrinkRequest extends TeaModel {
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
     * <li>SELF_ACCOUNT: current account backup</li>
     * <li>CROSS_ACCOUNT: cross-account backup</li>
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
     * <p>158975xxxxx4625</p>
     */
    @NameInMap("CrossAccountUserId")
    public Long crossAccountUserId;

    /**
     * <p>The edition of Cloud Backup. Valid values:</p>
     * <ul>
     * <li><strong>STANDARD</strong>: Standard Edition. This is the default value.</li>
     * <li><strong>BASIC</strong>: Basic Edition. Only ECS File Backup Essential Edition is supported.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>STANDARD</p>
     */
    @NameInMap("Edition")
    public String edition;

    /**
     * <p>The paths to exclude from the restoration. All files in the specified paths are not restored. The value can be up to 255 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;/var&quot;, &quot;/proc&quot;]</p>
     */
    @NameInMap("Exclude")
    public String exclude;

    /**
     * <p>The details of the restoration to the on-premises environment.</p>
     */
    @NameInMap("FailbackDetail")
    public String failbackDetailShrink;

    /**
     * <p>The paths to restore. All files in the specified paths are restored. The value can be up to 255 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;/home/alice/<em>.pdf&quot;, &quot;/home/bob/</em>.txt&quot;]</p>
     */
    @NameInMap("Include")
    public String include;

    /**
     * <p>Specifies whether the service invocation is invoked by Container Service. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("InitiatedByAck")
    public Boolean initiatedByAck;

    /**
     * <p>The parameters of the restore job.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;includes&quot;:[],&quot;excludes&quot;:[],&quot;conflictPolicy&quot;:&quot;OVERWRITE_EXISTING&quot;}</p>
     */
    @NameInMap("Options")
    public String options;

    /**
     * <p>The details of the Tablestore instance.</p>
     */
    @NameInMap("OtsDetail")
    public String otsDetailShrink;

    /**
     * <p>The data source type of the restore destination. Valid values:</p>
     * <ul>
     * <li><strong>ECS_FILE</strong>: Restores data to ECS files.</li>
     * <li><strong>OSS</strong>: Restores data to Alibaba Cloud OSS.</li>
     * <li><strong>NAS</strong>: Restores data to Alibaba Cloud NAS.</li>
     * <li><strong>COMMON_FILE_SYSTEM</strong>: Restores data to CPFS.</li>
     * <li><strong>OTS_TABLE</strong>: Restores data to Alibaba Cloud Tablestore.</li>
     * <li><strong>UDM_ECS_ROLLBACK</strong>: Restores data to an entire Alibaba Cloud ECS instance.</li>
     * <li><strong>CPFS</strong>: Restores data to CPFS (agentless).</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ECS_FILE</p>
     */
    @NameInMap("RestoreType")
    public String restoreType;

    /**
     * <p>The hash value of the backup snapshot.</p>
     * 
     * <strong>example:</strong>
     * <p>f2fe...</p>
     */
    @NameInMap("SnapshotHash")
    public String snapshotHash;

    /**
     * <p>The ID of the backup snapshot.</p>
     * 
     * <strong>example:</strong>
     * <p>s-********************</p>
     */
    @NameInMap("SnapshotId")
    public String snapshotId;

    /**
     * <p>The data source type. Valid values:</p>
     * <ul>
     * <li><strong>ECS_FILE</strong>: Restores ECS files.</li>
     * <li><strong>OSS</strong>: Restores data from Alibaba Cloud OSS.</li>
     * <li><strong>NAS</strong>: Restores data from Alibaba Cloud NAS.</li>
     * <li><strong>COMMON_FILE_SYSTEM</strong>: Restores data from CPFS with agent-based backup.</li>
     * <li><strong>OTS_TABLE</strong>: Restores data from Alibaba Cloud Tablestore.</li>
     * <li><strong>UDM_ECS</strong>: Restores data from an entire Alibaba Cloud ECS instance.</li>
     * <li><strong>CPFS</strong>: Restores data from CPFS with agentless backup.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ECS_FILE</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    /**
     * <p>The name of the OSS bucket at the restore destination. This parameter is valid only when <strong>RestoreType</strong> is set to <strong>OSS</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>hbr-backup-oss</p>
     */
    @NameInMap("TargetBucket")
    public String targetBucket;

    /**
     * <p>The details of the destination container for the restoration.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;host&quot;:&quot;k8s-node1&quot;,&quot;hostPrefix&quot;:&quot;/var/lib/kubelet/pods/4acb31fe-8577-40ff-bc8c-eccabd835f73/volumes/kubernetes.io~csi/pvc-b050b00e-ef17-4792-aab1-1642355cf1f4/mount&quot;,&quot;pvPath&quot;:&quot;/&quot;}</p>
     */
    @NameInMap("TargetContainer")
    public String targetContainer;

    /**
     * <p>The ID of the destination container cluster for the restoration.</p>
     * 
     * <strong>example:</strong>
     * <p>cc-000amjsc7o1h9506oob7</p>
     */
    @NameInMap("TargetContainerClusterId")
    public String targetContainerClusterId;

    /**
     * <p>The creation time of the file system at the restore destination. This parameter is valid only when <strong>RestoreType</strong> is set to <strong>NAS</strong>. The value is a UNIX timestamp in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1554347313</p>
     */
    @NameInMap("TargetCreateTime")
    public Long targetCreateTime;

    /**
     * <p>The ID of the file system at the restore destination. This parameter is valid only when <strong>RestoreType</strong> is set to <strong>NAS</strong> or <strong>CPFS</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>005494</p>
     */
    @NameInMap("TargetFileSystemId")
    public String targetFileSystemId;

    /**
     * <p>The instance ID of the ECS instance at the recover destination. This parameter is valid only when <strong>RestoreType</strong> is set to <strong>ECS_FILE</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>i-*********************</p>
     */
    @NameInMap("TargetInstanceId")
    public String targetInstanceId;

    /**
     * <p>The name of the destination Tablestore instance for the restoration.</p>
     * 
     * <strong>example:</strong>
     * <p>instancename</p>
     */
    @NameInMap("TargetInstanceName")
    public String targetInstanceName;

    /**
     * <p>The file path at the restore destination. This parameter is valid only when <strong>RestoreType</strong> is set to <strong>ECS_FILE</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>C:\</p>
     */
    @NameInMap("TargetPath")
    public String targetPath;

    /**
     * <p>The object prefix at the restore destination. This parameter is valid only when <strong>RestoreType</strong> is set to <strong>OSS</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>hbr</p>
     */
    @NameInMap("TargetPrefix")
    public String targetPrefix;

    /**
     * <p>The name of the destination Tablestore table for the restoration.</p>
     * 
     * <strong>example:</strong>
     * <p>tablename</p>
     */
    @NameInMap("TargetTableName")
    public String targetTableName;

    /**
     * <p>The point in time to which Tablestore data is restored. The value is a UNIX timestamp in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1642496881</p>
     */
    @NameInMap("TargetTime")
    public Long targetTime;

    /**
     * <p>The details of the full-copy backup. This parameter is valid only when SourceType is set to UDM_ECS. The value is a JSON string. The details to be passed vary based on the value of RestoreType:</p>
     * <ul>
     * <li><strong>UDM_ECS_DISK</strong>: ECS cloud disk cloning.<ul>
     * <li><strong>targetInstanceId</strong>: string. Required. Instance ID of the destination ECS instance to which the cloned cloud disk is to be mounted.</li>
     * <li><strong>diskCategory</strong>: string. Required. The type of the destination cloud disk.</li>
     * <li><strong>diskPerformanceLevel</strong>: string. The performance level of the cloud disk. This parameter is valid when diskCategory is set to essd. Valid values: PL0, PL1, PL2, and PL3. Default value: PL1.</li>
     * </ul>
     * </li>
     * <li><strong>UDM_ECS_DISK_ROLLBACK</strong>: ECS cloud disk restoration.<ul>
     * <li><strong>sourceInstanceId</strong>: string. Required. Instance ID of the source ECS instance.</li>
     * <li><strong>foreceRestore</strong>: bool. Default value: false. Specifies whether to force the restoration. If foreceRestore is set to true and the backed-up cloud disk has been unmounted from the original ECS instance or mounted to a new ECS instance, the restore job still restores the cloud disk. Proceed with caution.</li>
     * <li><strong>bootAfterRestore</strong>: bool. Default value: false. Specifies whether to start the ECS instance after the restoration.</li>
     * </ul>
     * </li>
     * <li><strong>UDM_ECS</strong>: Entire ECS instance cloning.<ul>
     * <li><strong>bootAfterRestore</strong>: bool. Default value: false. Specifies whether to start the ECS instance after the restoration.</li>
     * <li><strong>diskCategory</strong>: string. Required. The type of the destination cloud disk.</li>
     * <li><strong>diskPerformanceLevel</strong>: string. The performance level of the cloud disk. This parameter is valid when diskCategory is set to essd. Valid values: PL0, PL1, PL2, and PL3. Default value: PL1.</li>
     * <li><strong>instanceType</strong>: string. Required. The instance type of the destination ECS instance.</li>
     * <li><strong>restoredNetwork</strong>: string. Required. The vSwitch ID of the destination ECS instance.</li>
     * <li><strong>securityGroup</strong>: string. Required. The security group ID of the destination ECS instance.</li>
     * <li><strong>restoredName</strong>: string. Required. The name of the destination ECS instance.</li>
     * <li><strong>restoredHostName</strong>: string. Required. The hostname of the destination ECS instance.</li>
     * <li><strong>allocatePublicIp</strong>: bool. Default value: false. Specifies whether to assign a public IP address to the destination ECS instance.</li>
     * <li><strong>privateIpAddress</strong>: string. The internal IP address of the destination ECS instance. If this parameter is not specified, an IP address is randomly assigned by using DHCP.</li>
     * </ul>
     * </li>
     * <li><strong>UDM_ECS_ROLLBACK</strong>: Entire ECS instance restoration.<ul>
     * <li><strong>sourceInstanceId</strong>: string. Required. Instance ID of the source ECS instance.</li>
     * <li><strong>forceRestore</strong>: bool. Default value: false. Specifies whether to force the restoration. If forceRestore is set to true and the backed-up cloud disk has been unmounted from the original ECS instance or mounted to a new ECS instance, the restore job still restores the cloud disk. Proceed with caution.</li>
     * <li><strong>bootAfterRestore</strong>: bool. Default value: false. Specifies whether to start the ECS instance after the restoration.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;sourceInstanceId&quot;:&quot;i-uf62te6pm3iwsyxyz66q&quot;,&quot;bootAfterRestore&quot;:false}</p>
     */
    @NameInMap("UdmDetail")
    public String udmDetailShrink;

    /**
     * <p>The destination region for the restoration. This parameter is valid only when <strong>SourceType</strong> is set to <strong>UDM_ECS</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("UdmRegionId")
    public String udmRegionId;

    /**
     * <p>The ID of the backup vault to which the backup snapshot belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>v-*********************</p>
     */
    @NameInMap("VaultId")
    public String vaultId;

    public static CreateRestoreJobShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateRestoreJobShrinkRequest self = new CreateRestoreJobShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateRestoreJobShrinkRequest setCrossAccountRoleName(String crossAccountRoleName) {
        this.crossAccountRoleName = crossAccountRoleName;
        return this;
    }
    public String getCrossAccountRoleName() {
        return this.crossAccountRoleName;
    }

    public CreateRestoreJobShrinkRequest setCrossAccountType(String crossAccountType) {
        this.crossAccountType = crossAccountType;
        return this;
    }
    public String getCrossAccountType() {
        return this.crossAccountType;
    }

    public CreateRestoreJobShrinkRequest setCrossAccountUserId(Long crossAccountUserId) {
        this.crossAccountUserId = crossAccountUserId;
        return this;
    }
    public Long getCrossAccountUserId() {
        return this.crossAccountUserId;
    }

    public CreateRestoreJobShrinkRequest setEdition(String edition) {
        this.edition = edition;
        return this;
    }
    public String getEdition() {
        return this.edition;
    }

    public CreateRestoreJobShrinkRequest setExclude(String exclude) {
        this.exclude = exclude;
        return this;
    }
    public String getExclude() {
        return this.exclude;
    }

    public CreateRestoreJobShrinkRequest setFailbackDetailShrink(String failbackDetailShrink) {
        this.failbackDetailShrink = failbackDetailShrink;
        return this;
    }
    public String getFailbackDetailShrink() {
        return this.failbackDetailShrink;
    }

    public CreateRestoreJobShrinkRequest setInclude(String include) {
        this.include = include;
        return this;
    }
    public String getInclude() {
        return this.include;
    }

    public CreateRestoreJobShrinkRequest setInitiatedByAck(Boolean initiatedByAck) {
        this.initiatedByAck = initiatedByAck;
        return this;
    }
    public Boolean getInitiatedByAck() {
        return this.initiatedByAck;
    }

    public CreateRestoreJobShrinkRequest setOptions(String options) {
        this.options = options;
        return this;
    }
    public String getOptions() {
        return this.options;
    }

    public CreateRestoreJobShrinkRequest setOtsDetailShrink(String otsDetailShrink) {
        this.otsDetailShrink = otsDetailShrink;
        return this;
    }
    public String getOtsDetailShrink() {
        return this.otsDetailShrink;
    }

    public CreateRestoreJobShrinkRequest setRestoreType(String restoreType) {
        this.restoreType = restoreType;
        return this;
    }
    public String getRestoreType() {
        return this.restoreType;
    }

    public CreateRestoreJobShrinkRequest setSnapshotHash(String snapshotHash) {
        this.snapshotHash = snapshotHash;
        return this;
    }
    public String getSnapshotHash() {
        return this.snapshotHash;
    }

    public CreateRestoreJobShrinkRequest setSnapshotId(String snapshotId) {
        this.snapshotId = snapshotId;
        return this;
    }
    public String getSnapshotId() {
        return this.snapshotId;
    }

    public CreateRestoreJobShrinkRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public CreateRestoreJobShrinkRequest setTargetBucket(String targetBucket) {
        this.targetBucket = targetBucket;
        return this;
    }
    public String getTargetBucket() {
        return this.targetBucket;
    }

    public CreateRestoreJobShrinkRequest setTargetContainer(String targetContainer) {
        this.targetContainer = targetContainer;
        return this;
    }
    public String getTargetContainer() {
        return this.targetContainer;
    }

    public CreateRestoreJobShrinkRequest setTargetContainerClusterId(String targetContainerClusterId) {
        this.targetContainerClusterId = targetContainerClusterId;
        return this;
    }
    public String getTargetContainerClusterId() {
        return this.targetContainerClusterId;
    }

    public CreateRestoreJobShrinkRequest setTargetCreateTime(Long targetCreateTime) {
        this.targetCreateTime = targetCreateTime;
        return this;
    }
    public Long getTargetCreateTime() {
        return this.targetCreateTime;
    }

    public CreateRestoreJobShrinkRequest setTargetFileSystemId(String targetFileSystemId) {
        this.targetFileSystemId = targetFileSystemId;
        return this;
    }
    public String getTargetFileSystemId() {
        return this.targetFileSystemId;
    }

    public CreateRestoreJobShrinkRequest setTargetInstanceId(String targetInstanceId) {
        this.targetInstanceId = targetInstanceId;
        return this;
    }
    public String getTargetInstanceId() {
        return this.targetInstanceId;
    }

    public CreateRestoreJobShrinkRequest setTargetInstanceName(String targetInstanceName) {
        this.targetInstanceName = targetInstanceName;
        return this;
    }
    public String getTargetInstanceName() {
        return this.targetInstanceName;
    }

    public CreateRestoreJobShrinkRequest setTargetPath(String targetPath) {
        this.targetPath = targetPath;
        return this;
    }
    public String getTargetPath() {
        return this.targetPath;
    }

    public CreateRestoreJobShrinkRequest setTargetPrefix(String targetPrefix) {
        this.targetPrefix = targetPrefix;
        return this;
    }
    public String getTargetPrefix() {
        return this.targetPrefix;
    }

    public CreateRestoreJobShrinkRequest setTargetTableName(String targetTableName) {
        this.targetTableName = targetTableName;
        return this;
    }
    public String getTargetTableName() {
        return this.targetTableName;
    }

    public CreateRestoreJobShrinkRequest setTargetTime(Long targetTime) {
        this.targetTime = targetTime;
        return this;
    }
    public Long getTargetTime() {
        return this.targetTime;
    }

    public CreateRestoreJobShrinkRequest setUdmDetailShrink(String udmDetailShrink) {
        this.udmDetailShrink = udmDetailShrink;
        return this;
    }
    public String getUdmDetailShrink() {
        return this.udmDetailShrink;
    }

    public CreateRestoreJobShrinkRequest setUdmRegionId(String udmRegionId) {
        this.udmRegionId = udmRegionId;
        return this;
    }
    public String getUdmRegionId() {
        return this.udmRegionId;
    }

    public CreateRestoreJobShrinkRequest setVaultId(String vaultId) {
        this.vaultId = vaultId;
        return this;
    }
    public String getVaultId() {
        return this.vaultId;
    }

}
