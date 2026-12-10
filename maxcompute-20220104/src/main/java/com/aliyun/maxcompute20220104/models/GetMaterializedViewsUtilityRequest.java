// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMaterializedViewsUtilityRequest extends TeaModel {
    /**
     * <p>The statistical scope. A value of true indicates the cumulative benefits up to the latest statistics date. A value of false indicates the benefits of the previous day. Default value: true.</p>
     */
    @NameInMap("sinceCreated")
    public Boolean sinceCreated;

    public static GetMaterializedViewsUtilityRequest build(java.util.Map<String, ?> map) throws Exception {
        GetMaterializedViewsUtilityRequest self = new GetMaterializedViewsUtilityRequest();
        return TeaModel.build(map, self);
    }

    public GetMaterializedViewsUtilityRequest setSinceCreated(Boolean sinceCreated) {
        this.sinceCreated = sinceCreated;
        return this;
    }
    public Boolean getSinceCreated() {
        return this.sinceCreated;
    }

}
