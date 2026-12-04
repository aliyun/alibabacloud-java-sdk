// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class ChatMessagesTaskStopRequest extends TeaModel {
    /**
     * <p>The ID of the connection flow bound to the scheduled task. Pass this parameter together with ScheduleId when accessing the session of a scheduled task run.</p>
     * 
     * <strong>example:</strong>
     * <p>flow-0bf1640de8714271a2d5</p>
     */
    @NameInMap("FlowId")
    public String flowId;

    /**
     * <p>The UUID of the scheduled task. Pass this parameter together with FlowId when accessing the session of a scheduled task run.</p>
     * 
     * <strong>example:</strong>
     * <p>68c91a09-59e0-4050-b477-5188653c82d4</p>
     */
    @NameInMap("ScheduleId")
    public String scheduleId;

    /**
     * <p>The unique identifier of the task.</p>
     * 
     * <strong>example:</strong>
     * <p>09a81048-0528-4de5-9dbd-12c8a12b****</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <p>The ContextDB workspace ID.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static ChatMessagesTaskStopRequest build(java.util.Map<String, ?> map) throws Exception {
        ChatMessagesTaskStopRequest self = new ChatMessagesTaskStopRequest();
        return TeaModel.build(map, self);
    }

    public ChatMessagesTaskStopRequest setFlowId(String flowId) {
        this.flowId = flowId;
        return this;
    }
    public String getFlowId() {
        return this.flowId;
    }

    public ChatMessagesTaskStopRequest setScheduleId(String scheduleId) {
        this.scheduleId = scheduleId;
        return this;
    }
    public String getScheduleId() {
        return this.scheduleId;
    }

    public ChatMessagesTaskStopRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public ChatMessagesTaskStopRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
