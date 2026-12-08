// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sophonsoar20220728.models;

import com.aliyun.tea.*;

public class CopyPlaybookRequest extends TeaModel {
    /**
     * <p>The description of the playbook.</p>
     * 
     * <strong>example:</strong>
     * <p>playbook description</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The display name of the playbook.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>playbook_xxx</p>
     */
    @NameInMap("DisplayName")
    public String displayName;

    /**
     * <p>The language type for the request and response messages. Valid values:</p>
     * <ul>
     * <li><p><strong>zh</strong> (default): Chinese.</p>
     * </li>
     * <li><p><strong>en</strong>: English.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The release version of the playbook to copy. Default value: 0. Valid values:</p>
     * <ul>
     * <li><p>-1: the version currently being edited.</p>
     * </li>
     * <li><p>0: the latest published version of the playbook.
     * When SourcePlaybookUuid points to a preset-type playbook (which you can verify by checking the OwnType field returned by DescribePlaybooks), use ReleaseVersion=0. Preset playbooks do not have editable draft versions. Setting ReleaseVersion=-1 causes the request to fail.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("ReleaseVersion")
    public String releaseVersion;

    /**
     * <p>The user ID of the member to which the administrator switches the view.</p>
     * 
     * <strong>example:</strong>
     * <p>137602*****718726</p>
     */
    @NameInMap("RoleFor")
    public Long roleFor;

    /**
     * <p>The view type. Valid values:</p>
     * <ul>
     * <li><p><strong>0</strong> (default): the current account view.</p>
     * </li>
     * <li><p><strong>1</strong>: the global account view.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("RoleType")
    public String roleType;

    /**
     * <p>The UUID of the playbook to copy.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/3000306.html">DescribePlaybooks</a> operation to obtain this parameter.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>94bc318c-<strong><strong>-4cba-</strong></strong>-801ccb0d739f</p>
     */
    @NameInMap("SourcePlaybookUuid")
    public String sourcePlaybookUuid;

    public static CopyPlaybookRequest build(java.util.Map<String, ?> map) throws Exception {
        CopyPlaybookRequest self = new CopyPlaybookRequest();
        return TeaModel.build(map, self);
    }

    public CopyPlaybookRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CopyPlaybookRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public CopyPlaybookRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public CopyPlaybookRequest setReleaseVersion(String releaseVersion) {
        this.releaseVersion = releaseVersion;
        return this;
    }
    public String getReleaseVersion() {
        return this.releaseVersion;
    }

    public CopyPlaybookRequest setRoleFor(Long roleFor) {
        this.roleFor = roleFor;
        return this;
    }
    public Long getRoleFor() {
        return this.roleFor;
    }

    public CopyPlaybookRequest setRoleType(String roleType) {
        this.roleType = roleType;
        return this;
    }
    public String getRoleType() {
        return this.roleType;
    }

    public CopyPlaybookRequest setSourcePlaybookUuid(String sourcePlaybookUuid) {
        this.sourcePlaybookUuid = sourcePlaybookUuid;
        return this;
    }
    public String getSourcePlaybookUuid() {
        return this.sourcePlaybookUuid;
    }

}
