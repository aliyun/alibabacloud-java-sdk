// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class CreateCopilotSessionRequest extends TeaModel {
    /**
     * <p>The session name. The name must be 1 to 255 characters in length. Default value: New Session. Empty strings or null values are not supported. If no name is specified, the server uses content generation to create a session name based on the first user message when it is received.</p>
     * 
     * <strong>example:</strong>
     * <p>Troubleshoot CPU load</p>
     */
    @NameInMap("name")
    public String name;

    public static CreateCopilotSessionRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateCopilotSessionRequest self = new CreateCopilotSessionRequest();
        return TeaModel.build(map, self);
    }

    public CreateCopilotSessionRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

}
