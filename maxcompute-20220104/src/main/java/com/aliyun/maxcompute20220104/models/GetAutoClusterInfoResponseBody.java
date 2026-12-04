// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoClusterInfoResponseBody extends TeaModel {
    /**
     * <p>The result of querying the actual benefits of automatic clustering for the table.</p>
     */
    @NameInMap("data")
    public GetAutoClusterInfoResponseBodyData data;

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

    public static GetAutoClusterInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAutoClusterInfoResponseBody self = new GetAutoClusterInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAutoClusterInfoResponseBody setData(GetAutoClusterInfoResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetAutoClusterInfoResponseBodyData getData() {
        return this.data;
    }

    public GetAutoClusterInfoResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetAutoClusterInfoResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetAutoClusterInfoResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetAutoClusterInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAutoClusterInfoResponseBodyData extends TeaModel {
        /**
         * <p>The number of jobs that benefited from automatic clustering in the benefit statistics.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("benefitJobCount")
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
         * 
         * <strong>example:</strong>
         * <p>[&quot;customer_id&quot;]</p>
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
         * <p>The date when the clustering configuration of the table was last adjusted, in the yyyyMMdd format.</p>
         * 
         * <strong>example:</strong>
         * <p>20251123</p>
         */
        @NameInMap("date")
        public String date;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>2.5</p>
         */
        @NameInMap("increasedWriteCu")
        @Deprecated
        public Double increasedWriteCu;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>4.5</p>
         */
        @NameInMap("increasedWriteShuffle")
        @Deprecated
        public Double increasedWriteShuffle;

        /**
         * <p>The name of the partition column.</p>
         * 
         * <strong>example:</strong>
         * <p>ds</p>
         */
        @NameInMap("partition")
        public String partition;

        /**
         * <p>The name of the MaxCompute project.</p>
         * 
         * <strong>example:</strong>
         * <p>analytics_prod</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it.</p>
         */
        @NameInMap("readInstanceList")
        @Deprecated
        public java.util.List<String> readInstanceList;

        /**
         * <p>The amount of computing resources saved by automatic clustering, in CU hours.</p>
         * 
         * <strong>example:</strong>
         * <p>12.5</p>
         */
        @NameInMap("savedCu")
        public Double savedCu;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>12.5</p>
         */
        @NameInMap("savedReadCu")
        @Deprecated
        public Double savedReadCu;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>35.5</p>
         */
        @NameInMap("savedReadShuffle")
        @Deprecated
        public Double savedReadShuffle;

        /**
         * <p>The volume of shuffle data saved by automatic clustering, in GB.</p>
         * 
         * <strong>example:</strong>
         * <p>9.75</p>
         */
        @NameInMap("savedShuffle")
        public Double savedShuffle;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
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
         * <p>The list of sort key column names within the cluster.</p>
         */
        @NameInMap("sortKey")
        public java.util.List<String> sortKey;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>64</p>
         */
        @NameInMap("suggestBucketNum")
        @Deprecated
        public Long suggestBucketNum;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it.</p>
         */
        @NameInMap("suggestClusterKey")
        @Deprecated
        public java.util.List<String> suggestClusterKey;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>hash</p>
         */
        @NameInMap("suggestClusterType")
        @Deprecated
        public String suggestClusterType;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it.</p>
         */
        @NameInMap("suggestSortKey")
        @Deprecated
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
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it.</p>
         */
        @NameInMap("writeInstanceList")
        @Deprecated
        public java.util.List<String> writeInstanceList;

        public static GetAutoClusterInfoResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetAutoClusterInfoResponseBodyData self = new GetAutoClusterInfoResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetAutoClusterInfoResponseBodyData setBenefitJobCount(Integer benefitJobCount) {
            this.benefitJobCount = benefitJobCount;
            return this;
        }
        public Integer getBenefitJobCount() {
            return this.benefitJobCount;
        }

        public GetAutoClusterInfoResponseBodyData setBucketNum(Long bucketNum) {
            this.bucketNum = bucketNum;
            return this;
        }
        public Long getBucketNum() {
            return this.bucketNum;
        }

        public GetAutoClusterInfoResponseBodyData setClusterKey(java.util.List<String> clusterKey) {
            this.clusterKey = clusterKey;
            return this;
        }
        public java.util.List<String> getClusterKey() {
            return this.clusterKey;
        }

        public GetAutoClusterInfoResponseBodyData setClusterType(String clusterType) {
            this.clusterType = clusterType;
            return this;
        }
        public String getClusterType() {
            return this.clusterType;
        }

        public GetAutoClusterInfoResponseBodyData setDate(String date) {
            this.date = date;
            return this;
        }
        public String getDate() {
            return this.date;
        }

        @Deprecated
        public GetAutoClusterInfoResponseBodyData setIncreasedWriteCu(Double increasedWriteCu) {
            this.increasedWriteCu = increasedWriteCu;
            return this;
        }
        public Double getIncreasedWriteCu() {
            return this.increasedWriteCu;
        }

        @Deprecated
        public GetAutoClusterInfoResponseBodyData setIncreasedWriteShuffle(Double increasedWriteShuffle) {
            this.increasedWriteShuffle = increasedWriteShuffle;
            return this;
        }
        public Double getIncreasedWriteShuffle() {
            return this.increasedWriteShuffle;
        }

        public GetAutoClusterInfoResponseBodyData setPartition(String partition) {
            this.partition = partition;
            return this;
        }
        public String getPartition() {
            return this.partition;
        }

        public GetAutoClusterInfoResponseBodyData setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        @Deprecated
        public GetAutoClusterInfoResponseBodyData setReadInstanceList(java.util.List<String> readInstanceList) {
            this.readInstanceList = readInstanceList;
            return this;
        }
        public java.util.List<String> getReadInstanceList() {
            return this.readInstanceList;
        }

        public GetAutoClusterInfoResponseBodyData setSavedCu(Double savedCu) {
            this.savedCu = savedCu;
            return this;
        }
        public Double getSavedCu() {
            return this.savedCu;
        }

        @Deprecated
        public GetAutoClusterInfoResponseBodyData setSavedReadCu(Double savedReadCu) {
            this.savedReadCu = savedReadCu;
            return this;
        }
        public Double getSavedReadCu() {
            return this.savedReadCu;
        }

        @Deprecated
        public GetAutoClusterInfoResponseBodyData setSavedReadShuffle(Double savedReadShuffle) {
            this.savedReadShuffle = savedReadShuffle;
            return this;
        }
        public Double getSavedReadShuffle() {
            return this.savedReadShuffle;
        }

        public GetAutoClusterInfoResponseBodyData setSavedShuffle(Double savedShuffle) {
            this.savedShuffle = savedShuffle;
            return this;
        }
        public Double getSavedShuffle() {
            return this.savedShuffle;
        }

        @Deprecated
        public GetAutoClusterInfoResponseBodyData setSavedTime(Double savedTime) {
            this.savedTime = savedTime;
            return this;
        }
        public Double getSavedTime() {
            return this.savedTime;
        }

        public GetAutoClusterInfoResponseBodyData setSchema(String schema) {
            this.schema = schema;
            return this;
        }
        public String getSchema() {
            return this.schema;
        }

        public GetAutoClusterInfoResponseBodyData setSortKey(java.util.List<String> sortKey) {
            this.sortKey = sortKey;
            return this;
        }
        public java.util.List<String> getSortKey() {
            return this.sortKey;
        }

        @Deprecated
        public GetAutoClusterInfoResponseBodyData setSuggestBucketNum(Long suggestBucketNum) {
            this.suggestBucketNum = suggestBucketNum;
            return this;
        }
        public Long getSuggestBucketNum() {
            return this.suggestBucketNum;
        }

        @Deprecated
        public GetAutoClusterInfoResponseBodyData setSuggestClusterKey(java.util.List<String> suggestClusterKey) {
            this.suggestClusterKey = suggestClusterKey;
            return this;
        }
        public java.util.List<String> getSuggestClusterKey() {
            return this.suggestClusterKey;
        }

        @Deprecated
        public GetAutoClusterInfoResponseBodyData setSuggestClusterType(String suggestClusterType) {
            this.suggestClusterType = suggestClusterType;
            return this;
        }
        public String getSuggestClusterType() {
            return this.suggestClusterType;
        }

        @Deprecated
        public GetAutoClusterInfoResponseBodyData setSuggestSortKey(java.util.List<String> suggestSortKey) {
            this.suggestSortKey = suggestSortKey;
            return this;
        }
        public java.util.List<String> getSuggestSortKey() {
            return this.suggestSortKey;
        }

        public GetAutoClusterInfoResponseBodyData setTable(String table) {
            this.table = table;
            return this;
        }
        public String getTable() {
            return this.table;
        }

        @Deprecated
        public GetAutoClusterInfoResponseBodyData setWriteInstanceList(java.util.List<String> writeInstanceList) {
            this.writeInstanceList = writeInstanceList;
            return this;
        }
        public java.util.List<String> getWriteInstanceList() {
            return this.writeInstanceList;
        }

    }

}
