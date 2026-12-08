// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class GenerateAgentFileDownloadLinkRequest extends TeaModel {
    /**
     * <p>The session ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>sess_00***i62s</p>
     */
    @NameInMap("SessionId")
    public String sessionId;

    public static GenerateAgentFileDownloadLinkRequest build(java.util.Map<String, ?> map) throws Exception {
        GenerateAgentFileDownloadLinkRequest self = new GenerateAgentFileDownloadLinkRequest();
        return TeaModel.build(map, self);
    }

    public GenerateAgentFileDownloadLinkRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

}
