// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class ModifyNisTrafficAnalyzerDataMappingResponseBody extends TeaModel {
    /**
     * <p>The ID of the data source mapping involved in this operation.</p>
     * 
     * <strong>example:</strong>
     * <p>dm-1234567890abcdef****</p>
     */
    @NameInMap("MappingId")
    public String mappingId;

    /**
     * <p>The ID of the request. You can use the ID to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>11111111-2222-3333-4444-555555555555</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ModifyNisTrafficAnalyzerDataMappingResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ModifyNisTrafficAnalyzerDataMappingResponseBody self = new ModifyNisTrafficAnalyzerDataMappingResponseBody();
        return TeaModel.build(map, self);
    }

    public ModifyNisTrafficAnalyzerDataMappingResponseBody setMappingId(String mappingId) {
        this.mappingId = mappingId;
        return this;
    }
    public String getMappingId() {
        return this.mappingId;
    }

    public ModifyNisTrafficAnalyzerDataMappingResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
