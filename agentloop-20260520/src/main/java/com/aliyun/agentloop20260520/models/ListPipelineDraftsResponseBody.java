// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class ListPipelineDraftsResponseBody extends TeaModel {
    /**
     * <p>The list of draft summaries.</p>
     */
    @NameInMap("drafts")
    public java.util.List<ListPipelineDraftsResponseBodyDrafts> drafts;

    /**
     * <p>The maximum number of results returned in this request.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The reserved token for the next page. The current version always returns an empty string.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>9ACFB10A-1B2C-3D4E-5F6G-7H8I9J0K1L2M</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListPipelineDraftsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListPipelineDraftsResponseBody self = new ListPipelineDraftsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListPipelineDraftsResponseBody setDrafts(java.util.List<ListPipelineDraftsResponseBodyDrafts> drafts) {
        this.drafts = drafts;
        return this;
    }
    public java.util.List<ListPipelineDraftsResponseBodyDrafts> getDrafts() {
        return this.drafts;
    }

    public ListPipelineDraftsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListPipelineDraftsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListPipelineDraftsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListPipelineDraftsResponseBodyDrafts extends TeaModel {
        /**
         * <p>The time when the draft was created. The time is in the UTC RFC 3339 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-10T02:00:00Z</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The unique identifier of the draft. For published snapshots, the value is in the published:<pipelineName> format.</p>
         * 
         * <strong>example:</strong>
         * <p>published:my-pipeline</p>
         */
        @NameInMap("draftId")
        public String draftId;

        /**
         * <p>The draft type. Valid values: DRAFT and PUBLISHED.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLISHED</p>
         */
        @NameInMap("draftType")
        public String draftType;

        /**
         * <p>The name of the associated pipeline. An empty string is returned for newly created drafts.</p>
         * 
         * <strong>example:</strong>
         * <p>my-pipeline</p>
         */
        @NameInMap("pipelineName")
        public String pipelineName;

        /**
         * <p>The lightweight JSON summary used to display the draft, which includes information such as the source, number of fields, and time.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;rowModel&quot;:&quot;trace&quot;,&quot;sourceProject&quot;:&quot;demo-project&quot;,&quot;sourceLogstore&quot;:&quot;demo-logstore&quot;,&quot;modeKey&quot;:&quot;create&quot;,&quot;totalFields&quot;:0,&quot;pickerRecordCount&quot;:0,&quot;previewNames&quot;:&quot;&quot;,&quot;hasEntryState&quot;:false,&quot;createdAt&quot;:1796868000000,&quot;updatedAt&quot;:1796868300000}</p>
         */
        @NameInMap("summary")
        public Object summary;

        /**
         * <p>The time when the draft was last saved. The time is in the UTC RFC 3339 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-10T02:05:00Z</p>
         */
        @NameInMap("updateTime")
        public String updateTime;

        public static ListPipelineDraftsResponseBodyDrafts build(java.util.Map<String, ?> map) throws Exception {
            ListPipelineDraftsResponseBodyDrafts self = new ListPipelineDraftsResponseBodyDrafts();
            return TeaModel.build(map, self);
        }

        public ListPipelineDraftsResponseBodyDrafts setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListPipelineDraftsResponseBodyDrafts setDraftId(String draftId) {
            this.draftId = draftId;
            return this;
        }
        public String getDraftId() {
            return this.draftId;
        }

        public ListPipelineDraftsResponseBodyDrafts setDraftType(String draftType) {
            this.draftType = draftType;
            return this;
        }
        public String getDraftType() {
            return this.draftType;
        }

        public ListPipelineDraftsResponseBodyDrafts setPipelineName(String pipelineName) {
            this.pipelineName = pipelineName;
            return this;
        }
        public String getPipelineName() {
            return this.pipelineName;
        }

        public ListPipelineDraftsResponseBodyDrafts setSummary(Object summary) {
            this.summary = summary;
            return this;
        }
        public Object getSummary() {
            return this.summary;
        }

        public ListPipelineDraftsResponseBodyDrafts setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

    }

}
