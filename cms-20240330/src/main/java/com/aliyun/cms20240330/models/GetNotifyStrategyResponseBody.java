// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetNotifyStrategyResponseBody extends TeaModel {
    /**
     * <p>The request body.</p>
     */
    @NameInMap("notifyStrategy")
    public NotifyStrategyForView notifyStrategy;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>0B9377D9-C56B-5C2E-A8A4-************</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetNotifyStrategyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetNotifyStrategyResponseBody self = new GetNotifyStrategyResponseBody();
        return TeaModel.build(map, self);
    }

    public GetNotifyStrategyResponseBody setNotifyStrategy(NotifyStrategyForView notifyStrategy) {
        this.notifyStrategy = notifyStrategy;
        return this;
    }
    public NotifyStrategyForView getNotifyStrategy() {
        return this.notifyStrategy;
    }

    public GetNotifyStrategyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
