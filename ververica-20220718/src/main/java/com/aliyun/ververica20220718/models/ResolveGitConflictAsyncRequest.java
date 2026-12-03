// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class ResolveGitConflictAsyncRequest extends TeaModel {
    /**
     * <p>The list of conflicting files. The list must include the resolved file content.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("conflicts")
    public java.util.List<Conflict> conflicts;

    /**
     * <p>The latest commit ID returned in the pull result.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>a1b2c3d4e5f6a7b8c9d0e1f2a3b4c5d6e7f8****</p>
     */
    @NameInMap("latestCommitId")
    public String latestCommitId;

    public static ResolveGitConflictAsyncRequest build(java.util.Map<String, ?> map) throws Exception {
        ResolveGitConflictAsyncRequest self = new ResolveGitConflictAsyncRequest();
        return TeaModel.build(map, self);
    }

    public ResolveGitConflictAsyncRequest setConflicts(java.util.List<Conflict> conflicts) {
        this.conflicts = conflicts;
        return this;
    }
    public java.util.List<Conflict> getConflicts() {
        return this.conflicts;
    }

    public ResolveGitConflictAsyncRequest setLatestCommitId(String latestCommitId) {
        this.latestCommitId = latestCommitId;
        return this;
    }
    public String getLatestCommitId() {
        return this.latestCommitId;
    }

}
