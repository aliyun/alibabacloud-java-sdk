// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class AlterPartitionStorageRequest extends TeaModel {
    /**
     * <p>The name of the target partition. This parameter is required. Concatenate the partition keys in the order of the table partition keys in the key=value format, and separate multi-level partitions with a forward slash (/).</p>
     * 
     * <strong>example:</strong>
     * <p>dt=2026-12-01/hr=10</p>
     */
    @NameInMap("partitionName")
    public String partitionName;

    /**
     * <p>The storage action to be executed. This parameter is required. Valid values:</p>
     * <ul>
     * <li>TO_RESTORE: Restores an archive or cold archive partition.</li>
     * <li>TO_STANDARD: Transitions the partition to standard storage.</li>
     * <li>TO_IA: Transitions the partition to Infrequent Access storage.</li>
     * <li>TO_ARCHIVE: Transitions the partition to archive storage.</li>
     * <li>TO_COLD_ARCHIVE: Transitions the partition to cold archive storage.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>TO_RESTORE</p>
     */
    @NameInMap("storageAction")
    public String storageAction;

    /**
     * <p>The extended parameters for the storage action in key-value pairs. Only when storageAction is set to TO_RESTORE, you can optionally pass the key storage-lifecycle.restore-state.duration-day to specify the restore duration in days. Archive storage supports 1 to 7 days, and cold archive storage supports 1 to 365 days. The default value is 1 if this parameter is not specified. Do not pass this parameter when executing other storage class transition actions.</p>
     */
    @NameInMap("storageActionParams")
    public java.util.Map<String, String> storageActionParams;

    /**
     * <p>A reserved field. Do not pass an actual storage class enumeration when calling this operation. Leave it empty or pass NONE. Specify the target operation uniformly through storageAction.</p>
     * 
     * <strong>example:</strong>
     * <p>NONE</p>
     */
    @NameInMap("storageClass")
    public String storageClass;

    public static AlterPartitionStorageRequest build(java.util.Map<String, ?> map) throws Exception {
        AlterPartitionStorageRequest self = new AlterPartitionStorageRequest();
        return TeaModel.build(map, self);
    }

    public AlterPartitionStorageRequest setPartitionName(String partitionName) {
        this.partitionName = partitionName;
        return this;
    }
    public String getPartitionName() {
        return this.partitionName;
    }

    public AlterPartitionStorageRequest setStorageAction(String storageAction) {
        this.storageAction = storageAction;
        return this;
    }
    public String getStorageAction() {
        return this.storageAction;
    }

    public AlterPartitionStorageRequest setStorageActionParams(java.util.Map<String, String> storageActionParams) {
        this.storageActionParams = storageActionParams;
        return this;
    }
    public java.util.Map<String, String> getStorageActionParams() {
        return this.storageActionParams;
    }

    public AlterPartitionStorageRequest setStorageClass(String storageClass) {
        this.storageClass = storageClass;
        return this;
    }
    public String getStorageClass() {
        return this.storageClass;
    }

}
