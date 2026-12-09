// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class UpdateNacosSkillScopeResponseBody extends TeaModel {
    /**
     * <p>The unique identifier of the request, used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>01A21B08-663F-5E4E-9991-2F66F28D3703</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpdateNacosSkillScopeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateNacosSkillScopeResponseBody self = new UpdateNacosSkillScopeResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateNacosSkillScopeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
