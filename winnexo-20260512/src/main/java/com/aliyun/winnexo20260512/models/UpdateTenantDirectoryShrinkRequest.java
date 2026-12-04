// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class UpdateTenantDirectoryShrinkRequest extends TeaModel {
    /**
     * <p>The platform application credential. Pass this parameter when using the application proxy mode, and specify the operator by using opsUserId or opsUserCode based on the application configuration. Do not use real credentials in logs or public examples.</p>
     * 
     * <strong>example:</strong>
     * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("appToken")
    public String appToken;

    /**
     * <p>Specifies whether to generate AI version summaries for subsequent content updates. Valid values: true: enabled. false: disabled. If this parameter is omitted or set to null, the configuration is not modified. Disabling this feature does not delete existing summaries. This parameter is supported only for standard enterprise knowledge base root directories.</p>
     */
    @NameInMap("changeRecordEnabled")
    public Boolean changeRecordEnabled;

    /**
     * <p>The new directory description. If this parameter is omitted or set to null, the original value is retained.</p>
     * 
     * <strong>example:</strong>
     * <p>Team product materials and operation guides</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The business ID of the enterprise knowledge base directory for the current tenant. This is not an internal primary key. When digital employee associations or version summary configurations are included, the target must be a standard enterprise knowledge base root directory.</p>
     * 
     * <strong>example:</strong>
     * <p>kb-example</p>
     */
    @NameInMap("directoryId")
    public String directoryId;

    /**
     * <p>The new directory name. The name can be up to 256 characters in length. If this parameter is omitted or set to null, the original value is retained.</p>
     * 
     * <strong>example:</strong>
     * <p>Product Knowledge Base</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The digital employee association mode. Valid values: ALL: indicates that the directory is visible to all digital employees, and operatingObjectNames can only be omitted, set to null, or set to an empty array. SPECIFIED: indicates that the directory is associated based on a list, and operatingObjectNames must be explicitly provided. An empty array indicates that no employees are associated. If this parameter is omitted or set to null, the association configuration is not modified. This parameter is supported only for standard enterprise knowledge base root directories.</p>
     * 
     * <strong>example:</strong>
     * <p>SPECIFIED</p>
     */
    @NameInMap("ooVisibilityMode")
    public String ooVisibilityMode;

    /**
     * <p>The list of internal names of the specified associated digital employees. This parameter must be used together with ooVisibilityMode. This parameter is required when ooVisibilityMode is set to SPECIFIED. An empty array indicates that all associations are cleared. When ooVisibilityMode is set to ALL, this parameter can only be omitted, set to null, or set to an empty array. A maximum of 100 items are allowed. Each item must be 1 to 256 characters in length after leading and trailing spaces are removed. The server validates that the employees exist and are available in the current tenant, and fully replaces the associations after deduplication.</p>
     */
    @NameInMap("operatingObjectNames")
    public String operatingObjectNamesShrink;

    /**
     * <p>The unique code of the proxied user within the tenant. This parameter is used only when the identity mapping mode of the application credential is source_uid. You cannot use this parameter to bypass tenant or knowledge base permission validation.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>The ID of the proxied WINNEXO platform user. This parameter is used only when the identity mapping mode of the application credential is winnexo_uid. You cannot use this parameter to bypass tenant or knowledge base permission validation.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>The internal primary key of the new parent folder. If this parameter is omitted or set to null, the original parent folder is retained. If a non-null value is passed, knowledge base management permissions on the knowledge base to which the target parent folder belongs are required. This parameter cannot be committed together with digital employee associate or version summary configurations.</p>
     * 
     * <strong>example:</strong>
     * <p>1001</p>
     */
    @NameInMap("parentId")
    public Long parentId;

    /**
     * <p>The new directory path. If this parameter is omitted or set to null, a new path is not explicitly specified and is processed by the directory service.</p>
     * 
     * <strong>example:</strong>
     * <p>/Product Knowledge Base</p>
     */
    @NameInMap("path")
    public String path;

    /**
     * <p>The ID of the target tenant. This parameter is used for tenant routing in public requests. The server authentication chain validates access permissions based on this parameter. You cannot use this parameter to access unauthorized tenants.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static UpdateTenantDirectoryShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateTenantDirectoryShrinkRequest self = new UpdateTenantDirectoryShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateTenantDirectoryShrinkRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public UpdateTenantDirectoryShrinkRequest setChangeRecordEnabled(Boolean changeRecordEnabled) {
        this.changeRecordEnabled = changeRecordEnabled;
        return this;
    }
    public Boolean getChangeRecordEnabled() {
        return this.changeRecordEnabled;
    }

    public UpdateTenantDirectoryShrinkRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateTenantDirectoryShrinkRequest setDirectoryId(String directoryId) {
        this.directoryId = directoryId;
        return this;
    }
    public String getDirectoryId() {
        return this.directoryId;
    }

    public UpdateTenantDirectoryShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateTenantDirectoryShrinkRequest setOoVisibilityMode(String ooVisibilityMode) {
        this.ooVisibilityMode = ooVisibilityMode;
        return this;
    }
    public String getOoVisibilityMode() {
        return this.ooVisibilityMode;
    }

    public UpdateTenantDirectoryShrinkRequest setOperatingObjectNamesShrink(String operatingObjectNamesShrink) {
        this.operatingObjectNamesShrink = operatingObjectNamesShrink;
        return this;
    }
    public String getOperatingObjectNamesShrink() {
        return this.operatingObjectNamesShrink;
    }

    public UpdateTenantDirectoryShrinkRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public UpdateTenantDirectoryShrinkRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public UpdateTenantDirectoryShrinkRequest setParentId(Long parentId) {
        this.parentId = parentId;
        return this;
    }
    public Long getParentId() {
        return this.parentId;
    }

    public UpdateTenantDirectoryShrinkRequest setPath(String path) {
        this.path = path;
        return this;
    }
    public String getPath() {
        return this.path;
    }

    public UpdateTenantDirectoryShrinkRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
