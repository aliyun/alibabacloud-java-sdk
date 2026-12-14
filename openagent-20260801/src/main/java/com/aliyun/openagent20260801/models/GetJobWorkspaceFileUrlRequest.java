// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class GetJobWorkspaceFileUrlRequest extends TeaModel {
    /**
     * <p>The relative path of the artifact file to be downloaded in the workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>output/report.md</p>
     */
    @NameInMap("path")
    public String path;

    public static GetJobWorkspaceFileUrlRequest build(java.util.Map<String, ?> map) throws Exception {
        GetJobWorkspaceFileUrlRequest self = new GetJobWorkspaceFileUrlRequest();
        return TeaModel.build(map, self);
    }

    public GetJobWorkspaceFileUrlRequest setPath(String path) {
        this.path = path;
        return this;
    }
    public String getPath() {
        return this.path;
    }

}
