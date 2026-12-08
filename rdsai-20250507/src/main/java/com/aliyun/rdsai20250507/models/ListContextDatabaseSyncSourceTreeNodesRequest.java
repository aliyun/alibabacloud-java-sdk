// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class ListContextDatabaseSyncSourceTreeNodesRequest extends TeaModel {
    /**
     * <p>The read scope. If set to full, a flat array of all discovered nodes in the entire data source is returned without pagination. If set to children, only the direct child nodes of the node specified by ParentKey are returned, and the number of returned nodes is limited by PageSize. Default value: full.</p>
     * 
     * <strong>example:</strong>
     * <p>children</p>
     */
    @NameInMap("DiscoveryScope")
    public String discoveryScope;

    /**
     * <p>The maximum number of nodes to return. This parameter takes effect only when DiscoveryScope is set to children. Default value: 200. Minimum value: 1. Maximum value: 1000. If a value greater than 1000 is passed, it is truncated to 1000. This operation does not support cursors, and you cannot paginate to read the excess nodes.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The parent node identifier. This parameter takes effect only when DiscoveryScope is set to children. The value is the NodeKey of the target node, and the format varies based on the plugin. For example, the format for Lark is feishu:folder:<token>. If this parameter is omitted or an empty string is passed, the root level is queried. This parameter is ignored when DiscoveryScope is set to full.</p>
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

    public static ListContextDatabaseSyncSourceTreeNodesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListContextDatabaseSyncSourceTreeNodesRequest self = new ListContextDatabaseSyncSourceTreeNodesRequest();
        return TeaModel.build(map, self);
    }

    public ListContextDatabaseSyncSourceTreeNodesRequest setDiscoveryScope(String discoveryScope) {
        this.discoveryScope = discoveryScope;
        return this;
    }
    public String getDiscoveryScope() {
        return this.discoveryScope;
    }

    public ListContextDatabaseSyncSourceTreeNodesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListContextDatabaseSyncSourceTreeNodesRequest setParentKey(String parentKey) {
        this.parentKey = parentKey;
        return this;
    }
    public String getParentKey() {
        return this.parentKey;
    }

    public ListContextDatabaseSyncSourceTreeNodesRequest setSourceId(String sourceId) {
        this.sourceId = sourceId;
        return this;
    }
    public String getSourceId() {
        return this.sourceId;
    }

    public ListContextDatabaseSyncSourceTreeNodesRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
