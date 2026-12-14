// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class GetWorkspaceFileUrlRequest extends TeaModel {
    /**
     * <p>The relative path of the file to download in the workspace. This value is obtained from the files[].path field returned by the file list API operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>output/report.md</p>
     */
    @NameInMap("path")
    public String path;

    public static GetWorkspaceFileUrlRequest build(java.util.Map<String, ?> map) throws Exception {
        GetWorkspaceFileUrlRequest self = new GetWorkspaceFileUrlRequest();
        return TeaModel.build(map, self);
    }

    public GetWorkspaceFileUrlRequest setPath(String path) {
        this.path = path;
        return this;
    }
    public String getPath() {
        return this.path;
    }

}
