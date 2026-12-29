// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class GetContextDatabaseSyncJobResponseBody extends TeaModel {
    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample value</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The returned data.</p>
     */
    @NameInMap("Data")
    public GetContextDatabaseSyncJobResponseBodyData data;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("HttpStatusCode")
    public Long httpStatusCode;

    /**
     * <p>The message.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample value</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>id-001</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetContextDatabaseSyncJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetContextDatabaseSyncJobResponseBody self = new GetContextDatabaseSyncJobResponseBody();
        return TeaModel.build(map, self);
    }

    public GetContextDatabaseSyncJobResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetContextDatabaseSyncJobResponseBody setData(GetContextDatabaseSyncJobResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetContextDatabaseSyncJobResponseBodyData getData() {
        return this.data;
    }

    public GetContextDatabaseSyncJobResponseBody setHttpStatusCode(Long httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Long getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetContextDatabaseSyncJobResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetContextDatabaseSyncJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetContextDatabaseSyncJobResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetContextDatabaseSyncJobResponseBodyDataFilters extends TeaModel {
        /**
         * <p>The list of exclusion rules.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;/Archived documents&quot;]</p>
         */
        @NameInMap("Exclude")
        public java.util.List<String> exclude;

        /**
         * <p>The list of excluded document IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;doc-as1llqmkol****&quot;]</p>
         */
        @NameInMap("ExcludedDocumentIds")
        public java.util.List<String> excludedDocumentIds;

        /**
         * <p>The list of inclusion rules.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;/R&amp;D documents&quot;]</p>
         */
        @NameInMap("Include")
        public java.util.List<String> include;

        /**
         * <p>The size limit in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>2147483648</p>
         */
        @NameInMap("SizeLimit")
        public Long sizeLimit;

        /**
         * <p>The list of allowed document types.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;docx&quot;, &quot;pdf&quot;]</p>
         */
        @NameInMap("TypeAllowlist")
        public java.util.List<String> typeAllowlist;

        public static GetContextDatabaseSyncJobResponseBodyDataFilters build(java.util.Map<String, ?> map) throws Exception {
            GetContextDatabaseSyncJobResponseBodyDataFilters self = new GetContextDatabaseSyncJobResponseBodyDataFilters();
            return TeaModel.build(map, self);
        }

        public GetContextDatabaseSyncJobResponseBodyDataFilters setExclude(java.util.List<String> exclude) {
            this.exclude = exclude;
            return this;
        }
        public java.util.List<String> getExclude() {
            return this.exclude;
        }

        public GetContextDatabaseSyncJobResponseBodyDataFilters setExcludedDocumentIds(java.util.List<String> excludedDocumentIds) {
            this.excludedDocumentIds = excludedDocumentIds;
            return this;
        }
        public java.util.List<String> getExcludedDocumentIds() {
            return this.excludedDocumentIds;
        }

        public GetContextDatabaseSyncJobResponseBodyDataFilters setInclude(java.util.List<String> include) {
            this.include = include;
            return this;
        }
        public java.util.List<String> getInclude() {
            return this.include;
        }

        public GetContextDatabaseSyncJobResponseBodyDataFilters setSizeLimit(Long sizeLimit) {
            this.sizeLimit = sizeLimit;
            return this;
        }
        public Long getSizeLimit() {
            return this.sizeLimit;
        }

        public GetContextDatabaseSyncJobResponseBodyDataFilters setTypeAllowlist(java.util.List<String> typeAllowlist) {
            this.typeAllowlist = typeAllowlist;
            return this;
        }
        public java.util.List<String> getTypeAllowlist() {
            return this.typeAllowlist;
        }

    }

    public static class GetContextDatabaseSyncJobResponseBodyDataJobConfigNodeSync extends TeaModel {
        /**
         * <p>The source deletion policy. Valid values:</p>
         * <ul>
         * <li>keep: Retains the content on the target side after the source node is deleted.</li>
         * <li>delete-confirmed: Synchronously deletes the corresponding content on the target side after confirming that the source is deleted.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>keep</p>
         */
        @NameInMap("SourceDeletion")
        public String sourceDeletion;

        /**
         * <p>The structure conflict policy on the target side. Valid values:</p>
         * <ul>
         * <li>preserve-user: Retains the node names or locations modified by users on the target side without overwriting them with source values.</li>
         * <li>source-wins: Overwrites target values with source values.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>preserve-user</p>
         */
        @NameInMap("StructureConflict")
        public String structureConflict;

        /**
         * <p>The directory structure mode. Valid values:</p>
         * <ul>
         * <li>flat: Does not retain the source directory hierarchy and writes documents directly to the target knowledge base.</li>
         * <li>source-tree: Creates a folder hierarchy in the target knowledge base based on the source directory structure.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>source-tree</p>
         */
        @NameInMap("StructureMode")
        public String structureMode;

        public static GetContextDatabaseSyncJobResponseBodyDataJobConfigNodeSync build(java.util.Map<String, ?> map) throws Exception {
            GetContextDatabaseSyncJobResponseBodyDataJobConfigNodeSync self = new GetContextDatabaseSyncJobResponseBodyDataJobConfigNodeSync();
            return TeaModel.build(map, self);
        }

        public GetContextDatabaseSyncJobResponseBodyDataJobConfigNodeSync setSourceDeletion(String sourceDeletion) {
            this.sourceDeletion = sourceDeletion;
            return this;
        }
        public String getSourceDeletion() {
            return this.sourceDeletion;
        }

        public GetContextDatabaseSyncJobResponseBodyDataJobConfigNodeSync setStructureConflict(String structureConflict) {
            this.structureConflict = structureConflict;
            return this;
        }
        public String getStructureConflict() {
            return this.structureConflict;
        }

        public GetContextDatabaseSyncJobResponseBodyDataJobConfigNodeSync setStructureMode(String structureMode) {
            this.structureMode = structureMode;
            return this;
        }
        public String getStructureMode() {
            return this.structureMode;
        }

    }

    public static class GetContextDatabaseSyncJobResponseBodyDataJobConfig extends TeaModel {
        /**
         * <p>The source directory node synchronization configuration.</p>
         */
        @NameInMap("NodeSync")
        public GetContextDatabaseSyncJobResponseBodyDataJobConfigNodeSync nodeSync;

        public static GetContextDatabaseSyncJobResponseBodyDataJobConfig build(java.util.Map<String, ?> map) throws Exception {
            GetContextDatabaseSyncJobResponseBodyDataJobConfig self = new GetContextDatabaseSyncJobResponseBodyDataJobConfig();
            return TeaModel.build(map, self);
        }

        public GetContextDatabaseSyncJobResponseBodyDataJobConfig setNodeSync(GetContextDatabaseSyncJobResponseBodyDataJobConfigNodeSync nodeSync) {
            this.nodeSync = nodeSync;
            return this;
        }
        public GetContextDatabaseSyncJobResponseBodyDataJobConfigNodeSync getNodeSync() {
            return this.nodeSync;
        }

    }

    public static class GetContextDatabaseSyncJobResponseBodyData extends TeaModel {
        /**
         * <p>The reason for automatic pause.</p>
         * 
         * <strong>example:</strong>
         * <p>3 consecutive run failures</p>
         */
        @NameInMap("AutoPauseReason")
        public String autoPauseReason;

        /**
         * <p>Indicates whether the task is automatically paused.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("AutoPaused")
        public Boolean autoPaused;

        /**
         * <p>The configuration version number.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("ConfigVersion")
        public Integer configVersion;

        /**
         * <p>The custom metadata mapping part of the task. It is a JSON string where the keys are metadata field names. This field is not returned if it is not configured.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Document title&quot;:{&quot;from&quot;:&quot;source.title&quot;}}</p>
         */
        @NameInMap("CustomMetadataMapping")
        public String customMetadataMapping;

        /**
         * <p>Indicates whether the task is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Enabled")
        public Boolean enabled;

        /**
         * <p>The filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;include&quot;:[&quot;/R&amp;D documents/<strong>&quot;],&quot;exclude&quot;:[&quot;/Archived documents/</strong>&quot;],&quot;excludedDocumentIds&quot;:[],&quot;sizeLimit&quot;:2147483648,&quot;typeAllowlist&quot;:[&quot;docx&quot;,&quot;pdf&quot;]}</p>
         */
        @NameInMap("Filters")
        public GetContextDatabaseSyncJobResponseBodyDataFilters filters;

        /**
         * <p>The job ID, which is a system-generated UUID.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440000</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The currently effective configuration of the task, which currently only includes nodeSync.</p>
         */
        @NameInMap("JobConfig")
        public GetContextDatabaseSyncJobResponseBodyDataJobConfig jobConfig;

        /**
         * <p>The target knowledge base ID.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-as1llqmkol****</p>
         */
        @NameInMap("KnowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>The complete metadata mapping that finally takes effect for the task, which is the result of merging the source default mapping and the custom mapping. It is a JSON string where the keys are metadata field names.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Source platform&quot;:&quot;Feishu&quot;,&quot;create_timestamp&quot;:{&quot;from&quot;:&quot;source.sourceCreatedAt&quot;}}</p>
         */
        @NameInMap("MetadataMapping")
        public String metadataMapping;

        /**
         * <p>The name.</p>
         * 
         * <strong>example:</strong>
         * <p>R&amp;D team document import</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The next run time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-23T10:00:00+08:00</p>
         */
        @NameInMap("NextRunAt")
        public String nextRunAt;

        /**
         * <p>The schedule type. Valid values: interval, daily-times.</p>
         * 
         * <strong>example:</strong>
         * <p>daily-times</p>
         */
        @NameInMap("ScheduleType")
        public String scheduleType;

        /**
         * <p>The data source ID, which is a system-generated UUID.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440000</p>
         */
        @NameInMap("SourceId")
        public String sourceId;

        /**
         * <p>The target ID, which is a system-generated UUID.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440000</p>
         */
        @NameInMap("TargetId")
        public String targetId;

        public static GetContextDatabaseSyncJobResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetContextDatabaseSyncJobResponseBodyData self = new GetContextDatabaseSyncJobResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetContextDatabaseSyncJobResponseBodyData setAutoPauseReason(String autoPauseReason) {
            this.autoPauseReason = autoPauseReason;
            return this;
        }
        public String getAutoPauseReason() {
            return this.autoPauseReason;
        }

        public GetContextDatabaseSyncJobResponseBodyData setAutoPaused(Boolean autoPaused) {
            this.autoPaused = autoPaused;
            return this;
        }
        public Boolean getAutoPaused() {
            return this.autoPaused;
        }

        public GetContextDatabaseSyncJobResponseBodyData setConfigVersion(Integer configVersion) {
            this.configVersion = configVersion;
            return this;
        }
        public Integer getConfigVersion() {
            return this.configVersion;
        }

        public GetContextDatabaseSyncJobResponseBodyData setCustomMetadataMapping(String customMetadataMapping) {
            this.customMetadataMapping = customMetadataMapping;
            return this;
        }
        public String getCustomMetadataMapping() {
            return this.customMetadataMapping;
        }

        public GetContextDatabaseSyncJobResponseBodyData setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetContextDatabaseSyncJobResponseBodyData setFilters(GetContextDatabaseSyncJobResponseBodyDataFilters filters) {
            this.filters = filters;
            return this;
        }
        public GetContextDatabaseSyncJobResponseBodyDataFilters getFilters() {
            return this.filters;
        }

        public GetContextDatabaseSyncJobResponseBodyData setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetContextDatabaseSyncJobResponseBodyData setJobConfig(GetContextDatabaseSyncJobResponseBodyDataJobConfig jobConfig) {
            this.jobConfig = jobConfig;
            return this;
        }
        public GetContextDatabaseSyncJobResponseBodyDataJobConfig getJobConfig() {
            return this.jobConfig;
        }

        public GetContextDatabaseSyncJobResponseBodyData setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public GetContextDatabaseSyncJobResponseBodyData setMetadataMapping(String metadataMapping) {
            this.metadataMapping = metadataMapping;
            return this;
        }
        public String getMetadataMapping() {
            return this.metadataMapping;
        }

        public GetContextDatabaseSyncJobResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetContextDatabaseSyncJobResponseBodyData setNextRunAt(String nextRunAt) {
            this.nextRunAt = nextRunAt;
            return this;
        }
        public String getNextRunAt() {
            return this.nextRunAt;
        }

        public GetContextDatabaseSyncJobResponseBodyData setScheduleType(String scheduleType) {
            this.scheduleType = scheduleType;
            return this;
        }
        public String getScheduleType() {
            return this.scheduleType;
        }

        public GetContextDatabaseSyncJobResponseBodyData setSourceId(String sourceId) {
            this.sourceId = sourceId;
            return this;
        }
        public String getSourceId() {
            return this.sourceId;
        }

        public GetContextDatabaseSyncJobResponseBodyData setTargetId(String targetId) {
            this.targetId = targetId;
            return this;
        }
        public String getTargetId() {
            return this.targetId;
        }

    }

}
