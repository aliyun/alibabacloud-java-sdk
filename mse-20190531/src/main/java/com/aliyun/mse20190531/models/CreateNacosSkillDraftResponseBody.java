// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class CreateNacosSkillDraftResponseBody extends TeaModel {
    /**
     * <p>The version number of the skill draft created in this request.</p>
     * 
     * <strong>example:</strong>
     * <p>0.0.2</p>
     */
    @NameInMap("Data")
    public String data;

    /**
     * <p>The unique identifier of the request, which is used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>01A21B08-0DD9-56B1-8946-3A0BB16A113E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateNacosSkillDraftResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateNacosSkillDraftResponseBody self = new CreateNacosSkillDraftResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateNacosSkillDraftResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public CreateNacosSkillDraftResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
