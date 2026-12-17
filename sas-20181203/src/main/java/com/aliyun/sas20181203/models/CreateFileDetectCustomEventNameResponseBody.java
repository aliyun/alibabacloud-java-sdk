// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateFileDetectCustomEventNameResponseBody extends TeaModel {
    /**
     * <p>The threat tag ID.</p>
     * 
     * <strong>example:</strong>
     * <p>51880</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>0C8487EF-50C2-54BB-8634-10F8C35D****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateFileDetectCustomEventNameResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateFileDetectCustomEventNameResponseBody self = new CreateFileDetectCustomEventNameResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateFileDetectCustomEventNameResponseBody setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public CreateFileDetectCustomEventNameResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
