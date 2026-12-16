// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetRerunWorkflowInstancesResultRequest extends TeaModel {
    /**
     * <p>The ID of the asynchronous rerun operation. You can obtain the value from the <code>OperationId</code> parameter returned by the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/RerunWorkflowInstances">RerunWorkflowInstances</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>e15ad21c-b0e9-4792-8f55-b037xxxxxxxx</p>
     */
    @NameInMap("OperationId")
    public String operationId;

    public static GetRerunWorkflowInstancesResultRequest build(java.util.Map<String, ?> map) throws Exception {
        GetRerunWorkflowInstancesResultRequest self = new GetRerunWorkflowInstancesResultRequest();
        return TeaModel.build(map, self);
    }

    public GetRerunWorkflowInstancesResultRequest setOperationId(String operationId) {
        this.operationId = operationId;
        return this;
    }
    public String getOperationId() {
        return this.operationId;
    }

}
