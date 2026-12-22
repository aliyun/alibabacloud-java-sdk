// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.iacservice20210806.models;

import com.aliyun.tea.*;

public class GetModuleVersionCodeResponseBody extends TeaModel {
    /**
     * <p>The temporary download URL for the archive of the specified template version.</p>
     * 
     * <strong>example:</strong>
     * <p>http:xx</p>
     */
    @NameInMap("downloadUrl")
    public String downloadUrl;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>4759A6CA-4960-53FF-A1B5-AC45D3408994</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetModuleVersionCodeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetModuleVersionCodeResponseBody self = new GetModuleVersionCodeResponseBody();
        return TeaModel.build(map, self);
    }

    public GetModuleVersionCodeResponseBody setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
        return this;
    }
    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public GetModuleVersionCodeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
