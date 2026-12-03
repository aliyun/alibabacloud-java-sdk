// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class GetAiFunctionResultRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("dt")
    public String dt;

    public static GetAiFunctionResultRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAiFunctionResultRequest self = new GetAiFunctionResultRequest();
        return TeaModel.build(map, self);
    }

    public GetAiFunctionResultRequest setDt(String dt) {
        this.dt = dt;
        return this;
    }
    public String getDt() {
        return this.dt;
    }

}
