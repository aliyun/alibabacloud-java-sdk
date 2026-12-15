// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class DeleteSourceModelResponseBody extends TeaModel {
    /**
     * <p>The status of the call result. If the deletion is successful, success is returned. After the model is deleted, the model data of the project is no longer available, but you can recreate it. If no model has been created for the project, this operation returns 404.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("status")
    public String status;

    public static DeleteSourceModelResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteSourceModelResponseBody self = new DeleteSourceModelResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteSourceModelResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
