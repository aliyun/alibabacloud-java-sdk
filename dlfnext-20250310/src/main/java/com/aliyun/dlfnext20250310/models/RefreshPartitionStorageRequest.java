// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class RefreshPartitionStorageRequest extends TeaModel {
    /**
     * <p>要核查的一个分区名，例如 dt=2026-12-01/hour=09。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dt=2026-12-01/hr=10</p>
     */
    @NameInMap("partitionName")
    public String partitionName;

    public static RefreshPartitionStorageRequest build(java.util.Map<String, ?> map) throws Exception {
        RefreshPartitionStorageRequest self = new RefreshPartitionStorageRequest();
        return TeaModel.build(map, self);
    }

    public RefreshPartitionStorageRequest setPartitionName(String partitionName) {
        this.partitionName = partitionName;
        return this;
    }
    public String getPartitionName() {
        return this.partitionName;
    }

}
