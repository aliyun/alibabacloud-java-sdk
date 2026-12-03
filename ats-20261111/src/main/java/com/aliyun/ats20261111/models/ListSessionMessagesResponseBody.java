// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListSessionMessagesResponseBody extends TeaModel {
    /**
     * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Data")
    public ListSessionMessagesResponseBodyData data;

    /**
     * <p>请求的唯一标识，可用于定位本次调用。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListSessionMessagesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListSessionMessagesResponseBody self = new ListSessionMessagesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListSessionMessagesResponseBody setData(ListSessionMessagesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListSessionMessagesResponseBodyData getData() {
        return this.data;
    }

    public ListSessionMessagesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListSessionMessagesResponseBodyDataItemsRuntimeInput extends TeaModel {
        /**
         * <p>调用方提交的补充输入标识。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>3be6bfba-66b0-524a-8e02-c5a88f5b71dc</p>
         */
        @NameInMap("InputId")
        public String inputId;

        /**
         * <p>该输入在目标轮内的受理顺序，从 1 开始。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Ordinal")
        public Long ordinal;

        /**
         * <p>服务端提供的处理说明，有值时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>继续执行</p>
         */
        @NameInMap("Reply")
        public String reply;

        /**
         * <p>这条补充输入的处理状态。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>accepted</p>
         */
        @NameInMap("Status")
        public String status;

        public static ListSessionMessagesResponseBodyDataItemsRuntimeInput build(java.util.Map<String, ?> map) throws Exception {
            ListSessionMessagesResponseBodyDataItemsRuntimeInput self = new ListSessionMessagesResponseBodyDataItemsRuntimeInput();
            return TeaModel.build(map, self);
        }

        public ListSessionMessagesResponseBodyDataItemsRuntimeInput setInputId(String inputId) {
            this.inputId = inputId;
            return this;
        }
        public String getInputId() {
            return this.inputId;
        }

        public ListSessionMessagesResponseBodyDataItemsRuntimeInput setOrdinal(Long ordinal) {
            this.ordinal = ordinal;
            return this;
        }
        public Long getOrdinal() {
            return this.ordinal;
        }

        public ListSessionMessagesResponseBodyDataItemsRuntimeInput setReply(String reply) {
            this.reply = reply;
            return this;
        }
        public String getReply() {
            return this.reply;
        }

        public ListSessionMessagesResponseBodyDataItemsRuntimeInput setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class ListSessionMessagesResponseBodyDataItems extends TeaModel {
        /**
         * <p>创建时刻，示例使用 ISO 8601 格式。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-11T00:00:00Z</p>
         */
        @NameInMap("CreatedAt")
        public String createdAt;

        /**
         * <p>不透明字符串。适用于用户及服务端分配的助手消息标识。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>7a048d11-7db9-51e0-ae5d-2014369051d6</p>
         */
        @NameInMap("MessageId")
        public String messageId;

        /**
         * <p>角色。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>user</p>
         */
        @NameInMap("Role")
        public String role;

        /**
         * <p>运行 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>1cf936e7-dad9-5e91-97aa-b50a6c958174</p>
         */
        @NameInMap("RunId")
        public String runId;

        /**
         * <p>仅补充输入消息携带，状态变化时按 InputId 更新对应消息。</p>
         */
        @NameInMap("RuntimeInput")
        public ListSessionMessagesResponseBodyDataItemsRuntimeInput runtimeInput;

        /**
         * <p>文本。</p>
         * 
         * <strong>example:</strong>
         * <p>验证登录是否成功</p>
         */
        @NameInMap("Text")
        public String text;

        public static ListSessionMessagesResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListSessionMessagesResponseBodyDataItems self = new ListSessionMessagesResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListSessionMessagesResponseBodyDataItems setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListSessionMessagesResponseBodyDataItems setMessageId(String messageId) {
            this.messageId = messageId;
            return this;
        }
        public String getMessageId() {
            return this.messageId;
        }

        public ListSessionMessagesResponseBodyDataItems setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

        public ListSessionMessagesResponseBodyDataItems setRunId(String runId) {
            this.runId = runId;
            return this;
        }
        public String getRunId() {
            return this.runId;
        }

        public ListSessionMessagesResponseBodyDataItems setRuntimeInput(ListSessionMessagesResponseBodyDataItemsRuntimeInput runtimeInput) {
            this.runtimeInput = runtimeInput;
            return this;
        }
        public ListSessionMessagesResponseBodyDataItemsRuntimeInput getRuntimeInput() {
            return this.runtimeInput;
        }

        public ListSessionMessagesResponseBodyDataItems setText(String text) {
            this.text = text;
            return this;
        }
        public String getText() {
            return this.text;
        }

    }

    public static class ListSessionMessagesResponseBodyData extends TeaModel {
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
        public java.util.List<ListSessionMessagesResponseBodyDataItems> items;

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
         * <p>HasMore 为 true 时返回。在同一会话或相同列表筛选条件下原样续页。</p>
         * 
         * <strong>example:</strong>
         * <p>eyJwYWdlIjoyfQ</p>
         */
        @NameInMap("NextToken")
        public String nextToken;

        public static ListSessionMessagesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListSessionMessagesResponseBodyData self = new ListSessionMessagesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListSessionMessagesResponseBodyData setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }
        public Boolean getHasMore() {
            return this.hasMore;
        }

        public ListSessionMessagesResponseBodyData setItems(java.util.List<ListSessionMessagesResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListSessionMessagesResponseBodyDataItems> getItems() {
            return this.items;
        }

        public ListSessionMessagesResponseBodyData setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListSessionMessagesResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

    }

}
