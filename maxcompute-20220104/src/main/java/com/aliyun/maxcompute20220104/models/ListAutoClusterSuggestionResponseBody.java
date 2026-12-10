// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoClusterSuggestionResponseBody extends TeaModel {
    /**
     * <p>The automatic clustering suggestions for the tenant.</p>
     */
    @NameInMap("data")
    public ListAutoClusterSuggestionResponseBodyData data;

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
     * <p>The unique identifier of the API request. Provide this identifier when troubleshooting API call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListAutoClusterSuggestionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAutoClusterSuggestionResponseBody self = new ListAutoClusterSuggestionResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAutoClusterSuggestionResponseBody setData(ListAutoClusterSuggestionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListAutoClusterSuggestionResponseBodyData getData() {
        return this.data;
    }

    public ListAutoClusterSuggestionResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListAutoClusterSuggestionResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListAutoClusterSuggestionResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListAutoClusterSuggestionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAutoClusterSuggestionResponseBodyDataAutoClusterList extends TeaModel {
        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>24</p>
         */
        @NameInMap("benefitJobCount")
        @Deprecated
        public Integer benefitJobCount;

        /**
         * <p>The number of buckets for the cluster.</p>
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
         * <p>The observation interval used to generate the suggestion. The returned value starts with the number of observation days.</p>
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
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>8.5</p>
         */
        @NameInMap("savedCu")
        @Deprecated
        public Double savedCu;

        /**
         * <p>The estimated net shuffle data volume saved, in GB. This value is calculated by subtracting the increased data volume on the write side from the saved data volume on the read side.</p>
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
         * <p>The recommendation score. The baseline score is 5, and points are deducted based on related jobs and observation data. A higher score indicates that the suggestion should be reviewed with higher priority.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("score")
        public Integer score;

        /**
         * <p>The list of sort key column names within the cluster.</p>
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

        public static ListAutoClusterSuggestionResponseBodyDataAutoClusterList build(java.util.Map<String, ?> map) throws Exception {
            ListAutoClusterSuggestionResponseBodyDataAutoClusterList self = new ListAutoClusterSuggestionResponseBodyDataAutoClusterList();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public ListAutoClusterSuggestionResponseBodyDataAutoClusterList setBenefitJobCount(Integer benefitJobCount) {
            this.benefitJobCount = benefitJobCount;
            return this;
        }
        public Integer getBenefitJobCount() {
            return this.benefitJobCount;
        }

        public ListAutoClusterSuggestionResponseBodyDataAutoClusterList setBucketNum(Long bucketNum) {
            this.bucketNum = bucketNum;
            return this;
        }
        public Long getBucketNum() {
            return this.bucketNum;
        }

        public ListAutoClusterSuggestionResponseBodyDataAutoClusterList setClusterKey(java.util.List<String> clusterKey) {
            this.clusterKey = clusterKey;
            return this;
        }
        public java.util.List<String> getClusterKey() {
            return this.clusterKey;
        }

        public ListAutoClusterSuggestionResponseBodyDataAutoClusterList setClusterType(String clusterType) {
            this.clusterType = clusterType;
            return this;
        }
        public String getClusterType() {
            return this.clusterType;
        }

        public ListAutoClusterSuggestionResponseBodyDataAutoClusterList setDate(String date) {
            this.date = date;
            return this;
        }
        public String getDate() {
            return this.date;
        }

        public ListAutoClusterSuggestionResponseBodyDataAutoClusterList setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        @Deprecated
        public ListAutoClusterSuggestionResponseBodyDataAutoClusterList setSavedCu(Double savedCu) {
            this.savedCu = savedCu;
            return this;
        }
        public Double getSavedCu() {
            return this.savedCu;
        }

        public ListAutoClusterSuggestionResponseBodyDataAutoClusterList setSavedShuffle(Double savedShuffle) {
            this.savedShuffle = savedShuffle;
            return this;
        }
        public Double getSavedShuffle() {
            return this.savedShuffle;
        }

        @Deprecated
        public ListAutoClusterSuggestionResponseBodyDataAutoClusterList setSavedTime(Double savedTime) {
            this.savedTime = savedTime;
            return this;
        }
        public Double getSavedTime() {
            return this.savedTime;
        }

        public ListAutoClusterSuggestionResponseBodyDataAutoClusterList setSchema(String schema) {
            this.schema = schema;
            return this;
        }
        public String getSchema() {
            return this.schema;
        }

        public ListAutoClusterSuggestionResponseBodyDataAutoClusterList setScore(Integer score) {
            this.score = score;
            return this;
        }
        public Integer getScore() {
            return this.score;
        }

        public ListAutoClusterSuggestionResponseBodyDataAutoClusterList setSortKey(java.util.List<String> sortKey) {
            this.sortKey = sortKey;
            return this;
        }
        public java.util.List<String> getSortKey() {
            return this.sortKey;
        }

        public ListAutoClusterSuggestionResponseBodyDataAutoClusterList setTable(String table) {
            this.table = table;
            return this;
        }
        public String getTable() {
            return this.table;
        }

    }

    public static class ListAutoClusterSuggestionResponseBodyData extends TeaModel {
        /**
         * <p>The list of automatic clustering records on the current page.</p>
         */
        @NameInMap("autoClusterList")
        public java.util.List<ListAutoClusterSuggestionResponseBodyDataAutoClusterList> autoClusterList;

        /**
         * <p>The page number. Pages start from 1. Default value: 1.</p>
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

        public static ListAutoClusterSuggestionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAutoClusterSuggestionResponseBodyData self = new ListAutoClusterSuggestionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAutoClusterSuggestionResponseBodyData setAutoClusterList(java.util.List<ListAutoClusterSuggestionResponseBodyDataAutoClusterList> autoClusterList) {
            this.autoClusterList = autoClusterList;
            return this;
        }
        public java.util.List<ListAutoClusterSuggestionResponseBodyDataAutoClusterList> getAutoClusterList() {
            return this.autoClusterList;
        }

        public ListAutoClusterSuggestionResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListAutoClusterSuggestionResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListAutoClusterSuggestionResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
