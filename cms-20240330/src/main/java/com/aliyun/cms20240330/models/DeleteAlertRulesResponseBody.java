// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteAlertRulesResponseBody extends TeaModel {
    /**
     * <p>The number of deleted rules.</p>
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
     * <p>AF67585B-C3BD-5471-80D1-E933CC4751D1</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static DeleteAlertRulesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteAlertRulesResponseBody self = new DeleteAlertRulesResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteAlertRulesResponseBody setData(Integer data) {
        this.data = data;
        return this;
    }
    public Integer getData() {
        return this.data;
    }

    public DeleteAlertRulesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
