// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class CreateLoopieArtifactUploadTokenRequest extends TeaModel {
    /**
     * <p>The upload directory. If this parameter is left empty, the default directory is used. If specified, the path must start with upload/ and end with /. The maximum length of the path is 1,024 bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>upload/</p>
     */
    @NameInMap("artifactPath")
    public String artifactPath;

    /**
     * <p>The business name of the Loopie assistant. Set this parameter to agentloop_bot.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>agentloop_bot</p>
     */
    @NameInMap("name")
    public String name;

    public static CreateLoopieArtifactUploadTokenRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateLoopieArtifactUploadTokenRequest self = new CreateLoopieArtifactUploadTokenRequest();
        return TeaModel.build(map, self);
    }

    public CreateLoopieArtifactUploadTokenRequest setArtifactPath(String artifactPath) {
        this.artifactPath = artifactPath;
        return this;
    }
    public String getArtifactPath() {
        return this.artifactPath;
    }

    public CreateLoopieArtifactUploadTokenRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

}
