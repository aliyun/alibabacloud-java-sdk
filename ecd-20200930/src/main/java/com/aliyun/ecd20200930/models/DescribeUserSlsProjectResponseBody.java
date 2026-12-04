// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class DescribeUserSlsProjectResponseBody extends TeaModel {
    /**
     * <p>The list of Simple Log Service (SLS) project names that match the specified conditions.</p>
     */
    @NameInMap("ProjectName")
    public java.util.List<String> projectName;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>A87DBB05-653A-5E4B-B72B-5F4A1E07****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeUserSlsProjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeUserSlsProjectResponseBody self = new DescribeUserSlsProjectResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeUserSlsProjectResponseBody setProjectName(java.util.List<String> projectName) {
        this.projectName = projectName;
        return this;
    }
    public java.util.List<String> getProjectName() {
        return this.projectName;
    }

    public DescribeUserSlsProjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
