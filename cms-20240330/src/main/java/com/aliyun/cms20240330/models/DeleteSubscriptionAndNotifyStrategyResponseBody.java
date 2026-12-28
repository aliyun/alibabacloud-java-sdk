// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteSubscriptionAndNotifyStrategyResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>7C4A2901-2E57-4D16-A864-93F89C07B652</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the deletion operation is successful. A value of <code>true</code> indicates success, and a value of <code>false</code> indicates failure.</p>
     */
    @NameInMap("success")
    public Boolean success;

    /**
     * <p>The UUID of the deleted subscription and notification policy. If the deletion is successful, the value is the same as the <code>uuid</code> request parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>e7a1c9b26d3f4e859ab137cdf60e4d22</p>
     */
    @NameInMap("uuid")
    public String uuid;

    public static DeleteSubscriptionAndNotifyStrategyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteSubscriptionAndNotifyStrategyResponseBody self = new DeleteSubscriptionAndNotifyStrategyResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteSubscriptionAndNotifyStrategyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DeleteSubscriptionAndNotifyStrategyResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DeleteSubscriptionAndNotifyStrategyResponseBody setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
