// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class GetConversationsRequest extends TeaModel {
    /**
     * <p>The ID of the flow.</p>
     * 
     * <strong>example:</strong>
     * <p>flow-c5007b4a03a2446cbe9d</p>
     */
    @NameInMap("FlowId")
    public String flowId;

    /**
     * <p>The ID of the last conversation record.</p>
     * 
     * <strong>example:</strong>
     * <p>77be60cd-237b-4ca9-9c46-48b663cb****</p>
     */
    @NameInMap("LastId")
    public String lastId;

    /**
     * <p>The Settings for the number of entries per page during paging in a paged query. Valid values: 1 to 100.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("Limit")
    public String limit;

    /**
     * <p>The pinning mark for favorite applications.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Pinned")
    public String pinned;

    /**
     * <p>The UUID of the scheduled task.</p>
     * 
     * <strong>example:</strong>
     * <p>68c91a09-59e0-4050-b477-5188653c82d4</p>
     */
    @NameInMap("ScheduleId")
    public String scheduleId;

    /**
     * <p>The sorting criterion.</p>
     * 
     * <strong>example:</strong>
     * <p>CreatedAt</p>
     */
    @NameInMap("SortBy")
    public String sortBy;

    /**
     * <p>The ID of the ContextDB workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static GetConversationsRequest build(java.util.Map<String, ?> map) throws Exception {
        GetConversationsRequest self = new GetConversationsRequest();
        return TeaModel.build(map, self);
    }

    public GetConversationsRequest setFlowId(String flowId) {
        this.flowId = flowId;
        return this;
    }
    public String getFlowId() {
        return this.flowId;
    }

    public GetConversationsRequest setLastId(String lastId) {
        this.lastId = lastId;
        return this;
    }
    public String getLastId() {
        return this.lastId;
    }

    public GetConversationsRequest setLimit(String limit) {
        this.limit = limit;
        return this;
    }
    public String getLimit() {
        return this.limit;
    }

    public GetConversationsRequest setPinned(String pinned) {
        this.pinned = pinned;
        return this;
    }
    public String getPinned() {
        return this.pinned;
    }

    public GetConversationsRequest setScheduleId(String scheduleId) {
        this.scheduleId = scheduleId;
        return this;
    }
    public String getScheduleId() {
        return this.scheduleId;
    }

    public GetConversationsRequest setSortBy(String sortBy) {
        this.sortBy = sortBy;
        return this;
    }
    public String getSortBy() {
        return this.sortBy;
    }

    public GetConversationsRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
