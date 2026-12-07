// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class DescribeUserOssPathResponseBody extends TeaModel {
    /**
     * <p>The OSS path associated with the current user by Elastic Desktop Service.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://example-bucket</p>
     */
    @NameInMap("OssPath")
    public String ossPath;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>A87DBB05-653A-5E4B-B72B-5F4A1E07****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeUserOssPathResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeUserOssPathResponseBody self = new DescribeUserOssPathResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeUserOssPathResponseBody setOssPath(String ossPath) {
        this.ossPath = ossPath;
        return this;
    }
    public String getOssPath() {
        return this.ossPath;
    }

    public DescribeUserOssPathResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
