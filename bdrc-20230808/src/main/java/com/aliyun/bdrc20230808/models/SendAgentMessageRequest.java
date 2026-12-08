// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class SendAgentMessageRequest extends TeaModel {
    /**
     * <p>The content of the message sent to the agent.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Help me query the backup protection status of ECS instances in the China (Hangzhou) region</p>
     */
    @NameInMap("Message")
    public String message;

    public static SendAgentMessageRequest build(java.util.Map<String, ?> map) throws Exception {
        SendAgentMessageRequest self = new SendAgentMessageRequest();
        return TeaModel.build(map, self);
    }

    public SendAgentMessageRequest setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

}
