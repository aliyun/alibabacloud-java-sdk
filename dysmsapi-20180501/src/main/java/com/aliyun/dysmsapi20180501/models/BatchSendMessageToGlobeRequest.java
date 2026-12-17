// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20180501.models;

import com.aliyun.tea.*;

public class BatchSendMessageToGlobeRequest extends TeaModel {
    /**
     * <p>The ID of the text message channel.</p>
     * 
     * <strong>example:</strong>
     * <p>sms-djnfjn344</p>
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
     * <p>The message content.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;message to 931520581****&quot;,&quot;message to 931530581****&quot;,&quot;message to 931540581****&quot;,&quot;message to 931550581****&quot;]</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The task ID. The value can be up to 255 characters in length. You can obtain the task ID from the TaskId field in the text message receipt.</p>
     * 
     * <strong>example:</strong>
     * <p>123789****</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <p>The recipient number. The number format is: country code + phone number.</p>
     * <p>For more information about country codes, see <a href="https://www.alibabacloud.com/help/zh/short-message-service/latest/dialing-codes">Dialing codes</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;931520581****&quot;,&quot;931530581****&quot;,&quot;931540581****&quot;,&quot;931550581****&quot;]</p>
     */
    @NameInMap("To")
    public String to;

    /**
     * <p>The message type. Valid values:</p>
     * <ul>
     * <li><p><strong>NOTIFY</strong>: notification message.</p>
     * </li>
     * <li><p><strong>MKT</strong>: promotional message.</p>
     * </li>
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

    public static BatchSendMessageToGlobeRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchSendMessageToGlobeRequest self = new BatchSendMessageToGlobeRequest();
        return TeaModel.build(map, self);
    }

    public BatchSendMessageToGlobeRequest setChannelId(String channelId) {
        this.channelId = channelId;
        return this;
    }
    public String getChannelId() {
        return this.channelId;
    }

    public BatchSendMessageToGlobeRequest setFrom(String from) {
        this.from = from;
        return this;
    }
    public String getFrom() {
        return this.from;
    }

    public BatchSendMessageToGlobeRequest setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public BatchSendMessageToGlobeRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public BatchSendMessageToGlobeRequest setTo(String to) {
        this.to = to;
        return this;
    }
    public String getTo() {
        return this.to;
    }

    public BatchSendMessageToGlobeRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public BatchSendMessageToGlobeRequest setValidityPeriod(Long validityPeriod) {
        this.validityPeriod = validityPeriod;
        return this;
    }
    public Long getValidityPeriod() {
        return this.validityPeriod;
    }

}
