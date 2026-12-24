// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class PatchAlertRuleResponseBody extends TeaModel {
    /**
     * <p>The number of updated rules.</p>
     * 
     * <strong>example:</strong>
     * <p>6</p>
     */
    @NameInMap("data")
    public Integer data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>33F1C328-1FE4-57F1-AAFA-ED1385027CB3</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static PatchAlertRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        PatchAlertRuleResponseBody self = new PatchAlertRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public PatchAlertRuleResponseBody setData(Integer data) {
        this.data = data;
        return this;
    }
    public Integer getData() {
        return this.data;
    }

    public PatchAlertRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
