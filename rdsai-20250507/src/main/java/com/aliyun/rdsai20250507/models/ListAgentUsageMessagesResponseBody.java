// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class ListAgentUsageMessagesResponseBody extends TeaModel {
    /**
     * <p>The settled message usage for the specified conversation. The usage type can be free, postpay, included, or mixed.</p>
     */
    @NameInMap("Data")
    public ListAgentUsageMessagesResponseBodyData data;

    /**
     * <p>The unique identifier of the API request.</p>
     * 
     * <strong>example:</strong>
     * <p>20B57C06-AB61-4A87-9F43-D3AD4399319F</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListAgentUsageMessagesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAgentUsageMessagesResponseBody self = new ListAgentUsageMessagesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAgentUsageMessagesResponseBody setData(ListAgentUsageMessagesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListAgentUsageMessagesResponseBodyData getData() {
        return this.data;
    }

    public ListAgentUsageMessagesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAgentUsageMessagesResponseBodyDataItems extends TeaModel {
        /**
         * <p>The UUID of the associated instant messaging (IM) channel. This parameter can be empty if there is no associated IM channel or if the channel is invisible to the caller.</p>
         * 
         * <strong>example:</strong>
         * <p>c72ca8e4-70f7-4a2a-9a09-c3c35c4738ec</p>
         */
        @NameInMap("ChannelId")
        public String channelId;

        /**
         * <p>The ID of the associated flow. This parameter can be empty if no visible association exists.</p>
         * 
         * <strong>example:</strong>
         * <p>flow-0bf1640de8714271a2d5</p>
         */
        @NameInMap("FlowId")
        public String flowId;

        /**
         * <p>The execution completion time corresponding to the most recent usage settlement for the record. The time is recorded in UTC, with the date and time separated by T. Fractional seconds are allowed, and the time zone suffix is omitted.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-02T08:15:42</p>
         */
        @NameInMap("LastUsedAt")
        public String lastUsedAt;

        /**
         * <p>The UUID of the message that generated the usage.</p>
         * 
         * <strong>example:</strong>
         * <p>7f4a9b2c-63de-4e81-9a27-5cb8d103e6f2</p>
         */
        @NameInMap("MessageId")
        public String messageId;

        /**
         * <p>The list of model IDs that generated the usage.</p>
         */
        @NameInMap("Models")
        public java.util.List<String> models;

        /**
         * <p>The message source. A value of chat indicates a regular conversation, im indicates instant messaging, and scheduled_task indicates a scheduled task.</p>
         * 
         * <strong>example:</strong>
         * <p>im</p>
         */
        @NameInMap("Source")
        public String source;

        /**
         * <p>The settled usage for the record, in credits, rounded to one decimal place.</p>
         * 
         * <strong>example:</strong>
         * <p>48.5</p>
         */
        @NameInMap("TotalCredits")
        public String totalCredits;

        /**
         * <p>The usage type. A value of free indicates free quota, postpay indicates pay-as-you-go, included indicates usage within a plan, and mixed indicates a combination of multiple usage types.</p>
         * 
         * <strong>example:</strong>
         * <p>free</p>
         */
        @NameInMap("UsageType")
        public String usageType;

        public static ListAgentUsageMessagesResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListAgentUsageMessagesResponseBodyDataItems self = new ListAgentUsageMessagesResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListAgentUsageMessagesResponseBodyDataItems setChannelId(String channelId) {
            this.channelId = channelId;
            return this;
        }
        public String getChannelId() {
            return this.channelId;
        }

        public ListAgentUsageMessagesResponseBodyDataItems setFlowId(String flowId) {
            this.flowId = flowId;
            return this;
        }
        public String getFlowId() {
            return this.flowId;
        }

        public ListAgentUsageMessagesResponseBodyDataItems setLastUsedAt(String lastUsedAt) {
            this.lastUsedAt = lastUsedAt;
            return this;
        }
        public String getLastUsedAt() {
            return this.lastUsedAt;
        }

        public ListAgentUsageMessagesResponseBodyDataItems setMessageId(String messageId) {
            this.messageId = messageId;
            return this;
        }
        public String getMessageId() {
            return this.messageId;
        }

        public ListAgentUsageMessagesResponseBodyDataItems setModels(java.util.List<String> models) {
            this.models = models;
            return this;
        }
        public java.util.List<String> getModels() {
            return this.models;
        }

        public ListAgentUsageMessagesResponseBodyDataItems setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public ListAgentUsageMessagesResponseBodyDataItems setTotalCredits(String totalCredits) {
            this.totalCredits = totalCredits;
            return this;
        }
        public String getTotalCredits() {
            return this.totalCredits;
        }

        public ListAgentUsageMessagesResponseBodyDataItems setUsageType(String usageType) {
            this.usageType = usageType;
            return this;
        }
        public String getUsageType() {
            return this.usageType;
        }

    }

    public static class ListAgentUsageMessagesResponseBodyData extends TeaModel {
        /**
         * <p>The settled message usage records on the current page.</p>
         */
        @NameInMap("Items")
        public java.util.List<ListAgentUsageMessagesResponseBodyDataItems> items;

        /**
         * <p>The cursor for the next page. This parameter is empty when the end of the list is reached.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-02T08:15:42|7f4a9b2c-63de-4e81-9a27-5cb8d103e6f2</p>
         */
        @NameInMap("NextCursor")
        public String nextCursor;

        public static ListAgentUsageMessagesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAgentUsageMessagesResponseBodyData self = new ListAgentUsageMessagesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAgentUsageMessagesResponseBodyData setItems(java.util.List<ListAgentUsageMessagesResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListAgentUsageMessagesResponseBodyDataItems> getItems() {
            return this.items;
        }

        public ListAgentUsageMessagesResponseBodyData setNextCursor(String nextCursor) {
            this.nextCursor = nextCursor;
            return this;
        }
        public String getNextCursor() {
            return this.nextCursor;
        }

    }

}
