// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class CreateDataSetRecordResponseBody extends TeaModel {
    /**
     * <p>The primary key value of the created record.</p>
     * 
     * <strong>example:</strong>
     * <p>tf-t0-3-record</p>
     */
    @NameInMap("Data")
    public String data;

    /**
     * <p>The unique identifier of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>B32A6AC4-9D33-4A2B-89D4-9116B51E7F50</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateDataSetRecordResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateDataSetRecordResponseBody self = new CreateDataSetRecordResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateDataSetRecordResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public CreateDataSetRecordResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
