// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListKnowledgeBasesResponseBody extends TeaModel {
    /**
     * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Data")
    public ListKnowledgeBasesResponseBodyData data;

    /**
     * <p>请求的唯一标识，可用于定位本次调用。</p>
     * 
     * <strong>example:</strong>
     * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListKnowledgeBasesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListKnowledgeBasesResponseBody self = new ListKnowledgeBasesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListKnowledgeBasesResponseBody setData(ListKnowledgeBasesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListKnowledgeBasesResponseBodyData getData() {
        return this.data;
    }

    public ListKnowledgeBasesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListKnowledgeBasesResponseBodyDataItems extends TeaModel {
        /**
         * <p>对该条目内容或用途的说明。</p>
         * 
         * <strong>example:</strong>
         * <p>验证测试环境中的登录功能</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>文件数量。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("FileCount")
        public Long fileCount;

        /**
         * <p>知识库 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>bb8ffd40-5fad-5833-872b-13cd89778b3e</p>
         */
        @NameInMap("KnowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>名称。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>登录回归</p>
         */
        @NameInMap("Name")
        public String name;

        public static ListKnowledgeBasesResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyDataItems self = new ListKnowledgeBasesResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListKnowledgeBasesResponseBodyDataItems setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListKnowledgeBasesResponseBodyDataItems setFileCount(Long fileCount) {
            this.fileCount = fileCount;
            return this;
        }
        public Long getFileCount() {
            return this.fileCount;
        }

        public ListKnowledgeBasesResponseBodyDataItems setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public ListKnowledgeBasesResponseBodyDataItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class ListKnowledgeBasesResponseBodyData extends TeaModel {
        /**
         * <p>是否还有下一页。为 true 时使用返回的 NextToken 继续查询。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("HasMore")
        public Boolean hasMore;

        /**
         * <p>本页查询返回的记录列表。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Items")
        public java.util.List<ListKnowledgeBasesResponseBodyDataItems> items;

        /**
         * <p>单页最多返回的记录数。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("MaxResults")
        public Integer maxResults;

        /**
         * <p>分页令牌。继续查询时沿用上一页返回的值，并保持筛选条件一致。</p>
         * 
         * <strong>example:</strong>
         * <p>eyJwYWdlIjoyfQ</p>
         */
        @NameInMap("NextToken")
        public String nextToken;

        public static ListKnowledgeBasesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyData self = new ListKnowledgeBasesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListKnowledgeBasesResponseBodyData setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }
        public Boolean getHasMore() {
            return this.hasMore;
        }

        public ListKnowledgeBasesResponseBodyData setItems(java.util.List<ListKnowledgeBasesResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListKnowledgeBasesResponseBodyDataItems> getItems() {
            return this.items;
        }

        public ListKnowledgeBasesResponseBodyData setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListKnowledgeBasesResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

    }

}
