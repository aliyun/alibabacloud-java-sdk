// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class CheckDcdSupportResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the specified region supports component disks.</p>
     */
    @NameInMap("Data")
    public Boolean data;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>A87DBB05-653A-5E4B-B72B-5F4A1E07****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CheckDcdSupportResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CheckDcdSupportResponseBody self = new CheckDcdSupportResponseBody();
        return TeaModel.build(map, self);
    }

    public CheckDcdSupportResponseBody setData(Boolean data) {
        this.data = data;
        return this;
    }
    public Boolean getData() {
        return this.data;
    }

    public CheckDcdSupportResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
