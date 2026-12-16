// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class EnableGitRepositoryCodeSyncRequest extends TeaModel {
    /**
     * <p>The resource identifier.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The workspace identifier used for execution context and permission validation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static EnableGitRepositoryCodeSyncRequest build(java.util.Map<String, ?> map) throws Exception {
        EnableGitRepositoryCodeSyncRequest self = new EnableGitRepositoryCodeSyncRequest();
        return TeaModel.build(map, self);
    }

    public EnableGitRepositoryCodeSyncRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public EnableGitRepositoryCodeSyncRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
