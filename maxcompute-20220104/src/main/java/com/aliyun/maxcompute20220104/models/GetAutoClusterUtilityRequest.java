// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoClusterUtilityRequest extends TeaModel {
    /**
     * <p>Specifies the scope of benefit statistics. Valid values:</p>
     * <ul>
     * <li>true: Retrieves the cumulative benefits since clustering was applied.</li>
     * <li>false: Retrieves the daily benefits from the latest batch of data.
     * Default value: false.</li>
     * </ul>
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
