// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetArtifactRequest extends TeaModel {
    /**
     * <p>The path of the artifact file to download relative to the root directory of the digital worker files, including the file name. Use a forward slash (/) to separate multiple directory levels. The path cannot start with a forward slash (/) or contain two consecutive periods (..).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>reports/a.txt</p>
     */
    @NameInMap("artifactPath")
    public String artifactPath;

    public static GetArtifactRequest build(java.util.Map<String, ?> map) throws Exception {
        GetArtifactRequest self = new GetArtifactRequest();
        return TeaModel.build(map, self);
    }

    public GetArtifactRequest setArtifactPath(String artifactPath) {
        this.artifactPath = artifactPath;
        return this;
    }
    public String getArtifactPath() {
        return this.artifactPath;
    }

}
