// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ResolveIncidentResponseBody extends TeaModel {
    /**
     * <p>The single alert template object.</p>
     * 
     * <strong>example:</strong>
     * <p>6</p>
     */
    @NameInMap("data")
    public IncidentForView data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>264C3E89-XXXX-XXXX-XXXX-CE9C2196C7DC</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ResolveIncidentResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ResolveIncidentResponseBody self = new ResolveIncidentResponseBody();
        return TeaModel.build(map, self);
    }

    public ResolveIncidentResponseBody setData(IncidentForView data) {
        this.data = data;
        return this;
    }
    public IncidentForView getData() {
        return this.data;
    }

    public ResolveIncidentResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
