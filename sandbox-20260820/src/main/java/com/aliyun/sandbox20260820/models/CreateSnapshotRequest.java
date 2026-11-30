// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sandbox20260820.models;

import com.aliyun.tea.*;

public class CreateSnapshotRequest extends TeaModel {
    /**
     * <p>The request parameters for creating a snapshot.</p>
     */
    @NameInMap("body")
    public CreateSnapshotInput body;

    public static CreateSnapshotRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSnapshotRequest self = new CreateSnapshotRequest();
        return TeaModel.build(map, self);
    }

    public CreateSnapshotRequest setBody(CreateSnapshotInput body) {
        this.body = body;
        return this;
    }
    public CreateSnapshotInput getBody() {
        return this.body;
    }

}
