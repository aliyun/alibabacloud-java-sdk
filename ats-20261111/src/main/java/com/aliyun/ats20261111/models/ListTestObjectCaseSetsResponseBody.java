// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListTestObjectCaseSetsResponseBody extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("Data")
    public ListTestObjectCaseSetsResponseBodyData data;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListTestObjectCaseSetsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListTestObjectCaseSetsResponseBody self = new ListTestObjectCaseSetsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListTestObjectCaseSetsResponseBody setData(ListTestObjectCaseSetsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListTestObjectCaseSetsResponseBodyData getData() {
        return this.data;
    }

    public ListTestObjectCaseSetsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListTestObjectCaseSetsResponseBodyDataItems extends TeaModel {
        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("CaseCount")
        public Long caseCount;

        /**
         * <p>对象管理用例集的数值 ID。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("CaseSetId")
        public Long caseSetId;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListTestObjectCaseSetsResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListTestObjectCaseSetsResponseBodyDataItems self = new ListTestObjectCaseSetsResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListTestObjectCaseSetsResponseBodyDataItems setCaseCount(Long caseCount) {
            this.caseCount = caseCount;
            return this;
        }
        public Long getCaseCount() {
            return this.caseCount;
        }

        public ListTestObjectCaseSetsResponseBodyDataItems setCaseSetId(Long caseSetId) {
            this.caseSetId = caseSetId;
            return this;
        }
        public Long getCaseSetId() {
            return this.caseSetId;
        }

        public ListTestObjectCaseSetsResponseBodyDataItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListTestObjectCaseSetsResponseBodyDataItems setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListTestObjectCaseSetsResponseBodyData extends TeaModel {
        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("HasMore")
        public Boolean hasMore;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Items")
        public java.util.List<ListTestObjectCaseSetsResponseBodyDataItems> items;

        /**
         * <p>本页最多返回的条数，默认 20。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("MaxResults")
        public Integer maxResults;

        /**
         * <p>同一 Action 和筛选条件下上一页返回的游标。</p>
         */
        @NameInMap("NextToken")
        public String nextToken;

        public static ListTestObjectCaseSetsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListTestObjectCaseSetsResponseBodyData self = new ListTestObjectCaseSetsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListTestObjectCaseSetsResponseBodyData setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }
        public Boolean getHasMore() {
            return this.hasMore;
        }

        public ListTestObjectCaseSetsResponseBodyData setItems(java.util.List<ListTestObjectCaseSetsResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListTestObjectCaseSetsResponseBodyDataItems> getItems() {
            return this.items;
        }

        public ListTestObjectCaseSetsResponseBodyData setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListTestObjectCaseSetsResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

    }

}
