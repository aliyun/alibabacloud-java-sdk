// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoClusterJobInfoResponseBody extends TeaModel {
    /**
     * <p>The query results of the actual benefits of auto-clustering by job signature.</p>
     */
    @NameInMap("data")
    public ListAutoClusterJobInfoResponseBodyData data;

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
     * <p>The unique identifier of the API request. Provide this identifier when troubleshooting issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListAutoClusterJobInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAutoClusterJobInfoResponseBody self = new ListAutoClusterJobInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAutoClusterJobInfoResponseBody setData(ListAutoClusterJobInfoResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListAutoClusterJobInfoResponseBodyData getData() {
        return this.data;
    }

    public ListAutoClusterJobInfoResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListAutoClusterJobInfoResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListAutoClusterJobInfoResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListAutoClusterJobInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAutoClusterJobInfoResponseBodyDataAutoClusterJobList extends TeaModel {
        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>10293847</p>
         */
        @NameInMap("extNodeId")
        @Deprecated
        public String extNodeId;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>20261014010101234a1b2c3d4</p>
         */
        @NameInMap("instId")
        @Deprecated
        public String instId;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("priority")
        @Deprecated
        public Integer priority;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field. The example is provided only to illustrate the data type.</p>
         * 
         * <strong>example:</strong>
         * <p>analytics_prod</p>
         */
        @NameInMap("project")
        @Deprecated
        public String project;

        /**
         * <p>The compute resources saved by auto-clustering, in CU hours.</p>
         * 
         * <strong>example:</strong>
         * <p>12.5</p>
         */
        @NameInMap("savedCu")
        public Double savedCu;

        /**
         * <p>The shuffle data volume saved by auto-clustering, in GB.</p>
         * 
         * <strong>example:</strong>
         * <p>9.75</p>
         */
        @NameInMap("savedShuffle")
        public Double savedShuffle;

        /**
         * <p>The job duration saved by auto-clustering, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>18.25</p>
         */
        @NameInMap("savedTime")
        public Double savedTime;

        /**
         * <p>The job signature, which is used to identify similar jobs.</p>
         * 
         * <strong>example:</strong>
         * <p>f3b45d318fa2c4fc6d25e167c2f48563</p>
         */
        @NameInMap("signature")
        public String signature;

        public static ListAutoClusterJobInfoResponseBodyDataAutoClusterJobList build(java.util.Map<String, ?> map) throws Exception {
            ListAutoClusterJobInfoResponseBodyDataAutoClusterJobList self = new ListAutoClusterJobInfoResponseBodyDataAutoClusterJobList();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public ListAutoClusterJobInfoResponseBodyDataAutoClusterJobList setExtNodeId(String extNodeId) {
            this.extNodeId = extNodeId;
            return this;
        }
        public String getExtNodeId() {
            return this.extNodeId;
        }

        @Deprecated
        public ListAutoClusterJobInfoResponseBodyDataAutoClusterJobList setInstId(String instId) {
            this.instId = instId;
            return this;
        }
        public String getInstId() {
            return this.instId;
        }

        @Deprecated
        public ListAutoClusterJobInfoResponseBodyDataAutoClusterJobList setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        @Deprecated
        public ListAutoClusterJobInfoResponseBodyDataAutoClusterJobList setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public ListAutoClusterJobInfoResponseBodyDataAutoClusterJobList setSavedCu(Double savedCu) {
            this.savedCu = savedCu;
            return this;
        }
        public Double getSavedCu() {
            return this.savedCu;
        }

        public ListAutoClusterJobInfoResponseBodyDataAutoClusterJobList setSavedShuffle(Double savedShuffle) {
            this.savedShuffle = savedShuffle;
            return this;
        }
        public Double getSavedShuffle() {
            return this.savedShuffle;
        }

        public ListAutoClusterJobInfoResponseBodyDataAutoClusterJobList setSavedTime(Double savedTime) {
            this.savedTime = savedTime;
            return this;
        }
        public Double getSavedTime() {
            return this.savedTime;
        }

        public ListAutoClusterJobInfoResponseBodyDataAutoClusterJobList setSignature(String signature) {
            this.signature = signature;
            return this;
        }
        public String getSignature() {
            return this.signature;
        }

    }

    public static class ListAutoClusterJobInfoResponseBodyData extends TeaModel {
        /**
         * <p>The list of job benefit records on the current page.</p>
         */
        @NameInMap("autoClusterJobList")
        public java.util.List<ListAutoClusterJobInfoResponseBodyDataAutoClusterJobList> autoClusterJobList;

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

        public static ListAutoClusterJobInfoResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAutoClusterJobInfoResponseBodyData self = new ListAutoClusterJobInfoResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAutoClusterJobInfoResponseBodyData setAutoClusterJobList(java.util.List<ListAutoClusterJobInfoResponseBodyDataAutoClusterJobList> autoClusterJobList) {
            this.autoClusterJobList = autoClusterJobList;
            return this;
        }
        public java.util.List<ListAutoClusterJobInfoResponseBodyDataAutoClusterJobList> getAutoClusterJobList() {
            return this.autoClusterJobList;
        }

        public ListAutoClusterJobInfoResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListAutoClusterJobInfoResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListAutoClusterJobInfoResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
