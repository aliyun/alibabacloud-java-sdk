// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class CreateContextDatabaseSyncConnectionShrinkRequest extends TeaModel {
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
    public String egressAllowlistShrink;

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

    public static CreateContextDatabaseSyncConnectionShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateContextDatabaseSyncConnectionShrinkRequest self = new CreateContextDatabaseSyncConnectionShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateContextDatabaseSyncConnectionShrinkRequest setAuthKind(String authKind) {
        this.authKind = authKind;
        return this;
    }
    public String getAuthKind() {
        return this.authKind;
    }

    public CreateContextDatabaseSyncConnectionShrinkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateContextDatabaseSyncConnectionShrinkRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public CreateContextDatabaseSyncConnectionShrinkRequest setEgressAllowlistShrink(String egressAllowlistShrink) {
        this.egressAllowlistShrink = egressAllowlistShrink;
        return this;
    }
    public String getEgressAllowlistShrink() {
        return this.egressAllowlistShrink;
    }

    public CreateContextDatabaseSyncConnectionShrinkRequest setPluginId(String pluginId) {
        this.pluginId = pluginId;
        return this;
    }
    public String getPluginId() {
        return this.pluginId;
    }

    public CreateContextDatabaseSyncConnectionShrinkRequest setSourceDomain(String sourceDomain) {
        this.sourceDomain = sourceDomain;
        return this;
    }
    public String getSourceDomain() {
        return this.sourceDomain;
    }

    public CreateContextDatabaseSyncConnectionShrinkRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
