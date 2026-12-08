// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class StartContextDatabaseSyncSourceDiscoveryRequest extends TeaModel {
    /**
     * <p>The idempotency token.</p>
     * 
     * <strong>example:</strong>
     * <p>sync-connection-20260923-001</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The discovery scope. A value of full discovers the entire data source, and the expansion depth is determined by the datasource config. A value of children discovers only the direct child nodes of the node specified by ParentKey, with a fixed depth of 1. Default value: full.</p>
     * 
     * <strong>example:</strong>
     * <p>children</p>
     */
    @NameInMap("DiscoveryScope")
    public String discoveryScope;

    /**
     * <p>The parent node identifier. This parameter is valid only when DiscoveryScope is set to children. The value is the NodeKey of the target node, and the format varies depending on the plug-in. For example, the format for Lark is feishu:folder:<token>. If this parameter is omitted or an empty string is passed, the root level is used. If this parameter is passed when DiscoveryScope is set to full, a 400 error (InvalidParameter) is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>feishu:folder:abc</p>
     */
    @NameInMap("ParentKey")
    public String parentKey;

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
     * <p>The workspace ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ws-as1llqmkol****</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static StartContextDatabaseSyncSourceDiscoveryRequest build(java.util.Map<String, ?> map) throws Exception {
        StartContextDatabaseSyncSourceDiscoveryRequest self = new StartContextDatabaseSyncSourceDiscoveryRequest();
        return TeaModel.build(map, self);
    }

    public StartContextDatabaseSyncSourceDiscoveryRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public StartContextDatabaseSyncSourceDiscoveryRequest setDiscoveryScope(String discoveryScope) {
        this.discoveryScope = discoveryScope;
        return this;
    }
    public String getDiscoveryScope() {
        return this.discoveryScope;
    }

    public StartContextDatabaseSyncSourceDiscoveryRequest setParentKey(String parentKey) {
        this.parentKey = parentKey;
        return this;
    }
    public String getParentKey() {
        return this.parentKey;
    }

    public StartContextDatabaseSyncSourceDiscoveryRequest setSourceId(String sourceId) {
        this.sourceId = sourceId;
        return this;
    }
    public String getSourceId() {
        return this.sourceId;
    }

    public StartContextDatabaseSyncSourceDiscoveryRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
