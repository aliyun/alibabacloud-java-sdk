// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateAlertRuleResponseBody extends TeaModel {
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
     * <p>51B6A3E8-EA9E-5143-BE11-8E5F83474C95</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateAlertRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateAlertRuleResponseBody self = new UpdateAlertRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateAlertRuleResponseBody setData(Integer data) {
        this.data = data;
        return this;
    }
    public Integer getData() {
        return this.data;
    }

    public UpdateAlertRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
