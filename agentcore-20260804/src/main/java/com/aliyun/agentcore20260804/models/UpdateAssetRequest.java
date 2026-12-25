// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateAssetRequest extends TeaModel {
    /**
     * <p>At least one of the following fields must be provided: name, enabled, metadata, or chunkConfiguration.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public UpdateAssetRequestBody body;

    public static UpdateAssetRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAssetRequest self = new UpdateAssetRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAssetRequest setBody(UpdateAssetRequestBody body) {
        this.body = body;
        return this;
    }
    public UpdateAssetRequestBody getBody() {
        return this.body;
    }

    public static class UpdateAssetRequestBodyChunkConfigurationPreprocessRules extends TeaModel {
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

        public static UpdateAssetRequestBodyChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            UpdateAssetRequestBodyChunkConfigurationPreprocessRules self = new UpdateAssetRequestBodyChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public UpdateAssetRequestBodyChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public UpdateAssetRequestBodyChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class UpdateAssetRequestBodyChunkConfiguration extends TeaModel {
        /**
         * <p>Required for the BY_HEADING strategy. The value ranges from 1 to 6. Headings at or above this level are used as boundaries. Deeper headings are retained in the text. Overlong sections fall back to paragraph or sentence chunking. Documents without headings fall back to intelligent chunking. This field is ignored for other strategies and is validated by the backend according to the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>The maximum chunk size ranges from 1 to 6000 characters. This follows the character length metric of EB and is not the number of tokens. If omitted, the server default value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>Valid only for the BY_LENGTH strategy. The unit is characters, and the default value is 0. The valid value must be greater than or equal to 0 and less than the valid maxChunkSize. The total length after overlapping must not exceed the maximum chunk size. This field is ignored for other strategies and is validated by the backend according to the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>40</p>
         */
        @NameInMap("overlapSize")
        public Integer overlapSize;

        /**
         * <p>The text preprocessing rules applied before chunking.</p>
         */
        @NameInMap("preprocessRules")
        public UpdateAssetRequestBodyChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>Required and non-empty when the strategy is BY_SEPARATOR. The separator is matched as a whole literal string without using regular expressions. This field is ignored for other strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>\n\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>The saved chunking strategy. AUTO indicates automatic chunking, and BY_SEPARATOR indicates chunking by separator. BY_LENGTH and BY_HEADING are returned only for compatibility with historical configurations. When creating or updating a configuration in the first phase, only AUTO and BY_SEPARATOR are accepted.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("strategy")
        public String strategy;

        public static UpdateAssetRequestBodyChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            UpdateAssetRequestBodyChunkConfiguration self = new UpdateAssetRequestBodyChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public UpdateAssetRequestBodyChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public UpdateAssetRequestBodyChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public UpdateAssetRequestBodyChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public UpdateAssetRequestBodyChunkConfiguration setPreprocessRules(UpdateAssetRequestBodyChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public UpdateAssetRequestBodyChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public UpdateAssetRequestBodyChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public UpdateAssetRequestBodyChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class UpdateAssetRequestBodyMetadata extends TeaModel {
        /**
         * <p>The name of the field declared in metadataSchema. The field name must be unique within the same request. Fixed value and system variable fields are generated by the server and cannot be overwritten by customers.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>department</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The string parsed according to the schema type. If omitted or empty during upload, it indicates that no value is assigned and the field is populated by the schema. In UpdateAsset, if the value is omitted, null, or an empty string, the key is deleted. Unsubmitted keys remain unchanged. For DATETIME, ISO 8601 format with time zone, yyyy-MM-dd HH:mm:ss, or yyyy-MM-dd is accepted.</p>
         * 
         * <strong>example:</strong>
         * <p>engineering</p>
         */
        @NameInMap("value")
        public String value;

        public static UpdateAssetRequestBodyMetadata build(java.util.Map<String, ?> map) throws Exception {
            UpdateAssetRequestBodyMetadata self = new UpdateAssetRequestBodyMetadata();
            return TeaModel.build(map, self);
        }

        public UpdateAssetRequestBodyMetadata setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public UpdateAssetRequestBodyMetadata setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class UpdateAssetRequestBody extends TeaModel {
        /**
         * <p>In the first phase, only AUTO and BY_SEPARATOR are supported. The maxChunkSize ranges from 1 to 6000 characters. In the UPLOADING state, only the configuration snapshot is updated and used after the upload is confirmed. In the COMPLETED state, the asset is asynchronously reparsed, chunked, and vectorized according to the new policy. Rebuilt chunks overwrite manual text and start/stop modifications. Retries are not supported in the FAILED state. The PENDING, PROCESSING, DELETING, and DELETED states also return InvalidAssetState. Before asynchronous processing succeeds and conditional publication occurs, old results must still pass validation for current permissions, enabled status, and deletion status. If enabled=false is included in the same request, regular reading is stopped immediately.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;strategy&quot;:&quot;AUTO&quot;,&quot;maxChunkSize&quot;:1000}</p>
         */
        @NameInMap("chunkConfiguration")
        public UpdateAssetRequestBodyChunkConfiguration chunkConfiguration;

        /**
         * <p>Specifies whether the asset is enabled. If set to false, the asset is excluded from regular viewing, retrieval, and downloading.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>Only fields declared in metadataSchema are allowed. Fields are incrementally merged by key, and unprovided keys are retained. If a value is omitted, null, or an empty string, the key is deleted. An empty array does not modify any keys. Fixed value or system variable fields cannot be overwritten or deleted by customers, and the backend rejects such modifications. Changes that affect retrieval projections are published with a new generation. Before publication, old results are still validated against current permissions, enabled status, and deletion status. When submitted together with chunkConfiguration, new chunks use the merged metadata.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;key&quot;:&quot;category&quot;,&quot;value&quot;:&quot;manual&quot;}]</p>
         */
        @NameInMap("metadata")
        public java.util.List<UpdateAssetRequestBodyMetadata> metadata;

        /**
         * <p>The updated display name. The maximum length is 255 characters. The original content is not changed.</p>
         * 
         * <strong>example:</strong>
         * <p>Product user guide</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>Replaces all tags of the current asset. A maximum of 64 tags are allowed. Each tag must be 1 to 128 characters in length. Duplicate tags are deduplicated. If this field is omitted, the existing tags are retained. If an empty array is provided, all tags are cleared. Before new results are published, the original tags are used.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;设备维护&quot;]</p>
         */
        @NameInMap("tags")
        public java.util.List<String> tags;

        public static UpdateAssetRequestBody build(java.util.Map<String, ?> map) throws Exception {
            UpdateAssetRequestBody self = new UpdateAssetRequestBody();
            return TeaModel.build(map, self);
        }

        public UpdateAssetRequestBody setChunkConfiguration(UpdateAssetRequestBodyChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public UpdateAssetRequestBodyChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public UpdateAssetRequestBody setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public UpdateAssetRequestBody setMetadata(java.util.List<UpdateAssetRequestBodyMetadata> metadata) {
            this.metadata = metadata;
            return this;
        }
        public java.util.List<UpdateAssetRequestBodyMetadata> getMetadata() {
            return this.metadata;
        }

        public UpdateAssetRequestBody setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateAssetRequestBody setTags(java.util.List<String> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<String> getTags() {
            return this.tags;
        }

    }

}
