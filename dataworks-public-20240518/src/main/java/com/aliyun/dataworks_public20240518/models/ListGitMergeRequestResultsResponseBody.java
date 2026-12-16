// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListGitMergeRequestResultsResponseBody extends TeaModel {
    /**
     * <p>The pagination information.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("PagingInfo")
    public ListGitMergeRequestResultsResponseBodyPagingInfo pagingInfo;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>request-id</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListGitMergeRequestResultsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListGitMergeRequestResultsResponseBody self = new ListGitMergeRequestResultsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListGitMergeRequestResultsResponseBody setPagingInfo(ListGitMergeRequestResultsResponseBodyPagingInfo pagingInfo) {
        this.pagingInfo = pagingInfo;
        return this;
    }
    public ListGitMergeRequestResultsResponseBodyPagingInfo getPagingInfo() {
        return this.pagingInfo;
    }

    public ListGitMergeRequestResultsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListGitMergeRequestResultsResponseBodyPagingInfoResults extends TeaModel {
        /**
         * <p>The command of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Command")
        public String command;

        /**
         * <p>The reason for the failure.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Message")
        public String message;

        /**
         * <p>The UUID of the object.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("ObjectId")
        public String objectId;

        /**
         * <p>The name of the object.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("ObjectName")
        public String objectName;

        /**
         * <p>The execution status. Valid values: Init, Running, Success, and Failure.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Status")
        public String status;

        public static ListGitMergeRequestResultsResponseBodyPagingInfoResults build(java.util.Map<String, ?> map) throws Exception {
            ListGitMergeRequestResultsResponseBodyPagingInfoResults self = new ListGitMergeRequestResultsResponseBodyPagingInfoResults();
            return TeaModel.build(map, self);
        }

        public ListGitMergeRequestResultsResponseBodyPagingInfoResults setCommand(String command) {
            this.command = command;
            return this;
        }
        public String getCommand() {
            return this.command;
        }

        public ListGitMergeRequestResultsResponseBodyPagingInfoResults setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public ListGitMergeRequestResultsResponseBodyPagingInfoResults setObjectId(String objectId) {
            this.objectId = objectId;
            return this;
        }
        public String getObjectId() {
            return this.objectId;
        }

        public ListGitMergeRequestResultsResponseBodyPagingInfoResults setObjectName(String objectName) {
            this.objectName = objectName;
            return this;
        }
        public String getObjectName() {
            return this.objectName;
        }

        public ListGitMergeRequestResultsResponseBodyPagingInfoResults setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class ListGitMergeRequestResultsResponseBodyPagingInfo extends TeaModel {
        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNumber")
        public Integer pageNumber;

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The list of resources on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Results")
        public java.util.List<ListGitMergeRequestResultsResponseBodyPagingInfoResults> results;

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListGitMergeRequestResultsResponseBodyPagingInfo build(java.util.Map<String, ?> map) throws Exception {
            ListGitMergeRequestResultsResponseBodyPagingInfo self = new ListGitMergeRequestResultsResponseBodyPagingInfo();
            return TeaModel.build(map, self);
        }

        public ListGitMergeRequestResultsResponseBodyPagingInfo setPageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Integer getPageNumber() {
            return this.pageNumber;
        }

        public ListGitMergeRequestResultsResponseBodyPagingInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListGitMergeRequestResultsResponseBodyPagingInfo setResults(java.util.List<ListGitMergeRequestResultsResponseBodyPagingInfoResults> results) {
            this.results = results;
            return this;
        }
        public java.util.List<ListGitMergeRequestResultsResponseBodyPagingInfoResults> getResults() {
            return this.results;
        }

        public ListGitMergeRequestResultsResponseBodyPagingInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
