// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class PushGitAsyncRequest extends TeaModel {
    /**
     * <p>The commit message.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Update job SQL script</p>
     */
    @NameInMap("commitMessage")
    public String commitMessage;

    public static PushGitAsyncRequest build(java.util.Map<String, ?> map) throws Exception {
        PushGitAsyncRequest self = new PushGitAsyncRequest();
        return TeaModel.build(map, self);
    }

    public PushGitAsyncRequest setCommitMessage(String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }
    public String getCommitMessage() {
        return this.commitMessage;
    }

}
