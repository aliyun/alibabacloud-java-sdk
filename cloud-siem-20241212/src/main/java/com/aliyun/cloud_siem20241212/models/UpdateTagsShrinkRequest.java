// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class UpdateTagsShrinkRequest extends TeaModel {
    /**
     * <p>The language of the returned message. Set the value to zh for Chinese or en for English. Explicitly specify this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The region where the data management center of Cloud Threat Detection and Response (CTDR) is located. Use cn-hangzhou for the Chinese mainland and ap-southeast-1 for regions outside China.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The remark for this tag update.</p>
     * 
     * <strong>example:</strong>
     * <p>Alert review completed</p>
     */
    @NameInMap("Remark")
    public String remark;

    /**
     * <p>The UID of the member accounts specified when the administrator switches to the member accounts perspective.</p>
     * 
     * <strong>example:</strong>
     * <p>113091674488****</p>
     */
    @NameInMap("RoleFor")
    public Long roleFor;

    /**
     * <p>The operation perspective. A value of 0 indicates the current account, and a value of 1 indicates all accounts in the enterprise.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("RoleType")
    public Integer roleType;

    /**
     * <p>The list of custom tags to be retained after the update. The service removes leading and trailing spaces, empty tags, and duplicates. Passing an empty list clears the custom tags of the target.</p>
     */
    @NameInMap("Tags")
    public String tagsShrink;

    /**
     * <p>The association information of the target. When updating entity tags, pass a JSON object string containing incident_uuid to specify the incident to which the entity belongs. If the associated incident is missing, the entity tags are not updated.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;incident_uuid&quot;:&quot;85ea4241-798f-4684-a876-65d4f0c3****&quot;}</p>
     */
    @NameInMap("TargetRelation")
    public String targetRelation;

    /**
     * <p>The object type associated with the label. alert indicates alerting, incident indicates an event, and entity indicates an entity.</p>
     * 
     * <strong>example:</strong>
     * <p>entity</p>
     */
    @NameInMap("TargetType")
    public String targetType;

    /**
     * <p>The UUID of the object whose tags are to be updated. Specify the UUID of the alert, incident, or entity based on TargetType.</p>
     * 
     * <strong>example:</strong>
     * <p>a2d7c854df624c2aa5ec7f34a1b3****</p>
     */
    @NameInMap("TargetUuid")
    public String targetUuid;

    public static UpdateTagsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateTagsShrinkRequest self = new UpdateTagsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateTagsShrinkRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public UpdateTagsShrinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public UpdateTagsShrinkRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public UpdateTagsShrinkRequest setRoleFor(Long roleFor) {
        this.roleFor = roleFor;
        return this;
    }
    public Long getRoleFor() {
        return this.roleFor;
    }

    public UpdateTagsShrinkRequest setRoleType(Integer roleType) {
        this.roleType = roleType;
        return this;
    }
    public Integer getRoleType() {
        return this.roleType;
    }

    public UpdateTagsShrinkRequest setTagsShrink(String tagsShrink) {
        this.tagsShrink = tagsShrink;
        return this;
    }
    public String getTagsShrink() {
        return this.tagsShrink;
    }

    public UpdateTagsShrinkRequest setTargetRelation(String targetRelation) {
        this.targetRelation = targetRelation;
        return this;
    }
    public String getTargetRelation() {
        return this.targetRelation;
    }

    public UpdateTagsShrinkRequest setTargetType(String targetType) {
        this.targetType = targetType;
        return this;
    }
    public String getTargetType() {
        return this.targetType;
    }

    public UpdateTagsShrinkRequest setTargetUuid(String targetUuid) {
        this.targetUuid = targetUuid;
        return this;
    }
    public String getTargetUuid() {
        return this.targetUuid;
    }

}
