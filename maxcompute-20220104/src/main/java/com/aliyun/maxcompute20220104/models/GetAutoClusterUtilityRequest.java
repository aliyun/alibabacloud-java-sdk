// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoClusterUtilityRequest extends TeaModel {
    /**
     * <p>The scope of benefit statistics. A value of false indicates that the daily benefits from the latest batch of data are retrieved. A value of true indicates that the cumulative benefits since clustering was applied are retrieved. Default value: false.</p>
     */
    @NameInMap("sinceCreated")
    public Boolean sinceCreated;

    public static GetAutoClusterUtilityRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAutoClusterUtilityRequest self = new GetAutoClusterUtilityRequest();
        return TeaModel.build(map, self);
    }

    public GetAutoClusterUtilityRequest setSinceCreated(Boolean sinceCreated) {
        this.sinceCreated = sinceCreated;
        return this;
    }
    public Boolean getSinceCreated() {
        return this.sinceCreated;
    }

}
