// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMaterializedViewsUtilityByProjectRequest extends TeaModel {
    /**
     * <p>Specifies whether to accumulate statistics. A value of true indicates that the statistics are accumulated since creation. A value of false indicates that the statistics are calculated for a single day. Default value: true.</p>
     */
    @NameInMap("sinceCreated")
    public Boolean sinceCreated;

    public static GetMaterializedViewsUtilityByProjectRequest build(java.util.Map<String, ?> map) throws Exception {
        GetMaterializedViewsUtilityByProjectRequest self = new GetMaterializedViewsUtilityByProjectRequest();
        return TeaModel.build(map, self);
    }

    public GetMaterializedViewsUtilityByProjectRequest setSinceCreated(Boolean sinceCreated) {
        this.sinceCreated = sinceCreated;
        return this;
    }
    public Boolean getSinceCreated() {
        return this.sinceCreated;
    }

}
