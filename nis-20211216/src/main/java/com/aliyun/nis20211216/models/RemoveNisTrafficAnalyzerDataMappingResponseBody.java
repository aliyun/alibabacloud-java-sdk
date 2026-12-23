// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class RemoveNisTrafficAnalyzerDataMappingResponseBody extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>11111111-2222-3333-4444-555555555555</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static RemoveNisTrafficAnalyzerDataMappingResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RemoveNisTrafficAnalyzerDataMappingResponseBody self = new RemoveNisTrafficAnalyzerDataMappingResponseBody();
        return TeaModel.build(map, self);
    }

    public RemoveNisTrafficAnalyzerDataMappingResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
