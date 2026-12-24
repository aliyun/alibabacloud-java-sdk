// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DisableSubscriptionAndNotifyStrategyResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>36A2F6BC-29D8-40E3-A42F-5B19D7CBE2AF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the disable operation is successful. A value of true indicates success, and a value of false indicates failure.</p>
     */
    @NameInMap("success")
    public Boolean success;

    /**
     * <p>The ID of the disabled subscription and notification policy, which is the same as the uuid in the request path.</p>
     * 
     * <strong>example:</strong>
     * <p>9e1a5a7f03ad4ec39c1fbc0846e77a21</p>
     */
    @NameInMap("uuid")
    public String uuid;

    public static DisableSubscriptionAndNotifyStrategyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DisableSubscriptionAndNotifyStrategyResponseBody self = new DisableSubscriptionAndNotifyStrategyResponseBody();
        return TeaModel.build(map, self);
    }

    public DisableSubscriptionAndNotifyStrategyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DisableSubscriptionAndNotifyStrategyResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DisableSubscriptionAndNotifyStrategyResponseBody setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
