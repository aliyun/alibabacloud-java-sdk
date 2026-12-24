// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class GetLoopieArtifactDownloadUrlRequest extends TeaModel {
    /**
     * <p>The path of the artifact file. Specify a file under threads/{threadId}/ or upload/. The maximum length of the path is 1,024 bytes.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>threads/thread-abc123/report.md</p>
     */
    @NameInMap("artifactPath")
    public String artifactPath;

    /**
     * <p>The service name of the Loopie assistant. Set this parameter to agentloop_bot.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>agentloop_bot</p>
     */
    @NameInMap("name")
    public String name;

    public static GetLoopieArtifactDownloadUrlRequest build(java.util.Map<String, ?> map) throws Exception {
        GetLoopieArtifactDownloadUrlRequest self = new GetLoopieArtifactDownloadUrlRequest();
        return TeaModel.build(map, self);
    }

    public GetLoopieArtifactDownloadUrlRequest setArtifactPath(String artifactPath) {
        this.artifactPath = artifactPath;
        return this;
    }
    public String getArtifactPath() {
        return this.artifactPath;
    }

    public GetLoopieArtifactDownloadUrlRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

}
