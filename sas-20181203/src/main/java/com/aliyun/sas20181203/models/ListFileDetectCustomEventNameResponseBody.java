// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListFileDetectCustomEventNameResponseBody extends TeaModel {
    /**
     * <p>The returned data.</p>
     */
    @NameInMap("Data")
    public java.util.List<ListFileDetectCustomEventNameResponseBodyData> data;

    /**
     * <p>The pagination information.</p>
     */
    @NameInMap("PageInfo")
    public ListFileDetectCustomEventNameResponseBodyPageInfo pageInfo;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>3956048F-9D73-5EDB-834B-4827BB483977</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListFileDetectCustomEventNameResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListFileDetectCustomEventNameResponseBody self = new ListFileDetectCustomEventNameResponseBody();
        return TeaModel.build(map, self);
    }

    public ListFileDetectCustomEventNameResponseBody setData(java.util.List<ListFileDetectCustomEventNameResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListFileDetectCustomEventNameResponseBodyData> getData() {
        return this.data;
    }

    public ListFileDetectCustomEventNameResponseBody setPageInfo(ListFileDetectCustomEventNameResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public ListFileDetectCustomEventNameResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public ListFileDetectCustomEventNameResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListFileDetectCustomEventNameResponseBodyData extends TeaModel {
        /**
         * <p>The name of the threat tag.</p>
         * 
         * <strong>example:</strong>
         * <p>WebShell</p>
         */
        @NameInMap("EventName")
        public String eventName;

        /**
         * <p>The ID of the threat tag.</p>
         * 
         * <strong>example:</strong>
         * <p>273698***</p>
         */
        @NameInMap("Id")
        public Long id;

        public static ListFileDetectCustomEventNameResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListFileDetectCustomEventNameResponseBodyData self = new ListFileDetectCustomEventNameResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListFileDetectCustomEventNameResponseBodyData setEventName(String eventName) {
            this.eventName = eventName;
            return this;
        }
        public String getEventName() {
            return this.eventName;
        }

        public ListFileDetectCustomEventNameResponseBodyData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

    }

    public static class ListFileDetectCustomEventNameResponseBodyPageInfo extends TeaModel {
        /**
         * <p>The number of entries on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Count")
        public Integer count;

        /**
         * <p>The page number of the current page in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Integer currentPage;

        /**
         * <p>The maximum number of entries to return per request.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("MaxResults")
        public Integer maxResults;

        /**
         * <p>The NextToken value returned for pagination.</p>
         * 
         * <strong>example:</strong>
         * <p>B604532DEF982B875E8360A6EFA3B***</p>
         */
        @NameInMap("NextToken")
        public String nextToken;

        /**
         * <p>The maximum number of entries per page in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of entries returned.</p>
         * 
         * <strong>example:</strong>
         * <p>27</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListFileDetectCustomEventNameResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            ListFileDetectCustomEventNameResponseBodyPageInfo self = new ListFileDetectCustomEventNameResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public ListFileDetectCustomEventNameResponseBodyPageInfo setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

        public ListFileDetectCustomEventNameResponseBodyPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public ListFileDetectCustomEventNameResponseBodyPageInfo setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListFileDetectCustomEventNameResponseBodyPageInfo setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

        public ListFileDetectCustomEventNameResponseBodyPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListFileDetectCustomEventNameResponseBodyPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
