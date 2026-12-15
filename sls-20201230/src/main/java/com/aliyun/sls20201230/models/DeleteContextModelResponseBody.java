// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class DeleteContextModelResponseBody extends TeaModel {
    /**
     * <p>The status of the call result. If the deletion succeeds, success is returned. After the model is deleted, the model name can be reused for creation.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("status")
    public String status;

    public static DeleteContextModelResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteContextModelResponseBody self = new DeleteContextModelResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteContextModelResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
