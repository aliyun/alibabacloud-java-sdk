// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20180501.models;

import com.aliyun.tea.*;

public class SmsConversionRequest extends TeaModel {
    /**
     * <p>The timestamp when the message was delivered to the recipient. The value must be a UNIX timestamp in milliseconds.</p>
     * <ul>
     * <li><p>If you do not specify this parameter, the current timestamp is used by default.</p>
     * </li>
     * <li><p>If you specify this parameter, the timestamp must be later than the time when the message was sent and earlier than the current timestamp.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1349055900000</p>
     */
    @NameInMap("ConversionTime")
    public Long conversionTime;

    /**
     * <p>Specifies whether the user replied to the message you sent. Set this parameter to true if the user replied to the message. Otherwise, set this parameter to false.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Delivered")
    public Boolean delivered;

    /**
     * <p>The message ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1008030300****</p>
     */
    @NameInMap("MessageId")
    public String messageId;

    /**
     * <p>The phone number of the recipient. The number must be in the format of country code + phone number. For more information about country codes, see <a href="https://help.aliyun.com/document_detail/158400.html">Country codes</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>8521245567****</p>
     */
    @NameInMap("To")
    public String to;

    public static SmsConversionRequest build(java.util.Map<String, ?> map) throws Exception {
        SmsConversionRequest self = new SmsConversionRequest();
        return TeaModel.build(map, self);
    }

    public SmsConversionRequest setConversionTime(Long conversionTime) {
        this.conversionTime = conversionTime;
        return this;
    }
    public Long getConversionTime() {
        return this.conversionTime;
    }

    public SmsConversionRequest setDelivered(Boolean delivered) {
        this.delivered = delivered;
        return this;
    }
    public Boolean getDelivered() {
        return this.delivered;
    }

    public SmsConversionRequest setMessageId(String messageId) {
        this.messageId = messageId;
        return this;
    }
    public String getMessageId() {
        return this.messageId;
    }

    public SmsConversionRequest setTo(String to) {
        this.to = to;
        return this;
    }
    public String getTo() {
        return this.to;
    }

}
