// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class DataAzStatusDetailValue extends TeaModel {
    /**
     * <p>The storage disaster recovery status of the zone. The valid values are the same as those of drStatus.</p>
     * 
     * <strong>example:</strong>
     * <p>inuse</p>
     */
    @NameInMap("storageAzStatus")
    public String storageAzStatus;

    /**
     * <p>The compute disaster recovery status of the zone. If the status is enabled, inuse is returned. Otherwise, this field is empty.</p>
     * 
     * <strong>example:</strong>
     * <p>inuse</p>
     */
    @NameInMap("computeAzStatus")
    public String computeAzStatus;

    public static DataAzStatusDetailValue build(java.util.Map<String, ?> map) throws Exception {
        DataAzStatusDetailValue self = new DataAzStatusDetailValue();
        return TeaModel.build(map, self);
    }

    public DataAzStatusDetailValue setStorageAzStatus(String storageAzStatus) {
        this.storageAzStatus = storageAzStatus;
        return this;
    }
    public String getStorageAzStatus() {
        return this.storageAzStatus;
    }

    public DataAzStatusDetailValue setComputeAzStatus(String computeAzStatus) {
        this.computeAzStatus = computeAzStatus;
        return this;
    }
    public String getComputeAzStatus() {
        return this.computeAzStatus;
    }

}
