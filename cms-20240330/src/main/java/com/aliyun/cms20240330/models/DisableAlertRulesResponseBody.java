// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DisableAlertRulesResponseBody extends TeaModel {
    /**
     * <p>The number of updated rules.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("data")
    public Integer data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>7B29AEF3-95F0-571D-A1C6-E31D59BAD3A4</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static DisableAlertRulesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DisableAlertRulesResponseBody self = new DisableAlertRulesResponseBody();
        return TeaModel.build(map, self);
    }

    public DisableAlertRulesResponseBody setData(Integer data) {
        this.data = data;
        return this;
    }
    public Integer getData() {
        return this.data;
    }

    public DisableAlertRulesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
