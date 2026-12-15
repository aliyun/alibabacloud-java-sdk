// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class GetSourceModelStatusResponseBody extends TeaModel {
    /**
     * <p>The number of elements in the current model. The value is less than the final value while modeling is in progress and may be 0 when the task is initially submitted.</p>
     * 
     * <strong>example:</strong>
     * <p>128</p>
     */
    @NameInMap("elementCount")
    public Integer elementCount;

    /**
     * <p>The status of the most recent modeling task. Valid values: pending (Queued), running (Generating), succeeded (Completed), failed (Failed), and none (No corresponding task exists and the model has no data).</p>
     * 
     * <strong>example:</strong>
     * <p>succeeded</p>
     */
    @NameInMap("taskState")
    public String taskState;

    public static GetSourceModelStatusResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSourceModelStatusResponseBody self = new GetSourceModelStatusResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSourceModelStatusResponseBody setElementCount(Integer elementCount) {
        this.elementCount = elementCount;
        return this;
    }
    public Integer getElementCount() {
        return this.elementCount;
    }

    public GetSourceModelStatusResponseBody setTaskState(String taskState) {
        this.taskState = taskState;
        return this;
    }
    public String getTaskState() {
        return this.taskState;
    }

}
