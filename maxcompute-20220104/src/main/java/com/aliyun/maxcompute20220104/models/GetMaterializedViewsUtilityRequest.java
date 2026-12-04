// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMaterializedViewsUtilityRequest extends TeaModel {
    /**
     * <p>The statistical scope. Valid values:</p>
     * <ul>
     * <li>true: cumulative benefits up to the latest statistical date.</li>
     * <li>false: benefits of the previous day.
     * Default value: true.</li>
     * </ul>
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
