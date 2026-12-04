// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoClusterSuggestionByProjectResponseBody extends TeaModel {
    /**
     * <p>The auto-clustering recommendations for the project.</p>
     */
    @NameInMap("data")
    public ListAutoClusterSuggestionByProjectResponseBodyData data;

    /**
     * <p>The error code returned if the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidArgument</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned if the request fails.</p>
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
     * <p>The ID of the request. You can use the ID to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListAutoClusterSuggestionByProjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAutoClusterSuggestionByProjectResponseBody self = new ListAutoClusterSuggestionByProjectResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAutoClusterSuggestionByProjectResponseBody setData(ListAutoClusterSuggestionByProjectResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListAutoClusterSuggestionByProjectResponseBodyData getData() {
        return this.data;
    }

    public ListAutoClusterSuggestionByProjectResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListAutoClusterSuggestionByProjectResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListAutoClusterSuggestionByProjectResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListAutoClusterSuggestionByProjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAutoClusterSuggestionByProjectResponseBodyDataAutoClusterList extends TeaModel {
        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field. The example is provided only to illustrate the data type.</p>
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
         * <p>The recommended clustering type. A value of hash indicates hash clustering.</p>
         * 
         * <strong>example:</strong>
         * <p>hash</p>
         */
        @NameInMap("clusterType")
        public String clusterType;

        /**
         * <p>The observation interval used to generate the recommendation. The returned value starts with the number of observation days.</p>
         * 
         * <strong>example:</strong>
         * <p>14 days in 20261001 - 20261014</p>
         */
        @NameInMap("date")
        public String date;

        /**
         * <p>The name of the MaxCompute project.</p>
         * 
         * <strong>example:</strong>
         * <p>analytics_prod</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>8.5</p>
         */
        @NameInMap("savedCu")
        @Deprecated
        public Double savedCu;

        /**
         * <p>The estimated net savings in shuffle data volume, in GB. This value is calculated by subtracting the increase on the write side from the savings on the read side.</p>
         * 
         * <strong>example:</strong>
         * <p>9.75</p>
         */
        @NameInMap("savedShuffle")
        public Double savedShuffle;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field. The example is provided only to illustrate the data type.</p>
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
         * <p>The recommendation score. The base score is 5. Points are deducted based on related jobs and observation data. A higher score indicates a higher priority for review.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("score")
        public Integer score;

        /**
         * <p>The list of sort column names in the cluster.</p>
         */
        @NameInMap("sortKey")
        public java.util.List<String> sortKey;

        /**
         * <p>The name of the MaxCompute table.</p>
         * 
         * <strong>example:</strong>
         * <p>order_detail</p>
         */
        @NameInMap("table")
        public String table;

        public static ListAutoClusterSuggestionByProjectResponseBodyDataAutoClusterList build(java.util.Map<String, ?> map) throws Exception {
            ListAutoClusterSuggestionByProjectResponseBodyDataAutoClusterList self = new ListAutoClusterSuggestionByProjectResponseBodyDataAutoClusterList();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public ListAutoClusterSuggestionByProjectResponseBodyDataAutoClusterList setBenefitJobCount(Integer benefitJobCount) {
            this.benefitJobCount = benefitJobCount;
            return this;
        }
        public Integer getBenefitJobCount() {
            return this.benefitJobCount;
        }

        public ListAutoClusterSuggestionByProjectResponseBodyDataAutoClusterList setBucketNum(Long bucketNum) {
            this.bucketNum = bucketNum;
            return this;
        }
        public Long getBucketNum() {
            return this.bucketNum;
        }

        public ListAutoClusterSuggestionByProjectResponseBodyDataAutoClusterList setClusterKey(java.util.List<String> clusterKey) {
            this.clusterKey = clusterKey;
            return this;
        }
        public java.util.List<String> getClusterKey() {
            return this.clusterKey;
        }

        public ListAutoClusterSuggestionByProjectResponseBodyDataAutoClusterList setClusterType(String clusterType) {
            this.clusterType = clusterType;
            return this;
        }
        public String getClusterType() {
            return this.clusterType;
        }

        public ListAutoClusterSuggestionByProjectResponseBodyDataAutoClusterList setDate(String date) {
            this.date = date;
            return this;
        }
        public String getDate() {
            return this.date;
        }

        public ListAutoClusterSuggestionByProjectResponseBodyDataAutoClusterList setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        @Deprecated
        public ListAutoClusterSuggestionByProjectResponseBodyDataAutoClusterList setSavedCu(Double savedCu) {
            this.savedCu = savedCu;
            return this;
        }
        public Double getSavedCu() {
            return this.savedCu;
        }

        public ListAutoClusterSuggestionByProjectResponseBodyDataAutoClusterList setSavedShuffle(Double savedShuffle) {
            this.savedShuffle = savedShuffle;
            return this;
        }
        public Double getSavedShuffle() {
            return this.savedShuffle;
        }

        @Deprecated
        public ListAutoClusterSuggestionByProjectResponseBodyDataAutoClusterList setSavedTime(Double savedTime) {
            this.savedTime = savedTime;
            return this;
        }
        public Double getSavedTime() {
            return this.savedTime;
        }

        public ListAutoClusterSuggestionByProjectResponseBodyDataAutoClusterList setSchema(String schema) {
            this.schema = schema;
            return this;
        }
        public String getSchema() {
            return this.schema;
        }

        public ListAutoClusterSuggestionByProjectResponseBodyDataAutoClusterList setScore(Integer score) {
            this.score = score;
            return this;
        }
        public Integer getScore() {
            return this.score;
        }

        public ListAutoClusterSuggestionByProjectResponseBodyDataAutoClusterList setSortKey(java.util.List<String> sortKey) {
            this.sortKey = sortKey;
            return this;
        }
        public java.util.List<String> getSortKey() {
            return this.sortKey;
        }

        public ListAutoClusterSuggestionByProjectResponseBodyDataAutoClusterList setTable(String table) {
            this.table = table;
            return this;
        }
        public String getTable() {
            return this.table;
        }

    }

    public static class ListAutoClusterSuggestionByProjectResponseBodyData extends TeaModel {
        /**
         * <p>The list of auto-clustering records on the current page.</p>
         */
        @NameInMap("autoClusterList")
        public java.util.List<ListAutoClusterSuggestionByProjectResponseBodyDataAutoClusterList> autoClusterList;

        /**
         * <p>The page number. Pages start from page 1. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("pageNumber")
        public Long pageNumber;

        /**
         * <p>The number of entries per page. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("pageSize")
        public Long pageSize;

        /**
         * <p>The total number of records that match the current query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>32</p>
         */
        @NameInMap("totalCount")
        public Long totalCount;

        public static ListAutoClusterSuggestionByProjectResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAutoClusterSuggestionByProjectResponseBodyData self = new ListAutoClusterSuggestionByProjectResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAutoClusterSuggestionByProjectResponseBodyData setAutoClusterList(java.util.List<ListAutoClusterSuggestionByProjectResponseBodyDataAutoClusterList> autoClusterList) {
            this.autoClusterList = autoClusterList;
            return this;
        }
        public java.util.List<ListAutoClusterSuggestionByProjectResponseBodyDataAutoClusterList> getAutoClusterList() {
            return this.autoClusterList;
        }

        public ListAutoClusterSuggestionByProjectResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListAutoClusterSuggestionByProjectResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListAutoClusterSuggestionByProjectResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
