// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vod20170321.models;

import com.aliyun.tea.*;

public class GenerateDownloadSecretKeyResponseBody extends TeaModel {
    /**
     * <p>The generated secure download key.</p>
     * 
     * <strong>example:</strong>
     * <p>3f8a1c9d7b2e4a6f05c8d91b7e3a2f60</p>
     */
    @NameInMap("AppEncryptKey")
    public String appEncryptKey;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>E99B9BAD-7F9D-552B-A689-B72E92EA040E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GenerateDownloadSecretKeyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GenerateDownloadSecretKeyResponseBody self = new GenerateDownloadSecretKeyResponseBody();
        return TeaModel.build(map, self);
    }

    public GenerateDownloadSecretKeyResponseBody setAppEncryptKey(String appEncryptKey) {
        this.appEncryptKey = appEncryptKey;
        return this;
    }
    public String getAppEncryptKey() {
        return this.appEncryptKey;
    }

    public GenerateDownloadSecretKeyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
