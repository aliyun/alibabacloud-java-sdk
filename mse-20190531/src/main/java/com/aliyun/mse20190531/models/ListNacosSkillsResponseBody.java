// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class ListNacosSkillsResponseBody extends TeaModel {
    /**
     * <p>The total number of skills that match the query conditions, the page number, and the summary list of the current page.</p>
     */
    @NameInMap("Data")
    public ListNacosSkillsResponseBodyData data;

    /**
     * <p>The maximum number of records for a single request. This field is provided only when the backend returns it.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token used to query subsequent data. This field is provided only when the backend returns it.</p>
     * 
     * <strong>example:</strong>
     * <p>next-page-token</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The unique identifier of the request, which is used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>01A21B08-0DD9-56B1-8946-3A0BB16A113E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListNacosSkillsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListNacosSkillsResponseBody self = new ListNacosSkillsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListNacosSkillsResponseBody setData(ListNacosSkillsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListNacosSkillsResponseBodyData getData() {
        return this.data;
    }

    public ListNacosSkillsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListNacosSkillsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListNacosSkillsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListNacosSkillsResponseBodyDataPageItems extends TeaModel {
        /**
         * <p>The business category tags of the skill, returned as a JSON array string.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;Customer service&quot;,&quot;Knowledge base&quot;]</p>
         */
        @NameInMap("BizTags")
        public String bizTags;

        /**
         * <p>The functional description of the skill.</p>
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
         * <p>The draft mode. Valid values: VERSIONED (numbered draft mode, where each draft corresponds to a specific version number) and HEAD (workspace mode, which uses a permanent draft workspace for in-place overwriting and publishing version snapshots).</p>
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
         * <p>Indicates whether the entire skill is enabled. This is independent of the online status of a single version.</p>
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
         * <p>The version identifier of the working version submitted for review. To determine whether it is still under review, check the Status of this version.</p>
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
         * <p>The time when the skill was last updated. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1760000001000</p>
         */
        @NameInMap("UpdateTime")
        public Long updateTime;

        /**
         * <p>Indicates whether the current caller identity can modify this skill.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Writeable")
        public Boolean writeable;

        public static ListNacosSkillsResponseBodyDataPageItems build(java.util.Map<String, ?> map) throws Exception {
            ListNacosSkillsResponseBodyDataPageItems self = new ListNacosSkillsResponseBodyDataPageItems();
            return TeaModel.build(map, self);
        }

        public ListNacosSkillsResponseBodyDataPageItems setBizTags(String bizTags) {
            this.bizTags = bizTags;
            return this;
        }
        public String getBizTags() {
            return this.bizTags;
        }

        public ListNacosSkillsResponseBodyDataPageItems setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListNacosSkillsResponseBodyDataPageItems setDownloadCount(Long downloadCount) {
            this.downloadCount = downloadCount;
            return this;
        }
        public Long getDownloadCount() {
            return this.downloadCount;
        }

        public ListNacosSkillsResponseBodyDataPageItems setDraftMode(String draftMode) {
            this.draftMode = draftMode;
            return this;
        }
        public String getDraftMode() {
            return this.draftMode;
        }

        public ListNacosSkillsResponseBodyDataPageItems setEditingVersion(String editingVersion) {
            this.editingVersion = editingVersion;
            return this;
        }
        public String getEditingVersion() {
            return this.editingVersion;
        }

        public ListNacosSkillsResponseBodyDataPageItems setEnable(Boolean enable) {
            this.enable = enable;
            return this;
        }
        public Boolean getEnable() {
            return this.enable;
        }

        public ListNacosSkillsResponseBodyDataPageItems setFrom(String from) {
            this.from = from;
            return this;
        }
        public String getFrom() {
            return this.from;
        }

        public ListNacosSkillsResponseBodyDataPageItems setLabels(java.util.Map<String, String> labels) {
            this.labels = labels;
            return this;
        }
        public java.util.Map<String, String> getLabels() {
            return this.labels;
        }

        public ListNacosSkillsResponseBodyDataPageItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListNacosSkillsResponseBodyDataPageItems setNamespaceId(String namespaceId) {
            this.namespaceId = namespaceId;
            return this;
        }
        public String getNamespaceId() {
            return this.namespaceId;
        }

        public ListNacosSkillsResponseBodyDataPageItems setOnlineCnt(Integer onlineCnt) {
            this.onlineCnt = onlineCnt;
            return this;
        }
        public Integer getOnlineCnt() {
            return this.onlineCnt;
        }

        public ListNacosSkillsResponseBodyDataPageItems setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListNacosSkillsResponseBodyDataPageItems setReviewingVersion(String reviewingVersion) {
            this.reviewingVersion = reviewingVersion;
            return this;
        }
        public String getReviewingVersion() {
            return this.reviewingVersion;
        }

        public ListNacosSkillsResponseBodyDataPageItems setScope(String scope) {
            this.scope = scope;
            return this;
        }
        public String getScope() {
            return this.scope;
        }

        public ListNacosSkillsResponseBodyDataPageItems setUpdateTime(Long updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public Long getUpdateTime() {
            return this.updateTime;
        }

        public ListNacosSkillsResponseBodyDataPageItems setWriteable(Boolean writeable) {
            this.writeable = writeable;
            return this;
        }
        public Boolean getWriteable() {
            return this.writeable;
        }

    }

    public static class ListNacosSkillsResponseBodyData extends TeaModel {
        /**
         * <p>The summary information of the skills on the current page.</p>
         */
        @NameInMap("PageItems")
        public java.util.List<ListNacosSkillsResponseBodyDataPageItems> pageItems;

        /**
         * <p>The page number of the current result page, which corresponds to the PageNo request parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNumber")
        public Integer pageNumber;

        /**
         * <p>The total number of pages for the results that match the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("PagesAvailable")
        public Integer pagesAvailable;

        /**
         * <p>The total number of skills that match the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>21</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListNacosSkillsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListNacosSkillsResponseBodyData self = new ListNacosSkillsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListNacosSkillsResponseBodyData setPageItems(java.util.List<ListNacosSkillsResponseBodyDataPageItems> pageItems) {
            this.pageItems = pageItems;
            return this;
        }
        public java.util.List<ListNacosSkillsResponseBodyDataPageItems> getPageItems() {
            return this.pageItems;
        }

        public ListNacosSkillsResponseBodyData setPageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Integer getPageNumber() {
            return this.pageNumber;
        }

        public ListNacosSkillsResponseBodyData setPagesAvailable(Integer pagesAvailable) {
            this.pagesAvailable = pagesAvailable;
            return this;
        }
        public Integer getPagesAvailable() {
            return this.pagesAvailable;
        }

        public ListNacosSkillsResponseBodyData setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
