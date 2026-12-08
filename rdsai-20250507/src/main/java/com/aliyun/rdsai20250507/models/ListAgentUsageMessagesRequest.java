// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class ListAgentUsageMessagesRequest extends TeaModel {
    /**
     * <p>The conversation UUID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>14bd2b24-0cb1-4b13-8c58-ec472830824f</p>
     */
    @NameInMap("ConversationId")
    public String conversationId;

    /**
     * <p>The NextCursor returned by the previous query.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-02T08:15:42|7f4a9b2c-63de-4e81-9a27-5cb8d103e6f2</p>
     */
    @NameInMap("Cursor")
    public String cursor;

    /**
     * <p>The number of items per page. Valid values: 1 to 100. Default value: 50.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("Limit")
    public Integer limit;

    /**
     * <p>The model IDs, separated by commas. If a match is found, the total consumption of the conversation or message is displayed.</p>
     * 
     * <strong>example:</strong>
     * <p>deepseek-v4.1-flash</p>
     */
    @NameInMap("ModelIds")
    public String modelIds;

    /**
     * <p>The calendar month in YYYY-MM format. If omitted, all settled usage for the conversation is queried.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12</p>
     */
    @NameInMap("Month")
    public String month;

    public static ListAgentUsageMessagesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAgentUsageMessagesRequest self = new ListAgentUsageMessagesRequest();
        return TeaModel.build(map, self);
    }

    public ListAgentUsageMessagesRequest setConversationId(String conversationId) {
        this.conversationId = conversationId;
        return this;
    }
    public String getConversationId() {
        return this.conversationId;
    }

    public ListAgentUsageMessagesRequest setCursor(String cursor) {
        this.cursor = cursor;
        return this;
    }
    public String getCursor() {
        return this.cursor;
    }

    public ListAgentUsageMessagesRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }
    public Integer getLimit() {
        return this.limit;
    }

    public ListAgentUsageMessagesRequest setModelIds(String modelIds) {
        this.modelIds = modelIds;
        return this;
    }
    public String getModelIds() {
        return this.modelIds;
    }

    public ListAgentUsageMessagesRequest setMonth(String month) {
        this.month = month;
        return this;
    }
    public String getMonth() {
        return this.month;
    }

}
