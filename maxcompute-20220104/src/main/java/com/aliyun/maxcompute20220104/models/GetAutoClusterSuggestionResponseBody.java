// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoClusterSuggestionResponseBody extends TeaModel {
    /**
     * <p>The result of querying automatic clustering recommendations for the table.</p>
     */
    @NameInMap("data")
    public GetAutoClusterSuggestionResponseBodyData data;

    /**
     * <p>The error code returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidArgument</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>The specified parameter is invalid.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier of the API request. You can provide this identifier when troubleshooting call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetAutoClusterSuggestionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAutoClusterSuggestionResponseBody self = new GetAutoClusterSuggestionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAutoClusterSuggestionResponseBody setData(GetAutoClusterSuggestionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetAutoClusterSuggestionResponseBodyData getData() {
        return this.data;
    }

    public GetAutoClusterSuggestionResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetAutoClusterSuggestionResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetAutoClusterSuggestionResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetAutoClusterSuggestionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAutoClusterSuggestionResponseBodyData extends TeaModel {
        /**
         * <p>The table modification SQL statement used to apply the recommendation.</p>
         * 
         * <strong>example:</strong>
         * <p>ALTER TABLE order_detail CLUSTERED BY (customer_id) SORTED BY (customer_id) INTO 32 BUCKETS;</p>
         */
        @NameInMap("alterTableSql")
        public String alterTableSql;

        /**
         * <p>Specifies whether the current table configuration is consistent with the recommendation. The clustering type, number of buckets, cluster key, and sort key are compared.</p>
         */
        @NameInMap("applied")
        public Boolean applied;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is only used to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>24</p>
         */
        @NameInMap("benefitJobCount")
        @Deprecated
        public Integer benefitJobCount;

        /**
         * <p>The number of buckets in the cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>32</p>
         */
        @NameInMap("bucketNum")
        public Long bucketNum;

        /**
         * <p>The list of cluster key column names.</p>
         */
        @NameInMap("clusterKey")
        public java.util.List<String> clusterKey;

        /**
         * <p>The clustering type. For example, hash indicates hash clustering.</p>
         * 
         * <strong>example:</strong>
         * <p>hash</p>
         */
        @NameInMap("clusterType")
        public String clusterType;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is only used to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>2.5</p>
         */
        @NameInMap("increasedWriteCu")
        @Deprecated
        public Double increasedWriteCu;

        /**
         * <p>The estimated amount of write shuffle data increased after the recommendation is applied, in GB.</p>
         * 
         * <strong>example:</strong>
         * <p>0.75</p>
         */
        @NameInMap("increasedWriteShuffle")
        public Double increasedWriteShuffle;

        /**
         * <p>The names of the partition columns of the table. Multiple column names are separated by commas.</p>
         * 
         * <strong>example:</strong>
         * <p>ds,region</p>
         */
        @NameInMap("partition")
        public String partition;

        /**
         * <p>The list of table partitions involved in the recommendation analysis.</p>
         */
        @NameInMap("partitionScanList")
        public java.util.List<String> partitionScanList;

        /**
         * <p>The name of the MaxCompute project.</p>
         * 
         * <strong>example:</strong>
         * <p>analytics_prod</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The list of read job instance IDs associated with the evaluation of this recommendation.</p>
         */
        @NameInMap("readInstanceList")
        public java.util.List<String> readInstanceList;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is only used to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>8.5</p>
         */
        @NameInMap("savedCu")
        @Deprecated
        public Double savedCu;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is only used to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>12.5</p>
         */
        @NameInMap("savedReadCu")
        @Deprecated
        public Double savedReadCu;

        /**
         * <p>The estimated amount of read shuffle data saved after the recommendation is applied, in GB.</p>
         * 
         * <strong>example:</strong>
         * <p>10.5</p>
         */
        @NameInMap("savedReadShuffle")
        public Double savedReadShuffle;

        /**
         * <p>The estimated net amount of shuffle data saved, in GB. This is calculated by subtracting the increased write shuffle data from the saved read shuffle data.</p>
         * 
         * <strong>example:</strong>
         * <p>9.75</p>
         */
        @NameInMap("savedShuffle")
        public Double savedShuffle;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is only used to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>15.5</p>
         */
        @NameInMap("savedTime")
        @Deprecated
        public Double savedTime;

        /**
         * <p>The name of the schema to which the table belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>sales</p>
         */
        @NameInMap("schema")
        public String schema;

        /**
         * <p>The list of sort column names within the cluster.</p>
         */
        @NameInMap("sortKey")
        public java.util.List<String> sortKey;

        /**
         * <p>The recommended number of buckets in the cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>32</p>
         */
        @NameInMap("suggestBucketNum")
        public Long suggestBucketNum;

        /**
         * <p>The list of recommended cluster key column names.</p>
         */
        @NameInMap("suggestClusterKey")
        public java.util.List<String> suggestClusterKey;

        /**
         * <p>The recommended clustering type. hash indicates hash clustering.</p>
         * 
         * <strong>example:</strong>
         * <p>hash</p>
         */
        @NameInMap("suggestClusterType")
        public String suggestClusterType;

        /**
         * <p>The list of recommended sort column names within the cluster.</p>
         */
        @NameInMap("suggestSortKey")
        public java.util.List<String> suggestSortKey;

        /**
         * <p>The name of the MaxCompute table.</p>
         * 
         * <strong>example:</strong>
         * <p>order_detail</p>
         */
        @NameInMap("table")
        public String table;

        /**
         * <p>The list of write job instance IDs associated with the evaluation of this recommendation.</p>
         */
        @NameInMap("writeInstanceList")
        public java.util.List<String> writeInstanceList;

        public static GetAutoClusterSuggestionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetAutoClusterSuggestionResponseBodyData self = new GetAutoClusterSuggestionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetAutoClusterSuggestionResponseBodyData setAlterTableSql(String alterTableSql) {
            this.alterTableSql = alterTableSql;
            return this;
        }
        public String getAlterTableSql() {
            return this.alterTableSql;
        }

        public GetAutoClusterSuggestionResponseBodyData setApplied(Boolean applied) {
            this.applied = applied;
            return this;
        }
        public Boolean getApplied() {
            return this.applied;
        }

        @Deprecated
        public GetAutoClusterSuggestionResponseBodyData setBenefitJobCount(Integer benefitJobCount) {
            this.benefitJobCount = benefitJobCount;
            return this;
        }
        public Integer getBenefitJobCount() {
            return this.benefitJobCount;
        }

        public GetAutoClusterSuggestionResponseBodyData setBucketNum(Long bucketNum) {
            this.bucketNum = bucketNum;
            return this;
        }
        public Long getBucketNum() {
            return this.bucketNum;
        }

        public GetAutoClusterSuggestionResponseBodyData setClusterKey(java.util.List<String> clusterKey) {
            this.clusterKey = clusterKey;
            return this;
        }
        public java.util.List<String> getClusterKey() {
            return this.clusterKey;
        }

        public GetAutoClusterSuggestionResponseBodyData setClusterType(String clusterType) {
            this.clusterType = clusterType;
            return this;
        }
        public String getClusterType() {
            return this.clusterType;
        }

        @Deprecated
        public GetAutoClusterSuggestionResponseBodyData setIncreasedWriteCu(Double increasedWriteCu) {
            this.increasedWriteCu = increasedWriteCu;
            return this;
        }
        public Double getIncreasedWriteCu() {
            return this.increasedWriteCu;
        }

        public GetAutoClusterSuggestionResponseBodyData setIncreasedWriteShuffle(Double increasedWriteShuffle) {
            this.increasedWriteShuffle = increasedWriteShuffle;
            return this;
        }
        public Double getIncreasedWriteShuffle() {
            return this.increasedWriteShuffle;
        }

        public GetAutoClusterSuggestionResponseBodyData setPartition(String partition) {
            this.partition = partition;
            return this;
        }
        public String getPartition() {
            return this.partition;
        }

        public GetAutoClusterSuggestionResponseBodyData setPartitionScanList(java.util.List<String> partitionScanList) {
            this.partitionScanList = partitionScanList;
            return this;
        }
        public java.util.List<String> getPartitionScanList() {
            return this.partitionScanList;
        }

        public GetAutoClusterSuggestionResponseBodyData setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public GetAutoClusterSuggestionResponseBodyData setReadInstanceList(java.util.List<String> readInstanceList) {
            this.readInstanceList = readInstanceList;
            return this;
        }
        public java.util.List<String> getReadInstanceList() {
            return this.readInstanceList;
        }

        @Deprecated
        public GetAutoClusterSuggestionResponseBodyData setSavedCu(Double savedCu) {
            this.savedCu = savedCu;
            return this;
        }
        public Double getSavedCu() {
            return this.savedCu;
        }

        @Deprecated
        public GetAutoClusterSuggestionResponseBodyData setSavedReadCu(Double savedReadCu) {
            this.savedReadCu = savedReadCu;
            return this;
        }
        public Double getSavedReadCu() {
            return this.savedReadCu;
        }

        public GetAutoClusterSuggestionResponseBodyData setSavedReadShuffle(Double savedReadShuffle) {
            this.savedReadShuffle = savedReadShuffle;
            return this;
        }
        public Double getSavedReadShuffle() {
            return this.savedReadShuffle;
        }

        public GetAutoClusterSuggestionResponseBodyData setSavedShuffle(Double savedShuffle) {
            this.savedShuffle = savedShuffle;
            return this;
        }
        public Double getSavedShuffle() {
            return this.savedShuffle;
        }

        @Deprecated
        public GetAutoClusterSuggestionResponseBodyData setSavedTime(Double savedTime) {
            this.savedTime = savedTime;
            return this;
        }
        public Double getSavedTime() {
            return this.savedTime;
        }

        public GetAutoClusterSuggestionResponseBodyData setSchema(String schema) {
            this.schema = schema;
            return this;
        }
        public String getSchema() {
            return this.schema;
        }

        public GetAutoClusterSuggestionResponseBodyData setSortKey(java.util.List<String> sortKey) {
            this.sortKey = sortKey;
            return this;
        }
        public java.util.List<String> getSortKey() {
            return this.sortKey;
        }

        public GetAutoClusterSuggestionResponseBodyData setSuggestBucketNum(Long suggestBucketNum) {
            this.suggestBucketNum = suggestBucketNum;
            return this;
        }
        public Long getSuggestBucketNum() {
            return this.suggestBucketNum;
        }

        public GetAutoClusterSuggestionResponseBodyData setSuggestClusterKey(java.util.List<String> suggestClusterKey) {
            this.suggestClusterKey = suggestClusterKey;
            return this;
        }
        public java.util.List<String> getSuggestClusterKey() {
            return this.suggestClusterKey;
        }

        public GetAutoClusterSuggestionResponseBodyData setSuggestClusterType(String suggestClusterType) {
            this.suggestClusterType = suggestClusterType;
            return this;
        }
        public String getSuggestClusterType() {
            return this.suggestClusterType;
        }

        public GetAutoClusterSuggestionResponseBodyData setSuggestSortKey(java.util.List<String> suggestSortKey) {
            this.suggestSortKey = suggestSortKey;
            return this;
        }
        public java.util.List<String> getSuggestSortKey() {
            return this.suggestSortKey;
        }

        public GetAutoClusterSuggestionResponseBodyData setTable(String table) {
            this.table = table;
            return this;
        }
        public String getTable() {
            return this.table;
        }

        public GetAutoClusterSuggestionResponseBodyData setWriteInstanceList(java.util.List<String> writeInstanceList) {
            this.writeInstanceList = writeInstanceList;
            return this;
        }
        public java.util.List<String> getWriteInstanceList() {
            return this.writeInstanceList;
        }

    }

}
