// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class AlterTableStorageRequest extends TeaModel {
    /**
     * <p>The storage action to be performed. This parameter is required. Valid values: TO_RESTORE (restores an Archive or Cold Archive table), TO_STANDARD (converts the storage class to Standard), TO_IA (converts the storage class to Infrequent Access), TO_ARCHIVE (converts the storage class to Archive), and TO_COLD_ARCHIVE (converts the storage class to Cold Archive).</p>
     * 
     * <strong>example:</strong>
     * <p>TO_RESTORE</p>
     */
    @NameInMap("storageAction")
    public String storageAction;

    /**
     * <p>The extended parameters for the storage action, specified as key-value pairs. This parameter is optional and applies only when storageAction is set to TO_RESTORE. You can specify the key storage-lifecycle.restore-state.duration-day to set the number of days for which the restored state is retained. Valid values: 1 to 7 for Archive storage and 1 to 365 for Cold Archive storage. Default value: 1. Do not specify this parameter when you perform other storage class conversion actions.</p>
     */
    @NameInMap("storageActionParams")
    public java.util.Map<String, String> storageActionParams;

    /**
     * <p>A reserved field. Do not specify an actual storage class enum value when you call this operation. Leave this parameter empty or set it to NONE. Specify the target operation by using storageAction.</p>
     * 
     * <strong>example:</strong>
     * <p>NONE</p>
     */
    @NameInMap("storageClass")
    public String storageClass;

    public static AlterTableStorageRequest build(java.util.Map<String, ?> map) throws Exception {
        AlterTableStorageRequest self = new AlterTableStorageRequest();
        return TeaModel.build(map, self);
    }

    public AlterTableStorageRequest setStorageAction(String storageAction) {
        this.storageAction = storageAction;
        return this;
    }
    public String getStorageAction() {
        return this.storageAction;
    }

    public AlterTableStorageRequest setStorageActionParams(java.util.Map<String, String> storageActionParams) {
        this.storageActionParams = storageActionParams;
        return this;
    }
    public java.util.Map<String, String> getStorageActionParams() {
        return this.storageActionParams;
    }

    public AlterTableStorageRequest setStorageClass(String storageClass) {
        this.storageClass = storageClass;
        return this;
    }
    public String getStorageClass() {
        return this.storageClass;
    }

}
