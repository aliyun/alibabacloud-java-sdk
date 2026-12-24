// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteNotifyStrategyResponseBody extends TeaModel {
    /**
     * <p>The ID of the notification policy returned upon successful deletion. The value is the same as the notifyStrategyId request parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>5c3a1e8078364b4f9d11c9a2e041b782</p>
     */
    @NameInMap("notifyStrategyId")
    public String notifyStrategyId;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>01A1CF20-34D7-1C52-9B6E-42C7E5A83D10</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static DeleteNotifyStrategyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteNotifyStrategyResponseBody self = new DeleteNotifyStrategyResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteNotifyStrategyResponseBody setNotifyStrategyId(String notifyStrategyId) {
        this.notifyStrategyId = notifyStrategyId;
        return this;
    }
    public String getNotifyStrategyId() {
        return this.notifyStrategyId;
    }

    public DeleteNotifyStrategyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
