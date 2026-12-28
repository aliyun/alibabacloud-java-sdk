// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20180501.models;

import com.aliyun.tea.*;

public class SendRcsMessageShrinkRequest extends TeaModel {
    /**
     * <p>The RCS agent ID used to send the message. Specify the platform agent ID under the current account. The ID must be exactly 20 Unicode code points in length and cannot consist entirely of whitespace characters. Do not specify the ID assigned by the supplier.</p>
     * 
     * <strong>example:</strong>
     * <p>RCSAGENT000000000001</p>
     */
    @NameInMap("AgentId")
    public String agentId;

    /**
     * <p>The message content. You must specify the Type parameter and the corresponding content. If you use an SDK, pass the content object. If you construct an RPC request, serialize the content into a UTF-8 JSON string and encode it once according to the signature rules. The maximum size of the content after platform conversion is 250,000 bytes, which includes buttons, links, and escape characters, but excludes the media files themselves and the Extra parameter.</p>
     */
    @NameInMap("Content")
    public String contentShrink;

    /**
     * <p>The custom business string, such as an order ID or transaction ID, up to 256 Unicode code points. The downstream status receipt returns this value as-is in the root-level extra field. Do not use it to deduplicate send requests.</p>
     * 
     * <strong>example:</strong>
     * <p>APPT-001</p>
     */
    @NameInMap("Extra")
    public String extra;

    /**
     * <p>The international mobile phone number of the recipient. Specify the country or region code and the mobile phone number. The number must contain 2 to 15 digits, cannot start with 0, and can be prefixed with a plus sign (+). Do not include spaces, hyphens, parentheses, or the 00 prefix. Mobile phone numbers in the Chinese mainland (+86) are not supported.</p>
     * 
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
