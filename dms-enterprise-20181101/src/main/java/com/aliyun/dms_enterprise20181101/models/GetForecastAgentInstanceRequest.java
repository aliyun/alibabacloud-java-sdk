// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class GetForecastAgentInstanceRequest extends TeaModel {
    /**
     * <p>The region where the data lake resides.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("DataRegion")
    public String dataRegion;

    public static GetForecastAgentInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        GetForecastAgentInstanceRequest self = new GetForecastAgentInstanceRequest();
        return TeaModel.build(map, self);
    }

    public GetForecastAgentInstanceRequest setDataRegion(String dataRegion) {
        this.dataRegion = dataRegion;
        return this;
    }
    public String getDataRegion() {
        return this.dataRegion;
    }

}
