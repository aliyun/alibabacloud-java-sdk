// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class GetProjectRequest extends TeaModel {
    /**
     * <p>Specifies whether to search for the project across regions. Default value: false. If set to true, you can search for the project across regions. This feature is available only in specific regions.</p>
     */
    @NameInMap("crossRegion")
    public Boolean crossRegion;

    public static GetProjectRequest build(java.util.Map<String, ?> map) throws Exception {
        GetProjectRequest self = new GetProjectRequest();
        return TeaModel.build(map, self);
    }

    public GetProjectRequest setCrossRegion(Boolean crossRegion) {
        this.crossRegion = crossRegion;
        return this;
    }
    public Boolean getCrossRegion() {
        return this.crossRegion;
    }

}
