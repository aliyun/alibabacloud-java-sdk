// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetEntityPortraitGraphResponseBody extends TeaModel {
    /**
     * <p>The edges between facts. These edges connect only the nodes returned in the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;id&quot;:&quot;edge_01&quot;,&quot;source&quot;:&quot;mem_01&quot;,&quot;target&quot;:&quot;mem_02&quot;,&quot;linkType&quot;:&quot;semantic&quot;,&quot;weight&quot;:0.8,&quot;entityName&quot;:&quot;nodepool&quot;}]</p>
     */
    @NameInMap("edges")
    public java.util.List<GetEntityPortraitGraphResponseBodyEdges> edges;

    /**
     * <p>The actual maximum number of nodes returned in the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("limit")
    public Integer limit;

    /**
     * <p>The fact nodes.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;id&quot;:&quot;mem_01&quot;,&quot;label&quot;:&quot;world&quot;,&quot;text&quot;:&quot;The node pool uses pay-as-you-go elastic nodes.&quot;,&quot;factType&quot;:&quot;world&quot;,&quot;context&quot;:&quot;The node pool uses pay-as-you-go elastic nodes.&quot;,&quot;entities&quot;:&quot;nodepool&quot;,&quot;tags&quot;:[&quot;infrastructure&quot;],&quot;occurredStart&quot;:&quot;2026-12-01T06:00:00Z&quot;,&quot;mentionedAt&quot;:&quot;2026-12-01T06:00:00Z&quot;}]</p>
     */
    @NameInMap("nodes")
    public java.util.List<GetEntityPortraitGraphResponseBodyNodes> nodes;

    /**
     * <p>The total number of facts that match the filter conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>12</p>
     */
    @NameInMap("total")
    public Integer total;

    /**
     * <p>The workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>prod-cn-beijing</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static GetEntityPortraitGraphResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetEntityPortraitGraphResponseBody self = new GetEntityPortraitGraphResponseBody();
        return TeaModel.build(map, self);
    }

    public GetEntityPortraitGraphResponseBody setEdges(java.util.List<GetEntityPortraitGraphResponseBodyEdges> edges) {
        this.edges = edges;
        return this;
    }
    public java.util.List<GetEntityPortraitGraphResponseBodyEdges> getEdges() {
        return this.edges;
    }

    public GetEntityPortraitGraphResponseBody setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }
    public Integer getLimit() {
        return this.limit;
    }

    public GetEntityPortraitGraphResponseBody setNodes(java.util.List<GetEntityPortraitGraphResponseBodyNodes> nodes) {
        this.nodes = nodes;
        return this;
    }
    public java.util.List<GetEntityPortraitGraphResponseBodyNodes> getNodes() {
        return this.nodes;
    }

    public GetEntityPortraitGraphResponseBody setTotal(Integer total) {
        this.total = total;
        return this;
    }
    public Integer getTotal() {
        return this.total;
    }

    public GetEntityPortraitGraphResponseBody setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

    public static class GetEntityPortraitGraphResponseBodyEdges extends TeaModel {
        /**
         * <p>The name of the entity on the relationship.</p>
         * 
         * <strong>example:</strong>
         * <p>nodepool</p>
         */
        @NameInMap("entityName")
        public String entityName;

        /**
         * <p>The edge ID.</p>
         * 
         * <strong>example:</strong>
         * <p>edge_01</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The relationship type.</p>
         * 
         * <strong>example:</strong>
         * <p>semantic</p>
         */
        @NameInMap("linkType")
        public String linkType;

        /**
         * <p>The source node.</p>
         * 
         * <strong>example:</strong>
         * <p>mem_01</p>
         */
        @NameInMap("source")
        public String source;

        /**
         * <p>The target node.</p>
         * 
         * <strong>example:</strong>
         * <p>mem_02</p>
         */
        @NameInMap("target")
        public String target;

        /**
         * <p>The relationship weight.</p>
         * 
         * <strong>example:</strong>
         * <p>0.8</p>
         */
        @NameInMap("weight")
        public Double weight;

        public static GetEntityPortraitGraphResponseBodyEdges build(java.util.Map<String, ?> map) throws Exception {
            GetEntityPortraitGraphResponseBodyEdges self = new GetEntityPortraitGraphResponseBodyEdges();
            return TeaModel.build(map, self);
        }

        public GetEntityPortraitGraphResponseBodyEdges setEntityName(String entityName) {
            this.entityName = entityName;
            return this;
        }
        public String getEntityName() {
            return this.entityName;
        }

        public GetEntityPortraitGraphResponseBodyEdges setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetEntityPortraitGraphResponseBodyEdges setLinkType(String linkType) {
            this.linkType = linkType;
            return this;
        }
        public String getLinkType() {
            return this.linkType;
        }

        public GetEntityPortraitGraphResponseBodyEdges setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public GetEntityPortraitGraphResponseBodyEdges setTarget(String target) {
            this.target = target;
            return this;
        }
        public String getTarget() {
            return this.target;
        }

        public GetEntityPortraitGraphResponseBodyEdges setWeight(Double weight) {
            this.weight = weight;
            return this;
        }
        public Double getWeight() {
            return this.weight;
        }

    }

    public static class GetEntityPortraitGraphResponseBodyNodes extends TeaModel {
        /**
         * <p>The context.</p>
         * 
         * <strong>example:</strong>
         * <p>The node pool uses pay-as-you-go elastic nodes</p>
         */
        @NameInMap("context")
        public String context;

        /**
         * <p>The time when the fact was written in the ISO 8601 UTC format (YYYY-MM-DDTHH:mm:ssZ). This value is null if the write time is not available.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T06:00:00Z</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The entities.</p>
         * 
         * <strong>example:</strong>
         * <p>nodepool</p>
         */
        @NameInMap("entities")
        public String entities;

        /**
         * <p>The event date of the fact in the YYYY-MM-DD HH:mm format. This value is null if the event date is not available.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01 06:00</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("eventDate")
        public String eventDate;

        /**
         * <p>The fact type. This value is null if the node does not have a type.</p>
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
         * <p>The node ID.</p>
         * 
         * <strong>example:</strong>
         * <p>mem_01</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The node label.</p>
         * 
         * <strong>example:</strong>
         * <p>world</p>
         */
        @NameInMap("label")
        public String label;

        /**
         * <p>The time when the fact was mentioned. This value is null if the mention time is not available.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T06:00:00Z</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("mentionedAt")
        public String mentionedAt;

        /**
         * <p>The time when the fact occurrence ended. This value is null if the end time is not available.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T08:00:00Z</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("occurredEnd")
        public String occurredEnd;

        /**
         * <p>The time when the fact occurred. This value is null if the occurrence time is not available.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T06:00:00Z</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("occurredStart")
        public String occurredStart;

        /**
         * <p>The tags.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;infrastructure&quot;]</p>
         */
        @NameInMap("tags")
        public java.util.List<String> tags;

        /**
         * <p>The fact text.</p>
         * 
         * <strong>example:</strong>
         * <p>The node pool uses pay-as-you-go elastic nodes</p>
         */
        @NameInMap("text")
        public String text;

        public static GetEntityPortraitGraphResponseBodyNodes build(java.util.Map<String, ?> map) throws Exception {
            GetEntityPortraitGraphResponseBodyNodes self = new GetEntityPortraitGraphResponseBodyNodes();
            return TeaModel.build(map, self);
        }

        public GetEntityPortraitGraphResponseBodyNodes setContext(String context) {
            this.context = context;
            return this;
        }
        public String getContext() {
            return this.context;
        }

        public GetEntityPortraitGraphResponseBodyNodes setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetEntityPortraitGraphResponseBodyNodes setEntities(String entities) {
            this.entities = entities;
            return this;
        }
        public String getEntities() {
            return this.entities;
        }

        public GetEntityPortraitGraphResponseBodyNodes setEventDate(String eventDate) {
            this.eventDate = eventDate;
            return this;
        }
        public String getEventDate() {
            return this.eventDate;
        }

        public GetEntityPortraitGraphResponseBodyNodes setFactType(String factType) {
            this.factType = factType;
            return this;
        }
        public String getFactType() {
            return this.factType;
        }

        public GetEntityPortraitGraphResponseBodyNodes setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetEntityPortraitGraphResponseBodyNodes setLabel(String label) {
            this.label = label;
            return this;
        }
        public String getLabel() {
            return this.label;
        }

        public GetEntityPortraitGraphResponseBodyNodes setMentionedAt(String mentionedAt) {
            this.mentionedAt = mentionedAt;
            return this;
        }
        public String getMentionedAt() {
            return this.mentionedAt;
        }

        public GetEntityPortraitGraphResponseBodyNodes setOccurredEnd(String occurredEnd) {
            this.occurredEnd = occurredEnd;
            return this;
        }
        public String getOccurredEnd() {
            return this.occurredEnd;
        }

        public GetEntityPortraitGraphResponseBodyNodes setOccurredStart(String occurredStart) {
            this.occurredStart = occurredStart;
            return this;
        }
        public String getOccurredStart() {
            return this.occurredStart;
        }

        public GetEntityPortraitGraphResponseBodyNodes setTags(java.util.List<String> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<String> getTags() {
            return this.tags;
        }

        public GetEntityPortraitGraphResponseBodyNodes setText(String text) {
            this.text = text;
            return this;
        }
        public String getText() {
            return this.text;
        }

    }

}
