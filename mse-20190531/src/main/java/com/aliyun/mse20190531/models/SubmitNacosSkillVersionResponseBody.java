// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class SubmitNacosSkillVersionResponseBody extends TeaModel {
    /**
     * <p>The skill version identifier returned for this submission.</p>
     * 
     * <strong>example:</strong>
     * <p>0.0.2</p>
     */
    @NameInMap("Data")
    public String data;

    /**
     * <p>The unique identifier of the request, used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>01A21B08-0DD9-56B1-8946-3A0BB16A113E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SubmitNacosSkillVersionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitNacosSkillVersionResponseBody self = new SubmitNacosSkillVersionResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitNacosSkillVersionResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public SubmitNacosSkillVersionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
