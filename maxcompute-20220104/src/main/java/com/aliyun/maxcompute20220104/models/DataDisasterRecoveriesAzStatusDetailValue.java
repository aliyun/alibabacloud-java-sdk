// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class DataDisasterRecoveriesAzStatusDetailValue extends TeaModel {
    /**
     * <p>The storage disaster recovery status. The valid values are the same as those of drStatus.</p>
     * 
     * <strong>example:</strong>
     * <p>inuse</p>
     */
    @NameInMap("storageAzStatus")
    public String storageAzStatus;

    /**
     * <p>The compute disaster recovery status. The value is inuse for the source zone and reserved for the secondary zone. This parameter is empty if no matching compute disaster recovery configuration exists.</p>
     * 
     * <strong>example:</strong>
     * <p>inuse</p>
     */
    @NameInMap("computeAzStatus")
    public String computeAzStatus;

    public static DataDisasterRecoveriesAzStatusDetailValue build(java.util.Map<String, ?> map) throws Exception {
        DataDisasterRecoveriesAzStatusDetailValue self = new DataDisasterRecoveriesAzStatusDetailValue();
        return TeaModel.build(map, self);
    }

    public DataDisasterRecoveriesAzStatusDetailValue setStorageAzStatus(String storageAzStatus) {
        this.storageAzStatus = storageAzStatus;
        return this;
    }
    public String getStorageAzStatus() {
        return this.storageAzStatus;
    }

    public DataDisasterRecoveriesAzStatusDetailValue setComputeAzStatus(String computeAzStatus) {
        this.computeAzStatus = computeAzStatus;
        return this;
    }
    public String getComputeAzStatus() {
        return this.computeAzStatus;
    }

}
