// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class GetPreSignedUrlForObjectResult extends TeaModel {
    /**
     * <p>The JAR storage path.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://bucket/udfCollection.jar</p>
     */
    @NameInMap("jarUrl")
    public String jarUrl;

    /**
     * <p>The presigned URL.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com/example.jar?OSSAccessKeyId=LTAI5tDemo****Key1234&Expires=1794225600&Signature=demo****signature">https://example-bucket.oss-cn-hangzhou.aliyuncs.com/example.jar?OSSAccessKeyId=LTAI5tDemo****Key1234&amp;Expires=1794225600&amp;Signature=demo****signature</a></p>
     */
    @NameInMap("preSignedUrl")
    public String preSignedUrl;

    public static GetPreSignedUrlForObjectResult build(java.util.Map<String, ?> map) throws Exception {
        GetPreSignedUrlForObjectResult self = new GetPreSignedUrlForObjectResult();
        return TeaModel.build(map, self);
    }

    public GetPreSignedUrlForObjectResult setJarUrl(String jarUrl) {
        this.jarUrl = jarUrl;
        return this;
    }
    public String getJarUrl() {
        return this.jarUrl;
    }

    public GetPreSignedUrlForObjectResult setPreSignedUrl(String preSignedUrl) {
        this.preSignedUrl = preSignedUrl;
        return this;
    }
    public String getPreSignedUrl() {
        return this.preSignedUrl;
    }

}
