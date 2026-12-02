// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class CreateContextDatabaseSyncConnectionRequest extends TeaModel {
    /**
     * <p>The authorization method. Valid values: app, pasted-url, static-secret, and none.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>app</p>
     */
    @NameInMap("AuthKind")
    public String authKind;

    /**
     * <p>The idempotence token.</p>
     * 
     * <strong>example:</strong>
     * <p>sync-connection-20260923-001</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The display name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>R&amp;D Team DingTalk Data Source</p>
     */
    @NameInMap("DisplayName")
    public String displayName;

    /**
     * <p>The connection-level additional outbound whitelist used to allow other HTTPS origins required for the plugin to access the instance. Elements must be HTTPS origins without paths, query parameters, or fragments, with a maximum of 20 entries. The host must resolve to a public IP address. Passing an empty array indicates no additions. This parameter can only be submitted when the plugin returns UserEgressAllowlist=true.</p>
     */
    @NameInMap("EgressAllowlist")
    public java.util.List<String> egressAllowlist;

    /**
     * <p>The plugin ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dingtalk</p>
     */
    @NameInMap("PluginId")
    public String pluginId;

    /**
     * <p>The base URL of the private deployment instance, which can include a subpath such as <a href="https://kb.example.com/wiki">https://kb.example.com/wiki</a>. This parameter is required when the plugin returns UserSourceDomain=true. Only HTTPS absolute addresses are supported. The host must be a publicly accessible domain name, not an IP address or a wildcard. The URL cannot contain user information, query parameters, or fragments. This parameter cannot be modified after creation.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://kb.example.com/wiki">https://kb.example.com/wiki</a></p>
     */
    @NameInMap("SourceDomain")
    public String sourceDomain;

    /**
     * <p>The workspace ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ws-as1llqmkol****</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static CreateContextDatabaseSyncConnectionRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateContextDatabaseSyncConnectionRequest self = new CreateContextDatabaseSyncConnectionRequest();
        return TeaModel.build(map, self);
    }

    public CreateContextDatabaseSyncConnectionRequest setAuthKind(String authKind) {
        this.authKind = authKind;
        return this;
    }
    public String getAuthKind() {
        return this.authKind;
    }

    public CreateContextDatabaseSyncConnectionRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateContextDatabaseSyncConnectionRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public CreateContextDatabaseSyncConnectionRequest setEgressAllowlist(java.util.List<String> egressAllowlist) {
        this.egressAllowlist = egressAllowlist;
        return this;
    }
    public java.util.List<String> getEgressAllowlist() {
        return this.egressAllowlist;
    }

    public CreateContextDatabaseSyncConnectionRequest setPluginId(String pluginId) {
        this.pluginId = pluginId;
        return this;
    }
    public String getPluginId() {
        return this.pluginId;
    }

    public CreateContextDatabaseSyncConnectionRequest setSourceDomain(String sourceDomain) {
        this.sourceDomain = sourceDomain;
        return this;
    }
    public String getSourceDomain() {
        return this.sourceDomain;
    }

    public CreateContextDatabaseSyncConnectionRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
