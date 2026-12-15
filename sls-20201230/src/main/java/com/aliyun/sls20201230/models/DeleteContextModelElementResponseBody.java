// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class DeleteContextModelElementResponseBody extends TeaModel {
    /**
     * <p>The status of the operation. The value success is returned when the deletion is successful. Deleting a non-existent element also returns success.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("status")
    public String status;

    public static DeleteContextModelElementResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteContextModelElementResponseBody self = new DeleteContextModelElementResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteContextModelElementResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
