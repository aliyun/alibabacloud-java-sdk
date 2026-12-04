// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetEntityPortraitResponseBody extends TeaModel {
    /**
     * <p>The entity identifier.</p>
     * 
     * <strong>example:</strong>
     * <p>c1a2b3c4d5e6f7890</p>
     */
    @NameInMap("entityId")
    public String entityId;

    /**
     * <p>The entity type.</p>
     * 
     * <strong>example:</strong>
     * <p>acs.ack.cluster</p>
     */
    @NameInMap("entityType")
    public String entityType;

    /**
     * <p>The profile sections returned by cognitive dimension. Each section includes the original architecture text, extraction progress, and summary context. The original inspection text is not included here and can be obtained by querying evidence or reasoning.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;dimension&quot;:&quot;infrastructure&quot;,&quot;name&quot;:&quot;基础设施与运行底座&quot;,&quot;content&quot;:&quot;节点池使用按量付费弹性节点。&quot;,&quot;context&quot;:&quot;节点池使用按量付费弹性节点。&quot;,&quot;sourceDocuments&quot;:[{&quot;docSlug&quot;:&quot;vpc-plan&quot;,&quot;title&quot;:&quot;生产集群 VPC 规划&quot;,&quot;source&quot;:&quot;gitops&quot;,&quot;content&quot;:&quot;节点池使用按量付费弹性节点。&quot;}],&quot;extractionStatus&quot;:&quot;ready&quot;,&quot;structuredOutput&quot;:{&quot;nodePool&quot;:&quot;spot&quot;},&quot;isStale&quot;:false,&quot;refreshPaused&quot;:false,&quot;lastRefreshedAt&quot;:&quot;2026-12-01T06:00:00Z&quot;,&quot;unconsolidatedUpdates&quot;:[]}]</p>
     */
    @NameInMap("sections")
    public java.util.List<GetEntityPortraitResponseBodySections> sections;

    /**
     * <p>The workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>prod-cn-beijing</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static GetEntityPortraitResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetEntityPortraitResponseBody self = new GetEntityPortraitResponseBody();
        return TeaModel.build(map, self);
    }

    public GetEntityPortraitResponseBody setEntityId(String entityId) {
        this.entityId = entityId;
        return this;
    }
    public String getEntityId() {
        return this.entityId;
    }

    public GetEntityPortraitResponseBody setEntityType(String entityType) {
        this.entityType = entityType;
        return this;
    }
    public String getEntityType() {
        return this.entityType;
    }

    public GetEntityPortraitResponseBody setSections(java.util.List<GetEntityPortraitResponseBodySections> sections) {
        this.sections = sections;
        return this;
    }
    public java.util.List<GetEntityPortraitResponseBodySections> getSections() {
        return this.sections;
    }

    public GetEntityPortraitResponseBody setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

    public static class GetEntityPortraitResponseBodySectionsSourceDocuments extends TeaModel {
        /**
         * <p>The original architecture text at the time of writing.</p>
         * 
         * <strong>example:</strong>
         * <p>The node pool uses pay-as-you-go elastic nodes</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <p>The stable name of the architecture document within the dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-plan</p>
         */
        @NameInMap("docSlug")
        public String docSlug;

        /**
         * <p>The source of the architecture document. This is null if no source is provided.</p>
         * 
         * <strong>example:</strong>
         * <p>gitops</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("source")
        public String source;

        /**
         * <p>The title of the architecture document. This is null if no title is provided.</p>
         * 
         * <strong>example:</strong>
         * <p>Production cluster VPC planning</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("title")
        public String title;

        public static GetEntityPortraitResponseBodySectionsSourceDocuments build(java.util.Map<String, ?> map) throws Exception {
            GetEntityPortraitResponseBodySectionsSourceDocuments self = new GetEntityPortraitResponseBodySectionsSourceDocuments();
            return TeaModel.build(map, self);
        }

        public GetEntityPortraitResponseBodySectionsSourceDocuments setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public GetEntityPortraitResponseBodySectionsSourceDocuments setDocSlug(String docSlug) {
            this.docSlug = docSlug;
            return this;
        }
        public String getDocSlug() {
            return this.docSlug;
        }

        public GetEntityPortraitResponseBodySectionsSourceDocuments setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public GetEntityPortraitResponseBodySectionsSourceDocuments setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class GetEntityPortraitResponseBodySections extends TeaModel {
        /**
         * <p>The profile content, which is the same text as the context.</p>
         * 
         * <strong>example:</strong>
         * <p>The node pool uses pay-as-you-go elastic nodes</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <p>The profile context after extraction and summarization. This is an empty string if the summary has not been generated.</p>
         * 
         * <strong>example:</strong>
         * <p>The node pool uses pay-as-you-go elastic nodes</p>
         */
        @NameInMap("context")
        public String context;

        /**
         * <p>The dimension identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>infrastructure</p>
         */
        @NameInMap("dimension")
        public String dimension;

        /**
         * <p>The extraction progress. Valid values:</p>
         * <ul>
         * <li>none: No original architecture text is available.</li>
         * <li>pending: The original text is saved, but fact extraction is not complete.</li>
         * <li>extracting: Facts are extracted, but the summary is not up to date.</li>
         * <li>ready: The summary is up to date.</li>
         * <li>failed: The most recent summary refresh failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ready</p>
         */
        @NameInMap("extractionStatus")
        public String extractionStatus;

        /**
         * <p>The fact types read for this dimension.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;observation&quot;]</p>
         */
        @NameInMap("factTypes")
        public java.util.List<String> factTypes;

        /**
         * <p>Specifies whether the profile is stale.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("isStale")
        public Boolean isStale;

        /**
         * <p>The memory watermark read by the profile. This is null if the profile has not been refreshed.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T11:51:00Z</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("lastMemorySeenAt")
        public String lastMemorySeenAt;

        /**
         * <p>The time of the last refresh. This is null if the profile has not been refreshed.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T06:00:00Z</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("lastRefreshedAt")
        public String lastRefreshedAt;

        /**
         * <p>The dimension name.</p>
         * 
         * <strong>example:</strong>
         * <p>Infrastructure and runtime foundation</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>Specifies whether the profile refresh is paused.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("refreshPaused")
        public Boolean refreshPaused;

        /**
         * <p>The original architecture documents written for this dimension. Multiple documents can exist for the same dimension. Inspection notes are not included here.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;docSlug&quot;:&quot;vpc-plan&quot;,&quot;title&quot;:&quot;生产集群 VPC 规划&quot;,&quot;source&quot;:&quot;gitops&quot;,&quot;content&quot;:&quot;节点池使用按量付费弹性节点。&quot;}]</p>
         */
        @NameInMap("sourceDocuments")
        public java.util.List<GetEntityPortraitResponseBodySectionsSourceDocuments> sourceDocuments;

        /**
         * <p>The structured output. This is null if no structured results are available.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;nodePool&quot;:&quot;spot&quot;}</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("structuredOutput")
        public java.util.Map<String, ?> structuredOutput;

        /**
         * <p>The mental model tags, such as layer:arch and dim:security.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;layer:arch&quot;,&quot;dim:security&quot;]</p>
         */
        @NameInMap("tags")
        public java.util.List<String> tags;

        /**
         * <p>The updates that have not been consolidated into the profile.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;新增一条节点池说明&quot;]</p>
         */
        @NameInMap("unconsolidatedUpdates")
        public java.util.List<String> unconsolidatedUpdates;

        public static GetEntityPortraitResponseBodySections build(java.util.Map<String, ?> map) throws Exception {
            GetEntityPortraitResponseBodySections self = new GetEntityPortraitResponseBodySections();
            return TeaModel.build(map, self);
        }

        public GetEntityPortraitResponseBodySections setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public GetEntityPortraitResponseBodySections setContext(String context) {
            this.context = context;
            return this;
        }
        public String getContext() {
            return this.context;
        }

        public GetEntityPortraitResponseBodySections setDimension(String dimension) {
            this.dimension = dimension;
            return this;
        }
        public String getDimension() {
            return this.dimension;
        }

        public GetEntityPortraitResponseBodySections setExtractionStatus(String extractionStatus) {
            this.extractionStatus = extractionStatus;
            return this;
        }
        public String getExtractionStatus() {
            return this.extractionStatus;
        }

        public GetEntityPortraitResponseBodySections setFactTypes(java.util.List<String> factTypes) {
            this.factTypes = factTypes;
            return this;
        }
        public java.util.List<String> getFactTypes() {
            return this.factTypes;
        }

        public GetEntityPortraitResponseBodySections setIsStale(Boolean isStale) {
            this.isStale = isStale;
            return this;
        }
        public Boolean getIsStale() {
            return this.isStale;
        }

        public GetEntityPortraitResponseBodySections setLastMemorySeenAt(String lastMemorySeenAt) {
            this.lastMemorySeenAt = lastMemorySeenAt;
            return this;
        }
        public String getLastMemorySeenAt() {
            return this.lastMemorySeenAt;
        }

        public GetEntityPortraitResponseBodySections setLastRefreshedAt(String lastRefreshedAt) {
            this.lastRefreshedAt = lastRefreshedAt;
            return this;
        }
        public String getLastRefreshedAt() {
            return this.lastRefreshedAt;
        }

        public GetEntityPortraitResponseBodySections setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetEntityPortraitResponseBodySections setRefreshPaused(Boolean refreshPaused) {
            this.refreshPaused = refreshPaused;
            return this;
        }
        public Boolean getRefreshPaused() {
            return this.refreshPaused;
        }

        public GetEntityPortraitResponseBodySections setSourceDocuments(java.util.List<GetEntityPortraitResponseBodySectionsSourceDocuments> sourceDocuments) {
            this.sourceDocuments = sourceDocuments;
            return this;
        }
        public java.util.List<GetEntityPortraitResponseBodySectionsSourceDocuments> getSourceDocuments() {
            return this.sourceDocuments;
        }

        public GetEntityPortraitResponseBodySections setStructuredOutput(java.util.Map<String, ?> structuredOutput) {
            this.structuredOutput = structuredOutput;
            return this;
        }
        public java.util.Map<String, ?> getStructuredOutput() {
            return this.structuredOutput;
        }

        public GetEntityPortraitResponseBodySections setTags(java.util.List<String> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<String> getTags() {
            return this.tags;
        }

        public GetEntityPortraitResponseBodySections setUnconsolidatedUpdates(java.util.List<String> unconsolidatedUpdates) {
            this.unconsolidatedUpdates = unconsolidatedUpdates;
            return this;
        }
        public java.util.List<String> getUnconsolidatedUpdates() {
            return this.unconsolidatedUpdates;
        }

    }

}
