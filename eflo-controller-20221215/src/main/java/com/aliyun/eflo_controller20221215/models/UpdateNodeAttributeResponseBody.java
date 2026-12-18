// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eflo_controller20221215.models;

import com.aliyun.tea.*;

public class UpdateNodeAttributeResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>887FA855-89F4-5DB3-B305-C5879EC480E6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The task ID. If the target settings of all nodes are the same as the current settings, no task is created and an empty string is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>i158475611663639202234</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static UpdateNodeAttributeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateNodeAttributeResponseBody self = new UpdateNodeAttributeResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateNodeAttributeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateNodeAttributeResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
