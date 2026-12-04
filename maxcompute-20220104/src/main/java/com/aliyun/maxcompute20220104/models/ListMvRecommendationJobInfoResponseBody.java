// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListMvRecommendationJobInfoResponseBody extends TeaModel {
    /**
     * <p>The jobs that may benefit from the recommendation and the pagination information.</p>
     */
    @NameInMap("data")
    public ListMvRecommendationJobInfoResponseBodyData data;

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
     * <p>The unique ID of the API request. You can use this ID to troubleshoot API call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListMvRecommendationJobInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListMvRecommendationJobInfoResponseBody self = new ListMvRecommendationJobInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public ListMvRecommendationJobInfoResponseBody setData(ListMvRecommendationJobInfoResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListMvRecommendationJobInfoResponseBodyData getData() {
        return this.data;
    }

    public ListMvRecommendationJobInfoResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListMvRecommendationJobInfoResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListMvRecommendationJobInfoResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListMvRecommendationJobInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListMvRecommendationJobInfoResponseBodyDataMvRecommendationJobInfoList extends TeaModel {
        /**
         * <p>The execution duration of the job, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("executeSeconds")
        public Long executeSeconds;

        /**
         * <p>The node ID in the external scheduling system.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678</p>
         */
        @NameInMap("extNodeId")
        public String extNodeId;

        /**
         * <p>The task ID in the external scheduling system.</p>
         * 
         * <strong>example:</strong>
         * <p>87654321</p>
         */
        @NameInMap("extTaskId")
        public String extTaskId;

        /**
         * <p>The ID of the materialized view recommendation. You can obtain the ID from the recommendation list.</p>
         * 
         * <strong>example:</strong>
         * <p>a7b1d9e0f43c25a8</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The ID of the job instance associated with the recommendation.</p>
         * 
         * <strong>example:</strong>
         * <p>20261120000000000g1a2b3c4</p>
         */
        @NameInMap("instId")
        public String instId;

        /**
         * <p>The name of the user to whom the job belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>example_owner</p>
         */
        @NameInMap("owner")
        public String owner;

        /**
         * <p>The name of the MaxCompute project.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The SQL statement executed by the job.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT SUM(amount) FROM sales</p>
         */
        @NameInMap("query")
        public String query;

        /**
         * <p>The start time of the job. The time is returned in the yyyy-MM-dd HH:mm:ss format and can include fractional seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-20 08:30:12.0</p>
         */
        @NameInMap("startTime")
        public String startTime;

        public static ListMvRecommendationJobInfoResponseBodyDataMvRecommendationJobInfoList build(java.util.Map<String, ?> map) throws Exception {
            ListMvRecommendationJobInfoResponseBodyDataMvRecommendationJobInfoList self = new ListMvRecommendationJobInfoResponseBodyDataMvRecommendationJobInfoList();
            return TeaModel.build(map, self);
        }

        public ListMvRecommendationJobInfoResponseBodyDataMvRecommendationJobInfoList setExecuteSeconds(Long executeSeconds) {
            this.executeSeconds = executeSeconds;
            return this;
        }
        public Long getExecuteSeconds() {
            return this.executeSeconds;
        }

        public ListMvRecommendationJobInfoResponseBodyDataMvRecommendationJobInfoList setExtNodeId(String extNodeId) {
            this.extNodeId = extNodeId;
            return this;
        }
        public String getExtNodeId() {
            return this.extNodeId;
        }

        public ListMvRecommendationJobInfoResponseBodyDataMvRecommendationJobInfoList setExtTaskId(String extTaskId) {
            this.extTaskId = extTaskId;
            return this;
        }
        public String getExtTaskId() {
            return this.extTaskId;
        }

        public ListMvRecommendationJobInfoResponseBodyDataMvRecommendationJobInfoList setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListMvRecommendationJobInfoResponseBodyDataMvRecommendationJobInfoList setInstId(String instId) {
            this.instId = instId;
            return this;
        }
        public String getInstId() {
            return this.instId;
        }

        public ListMvRecommendationJobInfoResponseBodyDataMvRecommendationJobInfoList setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListMvRecommendationJobInfoResponseBodyDataMvRecommendationJobInfoList setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public ListMvRecommendationJobInfoResponseBodyDataMvRecommendationJobInfoList setQuery(String query) {
            this.query = query;
            return this;
        }
        public String getQuery() {
            return this.query;
        }

        public ListMvRecommendationJobInfoResponseBodyDataMvRecommendationJobInfoList setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

    }

    public static class ListMvRecommendationJobInfoResponseBodyData extends TeaModel {
        /**
         * <p>The details of the jobs associated with the materialized view recommendation.</p>
         */
        @NameInMap("mvRecommendationJobInfoList")
        public java.util.List<ListMvRecommendationJobInfoResponseBodyDataMvRecommendationJobInfoList> mvRecommendationJobInfoList;

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("pageNumber")
        public Long pageNumber;

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("pageSize")
        public Long pageSize;

        /**
         * <p>The total number of records that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("totalCount")
        public Long totalCount;

        public static ListMvRecommendationJobInfoResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListMvRecommendationJobInfoResponseBodyData self = new ListMvRecommendationJobInfoResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListMvRecommendationJobInfoResponseBodyData setMvRecommendationJobInfoList(java.util.List<ListMvRecommendationJobInfoResponseBodyDataMvRecommendationJobInfoList> mvRecommendationJobInfoList) {
            this.mvRecommendationJobInfoList = mvRecommendationJobInfoList;
            return this;
        }
        public java.util.List<ListMvRecommendationJobInfoResponseBodyDataMvRecommendationJobInfoList> getMvRecommendationJobInfoList() {
            return this.mvRecommendationJobInfoList;
        }

        public ListMvRecommendationJobInfoResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListMvRecommendationJobInfoResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListMvRecommendationJobInfoResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
