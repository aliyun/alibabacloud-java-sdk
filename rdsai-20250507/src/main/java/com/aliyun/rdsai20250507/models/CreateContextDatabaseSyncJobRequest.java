// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class CreateContextDatabaseSyncJobRequest extends TeaModel {
    /**
     * <p>The idempotence token.</p>
     * 
     * <strong>example:</strong>
     * <p>sync-connection-20260923-001</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The task-level custom metadata mapping, which is an optional JSON object. The key is the metadata field name of the written document, and the value is {&quot;from&quot;: &quot;<source field>&quot;}, indicating that the metadata field takes the corresponding attribute of the source document. Constants or arrays are not supported. Currently referable source fields include source.title (title), source.origin (source platform), source.sourceCreatedAt (source creation time), and source.sourceUpdatedAt (source update time), subject to the fields actually declared by the source plugin. A maximum of 32 keys are allowed, and the key length cannot exceed 64 characters. System-reserved keys (source_type, content_hash, snapshot_id, toc_path, source_url) cannot be used. The custom mapping takes effect after being merged with the source default mapping, and the custom mapping prevails for the same key. The final effective complete mapping can be viewed through the MetadataMapping returned by the query API. If the mapping is invalid, InvalidParameter is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Document title&quot;:{&quot;from&quot;:&quot;source.title&quot;}}</p>
     */
    @NameInMap("CustomMetadataMapping")
    public java.util.Map<String, ?> customMetadataMapping;

    /**
     * <p>The filter conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;include&quot;:[&quot;/R&amp;D documents/<strong>&quot;],&quot;exclude&quot;:[&quot;/Archived documents/</strong>&quot;],&quot;excludedDocumentIds&quot;:[],&quot;sizeLimit&quot;:2147483648,&quot;typeAllowlist&quot;:[&quot;docx&quot;,&quot;pdf&quot;]}</p>
     */
    @NameInMap("Filters")
    public java.util.Map<String, ?> filters;

    /**
     * <p>The task configuration, which is an optional JSON object. Currently, only the nodeSync (source directory node synchronization) field is supported. The structure is {&quot;nodeSync&quot;: {&quot;structureMode&quot;: ..., &quot;structureConflict&quot;: ..., &quot;sourceDeletion&quot;: ...}}. All three sub-fields are optional and take default values when omitted. structureMode specifies the directory structure mode. flat (default) does not retain the source directory hierarchy, and documents are written directly to the target knowledge base. source-tree creates a folder hierarchy in the target knowledge base according to the source directory structure and attaches documents, which requires source plugin support. structureConflict specifies the target-side structure conflict policy and takes effect only under source-tree. preserve-user (default) retains the node names or locations modified by the user on the target side without overwriting them with source values. source-wins overwrites the names and locations on the target side based on the source. sourceDeletion specifies the source deletion policy. keep (default) retains the target-side content after the source node is deleted. delete-confirmed synchronously deletes the corresponding content on the target side after confirming that the source node is deleted, which requires source plugin support. If the structure is invalid, contains fields other than nodeSync, the values are out of the optional range, or the source plugin does not support the selected mode, InvalidParameter is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;nodeSync&quot;:{&quot;structureMode&quot;:&quot;source-tree&quot;,&quot;structureConflict&quot;:&quot;preserve-user&quot;,&quot;sourceDeletion&quot;:&quot;keep&quot;}}</p>
     */
    @NameInMap("JobConfig")
    public java.util.Map<String, ?> jobConfig;

    /**
     * <p>The target knowledge base ID.</p>
     * 
     * <strong>example:</strong>
     * <p>kb-as1llqmkol****</p>
     */
    @NameInMap("KnowledgeBaseId")
    public String knowledgeBaseId;

    /**
     * <p>The name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>R&amp;D team document import</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The data source ID, which is a system-generated UUID.</p>
     * <p>This parameter is required.</p>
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

    /**
     * <p>The target knowledge base ID.</p>
     * 
     * <strong>example:</strong>
     * <p>id-001</p>
     */
    @NameInMap("TargetKnowledgeBaseId")
    public String targetKnowledgeBaseId;

    /**
     * <p>The target knowledge base name.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample name</p>
     */
    @NameInMap("TargetKnowledgeBaseName")
    public String targetKnowledgeBaseName;

    /**
     * <p>The workspace ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ws-as1llqmkol****</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static CreateContextDatabaseSyncJobRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateContextDatabaseSyncJobRequest self = new CreateContextDatabaseSyncJobRequest();
        return TeaModel.build(map, self);
    }

    public CreateContextDatabaseSyncJobRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateContextDatabaseSyncJobRequest setCustomMetadataMapping(java.util.Map<String, ?> customMetadataMapping) {
        this.customMetadataMapping = customMetadataMapping;
        return this;
    }
    public java.util.Map<String, ?> getCustomMetadataMapping() {
        return this.customMetadataMapping;
    }

    public CreateContextDatabaseSyncJobRequest setFilters(java.util.Map<String, ?> filters) {
        this.filters = filters;
        return this;
    }
    public java.util.Map<String, ?> getFilters() {
        return this.filters;
    }

    public CreateContextDatabaseSyncJobRequest setJobConfig(java.util.Map<String, ?> jobConfig) {
        this.jobConfig = jobConfig;
        return this;
    }
    public java.util.Map<String, ?> getJobConfig() {
        return this.jobConfig;
    }

    public CreateContextDatabaseSyncJobRequest setKnowledgeBaseId(String knowledgeBaseId) {
        this.knowledgeBaseId = knowledgeBaseId;
        return this;
    }
    public String getKnowledgeBaseId() {
        return this.knowledgeBaseId;
    }

    public CreateContextDatabaseSyncJobRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateContextDatabaseSyncJobRequest setSourceId(String sourceId) {
        this.sourceId = sourceId;
        return this;
    }
    public String getSourceId() {
        return this.sourceId;
    }

    public CreateContextDatabaseSyncJobRequest setTargetId(String targetId) {
        this.targetId = targetId;
        return this;
    }
    public String getTargetId() {
        return this.targetId;
    }

    public CreateContextDatabaseSyncJobRequest setTargetKnowledgeBaseId(String targetKnowledgeBaseId) {
        this.targetKnowledgeBaseId = targetKnowledgeBaseId;
        return this;
    }
    public String getTargetKnowledgeBaseId() {
        return this.targetKnowledgeBaseId;
    }

    public CreateContextDatabaseSyncJobRequest setTargetKnowledgeBaseName(String targetKnowledgeBaseName) {
        this.targetKnowledgeBaseName = targetKnowledgeBaseName;
        return this;
    }
    public String getTargetKnowledgeBaseName() {
        return this.targetKnowledgeBaseName;
    }

    public CreateContextDatabaseSyncJobRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
