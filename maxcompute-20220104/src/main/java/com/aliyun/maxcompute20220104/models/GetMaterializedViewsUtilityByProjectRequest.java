// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMaterializedViewsUtilityByProjectRequest extends TeaModel {
    /**
     * <p>Specifies whether to calculate cumulative statistics. Valid values:</p>
     * <ul>
     * <li>true: The cumulative value since creation.</li>
     * <li>false: The value for a single day.
     * Default value: true.</li>
     * </ul>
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
