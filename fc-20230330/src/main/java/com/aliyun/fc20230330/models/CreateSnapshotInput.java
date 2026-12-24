// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class CreateSnapshotInput extends TeaModel {
    /**
     * <p>The description of the snapshot. It cannot contain control characters and is limited to 256 UTF-8 bytes in length.</p>
     * 
     * <strong>example:</strong>
     * <p>Snapshot for production environment</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The unique identifier of the function session.</p>
     * 
     * <strong>example:</strong>
     * <p>custom-test-session-id</p>
     */
    @NameInMap("sessionId")
    public String sessionId;

    public static CreateSnapshotInput build(java.util.Map<String, ?> map) throws Exception {
        CreateSnapshotInput self = new CreateSnapshotInput();
        return TeaModel.build(map, self);
    }

    public CreateSnapshotInput setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateSnapshotInput setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

}
