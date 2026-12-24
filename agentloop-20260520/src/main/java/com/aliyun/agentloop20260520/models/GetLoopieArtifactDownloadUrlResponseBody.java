// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class GetLoopieArtifactDownloadUrlResponseBody extends TeaModel {
    /**
     * <p>The expiration time of the download URL. The value is a UNIX timestamp in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1796115900</p>
     */
    @NameInMap("expire")
    public Long expire;

    /**
     * <p>The unique identifier of the request, which is used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>7B6B5D4C-3F28-4AE2-9BCF-98B4A7A3C211</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The signed temporary download URL. Use the URL within its validity period and keep it secure to prevent leakage.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example-bucket.oss-cn-beijing.aliyuncs.com/threads/thread-abc123/report.md?Expires=1796115900&Signature=">https://example-bucket.oss-cn-beijing.aliyuncs.com/threads/thread-abc123/report.md?Expires=1796115900&amp;Signature=</a>****</p>
     */
    @NameInMap("url")
    public String url;

    public static GetLoopieArtifactDownloadUrlResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetLoopieArtifactDownloadUrlResponseBody self = new GetLoopieArtifactDownloadUrlResponseBody();
        return TeaModel.build(map, self);
    }

    public GetLoopieArtifactDownloadUrlResponseBody setExpire(Long expire) {
        this.expire = expire;
        return this;
    }
    public Long getExpire() {
        return this.expire;
    }

    public GetLoopieArtifactDownloadUrlResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetLoopieArtifactDownloadUrlResponseBody setUrl(String url) {
        this.url = url;
        return this;
    }
    public String getUrl() {
        return this.url;
    }

}
