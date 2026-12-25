// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class RetrieveKnowledgePointsResponseBody extends TeaModel {
    /**
     * <p>The business error code. This field may be omitted if the request is successful. If the request fails, the common error response protocol is followed.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidParameter</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The knowledge point summaries, relationship paths, candidates for ambiguous matches, and warnings for the current search.</p>
     */
    @NameInMap("Data")
    public RetrieveKnowledgePointsResponseBodyData data;

    /**
     * <p>The human-readable explanation of the business error. This field may be omitted if the request is successful. When troubleshooting a failure, provide RequestId as well.</p>
     * 
     * <strong>example:</strong>
     * <p>The request parameters are invalid.</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The unique identifier of the request, which can be used to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static RetrieveKnowledgePointsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RetrieveKnowledgePointsResponseBody self = new RetrieveKnowledgePointsResponseBody();
        return TeaModel.build(map, self);
    }

    public RetrieveKnowledgePointsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public RetrieveKnowledgePointsResponseBody setData(RetrieveKnowledgePointsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public RetrieveKnowledgePointsResponseBodyData getData() {
        return this.data;
    }

    public RetrieveKnowledgePointsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public RetrieveKnowledgePointsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public RetrieveKnowledgePointsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class RetrieveKnowledgePointsResponseBodyDataAmbiguitiesCandidates extends TeaModel {
        /**
         * <p>The ID used to locate the knowledge point. Copy this value exactly as it appears in the search results and use it together with the corresponding KnowledgeBaseId and Type. Do not parse or convert this value.</p>
         * 
         * <strong>example:</strong>
         * <p>node-sales</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The ID of the knowledge base to which the knowledge point belongs. This parameter is used together with Type and Id to locate the knowledge point.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678-1234-4234-8234-123456789abc</p>
         */
        @NameInMap("KnowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>The display title of the current knowledge point.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales revenue</p>
         */
        @NameInMap("Title")
        public String title;

        /**
         * <p>The category used to retrieve the knowledge point. Use GRAPH for the current focus objects and graph nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>GRAPH</p>
         */
        @NameInMap("Type")
        public String type;

        public static RetrieveKnowledgePointsResponseBodyDataAmbiguitiesCandidates build(java.util.Map<String, ?> map) throws Exception {
            RetrieveKnowledgePointsResponseBodyDataAmbiguitiesCandidates self = new RetrieveKnowledgePointsResponseBodyDataAmbiguitiesCandidates();
            return TeaModel.build(map, self);
        }

        public RetrieveKnowledgePointsResponseBodyDataAmbiguitiesCandidates setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public RetrieveKnowledgePointsResponseBodyDataAmbiguitiesCandidates setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public RetrieveKnowledgePointsResponseBodyDataAmbiguitiesCandidates setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

        public RetrieveKnowledgePointsResponseBodyDataAmbiguitiesCandidates setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class RetrieveKnowledgePointsResponseBodyDataAmbiguities extends TeaModel {
        /**
         * <p>The candidate graph nodes when ambiguity exists. Each candidate carries a KnowledgeBaseId, Type, and Id for retrieving details, which does not indicate that the user has confirmed the selection.</p>
         */
        @NameInMap("Candidates")
        public java.util.List<RetrieveKnowledgePointsResponseBodyDataAmbiguitiesCandidates> candidates;

        /**
         * <p>The name or description of the unresolved referent in the query.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales revenue</p>
         */
        @NameInMap("Mention")
        public String mention;

        public static RetrieveKnowledgePointsResponseBodyDataAmbiguities build(java.util.Map<String, ?> map) throws Exception {
            RetrieveKnowledgePointsResponseBodyDataAmbiguities self = new RetrieveKnowledgePointsResponseBodyDataAmbiguities();
            return TeaModel.build(map, self);
        }

        public RetrieveKnowledgePointsResponseBodyDataAmbiguities setCandidates(java.util.List<RetrieveKnowledgePointsResponseBodyDataAmbiguitiesCandidates> candidates) {
            this.candidates = candidates;
            return this;
        }
        public java.util.List<RetrieveKnowledgePointsResponseBodyDataAmbiguitiesCandidates> getCandidates() {
            return this.candidates;
        }

        public RetrieveKnowledgePointsResponseBodyDataAmbiguities setMention(String mention) {
            this.mention = mention;
            return this;
        }
        public String getMention() {
            return this.mention;
        }

    }

    public static class RetrieveKnowledgePointsResponseBodyDataPathsEdges extends TeaModel {
        /**
         * <p>The Id of the source node in the Nodes array of the same path.</p>
         * 
         * <strong>example:</strong>
         * <p>node-sales</p>
         */
        @NameInMap("FromId")
        public String fromId;

        /**
         * <p>The public relationship type directed from the source node to the destination node. For example, CALCULATED_FROM indicates that the source node is calculated based on the destination node. You cannot infer the complete formula solely based on the relationship type.</p>
         * 
         * <strong>example:</strong>
         * <p>CALCULATED_FROM</p>
         */
        @NameInMap("RelationType")
        public String relationType;

        /**
         * <p>The Id of the destination node in the Nodes array of the same path.</p>
         * 
         * <strong>example:</strong>
         * <p>node-orders</p>
         */
        @NameInMap("ToId")
        public String toId;

        public static RetrieveKnowledgePointsResponseBodyDataPathsEdges build(java.util.Map<String, ?> map) throws Exception {
            RetrieveKnowledgePointsResponseBodyDataPathsEdges self = new RetrieveKnowledgePointsResponseBodyDataPathsEdges();
            return TeaModel.build(map, self);
        }

        public RetrieveKnowledgePointsResponseBodyDataPathsEdges setFromId(String fromId) {
            this.fromId = fromId;
            return this;
        }
        public String getFromId() {
            return this.fromId;
        }

        public RetrieveKnowledgePointsResponseBodyDataPathsEdges setRelationType(String relationType) {
            this.relationType = relationType;
            return this;
        }
        public String getRelationType() {
            return this.relationType;
        }

        public RetrieveKnowledgePointsResponseBodyDataPathsEdges setToId(String toId) {
            this.toId = toId;
            return this;
        }
        public String getToId() {
            return this.toId;
        }

    }

    public static class RetrieveKnowledgePointsResponseBodyDataPathsNodes extends TeaModel {
        /**
         * <p>The ID used to locate the knowledge point. Copy this value exactly as it appears in the search results and use it together with the corresponding KnowledgeBaseId and Type. Do not parse or convert this value.</p>
         * 
         * <strong>example:</strong>
         * <p>node-sales</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The ID of the knowledge base to which the knowledge point belongs. This parameter is used together with Type and Id to locate the knowledge point.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678-1234-4234-8234-123456789abc</p>
         */
        @NameInMap("KnowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>The display title of the current knowledge point.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales revenue</p>
         */
        @NameInMap("Title")
        public String title;

        /**
         * <p>The category used to retrieve the knowledge point. Use GRAPH for the current focus objects and graph nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>GRAPH</p>
         */
        @NameInMap("Type")
        public String type;

        public static RetrieveKnowledgePointsResponseBodyDataPathsNodes build(java.util.Map<String, ?> map) throws Exception {
            RetrieveKnowledgePointsResponseBodyDataPathsNodes self = new RetrieveKnowledgePointsResponseBodyDataPathsNodes();
            return TeaModel.build(map, self);
        }

        public RetrieveKnowledgePointsResponseBodyDataPathsNodes setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public RetrieveKnowledgePointsResponseBodyDataPathsNodes setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public RetrieveKnowledgePointsResponseBodyDataPathsNodes setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

        public RetrieveKnowledgePointsResponseBodyDataPathsNodes setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class RetrieveKnowledgePointsResponseBodyDataPaths extends TeaModel {
        /**
         * <p>The directed relationships that connect the nodes in the Nodes array of the current path.</p>
         */
        @NameInMap("Edges")
        public java.util.List<RetrieveKnowledgePointsResponseBodyDataPathsEdges> edges;

        /**
         * <p>The graph nodes in the current relationship path. You can retrieve the details of each node by using its KnowledgeBaseId, Type, and Id.</p>
         */
        @NameInMap("Nodes")
        public java.util.List<RetrieveKnowledgePointsResponseBodyDataPathsNodes> nodes;

        public static RetrieveKnowledgePointsResponseBodyDataPaths build(java.util.Map<String, ?> map) throws Exception {
            RetrieveKnowledgePointsResponseBodyDataPaths self = new RetrieveKnowledgePointsResponseBodyDataPaths();
            return TeaModel.build(map, self);
        }

        public RetrieveKnowledgePointsResponseBodyDataPaths setEdges(java.util.List<RetrieveKnowledgePointsResponseBodyDataPathsEdges> edges) {
            this.edges = edges;
            return this;
        }
        public java.util.List<RetrieveKnowledgePointsResponseBodyDataPathsEdges> getEdges() {
            return this.edges;
        }

        public RetrieveKnowledgePointsResponseBodyDataPaths setNodes(java.util.List<RetrieveKnowledgePointsResponseBodyDataPathsNodes> nodes) {
            this.nodes = nodes;
            return this;
        }
        public java.util.List<RetrieveKnowledgePointsResponseBodyDataPathsNodes> getNodes() {
            return this.nodes;
        }

    }

    public static class RetrieveKnowledgePointsResponseBodyDataResultsSources extends TeaModel {
        /**
         * <p>The temporary HTTPS download URL of the original file, valid for 2 hours. This URL is returned only when the source can be reliably located and the caller has read permissions for the original file. Do not forward this URL publicly or store it for long-term use.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/sales-policy.pdf">https://example.com/sales-policy.pdf</a></p>
         */
        @NameInMap("DownloadUrl")
        public String downloadUrl;

        /**
         * <p>The expiration time of the download URL, as a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1794376800000</p>
         */
        @NameInMap("ExpirationTime")
        public Long expirationTime;

        /**
         * <p>The full file name of the original document used for building, not the name of the current knowledge point snippet.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales_policy.pdf</p>
         */
        @NameInMap("FileName")
        public String fileName;

        public static RetrieveKnowledgePointsResponseBodyDataResultsSources build(java.util.Map<String, ?> map) throws Exception {
            RetrieveKnowledgePointsResponseBodyDataResultsSources self = new RetrieveKnowledgePointsResponseBodyDataResultsSources();
            return TeaModel.build(map, self);
        }

        public RetrieveKnowledgePointsResponseBodyDataResultsSources setDownloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
            return this;
        }
        public String getDownloadUrl() {
            return this.downloadUrl;
        }

        public RetrieveKnowledgePointsResponseBodyDataResultsSources setExpirationTime(Long expirationTime) {
            this.expirationTime = expirationTime;
            return this;
        }
        public Long getExpirationTime() {
            return this.expirationTime;
        }

        public RetrieveKnowledgePointsResponseBodyDataResultsSources setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

    }

    public static class RetrieveKnowledgePointsResponseBodyDataResults extends TeaModel {
        /**
         * <p>The published business definition of the metric. This parameter is omitted if no reliable definition is available.</p>
         * 
         * <strong>example:</strong>
         * <p>The sum of the actual payment amounts of paid orders</p>
         */
        @NameInMap("Definition")
        public String definition;

        /**
         * <p>The published and verifiable complete calculation expression of the metric. This parameter is omitted if no reliable formula is available.</p>
         * 
         * <strong>example:</strong>
         * <p>SUM(paid_amount)</p>
         */
        @NameInMap("Expression")
        public String expression;

        /**
         * <p>The explicitly annotated expression dialect of the published definition. This parameter is omitted if no dialect is annotated.</p>
         * 
         * <strong>example:</strong>
         * <p>sql</p>
         */
        @NameInMap("ExpressionDialect")
        public String expressionDialect;

        /**
         * <p>The ID used to locate the knowledge point. Copy this value exactly as it appears in the search results and use it together with the corresponding KnowledgeBaseId and Type. Do not parse or convert this value.</p>
         * 
         * <strong>example:</strong>
         * <p>node-sales</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The ID of the knowledge base to which the knowledge point belongs. This parameter is used together with Type and Id to locate the knowledge point.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678-1234-4234-8234-123456789abc</p>
         */
        @NameInMap("KnowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>The semantic context returned when a metric in the knowledge graph matches the query. The object can contain the following string fields: Definition (business definition), Expression (calculation expression), ExpressionDialect (expression dialect), and CalculationInstructions (calculation rules, such as deduplication rules and filter conditions). Only fields with values are returned. This object is omitted if no semantic information is available. The search summary may be incomplete. To view details, call GetKnowledgePoint by using the KnowledgeBaseId, Type, and Id from the result.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Definition&quot;: &quot;The sum of the actual payment amounts of paid orders.&quot;, &quot;Expression&quot;: &quot;SUM(paid_amount)&quot;, &quot;ExpressionDialect&quot;: &quot;sql&quot;, &quot;CalculationInstructions&quot;: &quot;Only successfully paid orders are counted, and each order is counted once.&quot;}</p>
         */
        @NameInMap("SemanticContext")
        public java.util.Map<String, ?> semanticContext;

        /**
         * <p>The download information of the uploaded original documents explicitly associated with the current content. This parameter is omitted if no reliable source is available or if the caller lacks read permissions for the original files. The ability to retrieve a knowledge point does not imply the permission to download the complete original file.</p>
         */
        @NameInMap("Sources")
        public java.util.List<RetrieveKnowledgePointsResponseBodyDataResultsSources> sources;

        /**
         * <p>The readable summary of the knowledge point. The summary is not guaranteed to contain the complete content. To obtain details, call GetKnowledgePoint.</p>
         * 
         * <strong>example:</strong>
         * <p>The sales revenue metric and its associated order table</p>
         */
        @NameInMap("Summary")
        public String summary;

        /**
         * <p>The display title of the current knowledge point.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales revenue</p>
         */
        @NameInMap("Title")
        public String title;

        /**
         * <p>The category used to retrieve the knowledge point. GRAPH indicates a local graph, WIKI indicates a topic page, and KNOWLEDGE_CONTENT indicates knowledge content.</p>
         * 
         * <strong>example:</strong>
         * <p>GRAPH</p>
         */
        @NameInMap("Type")
        public String type;

        public static RetrieveKnowledgePointsResponseBodyDataResults build(java.util.Map<String, ?> map) throws Exception {
            RetrieveKnowledgePointsResponseBodyDataResults self = new RetrieveKnowledgePointsResponseBodyDataResults();
            return TeaModel.build(map, self);
        }

        public RetrieveKnowledgePointsResponseBodyDataResults setDefinition(String definition) {
            this.definition = definition;
            return this;
        }
        public String getDefinition() {
            return this.definition;
        }

        public RetrieveKnowledgePointsResponseBodyDataResults setExpression(String expression) {
            this.expression = expression;
            return this;
        }
        public String getExpression() {
            return this.expression;
        }

        public RetrieveKnowledgePointsResponseBodyDataResults setExpressionDialect(String expressionDialect) {
            this.expressionDialect = expressionDialect;
            return this;
        }
        public String getExpressionDialect() {
            return this.expressionDialect;
        }

        public RetrieveKnowledgePointsResponseBodyDataResults setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public RetrieveKnowledgePointsResponseBodyDataResults setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public RetrieveKnowledgePointsResponseBodyDataResults setSemanticContext(java.util.Map<String, ?> semanticContext) {
            this.semanticContext = semanticContext;
            return this;
        }
        public java.util.Map<String, ?> getSemanticContext() {
            return this.semanticContext;
        }

        public RetrieveKnowledgePointsResponseBodyDataResults setSources(java.util.List<RetrieveKnowledgePointsResponseBodyDataResultsSources> sources) {
            this.sources = sources;
            return this;
        }
        public java.util.List<RetrieveKnowledgePointsResponseBodyDataResultsSources> getSources() {
            return this.sources;
        }

        public RetrieveKnowledgePointsResponseBodyDataResults setSummary(String summary) {
            this.summary = summary;
            return this;
        }
        public String getSummary() {
            return this.summary;
        }

        public RetrieveKnowledgePointsResponseBodyDataResults setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

        public RetrieveKnowledgePointsResponseBodyDataResults setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class RetrieveKnowledgePointsResponseBodyDataWarnings extends TeaModel {
        /**
         * <p>The truncation or degradation warning code. For example, CONTENT_TRUNCATED indicates that the content is truncated, and SOURCE_UNAVAILABLE indicates that the original file download is temporarily unavailable.</p>
         * 
         * <strong>example:</strong>
         * <p>CONTENT_TRUNCATED</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>The sanitized human-readable explanation of the current warning. Use Code for programmatic judgment instead of relying on the text.</p>
         * 
         * <strong>example:</strong>
         * <p>Some content exceeded the length limit and was truncated</p>
         */
        @NameInMap("Message")
        public String message;

        public static RetrieveKnowledgePointsResponseBodyDataWarnings build(java.util.Map<String, ?> map) throws Exception {
            RetrieveKnowledgePointsResponseBodyDataWarnings self = new RetrieveKnowledgePointsResponseBodyDataWarnings();
            return TeaModel.build(map, self);
        }

        public RetrieveKnowledgePointsResponseBodyDataWarnings setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public RetrieveKnowledgePointsResponseBodyDataWarnings setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

    public static class RetrieveKnowledgePointsResponseBodyData extends TeaModel {
        /**
         * <p>The ambiguity descriptions and candidate objects returned when the target is not yet confirmed.</p>
         */
        @NameInMap("Ambiguities")
        public java.util.List<RetrieveKnowledgePointsResponseBodyDataAmbiguities> ambiguities;

        /**
         * <p>The object relationship paths matched in the current search. These paths do not correspond to the Results array by index, and the system does not guarantee that all relationships are exhaustively listed.</p>
         */
        @NameInMap("Paths")
        public java.util.List<RetrieveKnowledgePointsResponseBodyDataPaths> paths;

        /**
         * <p>Knowledge point summaries ranked using a common relevance measure. The total number of results across knowledge bases does not exceed MaxResults. The results can include GRAPH, WIKI, and KNOWLEDGE_CONTENT.</p>
         */
        @NameInMap("Results")
        public java.util.List<RetrieveKnowledgePointsResponseBodyDataResults> results;

        /**
         * <p>The truncation, scope limitation, or degradation warnings for the current call. Use Code for programmatic judgment, and use Message only for human-readable explanations.</p>
         */
        @NameInMap("Warnings")
        public java.util.List<RetrieveKnowledgePointsResponseBodyDataWarnings> warnings;

        public static RetrieveKnowledgePointsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            RetrieveKnowledgePointsResponseBodyData self = new RetrieveKnowledgePointsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public RetrieveKnowledgePointsResponseBodyData setAmbiguities(java.util.List<RetrieveKnowledgePointsResponseBodyDataAmbiguities> ambiguities) {
            this.ambiguities = ambiguities;
            return this;
        }
        public java.util.List<RetrieveKnowledgePointsResponseBodyDataAmbiguities> getAmbiguities() {
            return this.ambiguities;
        }

        public RetrieveKnowledgePointsResponseBodyData setPaths(java.util.List<RetrieveKnowledgePointsResponseBodyDataPaths> paths) {
            this.paths = paths;
            return this;
        }
        public java.util.List<RetrieveKnowledgePointsResponseBodyDataPaths> getPaths() {
            return this.paths;
        }

        public RetrieveKnowledgePointsResponseBodyData setResults(java.util.List<RetrieveKnowledgePointsResponseBodyDataResults> results) {
            this.results = results;
            return this;
        }
        public java.util.List<RetrieveKnowledgePointsResponseBodyDataResults> getResults() {
            return this.results;
        }

        public RetrieveKnowledgePointsResponseBodyData setWarnings(java.util.List<RetrieveKnowledgePointsResponseBodyDataWarnings> warnings) {
            this.warnings = warnings;
            return this;
        }
        public java.util.List<RetrieveKnowledgePointsResponseBodyDataWarnings> getWarnings() {
            return this.warnings;
        }

    }

}
