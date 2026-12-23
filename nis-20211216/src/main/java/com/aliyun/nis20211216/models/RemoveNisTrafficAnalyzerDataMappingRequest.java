// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class RemoveNisTrafficAnalyzerDataMappingRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <strong>example:</strong>
     * <p>dm-1234567890abcdef****</p>
     */
    @NameInMap("MappingId")
    public String mappingId;

    public static RemoveNisTrafficAnalyzerDataMappingRequest build(java.util.Map<String, ?> map) throws Exception {
        RemoveNisTrafficAnalyzerDataMappingRequest self = new RemoveNisTrafficAnalyzerDataMappingRequest();
        return TeaModel.build(map, self);
    }

    public RemoveNisTrafficAnalyzerDataMappingRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public RemoveNisTrafficAnalyzerDataMappingRequest setMappingId(String mappingId) {
        this.mappingId = mappingId;
        return this;
    }
    public String getMappingId() {
        return this.mappingId;
    }

}
