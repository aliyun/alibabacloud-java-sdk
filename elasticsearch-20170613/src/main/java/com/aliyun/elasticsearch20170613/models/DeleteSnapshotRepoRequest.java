// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.elasticsearch20170613.models;

import com.aliyun.tea.*;

public class DeleteSnapshotRepoRequest extends TeaModel {
    /**
     * <p>The client token that is used to ensure the idempotence of the request. The client generates the token. The token must be unique across different requests and can be up to 64 ASCII characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>5A2CFF0E-5718-45B5-9D4D-70B3FF****</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    /**
     * <p>The referenced instance ID. For more information about the parameter, see <a href="https://help.aliyun.com/document_detail/178513.html">ListSnapshotReposByInstanceId</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>es-cn-n6w1rux8i000w****</p>
     */
    @NameInMap("repoPath")
    public String repoPath;

    public static DeleteSnapshotRepoRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteSnapshotRepoRequest self = new DeleteSnapshotRepoRequest();
        return TeaModel.build(map, self);
    }

    public DeleteSnapshotRepoRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public DeleteSnapshotRepoRequest setRepoPath(String repoPath) {
        this.repoPath = repoPath;
        return this;
    }
    public String getRepoPath() {
        return this.repoPath;
    }

}
