// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class ModifyNisTrafficAnalyzerDataMappingRequest extends TeaModel {
    /**
     * <p>The ID of the data source mapping to be modified. You can obtain the ID by calling ListNisTrafficAnalyzerDataMappings.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dm-1234567890abcdef****</p>
     */
    @NameInMap("MappingId")
    public String mappingId;

    /**
     * <p>The new name of the mapping. If this parameter is omitted, is an empty string, or contains only whitespace characters, the original name remains unchanged. You cannot use these values to clear the name.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-flowlog-production</p>
     */
    @NameInMap("MappingName")
    public String mappingName;

    public static ModifyNisTrafficAnalyzerDataMappingRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyNisTrafficAnalyzerDataMappingRequest self = new ModifyNisTrafficAnalyzerDataMappingRequest();
        return TeaModel.build(map, self);
    }

    public ModifyNisTrafficAnalyzerDataMappingRequest setMappingId(String mappingId) {
        this.mappingId = mappingId;
        return this;
    }
    public String getMappingId() {
        return this.mappingId;
    }

    public ModifyNisTrafficAnalyzerDataMappingRequest setMappingName(String mappingName) {
        this.mappingName = mappingName;
        return this;
    }
    public String getMappingName() {
        return this.mappingName;
    }

}
