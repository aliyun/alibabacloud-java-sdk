// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class ListNisTrafficAnalyzerDataMappingsResponseBody extends TeaModel {
    @NameInMap("Mappings")
    public java.util.List<ListNisTrafficAnalyzerDataMappingsResponseBodyMappings> mappings;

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
     * <p>11111111-2222-3333-4444-555555555555</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListNisTrafficAnalyzerDataMappingsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListNisTrafficAnalyzerDataMappingsResponseBody self = new ListNisTrafficAnalyzerDataMappingsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListNisTrafficAnalyzerDataMappingsResponseBody setMappings(java.util.List<ListNisTrafficAnalyzerDataMappingsResponseBodyMappings> mappings) {
        this.mappings = mappings;
        return this;
    }
    public java.util.List<ListNisTrafficAnalyzerDataMappingsResponseBodyMappings> getMappings() {
        return this.mappings;
    }

    public ListNisTrafficAnalyzerDataMappingsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListNisTrafficAnalyzerDataMappingsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListNisTrafficAnalyzerDataMappingsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListNisTrafficAnalyzerDataMappingsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListNisTrafficAnalyzerDataMappingsResponseBodyMappings extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>2026-11-02 15:56:53</p>
         */
        @NameInMap("CreationTime")
        public String creationTime;

        /**
         * <strong>example:</strong>
         * <p>fl-bp1example****</p>
         */
        @NameInMap("DataSourceId")
        public String dataSourceId;

        /**
         * <strong>example:</strong>
         * <p>190681413861****</p>
         */
        @NameInMap("DataSourceOwnerId")
        public String dataSourceOwnerId;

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

        public static ListNisTrafficAnalyzerDataMappingsResponseBodyMappings build(java.util.Map<String, ?> map) throws Exception {
            ListNisTrafficAnalyzerDataMappingsResponseBodyMappings self = new ListNisTrafficAnalyzerDataMappingsResponseBodyMappings();
            return TeaModel.build(map, self);
        }

        public ListNisTrafficAnalyzerDataMappingsResponseBodyMappings setCreationTime(String creationTime) {
            this.creationTime = creationTime;
            return this;
        }
        public String getCreationTime() {
            return this.creationTime;
        }

        public ListNisTrafficAnalyzerDataMappingsResponseBodyMappings setDataSourceId(String dataSourceId) {
            this.dataSourceId = dataSourceId;
            return this;
        }
        public String getDataSourceId() {
            return this.dataSourceId;
        }

        public ListNisTrafficAnalyzerDataMappingsResponseBodyMappings setDataSourceOwnerId(String dataSourceOwnerId) {
            this.dataSourceOwnerId = dataSourceOwnerId;
            return this;
        }
        public String getDataSourceOwnerId() {
            return this.dataSourceOwnerId;
        }

        public ListNisTrafficAnalyzerDataMappingsResponseBodyMappings setDataSourceRegionId(String dataSourceRegionId) {
            this.dataSourceRegionId = dataSourceRegionId;
            return this;
        }
        public String getDataSourceRegionId() {
            return this.dataSourceRegionId;
        }

        public ListNisTrafficAnalyzerDataMappingsResponseBodyMappings setDataSourceType(String dataSourceType) {
            this.dataSourceType = dataSourceType;
            return this;
        }
        public String getDataSourceType() {
            return this.dataSourceType;
        }

        public ListNisTrafficAnalyzerDataMappingsResponseBodyMappings setMappingId(String mappingId) {
            this.mappingId = mappingId;
            return this;
        }
        public String getMappingId() {
            return this.mappingId;
        }

        public ListNisTrafficAnalyzerDataMappingsResponseBodyMappings setMappingName(String mappingName) {
            this.mappingName = mappingName;
            return this;
        }
        public String getMappingName() {
            return this.mappingName;
        }

        public ListNisTrafficAnalyzerDataMappingsResponseBodyMappings setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListNisTrafficAnalyzerDataMappingsResponseBodyMappings setTrafficAnalyzerId(String trafficAnalyzerId) {
            this.trafficAnalyzerId = trafficAnalyzerId;
            return this;
        }
        public String getTrafficAnalyzerId() {
            return this.trafficAnalyzerId;
        }

    }

}
