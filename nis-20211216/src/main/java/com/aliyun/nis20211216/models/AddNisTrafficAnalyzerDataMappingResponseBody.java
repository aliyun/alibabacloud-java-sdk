// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class AddNisTrafficAnalyzerDataMappingResponseBody extends TeaModel {
    /**
     * <p>新建的数据源映射 ID。后续修改或移除映射时使用。</p>
     * 
     * <strong>example:</strong>
     * <p>dm-1234567890abcdef****</p>
     */
    @NameInMap("MappingId")
    public String mappingId;

    /**
     * <p>数据源映射的名称。</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-flowlog-main</p>
     */
    @NameInMap("MappingName")
    public String mappingName;

    /**
     * <p>本次请求的 ID，用于定位调用问题。</p>
     * 
     * <strong>example:</strong>
     * <p>11111111-2222-3333-4444-555555555555</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>该映射关联的流量分析器 ID。</p>
     * 
     * <strong>example:</strong>
     * <p>nta-e821ed6cdb504a4e****</p>
     */
    @NameInMap("TrafficAnalyzerId")
    public String trafficAnalyzerId;

    public static AddNisTrafficAnalyzerDataMappingResponseBody build(java.util.Map<String, ?> map) throws Exception {
        AddNisTrafficAnalyzerDataMappingResponseBody self = new AddNisTrafficAnalyzerDataMappingResponseBody();
        return TeaModel.build(map, self);
    }

    public AddNisTrafficAnalyzerDataMappingResponseBody setMappingId(String mappingId) {
        this.mappingId = mappingId;
        return this;
    }
    public String getMappingId() {
        return this.mappingId;
    }

    public AddNisTrafficAnalyzerDataMappingResponseBody setMappingName(String mappingName) {
        this.mappingName = mappingName;
        return this;
    }
    public String getMappingName() {
        return this.mappingName;
    }

    public AddNisTrafficAnalyzerDataMappingResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public AddNisTrafficAnalyzerDataMappingResponseBody setTrafficAnalyzerId(String trafficAnalyzerId) {
        this.trafficAnalyzerId = trafficAnalyzerId;
        return this;
    }
    public String getTrafficAnalyzerId() {
        return this.trafficAnalyzerId;
    }

}
