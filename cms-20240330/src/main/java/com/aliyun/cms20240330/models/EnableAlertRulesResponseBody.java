// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class EnableAlertRulesResponseBody extends TeaModel {
    /**
     * <p>The number of updated rules.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("data")
    public Integer data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1E92F783-E057-58F1-BD5C-92DED088E7A5</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static EnableAlertRulesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        EnableAlertRulesResponseBody self = new EnableAlertRulesResponseBody();
        return TeaModel.build(map, self);
    }

    public EnableAlertRulesResponseBody setData(Integer data) {
        this.data = data;
        return this;
    }
    public Integer getData() {
        return this.data;
    }

    public EnableAlertRulesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
