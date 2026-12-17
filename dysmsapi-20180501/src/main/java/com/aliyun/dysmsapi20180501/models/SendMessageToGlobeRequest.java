// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20180501.models;

import com.aliyun.tea.*;

public class SendMessageToGlobeRequest extends TeaModel {
    /**
     * <p>The channel ID.</p>
     * 
     * <strong>example:</strong>
     * <p>3790</p>
     */
    @NameInMap("ChannelId")
    public String channelId;

    /**
     * <p>The sender ID. Sender IDs are supported and can contain only digits and letters. A sender ID that contains letters can be up to 11 characters in length, and a sender ID that contains only digits can be up to 15 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>Alicloud321</p>
     */
    @NameInMap("From")
    public String from;

    /**
     * <p>The content of the text message.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Hello</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The task ID. The ID can be up to 255 characters in length. You can obtain the task ID from the TaskId field in the text message receipt.</p>
     * 
     * <strong>example:</strong>
     * <p>123****789</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <p>The recipient phone number. Format: <code>Country code+Phone number</code>. Example: 8521245567****.</p>
     * <p>For more information about country codes, see <a href="https://www.alibabacloud.com/help/zh/short-message-service/latest/dialing-codes">Dialing codes</a>.</p>
     * <blockquote>
     * <p>The SendMessageToGlobe operation does not support sending text messages to the Chinese mainland.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>8521245567****</p>
     */
    @NameInMap("To")
    public String to;

    /**
     * <p>The message type. Valid values:</p>
     * <ul>
     * <li>OTP: verification code message.</li>
     * <li>NOTIFY: notification message.</li>
     * <li>MKT: promotional message.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>NOTIFY</p>
     */
    @NameInMap("Type")
    public String type;

    /**
     * <p>The validity period of the text message. Unit: seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>600</p>
     */
    @NameInMap("ValidityPeriod")
    public Long validityPeriod;

    public static SendMessageToGlobeRequest build(java.util.Map<String, ?> map) throws Exception {
        SendMessageToGlobeRequest self = new SendMessageToGlobeRequest();
        return TeaModel.build(map, self);
    }

    public SendMessageToGlobeRequest setChannelId(String channelId) {
        this.channelId = channelId;
        return this;
    }
    public String getChannelId() {
        return this.channelId;
    }

    public SendMessageToGlobeRequest setFrom(String from) {
        this.from = from;
        return this;
    }
    public String getFrom() {
        return this.from;
    }

    public SendMessageToGlobeRequest setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public SendMessageToGlobeRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public SendMessageToGlobeRequest setTo(String to) {
        this.to = to;
        return this;
    }
    public String getTo() {
        return this.to;
    }

    public SendMessageToGlobeRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public SendMessageToGlobeRequest setValidityPeriod(Long validityPeriod) {
        this.validityPeriod = validityPeriod;
        return this;
    }
    public Long getValidityPeriod() {
        return this.validityPeriod;
    }

}
