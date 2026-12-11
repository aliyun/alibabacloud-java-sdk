// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class RunMissionTaskResponseBody extends TeaModel {
    /**
     * <p>The name of the digital employee that executes the Mission task.</p>
     * 
     * <strong>example:</strong>
     * <p>ops-bot</p>
     */
    @NameInMap("digitalEmployeeName")
    public String digitalEmployeeName;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0E5B3C2A-1D4F-4A6B-8C9D-7E1F2A3B4C5D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The ID of the task created by this run.</p>
     * 
     * <strong>example:</strong>
     * <p>task-20260601080000-001</p>
     */
    @NameInMap("taskId")
    public String taskId;

    /**
     * <p>The ID of the session created by this run.</p>
     * 
     * <strong>example:</strong>
     * <p>thread-1a2b3c4d5e6f</p>
     */
    @NameInMap("threadId")
    public String threadId;

    public static RunMissionTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RunMissionTaskResponseBody self = new RunMissionTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public RunMissionTaskResponseBody setDigitalEmployeeName(String digitalEmployeeName) {
        this.digitalEmployeeName = digitalEmployeeName;
        return this;
    }
    public String getDigitalEmployeeName() {
        return this.digitalEmployeeName;
    }

    public RunMissionTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public RunMissionTaskResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public RunMissionTaskResponseBody setThreadId(String threadId) {
        this.threadId = threadId;
        return this;
    }
    public String getThreadId() {
        return this.threadId;
    }

}
