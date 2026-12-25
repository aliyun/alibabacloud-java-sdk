// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetSkillResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>824F80BA-1778-5D8A-BAFF-668A4D9C4CC7</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The skill.</p>
     */
    @NameInMap("Skill")
    public GetSkillResponseBodySkill skill;

    public static GetSkillResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSkillResponseBody self = new GetSkillResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSkillResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetSkillResponseBody setSkill(GetSkillResponseBodySkill skill) {
        this.skill = skill;
        return this;
    }
    public GetSkillResponseBodySkill getSkill() {
        return this.skill;
    }

    public static class GetSkillResponseBodySkillVisibilityScope extends TeaModel {
        /**
         * <p><strong>The list of visible project IDs.</strong></p>
         */
        @NameInMap("ProjectIds")
        @Deprecated
        public java.util.List<String> projectIds;

        /**
         * <p>The list of visible user IDs.</p>
         */
        @NameInMap("UserIds")
        public java.util.List<String> userIds;

        public static GetSkillResponseBodySkillVisibilityScope build(java.util.Map<String, ?> map) throws Exception {
            GetSkillResponseBodySkillVisibilityScope self = new GetSkillResponseBodySkillVisibilityScope();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public GetSkillResponseBodySkillVisibilityScope setProjectIds(java.util.List<String> projectIds) {
            this.projectIds = projectIds;
            return this;
        }
        public java.util.List<String> getProjectIds() {
            return this.projectIds;
        }

        public GetSkillResponseBodySkillVisibilityScope setUserIds(java.util.List<String> userIds) {
            this.userIds = userIds;
            return this;
        }
        public java.util.List<String> getUserIds() {
            return this.userIds;
        }

    }

    public static class GetSkillResponseBodySkill extends TeaModel {
        /**
         * <p><strong>The SKILL.md body.</strong></p>
         * 
         * <strong>example:</strong>
         * <p>It takes three steps to put an elephant in a refrigerator: open the refrigerator door, put the elephant in, and close the refrigerator door</p>
         */
        @NameInMap("Body")
        public String body;

        /**
         * <p>The download URL for bundle.zip. This is a temporary URL that does not require authentication and expires after a certain period.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://your-bucket.oss-cn-hangzhou.aliyuncs.com/xxx.zip?Expires=...&Signature=">https://your-bucket.oss-cn-hangzhou.aliyuncs.com/xxx.zip?Expires=...&amp;Signature=</a>...</p>
         */
        @NameInMap("BundleUrl")
        public String bundleUrl;

        /**
         * <p>The creator ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("CreatorId")
        public String creatorId;

        /**
         * <p><strong>The skill description.</strong></p>
         * 
         * <strong>example:</strong>
         * <p>Data analysis skill</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The creation time. The value is a 13-digit millisecond UNIX timestamp returned as a string.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>1780555634000</p>
         */
        @NameInMap("GmtCreateTime")
        public String gmtCreateTime;

        /**
         * <p>The last modification time. The value is a 13-digit millisecond UNIX timestamp returned as a string.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>1780555634000</p>
         */
        @NameInMap("GmtModifiedTime")
        public String gmtModifiedTime;

        /**
         * <p>The last modifier ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("ModifierId")
        public String modifierId;

        /**
         * <p><strong>The skill name.</strong></p>
         * 
         * <strong>example:</strong>
         * <p>my-skill</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The current publish pointer. This field is empty if the skill is not published. When querying a historical version, the version number is returned only if the version is still the current publish pointer. This does not mean that the historical version was never published.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("PublishedVersion")
        public Integer publishedVersion;

        /**
         * <p>The stable resource identifier of the skill.</p>
         * 
         * <strong>example:</strong>
         * <p>skill_mj7a4p2x9k3q</p>
         */
        @NameInMap("SkillId")
        public String skillId;

        /**
         * <p>The integer definition version retrieved in this request. If no historical version is specified, this value is used as the ExpectedVersion for the next UpdateSkill call.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("SkillVersion")
        public Integer skillVersion;

        /**
         * <p>The status of the retrieved skill. To determine whether the current draft is consistent with the published version, check both SkillVersion and PublishedVersion.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLISHED</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p><strong>The visibility level.</strong></p>
         * 
         * <strong>example:</strong>
         * <p>TENANT</p>
         */
        @NameInMap("Visibility")
        public String visibility;

        /**
         * <p><strong>The visibility scope.</strong></p>
         */
        @NameInMap("VisibilityScope")
        public GetSkillResponseBodySkillVisibilityScope visibilityScope;

        public static GetSkillResponseBodySkill build(java.util.Map<String, ?> map) throws Exception {
            GetSkillResponseBodySkill self = new GetSkillResponseBodySkill();
            return TeaModel.build(map, self);
        }

        public GetSkillResponseBodySkill setBody(String body) {
            this.body = body;
            return this;
        }
        public String getBody() {
            return this.body;
        }

        public GetSkillResponseBodySkill setBundleUrl(String bundleUrl) {
            this.bundleUrl = bundleUrl;
            return this;
        }
        public String getBundleUrl() {
            return this.bundleUrl;
        }

        public GetSkillResponseBodySkill setCreatorId(String creatorId) {
            this.creatorId = creatorId;
            return this;
        }
        public String getCreatorId() {
            return this.creatorId;
        }

        public GetSkillResponseBodySkill setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetSkillResponseBodySkill setGmtCreateTime(String gmtCreateTime) {
            this.gmtCreateTime = gmtCreateTime;
            return this;
        }
        public String getGmtCreateTime() {
            return this.gmtCreateTime;
        }

        public GetSkillResponseBodySkill setGmtModifiedTime(String gmtModifiedTime) {
            this.gmtModifiedTime = gmtModifiedTime;
            return this;
        }
        public String getGmtModifiedTime() {
            return this.gmtModifiedTime;
        }

        public GetSkillResponseBodySkill setModifierId(String modifierId) {
            this.modifierId = modifierId;
            return this;
        }
        public String getModifierId() {
            return this.modifierId;
        }

        public GetSkillResponseBodySkill setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetSkillResponseBodySkill setPublishedVersion(Integer publishedVersion) {
            this.publishedVersion = publishedVersion;
            return this;
        }
        public Integer getPublishedVersion() {
            return this.publishedVersion;
        }

        public GetSkillResponseBodySkill setSkillId(String skillId) {
            this.skillId = skillId;
            return this;
        }
        public String getSkillId() {
            return this.skillId;
        }

        public GetSkillResponseBodySkill setSkillVersion(Integer skillVersion) {
            this.skillVersion = skillVersion;
            return this;
        }
        public Integer getSkillVersion() {
            return this.skillVersion;
        }

        public GetSkillResponseBodySkill setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetSkillResponseBodySkill setVisibility(String visibility) {
            this.visibility = visibility;
            return this;
        }
        public String getVisibility() {
            return this.visibility;
        }

        public GetSkillResponseBodySkill setVisibilityScope(GetSkillResponseBodySkillVisibilityScope visibilityScope) {
            this.visibilityScope = visibilityScope;
            return this;
        }
        public GetSkillResponseBodySkillVisibilityScope getVisibilityScope() {
            return this.visibilityScope;
        }

    }

}
