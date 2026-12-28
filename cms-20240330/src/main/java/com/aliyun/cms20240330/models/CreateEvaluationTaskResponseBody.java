// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateEvaluationTaskResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>12A345B6-7890-412C-A123-45D678EF9A0B</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The status information returned when the evaluation task is created. The example value <code>Pending</code> indicates that the task is pending.</p>
     * 
     * <strong>example:</strong>
     * <p>Pending</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The ID of the newly created evaluation task, which can be used as the taskId when querying the task details.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-task-27b495e163a80c2df7be4951638acdfb</p>
     */
    @NameInMap("taskId")
    public String taskId;

    public static CreateEvaluationTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateEvaluationTaskResponseBody self = new CreateEvaluationTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateEvaluationTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateEvaluationTaskResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public CreateEvaluationTaskResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
