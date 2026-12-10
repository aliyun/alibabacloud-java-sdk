// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListDisasterRecoveryAzRequest extends TeaModel {
    /**
     * <p>The region ID used when querying the compute quotas of the project. If omitted, the region of the current request is used.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("region")
    public String region;

    public static ListDisasterRecoveryAzRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDisasterRecoveryAzRequest self = new ListDisasterRecoveryAzRequest();
        return TeaModel.build(map, self);
    }

    public ListDisasterRecoveryAzRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

}
