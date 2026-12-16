// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetTaskInstanceLogRequest extends TeaModel {
    /**
     * <p>The ID of the task instance. You can obtain the ID from the <code>PagingInfo.TaskInstances[].Id</code> parameter returned by the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListTaskInstances">ListTaskInstances</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1234</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The sequence number of the run to query. The value starts from <code>1</code>. You can call the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListTaskInstances">ListTaskInstances</a> operation by specifying the instance <code>Id</code> and obtain the sequence number from the <code>PagingInfo.TaskInstances[].RunNumber</code> parameter in the response. By default, the most recent run is queried.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("RunNumber")
    public Integer runNumber;

    public static GetTaskInstanceLogRequest build(java.util.Map<String, ?> map) throws Exception {
        GetTaskInstanceLogRequest self = new GetTaskInstanceLogRequest();
        return TeaModel.build(map, self);
    }

    public GetTaskInstanceLogRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public GetTaskInstanceLogRequest setRunNumber(Integer runNumber) {
        this.runNumber = runNumber;
        return this;
    }
    public Integer getRunNumber() {
        return this.runNumber;
    }

}
