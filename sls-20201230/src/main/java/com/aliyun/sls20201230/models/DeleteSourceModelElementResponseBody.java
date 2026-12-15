// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class DeleteSourceModelElementResponseBody extends TeaModel {
    /**
     * <p>The status of the operation. A value of success is returned if the deletion succeeds. Deleting a non-existent element also returns success. When an element is deleted, storage links that use it as an endpoint are also deleted. However, other elements that are no longer referenced are not reclaimed.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("status")
    public String status;

    public static DeleteSourceModelElementResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteSourceModelElementResponseBody self = new DeleteSourceModelElementResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteSourceModelElementResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
