// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class GetUploadBlindWatermarkLinkResponseBody extends TeaModel {
    /**
     * <p>The signed Object Storage Service (OSS) URL used to upload the file.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://examplebucket.oss-cn-hangzhou.aliyuncs.com/watermark-demo.png?OSSAccessKeyId=LTAI****&Expires=1893456000&Signature=">https://examplebucket.oss-cn-hangzhou.aliyuncs.com/watermark-demo.png?OSSAccessKeyId=LTAI****&amp;Expires=1893456000&amp;Signature=</a>****</p>
     */
    @NameInMap("OssSignedUrl")
    public String ossSignedUrl;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>A87DBB05-653A-5E4B-B72B-5F4A1E07****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetUploadBlindWatermarkLinkResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetUploadBlindWatermarkLinkResponseBody self = new GetUploadBlindWatermarkLinkResponseBody();
        return TeaModel.build(map, self);
    }

    public GetUploadBlindWatermarkLinkResponseBody setOssSignedUrl(String ossSignedUrl) {
        this.ossSignedUrl = ossSignedUrl;
        return this;
    }
    public String getOssSignedUrl() {
        return this.ossSignedUrl;
    }

    public GetUploadBlindWatermarkLinkResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
