// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class OnlineNacosSkillResponseBody extends TeaModel {
    /**
     * <p>The unique identifier of the request, which is used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>01A21B08-0DD9-56B1-8946-3A0BB16A113E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static OnlineNacosSkillResponseBody build(java.util.Map<String, ?> map) throws Exception {
        OnlineNacosSkillResponseBody self = new OnlineNacosSkillResponseBody();
        return TeaModel.build(map, self);
    }

    public OnlineNacosSkillResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
