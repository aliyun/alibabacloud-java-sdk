// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class UpdateCopilotSessionRequest extends TeaModel {
    /**
     * <p>The session title. The title must be 1 to 255 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>CPU load analysis record</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The session status.</p>
     * 
     * <strong>example:</strong>
     * <p>archived</p>
     */
    @NameInMap("status")
    public String status;

    public static UpdateCopilotSessionRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateCopilotSessionRequest self = new UpdateCopilotSessionRequest();
        return TeaModel.build(map, self);
    }

    public UpdateCopilotSessionRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateCopilotSessionRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
