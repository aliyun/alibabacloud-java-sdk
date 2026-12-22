// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class GetApiTemplateResponseBody extends TeaModel {
    /**
     * <p>The API template content.</p>
     */
    @NameInMap("Data")
    @Deprecated
    public ApiTemplate data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>DD6B1B2A-5837-5237-ABE4-FF0C8944****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetApiTemplateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetApiTemplateResponseBody self = new GetApiTemplateResponseBody();
        return TeaModel.build(map, self);
    }

    @Deprecated
    public GetApiTemplateResponseBody setData(ApiTemplate data) {
        this.data = data;
        return this;
    }
    public ApiTemplate getData() {
        return this.data;
    }

    public GetApiTemplateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
