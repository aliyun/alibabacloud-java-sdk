// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiworkspace20210204.models;

import com.aliyun.tea.*;

public class GetPermissionShrinkRequest extends TeaModel {
    /**
     * <p>The access type. Valid values:</p>
     * <ul>
     * <li>PUBLIC: All members of the current workspace can access the instance.</li>
     * <li>PRIVATE: Only the creator can access the instance.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PUBLIC</p>
     */
    @NameInMap("Accessibility")
    public String accessibility;

    /**
     * <p>The AccessKey ID of the caller.</p>
     * 
     * <strong>example:</strong>
     * <p>STS.7kSgAcasuEWQ5FsaoxZXiO0****gSLCA7kSgAcA6UEWQJFsAOX7xIO</p>
     */
    @NameInMap("CallerAccessKeyId")
    public String callerAccessKeyId;

    /**
     * <p>The security token of the caller.</p>
     * 
     * <strong>example:</strong>
     * <p>BN******=</p>
     */
    @NameInMap("CallerSecurityToken")
    public String callerSecurityToken;

    /**
     * <p>The type of the caller.</p>
     * 
     * <strong>example:</strong>
     * <p>sub</p>
     */
    @NameInMap("CallerType")
    public String callerType;

    /**
     * <p>The user ID of the caller.</p>
     * 
     * <strong>example:</strong>
     * <p>175820559832225071</p>
     */
    @NameInMap("CallerUid")
    public String callerUid;

    /**
     * <p>The Alibaba Cloud account UID of the creator of the workspace permission.</p>
     * 
     * <strong>example:</strong>
     * <p>17915******4216</p>
     */
    @NameInMap("Creator")
    public String creator;

    /**
     * <p>The labels.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Key&quot;: &quot;system.chipType&quot;,&quot;Value&quot;: &quot;GPU&quot;}</p>
     */
    @NameInMap("Labels")
    public String labelsShrink;

    /**
     * <p>The optional configurations. Separate multiple configurations with commas (,). Valid values:</p>
     * <ul>
     * <li>ResourceEmpty: The resource is empty. If Resource is not set, it is empty.</li>
     * <li>DisableRam: RAM checks are not performed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ResourceEmpty,DisableRam</p>
     */
    @NameInMap("Option")
    public String option;

    /**
     * <p>The resource.</p>
     * 
     * <strong>example:</strong>
     * <p>job/dlc-ksd******s12</p>
     */
    @NameInMap("Resource")
    public String resource;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static GetPermissionShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        GetPermissionShrinkRequest self = new GetPermissionShrinkRequest();
        return TeaModel.build(map, self);
    }

    public GetPermissionShrinkRequest setAccessibility(String accessibility) {
        this.accessibility = accessibility;
        return this;
    }
    public String getAccessibility() {
        return this.accessibility;
    }

    public GetPermissionShrinkRequest setCallerAccessKeyId(String callerAccessKeyId) {
        this.callerAccessKeyId = callerAccessKeyId;
        return this;
    }
    public String getCallerAccessKeyId() {
        return this.callerAccessKeyId;
    }

    public GetPermissionShrinkRequest setCallerSecurityToken(String callerSecurityToken) {
        this.callerSecurityToken = callerSecurityToken;
        return this;
    }
    public String getCallerSecurityToken() {
        return this.callerSecurityToken;
    }

    public GetPermissionShrinkRequest setCallerType(String callerType) {
        this.callerType = callerType;
        return this;
    }
    public String getCallerType() {
        return this.callerType;
    }

    public GetPermissionShrinkRequest setCallerUid(String callerUid) {
        this.callerUid = callerUid;
        return this;
    }
    public String getCallerUid() {
        return this.callerUid;
    }

    public GetPermissionShrinkRequest setCreator(String creator) {
        this.creator = creator;
        return this;
    }
    public String getCreator() {
        return this.creator;
    }

    public GetPermissionShrinkRequest setLabelsShrink(String labelsShrink) {
        this.labelsShrink = labelsShrink;
        return this;
    }
    public String getLabelsShrink() {
        return this.labelsShrink;
    }

    public GetPermissionShrinkRequest setOption(String option) {
        this.option = option;
        return this;
    }
    public String getOption() {
        return this.option;
    }

    public GetPermissionShrinkRequest setResource(String resource) {
        this.resource = resource;
        return this;
    }
    public String getResource() {
        return this.resource;
    }

    public GetPermissionShrinkRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}
