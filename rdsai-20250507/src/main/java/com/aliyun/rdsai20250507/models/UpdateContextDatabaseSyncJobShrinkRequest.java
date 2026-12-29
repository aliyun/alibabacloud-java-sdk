// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class UpdateContextDatabaseSyncJobShrinkRequest extends TeaModel {
    /**
     * <p>The idempotence token.</p>
     * 
     * <strong>example:</strong>
     * <p>sync-connection-20260923-001</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The task-level custom metadata mapping, which is an optional JSON object. The key is the metadata field name of the written document, and the value is {&quot;from&quot;: &quot;<source field>&quot;}, which indicates that the metadata field takes the corresponding attribute of the source document. Constants or arrays are not supported. Currently supported source fields: source.title (title), source.origin (source platform), source.sourceCreatedAt (source creation time), and source.sourceUpdatedAt (source update time). The actual available fields are subject to the source plugin. A maximum of 32 keys are allowed, and the key length cannot exceed 64 characters. System reserved keys (source_type, content_hash, snapshot_id, toc_path, and source_url) cannot be used. The custom mapping takes effect after it is merged with the default source mapping. For the same key, the custom mapping prevails. You can view the final effective complete mapping through the MetadataMapping returned by the query API operation. If it is invalid, InvalidParameter is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Document title&quot;:{&quot;from&quot;:&quot;source.title&quot;}}</p>
     */
    @NameInMap("CustomMetadataMapping")
    public String customMetadataMappingShrink;

    /**
     * <p>Specifies whether the task is enabled.</p>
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
    public String filtersShrink;

    /**
     * <p>The task configuration, which is an optional JSON object. Currently, only the nodeSync (source directory node synchronization) field is supported. The structure is {&quot;nodeSync&quot;: {&quot;structureMode&quot;: ..., &quot;structureConflict&quot;: ..., &quot;sourceDeletion&quot;: ...}}. All three sub-fields are optional and take default values when omitted. structureMode: the directory structure mode. flat (default) does not retain the source directory hierarchy, and documents are directly written to the destination knowledge base. source-tree creates a folder hierarchy in the destination knowledge base according to the source directory structure and attaches documents, which requires source plugin support. structureConflict: the structure conflict policy on the destination side, which takes effect only under source-tree. preserve-user (default) retains the node names or locations modified by users on the destination side and does not overwrite them with source values. source-wins overwrites the names and locations on the destination side based on the source. sourceDeletion: the source deletion policy. keep (default) retains the content on the destination side after the source node is deleted. delete-confirmed synchronously deletes the corresponding content on the destination side after confirming that the source node is deleted, which requires source plugin support. If the structure is invalid, contains fields other than nodeSync, the value is not within the valid range, or the source plugin does not support the selected mode, InvalidParameter is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;nodeSync&quot;:{&quot;structureMode&quot;:&quot;source-tree&quot;,&quot;structureConflict&quot;:&quot;preserve-user&quot;,&quot;sourceDeletion&quot;:&quot;keep&quot;}}</p>
     */
    @NameInMap("JobConfig")
    public String jobConfigShrink;

    /**
     * <p>The task ID, which is a system-generated UUID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>550e8400-e29b-41d4-a716-446655440000</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>The name.</p>
     * 
     * <strong>example:</strong>
     * <p>R&amp;D team document import</p>
     */
    @NameInMap("Name")
    public String name;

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

    public static UpdateContextDatabaseSyncJobShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateContextDatabaseSyncJobShrinkRequest self = new UpdateContextDatabaseSyncJobShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateContextDatabaseSyncJobShrinkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public UpdateContextDatabaseSyncJobShrinkRequest setCustomMetadataMappingShrink(String customMetadataMappingShrink) {
        this.customMetadataMappingShrink = customMetadataMappingShrink;
        return this;
    }
    public String getCustomMetadataMappingShrink() {
        return this.customMetadataMappingShrink;
    }

    public UpdateContextDatabaseSyncJobShrinkRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public UpdateContextDatabaseSyncJobShrinkRequest setFiltersShrink(String filtersShrink) {
        this.filtersShrink = filtersShrink;
        return this;
    }
    public String getFiltersShrink() {
        return this.filtersShrink;
    }

    public UpdateContextDatabaseSyncJobShrinkRequest setJobConfigShrink(String jobConfigShrink) {
        this.jobConfigShrink = jobConfigShrink;
        return this;
    }
    public String getJobConfigShrink() {
        return this.jobConfigShrink;
    }

    public UpdateContextDatabaseSyncJobShrinkRequest setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public UpdateContextDatabaseSyncJobShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateContextDatabaseSyncJobShrinkRequest setTargetKnowledgeBaseId(String targetKnowledgeBaseId) {
        this.targetKnowledgeBaseId = targetKnowledgeBaseId;
        return this;
    }
    public String getTargetKnowledgeBaseId() {
        return this.targetKnowledgeBaseId;
    }

    public UpdateContextDatabaseSyncJobShrinkRequest setTargetKnowledgeBaseName(String targetKnowledgeBaseName) {
        this.targetKnowledgeBaseName = targetKnowledgeBaseName;
        return this;
    }
    public String getTargetKnowledgeBaseName() {
        return this.targetKnowledgeBaseName;
    }

    public UpdateContextDatabaseSyncJobShrinkRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
