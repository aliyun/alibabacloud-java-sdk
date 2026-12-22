// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.iacservice20210806.models;

import com.aliyun.tea.*;

public class TriggerStackResponseBody extends TeaModel {
    /**
     * <p>The unique identifier of the request. You can use this ID to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>5FE84246-BB17-54BF-9F7A-F496270AC6DA</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The trigger ID of the operation. Save this ID to query the execution result or confirm the corresponding plan.</p>
     * 
     * <strong>example:</strong>
     * <p>event-as151av2iadc5f6c2k0****</p>
     */
    @NameInMap("triggerId")
    public String triggerId;

    public static TriggerStackResponseBody build(java.util.Map<String, ?> map) throws Exception {
        TriggerStackResponseBody self = new TriggerStackResponseBody();
        return TeaModel.build(map, self);
    }

    public TriggerStackResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public TriggerStackResponseBody setTriggerId(String triggerId) {
        this.triggerId = triggerId;
        return this;
    }
    public String getTriggerId() {
        return this.triggerId;
    }

}
