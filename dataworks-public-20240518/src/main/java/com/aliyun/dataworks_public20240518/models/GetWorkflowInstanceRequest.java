// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetWorkflowInstanceRequest extends TeaModel {
    /**
     * <p>The ID of the workflow instance to query. Call <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListWorkflowInstances">ListWorkflowInstances</a> with <code>ProjectId</code> and <code>BizDate</code>, and obtain the ID from <code>PagingInfo.WorkflowInstances[].Id</code> in the response.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1234</p>
     */
    @NameInMap("Id")
    public Long id;

    public static GetWorkflowInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        GetWorkflowInstanceRequest self = new GetWorkflowInstanceRequest();
        return TeaModel.build(map, self);
    }

    public GetWorkflowInstanceRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

}
