// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20180501.models;

import com.aliyun.tea.*;

public class SendRcsMessageShrinkRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>demo-agent</p>
     */
    @NameInMap("AgentId")
    public String agentId;

    @NameInMap("Content")
    public String contentShrink;

    /**
     * <strong>example:</strong>
     * <p>APPT-001</p>
     */
    @NameInMap("Extra")
    public String extra;

    /**
     * <strong>example:</strong>
     * <p>+12025550123</p>
     */
    @NameInMap("Recipient")
    public String recipient;

    public static SendRcsMessageShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        SendRcsMessageShrinkRequest self = new SendRcsMessageShrinkRequest();
        return TeaModel.build(map, self);
    }

    public SendRcsMessageShrinkRequest setAgentId(String agentId) {
        this.agentId = agentId;
        return this;
    }
    public String getAgentId() {
        return this.agentId;
    }

    public SendRcsMessageShrinkRequest setContentShrink(String contentShrink) {
        this.contentShrink = contentShrink;
        return this;
    }
    public String getContentShrink() {
        return this.contentShrink;
    }

    public SendRcsMessageShrinkRequest setExtra(String extra) {
        this.extra = extra;
        return this;
    }
    public String getExtra() {
        return this.extra;
    }

    public SendRcsMessageShrinkRequest setRecipient(String recipient) {
        this.recipient = recipient;
        return this;
    }
    public String getRecipient() {
        return this.recipient;
    }

}
