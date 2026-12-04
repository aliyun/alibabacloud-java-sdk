// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoClusterSuggestionJobInfoResponseBody extends TeaModel {
    /**
     * <p>The results of listing jobs associated with auto-clustering recommendations for the table.</p>
     */
    @NameInMap("data")
    public ListAutoClusterSuggestionJobInfoResponseBodyData data;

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

    public static ListAutoClusterSuggestionJobInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAutoClusterSuggestionJobInfoResponseBody self = new ListAutoClusterSuggestionJobInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAutoClusterSuggestionJobInfoResponseBody setData(ListAutoClusterSuggestionJobInfoResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListAutoClusterSuggestionJobInfoResponseBodyData getData() {
        return this.data;
    }

    public ListAutoClusterSuggestionJobInfoResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListAutoClusterSuggestionJobInfoResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListAutoClusterSuggestionJobInfoResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListAutoClusterSuggestionJobInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAutoClusterSuggestionJobInfoResponseBodyDataAutoClusterJobList extends TeaModel {
        /**
         * <p>The ID of the external scheduling node associated with the job.</p>
         * 
         * <strong>example:</strong>
         * <p>120045678</p>
         */
        @NameInMap("extNodeId")
        public String extNodeId;

        /**
         * <p>The ID of the MaxCompute job instance.</p>
         * 
         * <strong>example:</strong>
         * <p>20251123081031234g8x2p2m</p>
         */
        @NameInMap("instId")
        public String instId;

        /**
         * <p>The priority of the job.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("priority")
        public Integer priority;

        /**
         * <p>The name of the MaxCompute project where the job instance actually runs.</p>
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
         * <p>The estimated volume of shuffle data that can be saved by the instance, in GB.</p>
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
         * <p>The signature of the job, which is used to identify similar jobs.</p>
         * 
         * <strong>example:</strong>
         * <p>f3b45d318fa2c4fc6d25e167c2f48563</p>
         */
        @NameInMap("signature")
        public String signature;

        public static ListAutoClusterSuggestionJobInfoResponseBodyDataAutoClusterJobList build(java.util.Map<String, ?> map) throws Exception {
            ListAutoClusterSuggestionJobInfoResponseBodyDataAutoClusterJobList self = new ListAutoClusterSuggestionJobInfoResponseBodyDataAutoClusterJobList();
            return TeaModel.build(map, self);
        }

        public ListAutoClusterSuggestionJobInfoResponseBodyDataAutoClusterJobList setExtNodeId(String extNodeId) {
            this.extNodeId = extNodeId;
            return this;
        }
        public String getExtNodeId() {
            return this.extNodeId;
        }

        public ListAutoClusterSuggestionJobInfoResponseBodyDataAutoClusterJobList setInstId(String instId) {
            this.instId = instId;
            return this;
        }
        public String getInstId() {
            return this.instId;
        }

        public ListAutoClusterSuggestionJobInfoResponseBodyDataAutoClusterJobList setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        public ListAutoClusterSuggestionJobInfoResponseBodyDataAutoClusterJobList setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        @Deprecated
        public ListAutoClusterSuggestionJobInfoResponseBodyDataAutoClusterJobList setSavedCu(Double savedCu) {
            this.savedCu = savedCu;
            return this;
        }
        public Double getSavedCu() {
            return this.savedCu;
        }

        public ListAutoClusterSuggestionJobInfoResponseBodyDataAutoClusterJobList setSavedShuffle(Double savedShuffle) {
            this.savedShuffle = savedShuffle;
            return this;
        }
        public Double getSavedShuffle() {
            return this.savedShuffle;
        }

        @Deprecated
        public ListAutoClusterSuggestionJobInfoResponseBodyDataAutoClusterJobList setSavedTime(Double savedTime) {
            this.savedTime = savedTime;
            return this;
        }
        public Double getSavedTime() {
            return this.savedTime;
        }

        public ListAutoClusterSuggestionJobInfoResponseBodyDataAutoClusterJobList setSignature(String signature) {
            this.signature = signature;
            return this;
        }
        public String getSignature() {
            return this.signature;
        }

    }

    public static class ListAutoClusterSuggestionJobInfoResponseBodyData extends TeaModel {
        /**
         * <p>The list of job benefit records on the current page.</p>
         */
        @NameInMap("autoClusterJobList")
        public java.util.List<ListAutoClusterSuggestionJobInfoResponseBodyDataAutoClusterJobList> autoClusterJobList;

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

        public static ListAutoClusterSuggestionJobInfoResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAutoClusterSuggestionJobInfoResponseBodyData self = new ListAutoClusterSuggestionJobInfoResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAutoClusterSuggestionJobInfoResponseBodyData setAutoClusterJobList(java.util.List<ListAutoClusterSuggestionJobInfoResponseBodyDataAutoClusterJobList> autoClusterJobList) {
            this.autoClusterJobList = autoClusterJobList;
            return this;
        }
        public java.util.List<ListAutoClusterSuggestionJobInfoResponseBodyDataAutoClusterJobList> getAutoClusterJobList() {
            return this.autoClusterJobList;
        }

        public ListAutoClusterSuggestionJobInfoResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListAutoClusterSuggestionJobInfoResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListAutoClusterSuggestionJobInfoResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
