// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateWorkflowInstancesResponseBody extends TeaModel {
    /**
     * <p>The ID of the asynchronous creation operation. Pass this ID as the <code>OperationId</code> parameter to <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/GetCreateWorkflowInstancesResult">GetCreateWorkflowInstancesResult</a> to query the creation result.</p>
     * 
     * <strong>example:</strong>
     * <p>e15ad21c-b0e9-4792-8f55-b037xxxxxxxx</p>
     */
    @NameInMap("OperationId")
    public String operationId;

    /**
     * <p>The request ID, which is used to locate logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>22C97E95-F023-56B5-8852-B1A77A17XXXX</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateWorkflowInstancesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateWorkflowInstancesResponseBody self = new CreateWorkflowInstancesResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateWorkflowInstancesResponseBody setOperationId(String operationId) {
        this.operationId = operationId;
        return this;
    }
    public String getOperationId() {
        return this.operationId;
    }

    public CreateWorkflowInstancesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
