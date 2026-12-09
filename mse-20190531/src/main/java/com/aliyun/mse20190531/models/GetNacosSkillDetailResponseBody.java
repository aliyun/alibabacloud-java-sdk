// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class GetNacosSkillDetailResponseBody extends TeaModel {
    /**
     * <p>The version summaries, tags, enabled status, and ownership information of the skill.</p>
     */
    @NameInMap("Data")
    public GetNacosSkillDetailResponseBodyData data;

    /**
     * <p>The unique identifier of the request, which is used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>01A21B08-0DD9-56B1-8946-3A0BB16A113E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetNacosSkillDetailResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetNacosSkillDetailResponseBody self = new GetNacosSkillDetailResponseBody();
        return TeaModel.build(map, self);
    }

    public GetNacosSkillDetailResponseBody setData(GetNacosSkillDetailResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetNacosSkillDetailResponseBodyData getData() {
        return this.data;
    }

    public GetNacosSkillDetailResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetNacosSkillDetailResponseBodyDataVersions extends TeaModel {
        /**
         * <p>The author identifier of the version.</p>
         * 
         * <strong>example:</strong>
         * <p>user123</p>
         */
        @NameInMap("Author")
        public String author;

        /**
         * <p>The change description provided when the version is committed.</p>
         * 
         * <strong>example:</strong>
         * <p>Update customer service knowledge query description</p>
         */
        @NameInMap("CommitMsg")
        public String commitMsg;

        /**
         * <p>The creation time of the version. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1760000000000</p>
         */
        @NameInMap("CreateTime")
        public Long createTime;

        /**
         * <p>The feature description of the skill for the version.</p>
         * 
         * <strong>example:</strong>
         * <p>Customer service knowledge query</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The cumulative number of downloads for the version.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("DownloadCount")
        public Long downloadCount;

        /**
         * <p>The JSON string of the release pipeline information, including the review status and scan results. This field may not be returned.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;status&quot;:&quot;APPROVED&quot;,&quot;pipeline&quot;:[]}</p>
         */
        @NameInMap("PublishPipelineInfo")
        public String publishPipelineInfo;

        /**
         * <p>The version status. Valid values: draft, reviewing, reviewed, online, and offline. The value reviewed indicates that the review is complete. For the review result, refer to PublishPipelineInfo.</p>
         * 
         * <strong>example:</strong>
         * <p>online</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The last update time of the version. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1760000001000</p>
         */
        @NameInMap("UpdateTime")
        public Long updateTime;

        /**
         * <p>The identifier of the skill version.</p>
         * 
         * <strong>example:</strong>
         * <p>0.0.1</p>
         */
        @NameInMap("Version")
        public String version;

        public static GetNacosSkillDetailResponseBodyDataVersions build(java.util.Map<String, ?> map) throws Exception {
            GetNacosSkillDetailResponseBodyDataVersions self = new GetNacosSkillDetailResponseBodyDataVersions();
            return TeaModel.build(map, self);
        }

        public GetNacosSkillDetailResponseBodyDataVersions setAuthor(String author) {
            this.author = author;
            return this;
        }
        public String getAuthor() {
            return this.author;
        }

        public GetNacosSkillDetailResponseBodyDataVersions setCommitMsg(String commitMsg) {
            this.commitMsg = commitMsg;
            return this;
        }
        public String getCommitMsg() {
            return this.commitMsg;
        }

        public GetNacosSkillDetailResponseBodyDataVersions setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public GetNacosSkillDetailResponseBodyDataVersions setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetNacosSkillDetailResponseBodyDataVersions setDownloadCount(Long downloadCount) {
            this.downloadCount = downloadCount;
            return this;
        }
        public Long getDownloadCount() {
            return this.downloadCount;
        }

        public GetNacosSkillDetailResponseBodyDataVersions setPublishPipelineInfo(String publishPipelineInfo) {
            this.publishPipelineInfo = publishPipelineInfo;
            return this;
        }
        public String getPublishPipelineInfo() {
            return this.publishPipelineInfo;
        }

        public GetNacosSkillDetailResponseBodyDataVersions setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetNacosSkillDetailResponseBodyDataVersions setUpdateTime(Long updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public Long getUpdateTime() {
            return this.updateTime;
        }

        public GetNacosSkillDetailResponseBodyDataVersions setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class GetNacosSkillDetailResponseBodyData extends TeaModel {
        /**
         * <p>The business category tags of the skill, returned as a JSON array string.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;Customer service&quot;,&quot;Knowledge base&quot;]</p>
         */
        @NameInMap("BizTags")
        public String bizTags;

        /**
         * <p>The feature description of the skill.</p>
         * 
         * <strong>example:</strong>
         * <p>Customer service knowledge query</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The cumulative number of downloads for all versions of the skill.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("DownloadCount")
        public Long downloadCount;

        /**
         * <p>The draft mode. Valid values: VERSIONED and HEAD. VERSIONED indicates the numbered mode where each draft corresponds to a specific version number. HEAD indicates the workspace mode, which is a permanent draft workspace that overwrites in place and publishes version snapshots.</p>
         * 
         * <strong>example:</strong>
         * <p>HEAD</p>
         */
        @NameInMap("DraftMode")
        public String draftMode;

        /**
         * <p>The version identifier of the draft currently being edited.</p>
         * 
         * <strong>example:</strong>
         * <p>HEAD</p>
         */
        @NameInMap("EditingVersion")
        public String editingVersion;

        /**
         * <p>Specifies whether the entire skill is enabled, which is independent of the online status of a single version.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Enable")
        public Boolean enable;

        /**
         * <p>The source tag of the skill, such as local.</p>
         * 
         * <strong>example:</strong>
         * <p>local</p>
         */
        @NameInMap("From")
        public String from;

        /**
         * <p>The mapping from version aliases to version identifiers. latest indicates the current latest version.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;latest&quot;:&quot;0.0.1&quot;,&quot;stable&quot;:&quot;0.0.1&quot;}</p>
         */
        @NameInMap("Labels")
        public java.util.Map<String, String> labels;

        /**
         * <p>The name of the skill.</p>
         * 
         * <strong>example:</strong>
         * <p>customer-service-skill</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The ID of the Nacos namespace to which the skill belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440000</p>
         */
        @NameInMap("NamespaceId")
        public String namespaceId;

        /**
         * <p>The number of versions of the skill that are currently online.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("OnlineCnt")
        public Integer onlineCnt;

        /**
         * <p>The identity identifier of the skill owner.</p>
         * 
         * <strong>example:</strong>
         * <p>user123</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The version identifier of the working version submitted for review. To determine whether it is still under review, check the Status of the version.</p>
         * 
         * <strong>example:</strong>
         * <p>0.0.2</p>
         */
        @NameInMap("ReviewingVersion")
        public String reviewingVersion;

        /**
         * <p>The visibility of the skill. Valid values: PUBLIC and PRIVATE.</p>
         * 
         * <strong>example:</strong>
         * <p>PRIVATE</p>
         */
        @NameInMap("Scope")
        public String scope;

        /**
         * <p>The last update time of the skill. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1760000001000</p>
         */
        @NameInMap("UpdateTime")
        public Long updateTime;

        /**
         * <p>The summary information of each version of the skill.</p>
         */
        @NameInMap("Versions")
        public java.util.List<GetNacosSkillDetailResponseBodyDataVersions> versions;

        /**
         * <p>Specifies whether the current caller identity can modify the skill.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Writeable")
        public Boolean writeable;

        public static GetNacosSkillDetailResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetNacosSkillDetailResponseBodyData self = new GetNacosSkillDetailResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetNacosSkillDetailResponseBodyData setBizTags(String bizTags) {
            this.bizTags = bizTags;
            return this;
        }
        public String getBizTags() {
            return this.bizTags;
        }

        public GetNacosSkillDetailResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetNacosSkillDetailResponseBodyData setDownloadCount(Long downloadCount) {
            this.downloadCount = downloadCount;
            return this;
        }
        public Long getDownloadCount() {
            return this.downloadCount;
        }

        public GetNacosSkillDetailResponseBodyData setDraftMode(String draftMode) {
            this.draftMode = draftMode;
            return this;
        }
        public String getDraftMode() {
            return this.draftMode;
        }

        public GetNacosSkillDetailResponseBodyData setEditingVersion(String editingVersion) {
            this.editingVersion = editingVersion;
            return this;
        }
        public String getEditingVersion() {
            return this.editingVersion;
        }

        public GetNacosSkillDetailResponseBodyData setEnable(Boolean enable) {
            this.enable = enable;
            return this;
        }
        public Boolean getEnable() {
            return this.enable;
        }

        public GetNacosSkillDetailResponseBodyData setFrom(String from) {
            this.from = from;
            return this;
        }
        public String getFrom() {
            return this.from;
        }

        public GetNacosSkillDetailResponseBodyData setLabels(java.util.Map<String, String> labels) {
            this.labels = labels;
            return this;
        }
        public java.util.Map<String, String> getLabels() {
            return this.labels;
        }

        public GetNacosSkillDetailResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetNacosSkillDetailResponseBodyData setNamespaceId(String namespaceId) {
            this.namespaceId = namespaceId;
            return this;
        }
        public String getNamespaceId() {
            return this.namespaceId;
        }

        public GetNacosSkillDetailResponseBodyData setOnlineCnt(Integer onlineCnt) {
            this.onlineCnt = onlineCnt;
            return this;
        }
        public Integer getOnlineCnt() {
            return this.onlineCnt;
        }

        public GetNacosSkillDetailResponseBodyData setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetNacosSkillDetailResponseBodyData setReviewingVersion(String reviewingVersion) {
            this.reviewingVersion = reviewingVersion;
            return this;
        }
        public String getReviewingVersion() {
            return this.reviewingVersion;
        }

        public GetNacosSkillDetailResponseBodyData setScope(String scope) {
            this.scope = scope;
            return this;
        }
        public String getScope() {
            return this.scope;
        }

        public GetNacosSkillDetailResponseBodyData setUpdateTime(Long updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public Long getUpdateTime() {
            return this.updateTime;
        }

        public GetNacosSkillDetailResponseBodyData setVersions(java.util.List<GetNacosSkillDetailResponseBodyDataVersions> versions) {
            this.versions = versions;
            return this;
        }
        public java.util.List<GetNacosSkillDetailResponseBodyDataVersions> getVersions() {
            return this.versions;
        }

        public GetNacosSkillDetailResponseBodyData setWriteable(Boolean writeable) {
            this.writeable = writeable;
            return this;
        }
        public Boolean getWriteable() {
            return this.writeable;
        }

    }

}
