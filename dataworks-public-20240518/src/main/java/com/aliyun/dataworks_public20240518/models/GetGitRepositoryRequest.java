// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetGitRepositoryRequest extends TeaModel {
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

    public static GetGitRepositoryRequest build(java.util.Map<String, ?> map) throws Exception {
        GetGitRepositoryRequest self = new GetGitRepositoryRequest();
        return TeaModel.build(map, self);
    }

    public GetGitRepositoryRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public GetGitRepositoryRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
