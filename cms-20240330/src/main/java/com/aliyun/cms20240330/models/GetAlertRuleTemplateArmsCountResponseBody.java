// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetAlertRuleTemplateArmsCountResponseBody extends TeaModel {
    /**
     * <p>The total number of alert rule templates in the queried ARMS region for the current account. If no matching templates are found, <code>0</code> is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("data")
    public Integer data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>8b6ae2c4-1f9d-4ab0-83d7-2ecb1ab5f762</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetAlertRuleTemplateArmsCountResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAlertRuleTemplateArmsCountResponseBody self = new GetAlertRuleTemplateArmsCountResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAlertRuleTemplateArmsCountResponseBody setData(Integer data) {
        this.data = data;
        return this;
    }
    public Integer getData() {
        return this.data;
    }

    public GetAlertRuleTemplateArmsCountResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
