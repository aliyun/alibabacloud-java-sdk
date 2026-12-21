// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class GetEmbodiedOperatorTaskRequest extends TeaModel {
    /**
     * <p>The unique identifier of the task. The format is <code>opt_</code> followed by 32 lowercase hexadecimal characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>opt_0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static GetEmbodiedOperatorTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        GetEmbodiedOperatorTaskRequest self = new GetEmbodiedOperatorTaskRequest();
        return TeaModel.build(map, self);
    }

    public GetEmbodiedOperatorTaskRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
