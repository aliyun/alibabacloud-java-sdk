// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class ListAgentUsageConversationsRequest extends TeaModel {
    /**
     * <p>The UUIDs of the IM channels. Separate multiple UUIDs with commas (,). This parameter takes effect only when the IM source is selected.</p>
     * 
     * <strong>example:</strong>
     * <p>c72ca8e4-70f7-4a2a-9a09-c3c35c4738ec</p>
     */
    @NameInMap("ChannelIds")
    public String channelIds;

    /**
     * <p>The NextCursor returned by the previous query.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-02T08:15:42|14bd2b24-0cb1-4b13-8c58-ec472830824f</p>
     */
    @NameInMap("Cursor")
    public String cursor;

    /**
     * <p>The number of entries per page. Valid values: 1 to 100. Default value: 50.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("Limit")
    public Integer limit;

    /**
     * <p>The model IDs. Separate multiple IDs with commas (,). If a match is found, the total consumption of the session or message is displayed.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen4-max</p>
     */
    @NameInMap("ModelIds")
    public String modelIds;

    /**
     * <p>The calendar month in the YYYY-MM format. If omitted, the current month is queried.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12</p>
     */
    @NameInMap("Month")
    public String month;

    /**
     * <p>The page number. Pages start from 1. Maximum value: 2147483647. If you specify this parameter, the corresponding page is directly queried. This parameter cannot be used together with a non-empty Cursor. If this parameter is omitted, cursor-based pagination is used.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The sources. Valid values: chat, im, scheduled_task, and ai_post. Separate multiple values with commas (,).</p>
     * 
     * <strong>example:</strong>
     * <p>chat,im</p>
     */
    @NameInMap("Sources")
    public String sources;

    /**
     * <p>Filters the usage types aggregated by session or task. Valid values: free, postpay, included, and mixed. Separate multiple values with commas. Only the specified types are matched. The total count is calculated and the results are paginated after filtering.</p>
     * 
     * <strong>example:</strong>
     * <p>postpay</p>
     */
    @NameInMap("UsageTypes")
    public String usageTypes;

    public static ListAgentUsageConversationsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAgentUsageConversationsRequest self = new ListAgentUsageConversationsRequest();
        return TeaModel.build(map, self);
    }

    public ListAgentUsageConversationsRequest setChannelIds(String channelIds) {
        this.channelIds = channelIds;
        return this;
    }
    public String getChannelIds() {
        return this.channelIds;
    }

    public ListAgentUsageConversationsRequest setCursor(String cursor) {
        this.cursor = cursor;
        return this;
    }
    public String getCursor() {
        return this.cursor;
    }

    public ListAgentUsageConversationsRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }
    public Integer getLimit() {
        return this.limit;
    }

    public ListAgentUsageConversationsRequest setModelIds(String modelIds) {
        this.modelIds = modelIds;
        return this;
    }
    public String getModelIds() {
        return this.modelIds;
    }

    public ListAgentUsageConversationsRequest setMonth(String month) {
        this.month = month;
        return this;
    }
    public String getMonth() {
        return this.month;
    }

    public ListAgentUsageConversationsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListAgentUsageConversationsRequest setSources(String sources) {
        this.sources = sources;
        return this;
    }
    public String getSources() {
        return this.sources;
    }

    public ListAgentUsageConversationsRequest setUsageTypes(String usageTypes) {
        this.usageTypes = usageTypes;
        return this;
    }
    public String getUsageTypes() {
        return this.usageTypes;
    }

}
