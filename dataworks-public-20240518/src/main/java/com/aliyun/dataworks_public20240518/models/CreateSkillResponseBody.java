// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateSkillResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>824F80BA-1778-5D8A-BAFF-668A4D9C4CC7</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The skill details.</p>
     */
    @NameInMap("Skill")
    public CreateSkillResponseBodySkill skill;

    public static CreateSkillResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateSkillResponseBody self = new CreateSkillResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateSkillResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateSkillResponseBody setSkill(CreateSkillResponseBodySkill skill) {
        this.skill = skill;
        return this;
    }
    public CreateSkillResponseBodySkill getSkill() {
        return this.skill;
    }

    public static class CreateSkillResponseBodySkillVisibilityScope extends TeaModel {
        /**
         * <p>The list of visible project IDs.</p>
         */
        @NameInMap("ProjectIds")
        @Deprecated
        public java.util.List<String> projectIds;

        /**
         * <p>The list of visible user IDs. This field is returned when Visibility is set to USER.</p>
         */
        @NameInMap("UserIds")
        public java.util.List<String> userIds;

        public static CreateSkillResponseBodySkillVisibilityScope build(java.util.Map<String, ?> map) throws Exception {
            CreateSkillResponseBodySkillVisibilityScope self = new CreateSkillResponseBodySkillVisibilityScope();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public CreateSkillResponseBodySkillVisibilityScope setProjectIds(java.util.List<String> projectIds) {
            this.projectIds = projectIds;
            return this;
        }
        public java.util.List<String> getProjectIds() {
            return this.projectIds;
        }

        public CreateSkillResponseBodySkillVisibilityScope setUserIds(java.util.List<String> userIds) {
            this.userIds = userIds;
            return this;
        }
        public java.util.List<String> getUserIds() {
            return this.userIds;
        }

    }

    public static class CreateSkillResponseBodySkill extends TeaModel {
        /**
         * <p>The body of SKILL.md.</p>
         * 
         * <strong>example:</strong>
         * <hr>
         * <h2>name: example-skill
         * description: Sample skill.</h2>
         * <h1>Sample skill</h1>
         * <p>Summarize the text provided by the user</p>
         */
        @NameInMap("Body")
        public String body;

        /**
         * <p>The creator ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("CreatorId")
        public String creatorId;

        /**
         * <p>The skill description.</p>
         * 
         * <strong>example:</strong>
         * <p>Data analytics skill</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The creation time (UNIX timestamp in milliseconds).</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>1780555634000</p>
         */
        @NameInMap("GmtCreateTime")
        public String gmtCreateTime;

        /**
         * <p>The update time in milliseconds.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>12345678901</p>
         */
        @NameInMap("GmtModifiedTime")
        public String gmtModifiedTime;

        /**
         * <p>The ID of the last modifier.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("ModifierId")
        public String modifierId;

        /**
         * <p>The skill name.</p>
         * 
         * <strong>example:</strong>
         * <p>my-skill</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The integer version pointed to by the current publish pointer. This value is empty if the skill has not been published. If PublishImmediately is set to true and the publication succeeds, this value points to the version saved in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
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
         * <p>The integer definition version saved in this request. This value can be used as ExpectedVersion for concurrency control in subsequent updates.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("SkillVersion")
        public Integer skillVersion;

        /**
         * <p>The current status of the skill. Saving a new draft does not automatically clear the existing publish pointer. Check this status together with SkillVersion and PublishedVersion.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLISHED</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The visibility level.</p>
         * 
         * <strong>example:</strong>
         * <p>TENANT</p>
         */
        @NameInMap("Visibility")
        public String visibility;

        /**
         * <p>The visibility scope.</p>
         */
        @NameInMap("VisibilityScope")
        public CreateSkillResponseBodySkillVisibilityScope visibilityScope;

        public static CreateSkillResponseBodySkill build(java.util.Map<String, ?> map) throws Exception {
            CreateSkillResponseBodySkill self = new CreateSkillResponseBodySkill();
            return TeaModel.build(map, self);
        }

        public CreateSkillResponseBodySkill setBody(String body) {
            this.body = body;
            return this;
        }
        public String getBody() {
            return this.body;
        }

        public CreateSkillResponseBodySkill setCreatorId(String creatorId) {
            this.creatorId = creatorId;
            return this;
        }
        public String getCreatorId() {
            return this.creatorId;
        }

        public CreateSkillResponseBodySkill setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateSkillResponseBodySkill setGmtCreateTime(String gmtCreateTime) {
            this.gmtCreateTime = gmtCreateTime;
            return this;
        }
        public String getGmtCreateTime() {
            return this.gmtCreateTime;
        }

        public CreateSkillResponseBodySkill setGmtModifiedTime(String gmtModifiedTime) {
            this.gmtModifiedTime = gmtModifiedTime;
            return this;
        }
        public String getGmtModifiedTime() {
            return this.gmtModifiedTime;
        }

        public CreateSkillResponseBodySkill setModifierId(String modifierId) {
            this.modifierId = modifierId;
            return this;
        }
        public String getModifierId() {
            return this.modifierId;
        }

        public CreateSkillResponseBodySkill setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateSkillResponseBodySkill setPublishedVersion(Integer publishedVersion) {
            this.publishedVersion = publishedVersion;
            return this;
        }
        public Integer getPublishedVersion() {
            return this.publishedVersion;
        }

        public CreateSkillResponseBodySkill setSkillId(String skillId) {
            this.skillId = skillId;
            return this;
        }
        public String getSkillId() {
            return this.skillId;
        }

        public CreateSkillResponseBodySkill setSkillVersion(Integer skillVersion) {
            this.skillVersion = skillVersion;
            return this;
        }
        public Integer getSkillVersion() {
            return this.skillVersion;
        }

        public CreateSkillResponseBodySkill setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public CreateSkillResponseBodySkill setVisibility(String visibility) {
            this.visibility = visibility;
            return this;
        }
        public String getVisibility() {
            return this.visibility;
        }

        public CreateSkillResponseBodySkill setVisibilityScope(CreateSkillResponseBodySkillVisibilityScope visibilityScope) {
            this.visibilityScope = visibilityScope;
            return this;
        }
        public CreateSkillResponseBodySkillVisibilityScope getVisibilityScope() {
            return this.visibilityScope;
        }

    }

}
