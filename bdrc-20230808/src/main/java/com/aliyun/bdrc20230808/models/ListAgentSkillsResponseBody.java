// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class ListAgentSkillsResponseBody extends TeaModel {
    /**
     * <p>The response data.</p>
     */
    @NameInMap("Data")
    public ListAgentSkillsResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>700683DE-***-7DF9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListAgentSkillsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAgentSkillsResponseBody self = new ListAgentSkillsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAgentSkillsResponseBody setData(ListAgentSkillsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListAgentSkillsResponseBodyData getData() {
        return this.data;
    }

    public ListAgentSkillsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAgentSkillsResponseBodyDataContent extends TeaModel {
        /**
         * <p>The skill name.</p>
         * 
         * <strong>example:</strong>
         * <p>alibabacloud-cloudbackup-skill</p>
         */
        @NameInMap("SkillName")
        public String skillName;

        /**
         * <p>The skill scope.</p>
         * 
         * <strong>example:</strong>
         * <p>system</p>
         */
        @NameInMap("SkillScope")
        public String skillScope;

        public static ListAgentSkillsResponseBodyDataContent build(java.util.Map<String, ?> map) throws Exception {
            ListAgentSkillsResponseBodyDataContent self = new ListAgentSkillsResponseBodyDataContent();
            return TeaModel.build(map, self);
        }

        public ListAgentSkillsResponseBodyDataContent setSkillName(String skillName) {
            this.skillName = skillName;
            return this;
        }
        public String getSkillName() {
            return this.skillName;
        }

        public ListAgentSkillsResponseBodyDataContent setSkillScope(String skillScope) {
            this.skillScope = skillScope;
            return this;
        }
        public String getSkillScope() {
            return this.skillScope;
        }

    }

    public static class ListAgentSkillsResponseBodyData extends TeaModel {
        /**
         * <p>The list of skills.</p>
         */
        @NameInMap("Content")
        public java.util.List<ListAgentSkillsResponseBodyDataContent> content;

        /**
         * <p>The page size.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("MaxResults")
        public Integer maxResults;

        /**
         * <p>The pagination token. An empty value indicates that no more data is available.</p>
         * 
         * <strong>example:</strong>
         * <p>MTA=</p>
         */
        @NameInMap("NextToken")
        public String nextToken;

        /**
         * <p>The total number of skills.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListAgentSkillsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAgentSkillsResponseBodyData self = new ListAgentSkillsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAgentSkillsResponseBodyData setContent(java.util.List<ListAgentSkillsResponseBodyDataContent> content) {
            this.content = content;
            return this;
        }
        public java.util.List<ListAgentSkillsResponseBodyDataContent> getContent() {
            return this.content;
        }

        public ListAgentSkillsResponseBodyData setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListAgentSkillsResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

        public ListAgentSkillsResponseBodyData setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
