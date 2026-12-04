// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateProjectStatusRequest extends TeaModel {
    /**
     * <p>The target status of the project. Set this parameter to READONLY to set the project to read-only. Set this parameter to AVAILABLE to restore a user-frozen project. If you specify FROZEN, the project is frozen by the user and the status is recorded as FROZEN_BY_USER. You cannot use this API operation to unfreeze a project that is frozen by the system.</p>
     * 
     * <strong>example:</strong>
     * <p>READONLY</p>
     */
    @NameInMap("status")
    public String status;

    public static UpdateProjectStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateProjectStatusRequest self = new UpdateProjectStatusRequest();
        return TeaModel.build(map, self);
    }

    public UpdateProjectStatusRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
