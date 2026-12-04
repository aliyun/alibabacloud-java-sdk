// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cams20200606.models;

import com.aliyun.tea.*;

public class ListChatappMessageShrinkRequest extends TeaModel {
    /**
     * <p>The business phone number.</p>
     * <ul>
     * <li>For a WhatsApp channel, you can view the business phone number on the <a href="https://chatapp.console.aliyun.com/CustomerList"><strong>Channel Management</strong></a> &gt; <strong>Management</strong> &gt; <strong>WABA Management</strong> &gt; <strong>Number Management</strong> page.</li>
     * </ul>
     * <p>&lt;props=&quot;intl&quot;&gt;- For a Viber channel, you can view the Service ID on the <a href="https://chatapp.console.aliyun.com/CustomerList"><strong>Channel Management</strong></a> &gt; <strong>Management</strong> &gt; <strong>Service Account Management</strong> page.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>8613800****</p>
     */
    @NameInMap("BusinessNumber")
    public String businessNumber;

    /**
     * <p>The channel type. Valid values:</p>
     * <ul>
     * <li><p><strong>whatsapp</strong>.</p>
     * </li>
     * <li><p><strong>viber</strong>.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>WHATSAPP</p>
     */
    @NameInMap("ChannelType")
    public String channelType;

    /**
     * <p>The user reception status.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("ClientAcceptStatus")
    public String clientAcceptStatus;

    /**
     * <p>The space ID of the ISV sub-customer or the instance ID of the direct customer. You can view the space ID on the <a href="https://chatapp.console.aliyun.com/CustomerList">Channel Management</a> page.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cams-************</p>
     */
    @NameInMap("CustSpaceId")
    public String custSpaceId;

    /**
     * <p>The end time. The value is a timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1727057232686</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The end time. Format: YYYY-MM-DD HH:mm:ss.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-01-30 00:00:00</p>
     */
    @NameInMap("EndTimeStr")
    public String endTimeStr;

    /**
     * <p>The message type. Valid values:</p>
     * <ul>
     * <li>DOWN: Downstream message.</li>
     * <li>UP: Upstream message.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>UP</p>
     */
    @NameInMap("EventAction")
    public String eventAction;

    /**
     * <p>The batch message ID. You can view the batch message ID on the <a href="https://chatapp.console.alibabacloud.com/CustomerList"><strong>Channel Management</strong></a> &gt; <strong>Management</strong> &gt; <strong>Message List</strong> &gt; <strong>Batch Send List</strong> page.</p>
     * 
     * <strong>example:</strong>
     * <p>9292****</p>
     */
    @NameInMap("GroupMessageId")
    public String groupMessageId;

    /**
     * <p>The message item.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample value</p>
     */
    @NameInMap("MessageItem")
    public String messageItem;

    /**
     * <p>The message status.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("MessageStatus")
    public String messageStatus;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The pagination parameter object.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Page")
    public String pageShrink;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The start time. The value is a timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1727057232686</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    /**
     * <p>The start time. Format: YYYY-MM-DD HH:mm:ss.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-01-01 00:00:00</p>
     */
    @NameInMap("StartTimeStr")
    public String startTimeStr;

    /**
     * <p>The template code. You can view the template code on the <a href="https://chatapp.console.aliyun.com/CustomerList"><strong>Channel Management</strong></a> &gt; <strong>Management</strong> &gt; <strong>Template Design</strong> page.</p>
     * 
     * <strong>example:</strong>
     * <p>9938***</p>
     */
    @NameInMap("TemplateCode")
    public String templateCode;

    /**
     * <p>The user phone number. This is the phone number that you imported when sending messages on the <a href="https://chatapp.console.aliyun.com/CustomerList"><strong>Channel Management</strong></a> &gt; <strong>Management</strong> &gt; <strong>Send Messages</strong> page.</p>
     * 
     * <strong>example:</strong>
     * <p>86138***</p>
     */
    @NameInMap("UserNumber")
    public String userNumber;

    public static ListChatappMessageShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListChatappMessageShrinkRequest self = new ListChatappMessageShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListChatappMessageShrinkRequest setBusinessNumber(String businessNumber) {
        this.businessNumber = businessNumber;
        return this;
    }
    public String getBusinessNumber() {
        return this.businessNumber;
    }

    public ListChatappMessageShrinkRequest setChannelType(String channelType) {
        this.channelType = channelType;
        return this;
    }
    public String getChannelType() {
        return this.channelType;
    }

    public ListChatappMessageShrinkRequest setClientAcceptStatus(String clientAcceptStatus) {
        this.clientAcceptStatus = clientAcceptStatus;
        return this;
    }
    public String getClientAcceptStatus() {
        return this.clientAcceptStatus;
    }

    public ListChatappMessageShrinkRequest setCustSpaceId(String custSpaceId) {
        this.custSpaceId = custSpaceId;
        return this;
    }
    public String getCustSpaceId() {
        return this.custSpaceId;
    }

    public ListChatappMessageShrinkRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public ListChatappMessageShrinkRequest setEndTimeStr(String endTimeStr) {
        this.endTimeStr = endTimeStr;
        return this;
    }
    public String getEndTimeStr() {
        return this.endTimeStr;
    }

    public ListChatappMessageShrinkRequest setEventAction(String eventAction) {
        this.eventAction = eventAction;
        return this;
    }
    public String getEventAction() {
        return this.eventAction;
    }

    public ListChatappMessageShrinkRequest setGroupMessageId(String groupMessageId) {
        this.groupMessageId = groupMessageId;
        return this;
    }
    public String getGroupMessageId() {
        return this.groupMessageId;
    }

    public ListChatappMessageShrinkRequest setMessageItem(String messageItem) {
        this.messageItem = messageItem;
        return this;
    }
    public String getMessageItem() {
        return this.messageItem;
    }

    public ListChatappMessageShrinkRequest setMessageStatus(String messageStatus) {
        this.messageStatus = messageStatus;
        return this;
    }
    public String getMessageStatus() {
        return this.messageStatus;
    }

    public ListChatappMessageShrinkRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public ListChatappMessageShrinkRequest setPageShrink(String pageShrink) {
        this.pageShrink = pageShrink;
        return this;
    }
    public String getPageShrink() {
        return this.pageShrink;
    }

    public ListChatappMessageShrinkRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public ListChatappMessageShrinkRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public ListChatappMessageShrinkRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public ListChatappMessageShrinkRequest setStartTimeStr(String startTimeStr) {
        this.startTimeStr = startTimeStr;
        return this;
    }
    public String getStartTimeStr() {
        return this.startTimeStr;
    }

    public ListChatappMessageShrinkRequest setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
        return this;
    }
    public String getTemplateCode() {
        return this.templateCode;
    }

    public ListChatappMessageShrinkRequest setUserNumber(String userNumber) {
        this.userNumber = userNumber;
        return this;
    }
    public String getUserNumber() {
        return this.userNumber;
    }

}
