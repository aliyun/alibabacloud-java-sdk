// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class CreateUserOssPathResponseBody extends TeaModel {
    /**
     * <p>The Object Storage Service (OSS) path created for the user.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://example-bucket</p>
     */
    @NameInMap("OssPath")
    public String ossPath;

    /**
     * <p>The unique identifier of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>A87DBB05-653A-5E4B-B72B-5F4A1E07****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateUserOssPathResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateUserOssPathResponseBody self = new CreateUserOssPathResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateUserOssPathResponseBody setOssPath(String ossPath) {
        this.ossPath = ossPath;
        return this;
    }
    public String getOssPath() {
        return this.ossPath;
    }

    public CreateUserOssPathResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
