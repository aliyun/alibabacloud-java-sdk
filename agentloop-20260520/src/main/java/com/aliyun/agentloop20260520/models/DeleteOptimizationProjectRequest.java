// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class DeleteOptimizationProjectRequest extends TeaModel {
    /**
     * <p>Specifies whether to retain the self-managed exclusive datasets and data of the project.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("retainData")
    public Boolean retainData;

    public static DeleteOptimizationProjectRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteOptimizationProjectRequest self = new DeleteOptimizationProjectRequest();
        return TeaModel.build(map, self);
    }

    public DeleteOptimizationProjectRequest setRetainData(Boolean retainData) {
        this.retainData = retainData;
        return this;
    }
    public Boolean getRetainData() {
        return this.retainData;
    }

}
