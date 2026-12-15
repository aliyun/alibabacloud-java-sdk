// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateKnowledgeBaseResponseBody extends TeaModel {
    /**
     * <p>The stable result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The details of the knowledge base in the creation process, including tenant ownership, status, and lastError. Call GetKnowledgeBase or ListKnowledgeBases to query the creation result.</p>
     */
    @NameInMap("data")
    public CreateKnowledgeBaseResponseBodyData data;

    /**
     * <p>The actual HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The description of the data masking result.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request tracking ID.</p>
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

    public static CreateKnowledgeBaseResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateKnowledgeBaseResponseBody self = new CreateKnowledgeBaseResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateKnowledgeBaseResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateKnowledgeBaseResponseBody setData(CreateKnowledgeBaseResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateKnowledgeBaseResponseBodyData getData() {
        return this.data;
    }

    public CreateKnowledgeBaseResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CreateKnowledgeBaseResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateKnowledgeBaseResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateKnowledgeBaseResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CreateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules extends TeaModel {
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

        public static CreateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules self = new CreateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public CreateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class CreateKnowledgeBaseResponseBodyDataChunkConfiguration extends TeaModel {
        /**
         * <p>The heading level. This parameter is required when the strategy is BY_HEADING, and the valid values range from 1 to 6. Headings at or above this level are used as boundaries. Deeper headings are retained in the body text. Overlong sections fall back to paragraph or sentence splitting. Documents without headings fall back to intelligent chunking. This parameter is ignored for other strategies and is verified by the backend according to the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>The maximum chunk size. Valid values: 1 to 6000 characters. This uses the character length metric of EB, not the token count. If omitted, the server-side default value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>The overlap size. This parameter takes effect only when the strategy is BY_LENGTH. The unit is characters, and the default value is 0. The valid value must be greater than or equal to 0 and less than the valid maxChunkSize. The total length after overlapping must not exceed the maximum chunk size. This parameter is ignored for other strategies and is verified by the backend according to the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>40</p>
         */
        @NameInMap("overlapSize")
        public Integer overlapSize;

        /**
         * <p>The text preprocessing rules before chunking.</p>
         */
        @NameInMap("preprocessRules")
        public CreateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>The separator. This parameter is required and cannot be empty when the strategy is BY_SEPARATOR. It matches the literal string as a whole and does not use regular expressions. This parameter is ignored for other strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>\n\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>The chunking strategy. AUTO indicates automatic chunking, and BY_SEPARATOR indicates chunking by separator. BY_LENGTH and BY_HEADING are returned only for compatibility with historical configurations. When creating or updating a configuration, only AUTO and BY_SEPARATOR are accepted in the first phase.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("strategy")
        public String strategy;

        public static CreateKnowledgeBaseResponseBodyDataChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseResponseBodyDataChunkConfiguration self = new CreateKnowledgeBaseResponseBodyDataChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseResponseBodyDataChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public CreateKnowledgeBaseResponseBodyDataChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public CreateKnowledgeBaseResponseBodyDataChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public CreateKnowledgeBaseResponseBodyDataChunkConfiguration setPreprocessRules(CreateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public CreateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public CreateKnowledgeBaseResponseBodyDataChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public CreateKnowledgeBaseResponseBodyDataChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class CreateKnowledgeBaseResponseBodyDataEncryption extends TeaModel {
        /**
         * <p>The version of the verified coverage inventory.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-customer-envelope-index-v1</p>
         */
        @NameInMap("coverageVersion")
        public String coverageVersion;

        /**
         * <p>The key status returned by the current key usage probe. Valid values: AVAILABLE, ACCESS_DENIED, KEY_DISABLED, KEY_PENDING_DELETION, KEY_NOT_FOUND, and DEPENDENCY_UNAVAILABLE. If real-time probing is not performed, the value is PENDING_VERIFICATION.</p>
         * 
         * <strong>example:</strong>
         * <p>AVAILABLE</p>
         */
        @NameInMap("keyStatus")
        public String keyStatus;

        /**
         * <p>The masked key ID returned for identification only.</p>
         * 
         * <strong>example:</strong>
         * <p>****b1c2d3</p>
         */
        @NameInMap("maskedKeyId")
        public String maskedKeyId;

        /**
         * <p>Valid values: NONE: Resource-level KMS encryption is disabled. PLATFORM_MANAGED: Platform-managed encryption is used. CUSTOMER_MANAGED: A customer-managed key is used.</p>
         * 
         * <strong>example:</strong>
         * <p>CUSTOMER_MANAGED</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>Specifies whether protected processing is enabled for the resource. The key is still verified before processing.</p>
         */
        @NameInMap("protectedProcessingEnabled")
        public Boolean protectedProcessingEnabled;

        /**
         * <p>Specifies whether the published versions of the knowledge base can be queried through existing search endpoints. This is independent of the verification status of the physical encryption for index replicas.</p>
         */
        @NameInMap("protectedSearchEnabled")
        public Boolean protectedSearchEnabled;

        /**
         * <p>This field is omitted when the mode is NONE. Valid values: UNVERIFIED: Coverage is pending verification. ORIGINALS_ONLY: Only original files are covered. ORIGINALS_AND_PROCESSING: Original files and processed artifacts are covered. OTS_BASE_TABLES_AND_OSS_BUCKET: Default encryption configuration for Tablestore base tables and OSS buckets is applied.</p>
         * 
         * <strong>example:</strong>
         * <p>ORIGINALS_ONLY</p>
         */
        @NameInMap("scope")
        public String scope;

        public static CreateKnowledgeBaseResponseBodyDataEncryption build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseResponseBodyDataEncryption self = new CreateKnowledgeBaseResponseBodyDataEncryption();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseResponseBodyDataEncryption setCoverageVersion(String coverageVersion) {
            this.coverageVersion = coverageVersion;
            return this;
        }
        public String getCoverageVersion() {
            return this.coverageVersion;
        }

        public CreateKnowledgeBaseResponseBodyDataEncryption setKeyStatus(String keyStatus) {
            this.keyStatus = keyStatus;
            return this;
        }
        public String getKeyStatus() {
            return this.keyStatus;
        }

        public CreateKnowledgeBaseResponseBodyDataEncryption setMaskedKeyId(String maskedKeyId) {
            this.maskedKeyId = maskedKeyId;
            return this;
        }
        public String getMaskedKeyId() {
            return this.maskedKeyId;
        }

        public CreateKnowledgeBaseResponseBodyDataEncryption setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public CreateKnowledgeBaseResponseBodyDataEncryption setProtectedProcessingEnabled(Boolean protectedProcessingEnabled) {
            this.protectedProcessingEnabled = protectedProcessingEnabled;
            return this;
        }
        public Boolean getProtectedProcessingEnabled() {
            return this.protectedProcessingEnabled;
        }

        public CreateKnowledgeBaseResponseBodyDataEncryption setProtectedSearchEnabled(Boolean protectedSearchEnabled) {
            this.protectedSearchEnabled = protectedSearchEnabled;
            return this;
        }
        public Boolean getProtectedSearchEnabled() {
            return this.protectedSearchEnabled;
        }

        public CreateKnowledgeBaseResponseBodyDataEncryption setScope(String scope) {
            this.scope = scope;
            return this;
        }
        public String getScope() {
            return this.scope;
        }

    }

    public static class CreateKnowledgeBaseResponseBodyDataLastError extends TeaModel {
        /**
         * <p>The stable product error code. Internal task identifiers, stack traces, or storage addresses are not returned.</p>
         * 
         * <strong>example:</strong>
         * <p>ProcessingFailed</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The masked error summary that can be displayed to users.</p>
         * 
         * <strong>example:</strong>
         * <p>File parsing failed</p>
         */
        @NameInMap("message")
        public String message;

        public static CreateKnowledgeBaseResponseBodyDataLastError build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseResponseBodyDataLastError self = new CreateKnowledgeBaseResponseBodyDataLastError();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseResponseBodyDataLastError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public CreateKnowledgeBaseResponseBodyDataLastError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

    public static class CreateKnowledgeBaseResponseBodyDataMetadataSchema extends TeaModel {
        /**
         * <p>The name of the metadata field for the knowledge base within the workspace. It must be unique within the same schema and cannot occupy system control fields.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>department</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The field type. Valid values: STRING, LONG, DOUBLE, BOOLEAN, or DATETIME. Uploaded and updated string values are parsed by the backend according to this type. Nested objects are not accepted.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>STRING</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The fixed value or system variable name. The following variables are retained: DOCUMENT_NAME, FILE_TYPE, FILE_SIZE, DOCUMENT_UPLOAD_TIME, SOURCE_TYPE, SOURCE_URI, and SOURCE_MODIFIED_TIME. DOCUMENT_* refers to the original asset in this operation, and the variable names are retained for EB compatibility.</p>
         * 
         * <strong>example:</strong>
         * <p>engineering</p>
         */
        @NameInMap("value")
        public String value;

        /**
         * <p>The value mode. CONSTANT indicates a constant value. If the value is not empty, the system uses a fixed value. If you do not configure a value, the system assigns it during upload. SYSTEM_VARIABLE indicates a system-generated value that you cannot overwrite. You cannot modify the schema after creation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("valueMode")
        public String valueMode;

        public static CreateKnowledgeBaseResponseBodyDataMetadataSchema build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseResponseBodyDataMetadataSchema self = new CreateKnowledgeBaseResponseBodyDataMetadataSchema();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseResponseBodyDataMetadataSchema setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateKnowledgeBaseResponseBodyDataMetadataSchema setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public CreateKnowledgeBaseResponseBodyDataMetadataSchema setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

        public CreateKnowledgeBaseResponseBodyDataMetadataSchema setValueMode(String valueMode) {
            this.valueMode = valueMode;
            return this;
        }
        public String getValueMode() {
            return this.valueMode;
        }

    }

    public static class CreateKnowledgeBaseResponseBodyDataSearchConfiguration extends TeaModel {
        /**
         * <p>KEYWORD indicates keyword retrieval, VECTOR indicates vector retrieval, and HYBRID indicates hybrid retrieval. The request configuration takes precedence over the knowledge base configuration. If neither is configured, HYBRID is used.</p>
         * 
         * <strong>example:</strong>
         * <p>HYBRID</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>The fusion algorithm. RRF indicates reciprocal rank fusion, and WEIGHTED indicates weighted normalization fusion. This parameter takes effect only when the search mode is HYBRID. The default value is RRF.</p>
         * 
         * <strong>example:</strong>
         * <p>RRF</p>
         */
        @NameInMap("rankAlgorithm")
        public String rankAlgorithm;

        /**
         * <p>Specifies whether to enable reranking by default. This parameter applies to all three search modes. The value specified in the request overrides this configuration. If neither is specified, the default value is false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("rerankEnabled")
        public Boolean rerankEnabled;

        /**
         * <p>The reranking model. Supported models include qwen3-rerank, qwen3.7-text-rerank, gte-rerank-v2, and qwen3-vl-rerank. The value specified in the request takes precedence over this configuration. If neither is specified, qwen3-rerank is used.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-rerank</p>
         */
        @NameInMap("rerankModel")
        public String rerankModel;

        /**
         * <p>The k parameter for RRF. The default value is 60. The value must be greater than 0.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("rrfK")
        public Integer rrfK;

        /**
         * <p>The default number of results to return. A maximum of 100 results can be returned. The value specified in the request takes precedence over the knowledge base configuration. If neither is specified, 10 is used. The actual number of returned results may be less than this value after permission and published version filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("topK")
        public Integer topK;

        /**
         * <p>The vector path weight for WEIGHTED. The default value is 0.7. The keyword path weight is 1 minus this value.</p>
         * 
         * <strong>example:</strong>
         * <p>0.7</p>
         */
        @NameInMap("vectorWeight")
        public Double vectorWeight;

        public static CreateKnowledgeBaseResponseBodyDataSearchConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseResponseBodyDataSearchConfiguration self = new CreateKnowledgeBaseResponseBodyDataSearchConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseResponseBodyDataSearchConfiguration setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public CreateKnowledgeBaseResponseBodyDataSearchConfiguration setRankAlgorithm(String rankAlgorithm) {
            this.rankAlgorithm = rankAlgorithm;
            return this;
        }
        public String getRankAlgorithm() {
            return this.rankAlgorithm;
        }

        public CreateKnowledgeBaseResponseBodyDataSearchConfiguration setRerankEnabled(Boolean rerankEnabled) {
            this.rerankEnabled = rerankEnabled;
            return this;
        }
        public Boolean getRerankEnabled() {
            return this.rerankEnabled;
        }

        public CreateKnowledgeBaseResponseBodyDataSearchConfiguration setRerankModel(String rerankModel) {
            this.rerankModel = rerankModel;
            return this;
        }
        public String getRerankModel() {
            return this.rerankModel;
        }

        public CreateKnowledgeBaseResponseBodyDataSearchConfiguration setRrfK(Integer rrfK) {
            this.rrfK = rrfK;
            return this;
        }
        public Integer getRrfK() {
            return this.rrfK;
        }

        public CreateKnowledgeBaseResponseBodyDataSearchConfiguration setTopK(Integer topK) {
            this.topK = topK;
            return this;
        }
        public Integer getTopK() {
            return this.topK;
        }

        public CreateKnowledgeBaseResponseBodyDataSearchConfiguration setVectorWeight(Double vectorWeight) {
            this.vectorWeight = vectorWeight;
            return this;
        }
        public Double getVectorWeight() {
            return this.vectorWeight;
        }

    }

    public static class CreateKnowledgeBaseResponseBodyData extends TeaModel {
        /**
         * <p>The valid configuration with parsed default values. This only affects subsequently newly uploaded or explicitly reprocessed assets.</p>
         */
        @NameInMap("chunkConfiguration")
        public CreateKnowledgeBaseResponseBodyDataChunkConfiguration chunkConfiguration;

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
         * <p>The actual effective vector dimensions. Default value: 1024. It cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("embeddingDimension")
        public Integer embeddingDimension;

        /**
         * <p>The actual effective model name. It cannot be modified after creation. Default value: text-embedding-v4.</p>
         * 
         * <strong>example:</strong>
         * <p>text-embedding-v4</p>
         */
        @NameInMap("embeddingModel")
        public String embeddingModel;

        /**
         * <p>The masked configuration and status of the knowledge base with customer-managed keys.</p>
         */
        @NameInMap("encryption")
        public CreateKnowledgeBaseResponseBodyDataEncryption encryption;

        /**
         * <p>The stable knowledge base ID generated by the platform, which is persistently bound to the tenantId and workspaceId. Queries and modifications must verify all three identifiers simultaneously. Access based solely on the ID is not allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-001</p>
         */
        @NameInMap("knowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>The masked error summary returned when a lifecycle operation fails.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("lastError")
        public CreateKnowledgeBaseResponseBodyDataLastError lastError;

        /**
         * <p>The metadata schema determined during creation. It cannot be modified after creation and includes constant or system variable configurations.</p>
         */
        @NameInMap("metadataSchema")
        public java.util.List<CreateKnowledgeBaseResponseBodyDataMetadataSchema> metadataSchema;

        /**
         * <p>The display name of the knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>product-docs</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The region where the knowledge base is located. This is consistent with the region of the workspace to which it belongs and is maintained by the server.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The valid search configuration with parsed platform default values, which can be overridden by a single search request.</p>
         */
        @NameInMap("searchConfiguration")
        public CreateKnowledgeBaseResponseBodyDataSearchConfiguration searchConfiguration;

        /**
         * <p>You can call GetKnowledgeBase and ListKnowledgeBases to query the creation progress: Creating indicates that the creation is in progress, Active indicates that the creation is successful, and CreateFailed indicates that the creation failed. The deletion acceptance response may return Deleting, DeleteFailed, or Deleted. After a deletion is accepted, GetKnowledgeBase returns that the resource does not exist, ListKnowledgeBases no longer displays the resource, and the backend continues to clean up the resource. For the cause of a creation failure, see lastError.</p>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The read-only tenant ownership. Magic parses the identity from the trusted gateway call and binds it during creation. It matches the tenant of the associated workspace and cannot be specified or modified by the client.</p>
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

        public static CreateKnowledgeBaseResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseResponseBodyData self = new CreateKnowledgeBaseResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseResponseBodyData setChunkConfiguration(CreateKnowledgeBaseResponseBodyDataChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public CreateKnowledgeBaseResponseBodyDataChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public CreateKnowledgeBaseResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public CreateKnowledgeBaseResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateKnowledgeBaseResponseBodyData setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        public CreateKnowledgeBaseResponseBodyData setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

        public CreateKnowledgeBaseResponseBodyData setEncryption(CreateKnowledgeBaseResponseBodyDataEncryption encryption) {
            this.encryption = encryption;
            return this;
        }
        public CreateKnowledgeBaseResponseBodyDataEncryption getEncryption() {
            return this.encryption;
        }

        public CreateKnowledgeBaseResponseBodyData setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public CreateKnowledgeBaseResponseBodyData setLastError(CreateKnowledgeBaseResponseBodyDataLastError lastError) {
            this.lastError = lastError;
            return this;
        }
        public CreateKnowledgeBaseResponseBodyDataLastError getLastError() {
            return this.lastError;
        }

        public CreateKnowledgeBaseResponseBodyData setMetadataSchema(java.util.List<CreateKnowledgeBaseResponseBodyDataMetadataSchema> metadataSchema) {
            this.metadataSchema = metadataSchema;
            return this;
        }
        public java.util.List<CreateKnowledgeBaseResponseBodyDataMetadataSchema> getMetadataSchema() {
            return this.metadataSchema;
        }

        public CreateKnowledgeBaseResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateKnowledgeBaseResponseBodyData setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public CreateKnowledgeBaseResponseBodyData setSearchConfiguration(CreateKnowledgeBaseResponseBodyDataSearchConfiguration searchConfiguration) {
            this.searchConfiguration = searchConfiguration;
            return this;
        }
        public CreateKnowledgeBaseResponseBodyDataSearchConfiguration getSearchConfiguration() {
            return this.searchConfiguration;
        }

        public CreateKnowledgeBaseResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public CreateKnowledgeBaseResponseBodyData setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

        public CreateKnowledgeBaseResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public CreateKnowledgeBaseResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
