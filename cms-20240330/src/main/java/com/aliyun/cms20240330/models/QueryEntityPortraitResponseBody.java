// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class QueryEntityPortraitResponseBody extends TeaModel {
    /**
     * <p>The evidence.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;id&quot;:&quot;mem_01&quot;,&quot;text&quot;:&quot;The node pool uses pay-as-you-go elastic nodes.&quot;,&quot;factType&quot;:&quot;world&quot;,&quot;timestamp&quot;:&quot;2026-12-01T06:00:00Z&quot;,&quot;tags&quot;:[&quot;infrastructure&quot;],&quot;entities&quot;:[&quot;nodepool&quot;]}]</p>
     */
    @NameInMap("items")
    public java.util.List<QueryEntityPortraitResponseBodyItems> items;

    /**
     * <p>The raw evidence chunks. This field is empty if needRawEvidence is set to false.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("rawChunks")
    public java.util.Map<String, ?> rawChunks;

    /**
     * <p>The source facts corresponding to the evidence.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;mem_01&quot;:{&quot;text&quot;:&quot;The node pool uses pay-as-you-go elastic nodes.&quot;}}</p>
     */
    @NameInMap("sourceFacts")
    public java.util.Map<String, ?> sourceFacts;

    /**
     * <p>The workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>prod-cn-beijing</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static QueryEntityPortraitResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryEntityPortraitResponseBody self = new QueryEntityPortraitResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryEntityPortraitResponseBody setItems(java.util.List<QueryEntityPortraitResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<QueryEntityPortraitResponseBodyItems> getItems() {
        return this.items;
    }

    public QueryEntityPortraitResponseBody setRawChunks(java.util.Map<String, ?> rawChunks) {
        this.rawChunks = rawChunks;
        return this;
    }
    public java.util.Map<String, ?> getRawChunks() {
        return this.rawChunks;
    }

    public QueryEntityPortraitResponseBody setSourceFacts(java.util.Map<String, ?> sourceFacts) {
        this.sourceFacts = sourceFacts;
        return this;
    }
    public java.util.Map<String, ?> getSourceFacts() {
        return this.sourceFacts;
    }

    public QueryEntityPortraitResponseBody setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

    public static class QueryEntityPortraitResponseBodyItems extends TeaModel {
        /**
         * <p>The related entities.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;nodepool&quot;]</p>
         */
        @NameInMap("entities")
        public java.util.List<String> entities;

        /**
         * <p>The fact type. This value is null if the evidence has no type.</p>
         * 
         * <strong>example:</strong>
         * <p>world</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("factType")
        public String factType;

        /**
         * <p>The evidence ID.</p>
         * 
         * <strong>example:</strong>
         * <p>mem_01</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The tags.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;infrastructure&quot;]</p>
         */
        @NameInMap("tags")
        public java.util.List<String> tags;

        /**
         * <p>The evidence text.</p>
         * 
         * <strong>example:</strong>
         * <p>The node pool uses pay-as-you-go elastic nodes</p>
         */
        @NameInMap("text")
        public String text;

        /**
         * <p>The fact time in ISO 8601 UTC format (YYYY-MM-DDTHH:mm:ssZ). This value is null if the evidence has no time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T06:00:00Z</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("timestamp")
        public String timestamp;

        public static QueryEntityPortraitResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            QueryEntityPortraitResponseBodyItems self = new QueryEntityPortraitResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public QueryEntityPortraitResponseBodyItems setEntities(java.util.List<String> entities) {
            this.entities = entities;
            return this;
        }
        public java.util.List<String> getEntities() {
            return this.entities;
        }

        public QueryEntityPortraitResponseBodyItems setFactType(String factType) {
            this.factType = factType;
            return this;
        }
        public String getFactType() {
            return this.factType;
        }

        public QueryEntityPortraitResponseBodyItems setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public QueryEntityPortraitResponseBodyItems setTags(java.util.List<String> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<String> getTags() {
            return this.tags;
        }

        public QueryEntityPortraitResponseBodyItems setText(String text) {
            this.text = text;
            return this;
        }
        public String getText() {
            return this.text;
        }

        public QueryEntityPortraitResponseBodyItems setTimestamp(String timestamp) {
            this.timestamp = timestamp;
            return this;
        }
        public String getTimestamp() {
            return this.timestamp;
        }

    }

}
