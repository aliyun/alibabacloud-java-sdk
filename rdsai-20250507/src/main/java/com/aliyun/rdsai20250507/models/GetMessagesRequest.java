// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class GetMessagesRequest extends TeaModel {
    /**
     * <p>The conversation ID.</p>
     * 
     * <strong>example:</strong>
     * <p>941c6f59-acf5-4e11-9adc-31e52e1f****</p>
     */
    @NameInMap("ConversationId")
    public String conversationId;

    /**
     * <p>The event output type. Valid values: inline and separate. Default value: inline. When this parameter is set to inline, tool invocation events, subtask events, and document events are unified into the answer field of the message event. When this parameter is set to separate, tool invocation events, subtask events, and document events have their own event fields.</p>
     * 
     * <strong>example:</strong>
     * <p>inline</p>
     */
    @NameInMap("EventMode")
    public String eventMode;

    /**
     * <p>The ID of the first message.</p>
     * 
     * <strong>example:</strong>
     * <p>038866af-a050-4bc5-bfad-b7bfc838****</p>
     */
    @NameInMap("FirstId")
    public String firstId;

    /**
     * <p>The flow instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>flow-90ea18a8254645968325</p>
     */
    @NameInMap("FlowId")
    public String flowId;

    /**
     * <p>The number of rows per page in a paged query. Valid values: 1 to 100. Default value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("Limit")
    public Long limit;

    /**
     * <p>The scheduled task UUID.</p>
     * 
     * <strong>example:</strong>
     * <p>68c91a09-59e0-4050-b477-5188653c82d4</p>
     */
    @NameInMap("ScheduleId")
    public String scheduleId;

    /**
     * <p>The ContextDB workspace ID.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static GetMessagesRequest build(java.util.Map<String, ?> map) throws Exception {
        GetMessagesRequest self = new GetMessagesRequest();
        return TeaModel.build(map, self);
    }

    public GetMessagesRequest setConversationId(String conversationId) {
        this.conversationId = conversationId;
        return this;
    }
    public String getConversationId() {
        return this.conversationId;
    }

    public GetMessagesRequest setEventMode(String eventMode) {
        this.eventMode = eventMode;
        return this;
    }
    public String getEventMode() {
        return this.eventMode;
    }

    public GetMessagesRequest setFirstId(String firstId) {
        this.firstId = firstId;
        return this;
    }
    public String getFirstId() {
        return this.firstId;
    }

    public GetMessagesRequest setFlowId(String flowId) {
        this.flowId = flowId;
        return this;
    }
    public String getFlowId() {
        return this.flowId;
    }

    public GetMessagesRequest setLimit(Long limit) {
        this.limit = limit;
        return this;
    }
    public Long getLimit() {
        return this.limit;
    }

    public GetMessagesRequest setScheduleId(String scheduleId) {
        this.scheduleId = scheduleId;
        return this;
    }
    public String getScheduleId() {
        return this.scheduleId;
    }

    public GetMessagesRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
