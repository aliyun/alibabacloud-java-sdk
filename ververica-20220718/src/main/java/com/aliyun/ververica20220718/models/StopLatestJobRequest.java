// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class StopLatestJobRequest extends TeaModel {
    /**
     * <p>The parameters for stopping the instance.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public StopJobRequestBody body;

    public static StopLatestJobRequest build(java.util.Map<String, ?> map) throws Exception {
        StopLatestJobRequest self = new StopLatestJobRequest();
        return TeaModel.build(map, self);
    }

    public StopLatestJobRequest setBody(StopJobRequestBody body) {
        this.body = body;
        return this;
    }
    public StopJobRequestBody getBody() {
        return this.body;
    }

}
