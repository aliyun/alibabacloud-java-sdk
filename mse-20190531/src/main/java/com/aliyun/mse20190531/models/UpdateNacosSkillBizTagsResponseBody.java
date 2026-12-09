// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class UpdateNacosSkillBizTagsResponseBody extends TeaModel {
    /**
     * <p>The unique identifier of the request, used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>01A21B08-0DD9-56B1-8946-3A0BB16A113E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpdateNacosSkillBizTagsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateNacosSkillBizTagsResponseBody self = new UpdateNacosSkillBizTagsResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateNacosSkillBizTagsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
