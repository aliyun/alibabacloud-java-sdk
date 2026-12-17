// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwencreate20261120.models;

import com.aliyun.tea.*;

public class GetGenerationTaskRequest extends TeaModel {
    /**
     * <p>The ID of the task to query. Obtain this value from the data.taskId field returned by the CreateVideoTask or CreateViralReplicaTask operation. This parameter is passed once as a URL query parameter. You can only query tasks that belong to the Alibaba Cloud account.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>tsk_8a7247f39b2c4d80a6e51c70fd93b142</p>
     */
    @NameInMap("taskId")
    public String taskId;

    public static GetGenerationTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        GetGenerationTaskRequest self = new GetGenerationTaskRequest();
        return TeaModel.build(map, self);
    }

    public GetGenerationTaskRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
