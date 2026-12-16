// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListChokePointNodeResponseBody extends TeaModel {
    /**
     * <p>The list of choke points.</p>
     */
    @NameInMap("ChokePointNodeList")
    public java.util.List<ListChokePointNodeResponseBodyChokePointNodeList> chokePointNodeList;

    /**
     * <p>The pagination information.</p>
     */
    @NameInMap("PageInfo")
    public ListChokePointNodeResponseBodyPageInfo pageInfo;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>3B3F3A90-46A5-4023-A2D8-D68B14262F96</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListChokePointNodeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListChokePointNodeResponseBody self = new ListChokePointNodeResponseBody();
        return TeaModel.build(map, self);
    }

    public ListChokePointNodeResponseBody setChokePointNodeList(java.util.List<ListChokePointNodeResponseBodyChokePointNodeList> chokePointNodeList) {
        this.chokePointNodeList = chokePointNodeList;
        return this;
    }
    public java.util.List<ListChokePointNodeResponseBodyChokePointNodeList> getChokePointNodeList() {
        return this.chokePointNodeList;
    }

    public ListChokePointNodeResponseBody setPageInfo(ListChokePointNodeResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public ListChokePointNodeResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public ListChokePointNodeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListChokePointNodeResponseBodyChokePointNodeList extends TeaModel {
        /**
         * <p>The details of the node. The value is a JSON string, and the content varies based on the node type.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;key&quot;:&quot;value&quot;}</p>
         */
        @NameInMap("NodeDetail")
        public String nodeDetail;

        /**
         * <p>The name of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>admin-role</p>
         */
        @NameInMap("NodeName")
        public String nodeName;

        /**
         * <p>The node type. Valid values: role, user_group, access_key, host, bucket, mag, and credential. The actual values are subject to the server configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>host</p>
         */
        @NameInMap("NodeType")
        public String nodeType;

        /**
         * <p>The UUID of the choke point.</p>
         * 
         * <strong>example:</strong>
         * <p>cp-8vb3a9f2d1e0****</p>
         */
        @NameInMap("NodeUuid")
        public String nodeUuid;

        /**
         * <p>The number of sensitive assets associated with the node.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("SensitiveAssetCount")
        public Integer sensitiveAssetCount;

        /**
         * <p>The number of attack paths that pass through the node.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("ThroughPathCount")
        public Integer throughPathCount;

        public static ListChokePointNodeResponseBodyChokePointNodeList build(java.util.Map<String, ?> map) throws Exception {
            ListChokePointNodeResponseBodyChokePointNodeList self = new ListChokePointNodeResponseBodyChokePointNodeList();
            return TeaModel.build(map, self);
        }

        public ListChokePointNodeResponseBodyChokePointNodeList setNodeDetail(String nodeDetail) {
            this.nodeDetail = nodeDetail;
            return this;
        }
        public String getNodeDetail() {
            return this.nodeDetail;
        }

        public ListChokePointNodeResponseBodyChokePointNodeList setNodeName(String nodeName) {
            this.nodeName = nodeName;
            return this;
        }
        public String getNodeName() {
            return this.nodeName;
        }

        public ListChokePointNodeResponseBodyChokePointNodeList setNodeType(String nodeType) {
            this.nodeType = nodeType;
            return this;
        }
        public String getNodeType() {
            return this.nodeType;
        }

        public ListChokePointNodeResponseBodyChokePointNodeList setNodeUuid(String nodeUuid) {
            this.nodeUuid = nodeUuid;
            return this;
        }
        public String getNodeUuid() {
            return this.nodeUuid;
        }

        public ListChokePointNodeResponseBodyChokePointNodeList setSensitiveAssetCount(Integer sensitiveAssetCount) {
            this.sensitiveAssetCount = sensitiveAssetCount;
            return this;
        }
        public Integer getSensitiveAssetCount() {
            return this.sensitiveAssetCount;
        }

        public ListChokePointNodeResponseBodyChokePointNodeList setThroughPathCount(Integer throughPathCount) {
            this.throughPathCount = throughPathCount;
            return this;
        }
        public Integer getThroughPathCount() {
            return this.throughPathCount;
        }

    }

    public static class ListChokePointNodeResponseBodyPageInfo extends TeaModel {
        /**
         * <p>The number of entries on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Count")
        public Integer count;

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Integer currentPage;

        /**
         * <p>The number of entries returned per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListChokePointNodeResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            ListChokePointNodeResponseBodyPageInfo self = new ListChokePointNodeResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public ListChokePointNodeResponseBodyPageInfo setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

        public ListChokePointNodeResponseBodyPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public ListChokePointNodeResponseBodyPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListChokePointNodeResponseBodyPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
