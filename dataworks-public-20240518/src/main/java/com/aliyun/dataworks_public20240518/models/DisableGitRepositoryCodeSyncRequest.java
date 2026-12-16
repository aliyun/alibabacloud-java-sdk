// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class DisableGitRepositoryCodeSyncRequest extends TeaModel {
    /**
     * <p>The resource ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The workspace ID used for execution context and permission checks.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static DisableGitRepositoryCodeSyncRequest build(java.util.Map<String, ?> map) throws Exception {
        DisableGitRepositoryCodeSyncRequest self = new DisableGitRepositoryCodeSyncRequest();
        return TeaModel.build(map, self);
    }

    public DisableGitRepositoryCodeSyncRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public DisableGitRepositoryCodeSyncRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
