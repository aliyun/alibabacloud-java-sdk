// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListTestObjectsResponseBody extends TeaModel {
    /**
     * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Data")
    public ListTestObjectsResponseBodyData data;

    /**
     * <p>请求的唯一标识，可用于定位本次调用。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListTestObjectsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListTestObjectsResponseBody self = new ListTestObjectsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListTestObjectsResponseBody setData(ListTestObjectsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListTestObjectsResponseBodyData getData() {
        return this.data;
    }

    public ListTestObjectsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListTestObjectsResponseBodyDataItemsCapabilities extends TeaModel {
        /**
         * <p>测试对象所属类型，用于区分 Web 应用、服务、智能体或技能。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>web_app</p>
         */
        @NameInMap("ObjectType")
        public String objectType;

        /**
         * <p>是否支持基于该对象生成测试用例。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("SupportsCaseGeneration")
        public Boolean supportsCaseGeneration;

        /**
         * <p>是否支持通过对话发起测试。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("SupportsConversationTesting")
        public Boolean supportsConversationTesting;

        /**
         * <p>是否支持使用结构化测试任务。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("SupportsStructuredTesting")
        public Boolean supportsStructuredTesting;

        public static ListTestObjectsResponseBodyDataItemsCapabilities build(java.util.Map<String, ?> map) throws Exception {
            ListTestObjectsResponseBodyDataItemsCapabilities self = new ListTestObjectsResponseBodyDataItemsCapabilities();
            return TeaModel.build(map, self);
        }

        public ListTestObjectsResponseBodyDataItemsCapabilities setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public ListTestObjectsResponseBodyDataItemsCapabilities setSupportsCaseGeneration(Boolean supportsCaseGeneration) {
            this.supportsCaseGeneration = supportsCaseGeneration;
            return this;
        }
        public Boolean getSupportsCaseGeneration() {
            return this.supportsCaseGeneration;
        }

        public ListTestObjectsResponseBodyDataItemsCapabilities setSupportsConversationTesting(Boolean supportsConversationTesting) {
            this.supportsConversationTesting = supportsConversationTesting;
            return this;
        }
        public Boolean getSupportsConversationTesting() {
            return this.supportsConversationTesting;
        }

        public ListTestObjectsResponseBodyDataItemsCapabilities setSupportsStructuredTesting(Boolean supportsStructuredTesting) {
            this.supportsStructuredTesting = supportsStructuredTesting;
            return this;
        }
        public Boolean getSupportsStructuredTesting() {
            return this.supportsStructuredTesting;
        }

    }

    public static class ListTestObjectsResponseBodyDataItemsTestObjectRef extends TeaModel {
        /**
         * <p>固定智能体快照的 SHA-256 摘要，须与 Revision 匹配。引用当前对象时省略。</p>
         * 
         * <strong>example:</strong>
         * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
         */
        @NameInMap("Digest")
        public String digest;

        /**
         * <p>目标对象的 ID，可从 ListTestObjects 返回的同一引用中取得。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>测试对象所属类型，用于区分 Web 应用、服务、智能体或技能。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>web_app</p>
         */
        @NameInMap("ObjectType")
        public String objectType;

        /**
         * <p>测试对象引用类型。current_object 表示当前对象，agent_snapshot 表示指定版本的智能体快照。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>current_object</p>
         */
        @NameInMap("RefType")
        public String refType;

        /**
         * <p>固定智能体快照的版本号。引用当前对象时省略。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Revision")
        public Long revision;

        public static ListTestObjectsResponseBodyDataItemsTestObjectRef build(java.util.Map<String, ?> map) throws Exception {
            ListTestObjectsResponseBodyDataItemsTestObjectRef self = new ListTestObjectsResponseBodyDataItemsTestObjectRef();
            return TeaModel.build(map, self);
        }

        public ListTestObjectsResponseBodyDataItemsTestObjectRef setDigest(String digest) {
            this.digest = digest;
            return this;
        }
        public String getDigest() {
            return this.digest;
        }

        public ListTestObjectsResponseBodyDataItemsTestObjectRef setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListTestObjectsResponseBodyDataItemsTestObjectRef setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public ListTestObjectsResponseBodyDataItemsTestObjectRef setRefType(String refType) {
            this.refType = refType;
            return this;
        }
        public String getRefType() {
            return this.refType;
        }

        public ListTestObjectsResponseBodyDataItemsTestObjectRef setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

    }

    public static class ListTestObjectsResponseBodyDataItems extends TeaModel {
        /**
         * <p>当前对象或工作空间支持的操作能力。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Capabilities")
        public ListTestObjectsResponseBodyDataItemsCapabilities capabilities;

        /**
         * <p>对该条目内容或用途的说明。</p>
         * 
         * <strong>example:</strong>
         * <p>验证测试环境中的登录功能</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>引用内容的摘要，用于核对所引用的版本。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
         */
        @NameInMap("Digest")
        public String digest;

        /**
         * <p>名称。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>登录回归</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>修订版本。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Revision")
        public String revision;

        /**
         * <p>测试对象引用。可从 ListTestObjects 获取。查询当前对象时使用类型和 ID，引用智能体快照时同时提供版本和摘要。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("TestObjectRef")
        public ListTestObjectsResponseBodyDataItemsTestObjectRef testObjectRef;

        public static ListTestObjectsResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListTestObjectsResponseBodyDataItems self = new ListTestObjectsResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListTestObjectsResponseBodyDataItems setCapabilities(ListTestObjectsResponseBodyDataItemsCapabilities capabilities) {
            this.capabilities = capabilities;
            return this;
        }
        public ListTestObjectsResponseBodyDataItemsCapabilities getCapabilities() {
            return this.capabilities;
        }

        public ListTestObjectsResponseBodyDataItems setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListTestObjectsResponseBodyDataItems setDigest(String digest) {
            this.digest = digest;
            return this;
        }
        public String getDigest() {
            return this.digest;
        }

        public ListTestObjectsResponseBodyDataItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListTestObjectsResponseBodyDataItems setRevision(String revision) {
            this.revision = revision;
            return this;
        }
        public String getRevision() {
            return this.revision;
        }

        public ListTestObjectsResponseBodyDataItems setTestObjectRef(ListTestObjectsResponseBodyDataItemsTestObjectRef testObjectRef) {
            this.testObjectRef = testObjectRef;
            return this;
        }
        public ListTestObjectsResponseBodyDataItemsTestObjectRef getTestObjectRef() {
            return this.testObjectRef;
        }

    }

    public static class ListTestObjectsResponseBodyData extends TeaModel {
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
        public java.util.List<ListTestObjectsResponseBodyDataItems> items;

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

        public static ListTestObjectsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListTestObjectsResponseBodyData self = new ListTestObjectsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListTestObjectsResponseBodyData setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }
        public Boolean getHasMore() {
            return this.hasMore;
        }

        public ListTestObjectsResponseBodyData setItems(java.util.List<ListTestObjectsResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListTestObjectsResponseBodyDataItems> getItems() {
            return this.items;
        }

        public ListTestObjectsResponseBodyData setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListTestObjectsResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

    }

}
