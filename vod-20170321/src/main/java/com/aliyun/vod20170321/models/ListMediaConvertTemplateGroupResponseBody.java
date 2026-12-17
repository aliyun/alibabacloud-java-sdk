// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vod20170321.models;

import com.aliyun.tea.*;

public class ListMediaConvertTemplateGroupResponseBody extends TeaModel {
    /**
     * <p>The maximum number of entries returned in the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination cursor for the next page, in the format of page_N. If this parameter is not returned, all data has been read.</p>
     * 
     * <strong>example:</strong>
     * <p>page_2</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>25818875-5F78-4AF6-D7393642CA58****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The list of transcoding template groups.</p>
     */
    @NameInMap("TemplateGroupList")
    public java.util.List<ListMediaConvertTemplateGroupResponseBodyTemplateGroupList> templateGroupList;

    /**
     * <p>The total number of transcoding template groups that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListMediaConvertTemplateGroupResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListMediaConvertTemplateGroupResponseBody self = new ListMediaConvertTemplateGroupResponseBody();
        return TeaModel.build(map, self);
    }

    public ListMediaConvertTemplateGroupResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListMediaConvertTemplateGroupResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListMediaConvertTemplateGroupResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListMediaConvertTemplateGroupResponseBody setTemplateGroupList(java.util.List<ListMediaConvertTemplateGroupResponseBodyTemplateGroupList> templateGroupList) {
        this.templateGroupList = templateGroupList;
        return this;
    }
    public java.util.List<ListMediaConvertTemplateGroupResponseBodyTemplateGroupList> getTemplateGroupList() {
        return this.templateGroupList;
    }

    public ListMediaConvertTemplateGroupResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListMediaConvertTemplateGroupResponseBodyTemplateGroupList extends TeaModel {
        /**
         * <p>The application ID. Default value: <strong>app-1000000</strong>. For more information, see <a href="https://help.aliyun.com/document_detail/113600.html">Multiple applications</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>app-****</p>
         */
        @NameInMap("AppId")
        public String appId;

        /**
         * <p>The creation time. The time is displayed in UTC in the yyyy-MM-ddTHH:mm:ssZ format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-04-10T08:00:00Z</p>
         */
        @NameInMap("CreationTime")
        public String creationTime;

        /**
         * <p>The group-level configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;AutoStreamName&quot;:&quot;{RunId}_master&quot;}</p>
         */
        @NameInMap("GroupConfig")
        public String groupConfig;

        /**
         * <p>The modification time. The time is displayed in UTC in the yyyy-MM-ddTHH:mm:ssZ format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-04-10T08:00:00Z</p>
         */
        @NameInMap("ModifyTime")
        public String modifyTime;

        /**
         * <p>The name of the transcoding template group.</p>
         * 
         * <strong>example:</strong>
         * <p>mcTemplateGroup</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The type of the template group. Valid values:</p>
         * <ul>
         * <li><strong>Normal</strong>: normal transcoding template group</li>
         * <li><strong>VideoPackage</strong>: video packaging template group</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        @NameInMap("TemplateType")
        public String templateType;

        /**
         * <p>The ID of the transcoding template group.</p>
         * 
         * <strong>example:</strong>
         * <p>4c71a339fe52b4fa6f4527****</p>
         */
        @NameInMap("TranscodeTemplateGroupId")
        public String transcodeTemplateGroupId;

        public static ListMediaConvertTemplateGroupResponseBodyTemplateGroupList build(java.util.Map<String, ?> map) throws Exception {
            ListMediaConvertTemplateGroupResponseBodyTemplateGroupList self = new ListMediaConvertTemplateGroupResponseBodyTemplateGroupList();
            return TeaModel.build(map, self);
        }

        public ListMediaConvertTemplateGroupResponseBodyTemplateGroupList setAppId(String appId) {
            this.appId = appId;
            return this;
        }
        public String getAppId() {
            return this.appId;
        }

        public ListMediaConvertTemplateGroupResponseBodyTemplateGroupList setCreationTime(String creationTime) {
            this.creationTime = creationTime;
            return this;
        }
        public String getCreationTime() {
            return this.creationTime;
        }

        public ListMediaConvertTemplateGroupResponseBodyTemplateGroupList setGroupConfig(String groupConfig) {
            this.groupConfig = groupConfig;
            return this;
        }
        public String getGroupConfig() {
            return this.groupConfig;
        }

        public ListMediaConvertTemplateGroupResponseBodyTemplateGroupList setModifyTime(String modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public String getModifyTime() {
            return this.modifyTime;
        }

        public ListMediaConvertTemplateGroupResponseBodyTemplateGroupList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListMediaConvertTemplateGroupResponseBodyTemplateGroupList setTemplateType(String templateType) {
            this.templateType = templateType;
            return this;
        }
        public String getTemplateType() {
            return this.templateType;
        }

        public ListMediaConvertTemplateGroupResponseBodyTemplateGroupList setTranscodeTemplateGroupId(String transcodeTemplateGroupId) {
            this.transcodeTemplateGroupId = transcodeTemplateGroupId;
            return this;
        }
        public String getTranscodeTemplateGroupId() {
            return this.transcodeTemplateGroupId;
        }

    }

}
