// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class UpdateSkillRequest extends TeaModel {
    /**
     * <p>The downloadable URL (HTTP or HTTPS) of bundle.zip. Mutually exclusive with SkillMdOverride. If specified, the bundle is replaced.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/skill.zip">https://example.com/skill.zip</a></p>
     */
    @NameInMap("BundleUrl")
    public String bundleUrl;

    /**
     * <p>The description of the skill.</p>
     * 
     * <strong>example:</strong>
     * <p>Data analytics skill</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The expected version number for optimistic locking. If not specified, the update is based on the current highest version.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ExpectedVersion")
    public Integer expectedVersion;

    /**
     * <p>The extended metadata as key-value pairs.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;appId&quot;: &quot;APP_Q2SDWKIGFWNZTR68K1GQ&quot;}</p>
     */
    @NameInMap("Extra")
    public java.util.Map<String, ?> extra;

    /**
     * <p>The name of the skill to update.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>my-skill</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>Specifies whether to publish the current skill version immediately after saving. If this parameter is omitted, set to null, or set to false, only a draft is saved. If this parameter is set to true, the existing publish validation is reused to publish the exact saved version. If publishing fails, the saved draft is retained and the original error is returned. Call GetSkill to read back the data before you retry.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("PublishImmediately")
    public Boolean publishImmediately;

    /**
     * <p>The body of SKILL.md. Mutually exclusive with BundleUrl.</p>
     * 
     * <strong>example:</strong>
     * <p>Putting an elephant into a refrigerator involves three steps: open the refrigerator door, put the elephant in, and close the refrigerator door</p>
     */
    @NameInMap("SkillMdOverride")
    public String skillMdOverride;

    /**
     * <p>The version note.</p>
     * 
     * <strong>example:</strong>
     * <p>Revision note</p>
     */
    @NameInMap("VersionNote")
    public String versionNote;

    /**
     * <p>The visibility scope. The corresponding fields are used based on the visibility level.</p>
     */
    @NameInMap("VisibilityScope")
    public UpdateSkillRequestVisibilityScope visibilityScope;

    public static UpdateSkillRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateSkillRequest self = new UpdateSkillRequest();
        return TeaModel.build(map, self);
    }

    public UpdateSkillRequest setBundleUrl(String bundleUrl) {
        this.bundleUrl = bundleUrl;
        return this;
    }
    public String getBundleUrl() {
        return this.bundleUrl;
    }

    public UpdateSkillRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateSkillRequest setExpectedVersion(Integer expectedVersion) {
        this.expectedVersion = expectedVersion;
        return this;
    }
    public Integer getExpectedVersion() {
        return this.expectedVersion;
    }

    public UpdateSkillRequest setExtra(java.util.Map<String, ?> extra) {
        this.extra = extra;
        return this;
    }
    public java.util.Map<String, ?> getExtra() {
        return this.extra;
    }

    public UpdateSkillRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateSkillRequest setPublishImmediately(Boolean publishImmediately) {
        this.publishImmediately = publishImmediately;
        return this;
    }
    public Boolean getPublishImmediately() {
        return this.publishImmediately;
    }

    public UpdateSkillRequest setSkillMdOverride(String skillMdOverride) {
        this.skillMdOverride = skillMdOverride;
        return this;
    }
    public String getSkillMdOverride() {
        return this.skillMdOverride;
    }

    public UpdateSkillRequest setVersionNote(String versionNote) {
        this.versionNote = versionNote;
        return this;
    }
    public String getVersionNote() {
        return this.versionNote;
    }

    public UpdateSkillRequest setVisibilityScope(UpdateSkillRequestVisibilityScope visibilityScope) {
        this.visibilityScope = visibilityScope;
        return this;
    }
    public UpdateSkillRequestVisibilityScope getVisibilityScope() {
        return this.visibilityScope;
    }

    public static class UpdateSkillRequestVisibilityScope extends TeaModel {
        /**
         * <p>The list of visible project IDs.</p>
         */
        @NameInMap("ProjectIds")
        @Deprecated
        public java.util.List<String> projectIds;

        /**
         * <p>The list of visible user IDs.</p>
         */
        @NameInMap("UserIds")
        public java.util.List<String> userIds;

        public static UpdateSkillRequestVisibilityScope build(java.util.Map<String, ?> map) throws Exception {
            UpdateSkillRequestVisibilityScope self = new UpdateSkillRequestVisibilityScope();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public UpdateSkillRequestVisibilityScope setProjectIds(java.util.List<String> projectIds) {
            this.projectIds = projectIds;
            return this;
        }
        public java.util.List<String> getProjectIds() {
            return this.projectIds;
        }

        public UpdateSkillRequestVisibilityScope setUserIds(java.util.List<String> userIds) {
            this.userIds = userIds;
            return this;
        }
        public java.util.List<String> getUserIds() {
            return this.userIds;
        }

    }

}
