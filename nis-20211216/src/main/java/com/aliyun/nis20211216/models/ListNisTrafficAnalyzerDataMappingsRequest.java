// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class ListNisTrafficAnalyzerDataMappingsRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>fl-bp1example****</p>
     */
    @NameInMap("DataSourceId")
    public String dataSourceId;

    /**
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("DataSourceRegionId")
    public String dataSourceRegionId;

    /**
     * <strong>example:</strong>
     * <p>VpcFlowlog</p>
     */
    @NameInMap("DataSourceType")
    public String dataSourceType;

    /**
     * <strong>example:</strong>
     * <p>dm-1234567890abcdef****</p>
     */
    @NameInMap("MappingId")
    public String mappingId;

    /**
     * <strong>example:</strong>
     * <p>vpc-flowlog-main</p>
     */
    @NameInMap("MappingName")
    public String mappingName;

    /**
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <strong>example:</strong>
     * <p>2A07PfBPlzmmNi/75Qca****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <strong>example:</strong>
     * <p>Added</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <strong>example:</strong>
     * <p>nta-e821ed6cdb504a4e****</p>
     */
    @NameInMap("TrafficAnalyzerId")
    public String trafficAnalyzerId;

    public static ListNisTrafficAnalyzerDataMappingsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListNisTrafficAnalyzerDataMappingsRequest self = new ListNisTrafficAnalyzerDataMappingsRequest();
        return TeaModel.build(map, self);
    }

    public ListNisTrafficAnalyzerDataMappingsRequest setDataSourceId(String dataSourceId) {
        this.dataSourceId = dataSourceId;
        return this;
    }
    public String getDataSourceId() {
        return this.dataSourceId;
    }

    public ListNisTrafficAnalyzerDataMappingsRequest setDataSourceRegionId(String dataSourceRegionId) {
        this.dataSourceRegionId = dataSourceRegionId;
        return this;
    }
    public String getDataSourceRegionId() {
        return this.dataSourceRegionId;
    }

    public ListNisTrafficAnalyzerDataMappingsRequest setDataSourceType(String dataSourceType) {
        this.dataSourceType = dataSourceType;
        return this;
    }
    public String getDataSourceType() {
        return this.dataSourceType;
    }

    public ListNisTrafficAnalyzerDataMappingsRequest setMappingId(String mappingId) {
        this.mappingId = mappingId;
        return this;
    }
    public String getMappingId() {
        return this.mappingId;
    }

    public ListNisTrafficAnalyzerDataMappingsRequest setMappingName(String mappingName) {
        this.mappingName = mappingName;
        return this;
    }
    public String getMappingName() {
        return this.mappingName;
    }

    public ListNisTrafficAnalyzerDataMappingsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListNisTrafficAnalyzerDataMappingsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListNisTrafficAnalyzerDataMappingsRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListNisTrafficAnalyzerDataMappingsRequest setTrafficAnalyzerId(String trafficAnalyzerId) {
        this.trafficAnalyzerId = trafficAnalyzerId;
        return this;
    }
    public String getTrafficAnalyzerId() {
        return this.trafficAnalyzerId;
    }

}
