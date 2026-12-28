// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteBackupSnapshotRequest extends TeaModel {
    /**
     * <p>The list of backup regions.</p>
     */
    @NameInMap("BackupRegionIdList")
    public java.util.List<String> backupRegionIdList;

    /**
     * <p>The list of backup snapshots.</p>
     */
    @NameInMap("BackupSnapshotList")
    public java.util.List<DeleteBackupSnapshotRequestBackupSnapshotList> backupSnapshotList;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to query this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>Specifies whether to retain the latest snapshot.</p>
     * <ul>
     * <li><strong>true</strong>: Yes.</li>
     * <li><strong>false</strong>: No.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("RetainLatestSnapshot")
    public Boolean retainLatestSnapshot;

    public static DeleteBackupSnapshotRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteBackupSnapshotRequest self = new DeleteBackupSnapshotRequest();
        return TeaModel.build(map, self);
    }

    public DeleteBackupSnapshotRequest setBackupRegionIdList(java.util.List<String> backupRegionIdList) {
        this.backupRegionIdList = backupRegionIdList;
        return this;
    }
    public java.util.List<String> getBackupRegionIdList() {
        return this.backupRegionIdList;
    }

    public DeleteBackupSnapshotRequest setBackupSnapshotList(java.util.List<DeleteBackupSnapshotRequestBackupSnapshotList> backupSnapshotList) {
        this.backupSnapshotList = backupSnapshotList;
        return this;
    }
    public java.util.List<DeleteBackupSnapshotRequestBackupSnapshotList> getBackupSnapshotList() {
        return this.backupSnapshotList;
    }

    public DeleteBackupSnapshotRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DeleteBackupSnapshotRequest setRetainLatestSnapshot(Boolean retainLatestSnapshot) {
        this.retainLatestSnapshot = retainLatestSnapshot;
        return this;
    }
    public Boolean getRetainLatestSnapshot() {
        return this.retainLatestSnapshot;
    }

    public static class DeleteBackupSnapshotRequestBackupSnapshotList extends TeaModel {
        /**
         * <p>The ID of the backup client.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeSnapshots~~">DescribeSnapshots</a> operation to query this parameter.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c-000a4h33w14ka8xa****</p>
         */
        @NameInMap("ClientId")
        public String clientId;

        /**
         * <p>The ID of the server instance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>i-j6cj8vyajp1fo4at****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The region of the Security Center instance. Valid values:</p>
         * <ul>
         * <li><strong>cn-hangzhou</strong>: Hangzhou</li>
         * <li><strong>ap-southeast-1</strong>: Singapore</li>
         * <li><strong>cn-beijing</strong>: Beijing</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The ID of the snapshot to be deleted.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeSnapshots~~">DescribeSnapshots</a> operation to query this parameter.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>s-000f9p6r5trm6u4d****</p>
         */
        @NameInMap("SnapshotId")
        public String snapshotId;

        /**
         * <p>The type of the data source. Valid values:</p>
         * <ul>
         * <li><strong>ECS_FILE</strong>: backup snapshots of ECS files</li>
         * <li><strong>OSS</strong>: backup snapshots of Alibaba Cloud OSS</li>
         * <li><strong>NAS</strong>: backup snapshots of Alibaba Cloud NAS</li>
         * <li><strong>OTS_TABLE</strong>: backup snapshots of Alibaba Cloud Tablestore</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ECS_FILE</p>
         */
        @NameInMap("SourceType")
        public String sourceType;

        /**
         * <p>The ID of the backup vault for the restoration task.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeSnapshots~~">DescribeSnapshots</a> operation to query this parameter.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>v-0004vhwcs2pmacfz****</p>
         */
        @NameInMap("VaultId")
        public String vaultId;

        public static DeleteBackupSnapshotRequestBackupSnapshotList build(java.util.Map<String, ?> map) throws Exception {
            DeleteBackupSnapshotRequestBackupSnapshotList self = new DeleteBackupSnapshotRequestBackupSnapshotList();
            return TeaModel.build(map, self);
        }

        public DeleteBackupSnapshotRequestBackupSnapshotList setClientId(String clientId) {
            this.clientId = clientId;
            return this;
        }
        public String getClientId() {
            return this.clientId;
        }

        public DeleteBackupSnapshotRequestBackupSnapshotList setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public DeleteBackupSnapshotRequestBackupSnapshotList setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public DeleteBackupSnapshotRequestBackupSnapshotList setSnapshotId(String snapshotId) {
            this.snapshotId = snapshotId;
            return this;
        }
        public String getSnapshotId() {
            return this.snapshotId;
        }

        public DeleteBackupSnapshotRequestBackupSnapshotList setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public DeleteBackupSnapshotRequestBackupSnapshotList setVaultId(String vaultId) {
            this.vaultId = vaultId;
            return this;
        }
        public String getVaultId() {
            return this.vaultId;
        }

    }

}
