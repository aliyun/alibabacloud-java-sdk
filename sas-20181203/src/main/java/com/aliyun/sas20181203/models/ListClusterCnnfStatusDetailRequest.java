// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListClusterCnnfStatusDetailRequest extends TeaModel {
    /**
     * <p>The list of cluster IDs. Note: This parameter is actually required. If it is not provided, the API returns an HTTP 400 error (Code: -101, Message: missing clusterIds).</p>
     */
    @NameInMap("ClusterIds")
    public java.util.List<String> clusterIds;

    public static ListClusterCnnfStatusDetailRequest build(java.util.Map<String, ?> map) throws Exception {
        ListClusterCnnfStatusDetailRequest self = new ListClusterCnnfStatusDetailRequest();
        return TeaModel.build(map, self);
    }

    public ListClusterCnnfStatusDetailRequest setClusterIds(java.util.List<String> clusterIds) {
        this.clusterIds = clusterIds;
        return this;
    }
    public java.util.List<String> getClusterIds() {
        return this.clusterIds;
    }

}
