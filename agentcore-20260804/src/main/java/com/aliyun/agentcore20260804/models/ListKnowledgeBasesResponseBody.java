// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListKnowledgeBasesResponseBody extends TeaModel {
    /**
     * <p>The stable result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The actual HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The list of knowledge bases returned on the current page.</p>
     */
    @NameInMap("items")
    public java.util.List<ListKnowledgeBasesResponseBodyItems> items;

    /**
     * <p>The page size used for the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The description of the masking result.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The token used to continue pagination. Pass the nextToken value from the previous response. If the value is empty, pagination ends.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJvZmZzZXQiOjIwfQ==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The request trace ID.</p>
     * 
     * <strong>example:</strong>
     * <p>01A00000-0000-0000-0000-000000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("success")
    public Boolean success;

    /**
     * <p>The total number of knowledge bases in the current workspace. Pagination ends when nextToken is empty.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("totalCount")
    public Long totalCount;

    public static ListKnowledgeBasesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListKnowledgeBasesResponseBody self = new ListKnowledgeBasesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListKnowledgeBasesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListKnowledgeBasesResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListKnowledgeBasesResponseBody setItems(java.util.List<ListKnowledgeBasesResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListKnowledgeBasesResponseBodyItems> getItems() {
        return this.items;
    }

    public ListKnowledgeBasesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListKnowledgeBasesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListKnowledgeBasesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListKnowledgeBasesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListKnowledgeBasesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ListKnowledgeBasesResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListKnowledgeBasesResponseBodyItemsChunkConfigurationPreprocessRules extends TeaModel {
        /**
         * <p>Specifies whether to remove URLs and email addresses during parsing.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("removeUrlsAndEmails")
        public Boolean removeUrlsAndEmails;

        /**
         * <p>Specifies whether to replace consecutive spaces, line breaks, and tabs with a single space.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("replaceConsecutiveWhitespace")
        public Boolean replaceConsecutiveWhitespace;

        public static ListKnowledgeBasesResponseBodyItemsChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyItemsChunkConfigurationPreprocessRules self = new ListKnowledgeBasesResponseBodyItemsChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public ListKnowledgeBasesResponseBodyItemsChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public ListKnowledgeBasesResponseBodyItemsChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class ListKnowledgeBasesResponseBodyItemsChunkConfiguration extends TeaModel {
        /**
         * <p>This parameter is required when the strategy is BY_HEADING. Valid values: 1 to 6. Headings at or above this level are used as boundaries. Deeper headings are retained in the body text. Overlong sections fall back to paragraph or sentence splitting. Documents without headings fall back to intelligent splitting. It is ignored for other strategies and verified by the backend based on the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>Valid values: 1 to 6000 characters. This uses the character length metric of EB, not the number of tokens. If this parameter is omitted, the server-side default value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>This parameter takes effect only when the strategy is BY_LENGTH. The unit is characters. Default value: 0. The valid value must be greater than or equal to 0 and less than the valid maxChunkSize. The length after overlapping must not exceed the maximum chunk length. It is ignored for other strategies and verified by the backend based on the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>40</p>
         */
        @NameInMap("overlapSize")
        public Integer overlapSize;

        /**
         * <p>The text preprocessing rules before splitting.</p>
         */
        @NameInMap("preprocessRules")
        public ListKnowledgeBasesResponseBodyItemsChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>This parameter is required and cannot be empty when the strategy is BY_SEPARATOR. It matches the entire literal string without using regular expressions. It is ignored for other strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>\n\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>The saved chunking strategy. AUTO indicates automatic chunking. BY_SEPARATOR indicates chunking by separator. BY_LENGTH and BY_HEADING are returned only for compatibility with historical configurations. Only AUTO and BY_SEPARATOR are accepted when you create or update a configuration in the first phase.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("strategy")
        public String strategy;

        public static ListKnowledgeBasesResponseBodyItemsChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyItemsChunkConfiguration self = new ListKnowledgeBasesResponseBodyItemsChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public ListKnowledgeBasesResponseBodyItemsChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public ListKnowledgeBasesResponseBodyItemsChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public ListKnowledgeBasesResponseBodyItemsChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public ListKnowledgeBasesResponseBodyItemsChunkConfiguration setPreprocessRules(ListKnowledgeBasesResponseBodyItemsChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public ListKnowledgeBasesResponseBodyItemsChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public ListKnowledgeBasesResponseBodyItemsChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public ListKnowledgeBasesResponseBodyItemsChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class ListKnowledgeBasesResponseBodyItemsLastError extends TeaModel {
        /**
         * <p>The stable product error code. Internal task identifiers, stack traces, or storage addresses are not returned.</p>
         * 
         * <strong>example:</strong>
         * <p>ProcessingFailed</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The redacted error summary that can be displayed to users.</p>
         * 
         * <strong>example:</strong>
         * <p>File parsing failed</p>
         */
        @NameInMap("message")
        public String message;

        public static ListKnowledgeBasesResponseBodyItemsLastError build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyItemsLastError self = new ListKnowledgeBasesResponseBodyItemsLastError();
            return TeaModel.build(map, self);
        }

        public ListKnowledgeBasesResponseBodyItemsLastError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public ListKnowledgeBasesResponseBodyItemsLastError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

    public static class ListKnowledgeBasesResponseBodyItemsMetadataSchema extends TeaModel {
        /**
         * <p>The metadata field name of the knowledge base within the workspace. It must be unique within the same schema and must not use reserved system control fields.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>department</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The field type. Valid values: STRING, LONG, DOUBLE, BOOLEAN, and DATETIME. Uploaded and updated string values are parsed by the backend based on this type. Nested objects are not accepted.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>STRING</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The fixed value or system variable name. The following variables are supported: DOCUMENT_NAME, FILE_TYPE, FILE_SIZE, DOCUMENT_UPLOAD_TIME, SOURCE_TYPE, SOURCE_URI, and SOURCE_MODIFIED_TIME. DOCUMENT_* refers to the original asset in this API operation. The variable names are retained for EB compatibility.</p>
         * 
         * <strong>example:</strong>
         * <p>engineering</p>
         */
        @NameInMap("value")
        public String value;

        /**
         * <p>CONSTANT indicates a constant: if the value is not empty, a fixed value is used. If no value is configured, it is assigned during upload. SYSTEM_VARIABLE indicates that the value is generated by the system and must not be overwritten by the customer. The schema cannot be modified after creation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("valueMode")
        public String valueMode;

        public static ListKnowledgeBasesResponseBodyItemsMetadataSchema build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyItemsMetadataSchema self = new ListKnowledgeBasesResponseBodyItemsMetadataSchema();
            return TeaModel.build(map, self);
        }

        public ListKnowledgeBasesResponseBodyItemsMetadataSchema setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListKnowledgeBasesResponseBodyItemsMetadataSchema setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public ListKnowledgeBasesResponseBodyItemsMetadataSchema setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

        public ListKnowledgeBasesResponseBodyItemsMetadataSchema setValueMode(String valueMode) {
            this.valueMode = valueMode;
            return this;
        }
        public String getValueMode() {
            return this.valueMode;
        }

    }

    public static class ListKnowledgeBasesResponseBodyItemsSearchConfiguration extends TeaModel {
        /**
         * <p>KEYWORD indicates keyword retrieval. VECTOR indicates vector retrieval. HYBRID indicates hybrid retrieval. The request configuration takes precedence over the knowledge base configuration. If neither is configured, HYBRID is used to retrieve results.</p>
         * 
         * <strong>example:</strong>
         * <p>HYBRID</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>RRF indicates reciprocal rank fusion. WEIGHTED indicates weighted normalization fusion. This parameter takes effect only when the mode is HYBRID. Default value: RRF.</p>
         * 
         * <strong>example:</strong>
         * <p>RRF</p>
         */
        @NameInMap("rankAlgorithm")
        public String rankAlgorithm;

        /**
         * <p>This parameter applies to all three search modes. If explicitly specified in the request, it overrides this configuration. If neither is configured, the value is false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("rerankEnabled")
        public Boolean rerankEnabled;

        /**
         * <p>Supports qwen3-rerank, qwen3.7-text-rerank, gte-rerank-v2, and qwen3-vl-rerank. The request configuration takes precedence over this configuration. If neither is configured, qwen3-rerank is used.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-rerank</p>
         */
        @NameInMap("rerankModel")
        public String rerankModel;

        /**
         * <p>The k parameter for RRF. Default value: 60. The value must be greater than 0.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("rrfK")
        public Integer rrfK;

        /**
         * <p>A maximum of 100 results can be returned. The request configuration takes precedence over the knowledge base configuration. If neither is configured, 10 is used. The actual number of results may be less than this value after permission and release version filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("topK")
        public Integer topK;

        /**
         * <p>The vector path weight for WEIGHTED. Default value: 0.7. The keyword path weight is 1 minus this value.</p>
         * 
         * <strong>example:</strong>
         * <p>0.7</p>
         */
        @NameInMap("vectorWeight")
        public Double vectorWeight;

        public static ListKnowledgeBasesResponseBodyItemsSearchConfiguration build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyItemsSearchConfiguration self = new ListKnowledgeBasesResponseBodyItemsSearchConfiguration();
            return TeaModel.build(map, self);
        }

        public ListKnowledgeBasesResponseBodyItemsSearchConfiguration setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public ListKnowledgeBasesResponseBodyItemsSearchConfiguration setRankAlgorithm(String rankAlgorithm) {
            this.rankAlgorithm = rankAlgorithm;
            return this;
        }
        public String getRankAlgorithm() {
            return this.rankAlgorithm;
        }

        public ListKnowledgeBasesResponseBodyItemsSearchConfiguration setRerankEnabled(Boolean rerankEnabled) {
            this.rerankEnabled = rerankEnabled;
            return this;
        }
        public Boolean getRerankEnabled() {
            return this.rerankEnabled;
        }

        public ListKnowledgeBasesResponseBodyItemsSearchConfiguration setRerankModel(String rerankModel) {
            this.rerankModel = rerankModel;
            return this;
        }
        public String getRerankModel() {
            return this.rerankModel;
        }

        public ListKnowledgeBasesResponseBodyItemsSearchConfiguration setRrfK(Integer rrfK) {
            this.rrfK = rrfK;
            return this;
        }
        public Integer getRrfK() {
            return this.rrfK;
        }

        public ListKnowledgeBasesResponseBodyItemsSearchConfiguration setTopK(Integer topK) {
            this.topK = topK;
            return this;
        }
        public Integer getTopK() {
            return this.topK;
        }

        public ListKnowledgeBasesResponseBodyItemsSearchConfiguration setVectorWeight(Double vectorWeight) {
            this.vectorWeight = vectorWeight;
            return this;
        }
        public Double getVectorWeight() {
            return this.vectorWeight;
        }

    }

    public static class ListKnowledgeBasesResponseBodyItems extends TeaModel {
        /**
         * <p>The valid configuration with default values resolved. It only affects subsequently uploaded or explicitly reprocessed assets.</p>
         */
        @NameInMap("chunkConfiguration")
        public ListKnowledgeBasesResponseBodyItemsChunkConfiguration chunkConfiguration;

        /**
         * <p>The time in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-27T02:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>Product documentation</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The effective vector dimensions. Default value: 1024. It cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("embeddingDimension")
        public Integer embeddingDimension;

        /**
         * <p>The name of the effective model. It cannot be modified after creation. Default value: text-embedding-v4.</p>
         * 
         * <strong>example:</strong>
         * <p>text-embedding-v4</p>
         */
        @NameInMap("embeddingModel")
        public String embeddingModel;

        /**
         * <p>The stable knowledge base ID generated by the platform. It is persistently bound to the tenantId and workspaceId. Queries and modifications must verify all three IDs simultaneously. Access based solely on the knowledge base ID is not allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-001</p>
         */
        @NameInMap("knowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>The redacted error summary for failed lifecycle operations.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("lastError")
        public ListKnowledgeBasesResponseBodyItemsLastError lastError;

        /**
         * <p>The metadata schema is determined during creation and cannot be modified afterward. It includes constant or system variable configurations.</p>
         */
        @NameInMap("metadataSchema")
        public java.util.List<ListKnowledgeBasesResponseBodyItemsMetadataSchema> metadataSchema;

        /**
         * <p>The display name of the knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>product-docs</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The region where the knowledge base is located. This is consistent with the associated workspace and is maintained by the server.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The valid search configuration with platform default values resolved. It can be overridden by a single search request.</p>
         */
        @NameInMap("searchConfiguration")
        public ListKnowledgeBasesResponseBodyItemsSearchConfiguration searchConfiguration;

        /**
         * <p>You can call the GetKnowledgeBase and ListKnowledgeBases operations to query the creation progress. Creating indicates that the knowledge base is being created. Active indicates that the knowledge base is created. CreateFailed indicates that the creation failed. A deletion acceptance response may return Deleting, DeleteFailed, or Deleted. After a deletion request is accepted, GetKnowledgeBase indicates that the resource does not exist, ListKnowledgeBases no longer displays the resource, and the system continues to clean up the resource in the background. For the cause of a creation failure, see lastError.</p>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The read-only tenant ownership. It is resolved by Magic based on the trusted gateway call identity and bound during creation. It is consistent with the tenant of the workspace to which the knowledge base belongs. Client-specified or modified values are not accepted.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("tenantId")
        public String tenantId;

        /**
         * <p>The time in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-27T02:05:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        /**
         * <p>The AgentCore workspace to which the resource belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-001</p>
         */
        @NameInMap("workspaceId")
        public String workspaceId;

        public static ListKnowledgeBasesResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyItems self = new ListKnowledgeBasesResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListKnowledgeBasesResponseBodyItems setChunkConfiguration(ListKnowledgeBasesResponseBodyItemsChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public ListKnowledgeBasesResponseBodyItemsChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public ListKnowledgeBasesResponseBodyItems setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListKnowledgeBasesResponseBodyItems setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListKnowledgeBasesResponseBodyItems setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        public ListKnowledgeBasesResponseBodyItems setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

        public ListKnowledgeBasesResponseBodyItems setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public ListKnowledgeBasesResponseBodyItems setLastError(ListKnowledgeBasesResponseBodyItemsLastError lastError) {
            this.lastError = lastError;
            return this;
        }
        public ListKnowledgeBasesResponseBodyItemsLastError getLastError() {
            return this.lastError;
        }

        public ListKnowledgeBasesResponseBodyItems setMetadataSchema(java.util.List<ListKnowledgeBasesResponseBodyItemsMetadataSchema> metadataSchema) {
            this.metadataSchema = metadataSchema;
            return this;
        }
        public java.util.List<ListKnowledgeBasesResponseBodyItemsMetadataSchema> getMetadataSchema() {
            return this.metadataSchema;
        }

        public ListKnowledgeBasesResponseBodyItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListKnowledgeBasesResponseBodyItems setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListKnowledgeBasesResponseBodyItems setSearchConfiguration(ListKnowledgeBasesResponseBodyItemsSearchConfiguration searchConfiguration) {
            this.searchConfiguration = searchConfiguration;
            return this;
        }
        public ListKnowledgeBasesResponseBodyItemsSearchConfiguration getSearchConfiguration() {
            return this.searchConfiguration;
        }

        public ListKnowledgeBasesResponseBodyItems setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListKnowledgeBasesResponseBodyItems setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

        public ListKnowledgeBasesResponseBodyItems setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public ListKnowledgeBasesResponseBodyItems setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
