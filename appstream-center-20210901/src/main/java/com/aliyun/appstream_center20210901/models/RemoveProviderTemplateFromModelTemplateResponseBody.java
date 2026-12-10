// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210901.models;

import com.aliyun.tea.*;

public class RemoveProviderTemplateFromModelTemplateResponseBody extends TeaModel {
    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>XXXXXXXX-XXXX-XXXX-XXXX-XXXXXXXXXXXX</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static RemoveProviderTemplateFromModelTemplateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RemoveProviderTemplateFromModelTemplateResponseBody self = new RemoveProviderTemplateFromModelTemplateResponseBody();
        return TeaModel.build(map, self);
    }

    public RemoveProviderTemplateFromModelTemplateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
