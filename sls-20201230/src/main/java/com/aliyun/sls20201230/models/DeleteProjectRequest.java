// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class DeleteProjectRequest extends TeaModel {
    /**
     * <p>Specifies whether to force delete the project. If this parameter is set to true, the project bypasses the recycle bin and is permanently deleted, skipping the revoke process.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("forceDelete")
    public Boolean forceDelete;

    /**
     * <p>Specifies whether to move the project to the recycle bin.</p>
     */
    @NameInMap("moveToRecycleBin")
    public Boolean moveToRecycleBin;

    public static DeleteProjectRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteProjectRequest self = new DeleteProjectRequest();
        return TeaModel.build(map, self);
    }

    public DeleteProjectRequest setForceDelete(Boolean forceDelete) {
        this.forceDelete = forceDelete;
        return this;
    }
    public Boolean getForceDelete() {
        return this.forceDelete;
    }

    public DeleteProjectRequest setMoveToRecycleBin(Boolean moveToRecycleBin) {
        this.moveToRecycleBin = moveToRecycleBin;
        return this;
    }
    public Boolean getMoveToRecycleBin() {
        return this.moveToRecycleBin;
    }

}
