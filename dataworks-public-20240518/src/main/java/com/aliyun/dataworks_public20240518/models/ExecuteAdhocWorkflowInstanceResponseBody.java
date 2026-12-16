// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ExecuteAdhocWorkflowInstanceResponseBody extends TeaModel {
    /**
     * <p>The request ID, which is used to locate logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>22C97E95-F023-56B5-8852-B1A77A17XXXX</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The ID of the temporary workflow instance created by this execution. You can pass this ID to <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/GetWorkflowInstance">GetWorkflowInstance</a> to query the instance details.</p>
     * 
     * <strong>example:</strong>
     * <p>1234</p>
     */
    @NameInMap("WorkflowInstanceId")
    public Long workflowInstanceId;

    public static ExecuteAdhocWorkflowInstanceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ExecuteAdhocWorkflowInstanceResponseBody self = new ExecuteAdhocWorkflowInstanceResponseBody();
        return TeaModel.build(map, self);
    }

    public ExecuteAdhocWorkflowInstanceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ExecuteAdhocWorkflowInstanceResponseBody setWorkflowInstanceId(Long workflowInstanceId) {
        this.workflowInstanceId = workflowInstanceId;
        return this;
    }
    public Long getWorkflowInstanceId() {
        return this.workflowInstanceId;
    }

}
