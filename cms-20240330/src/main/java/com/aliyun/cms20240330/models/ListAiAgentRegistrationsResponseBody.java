// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAiAgentRegistrationsResponseBody extends TeaModel {
    /**
     * <p>The list of enabled AI agent registration records returned on the current page.</p>
     */
    @NameInMap("agentList")
    public java.util.List<ListAiAgentRegistrationsResponseBodyAgentList> agentList;

    /**
     * <p>The actual maximum number of records returned per page used by the server.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token used to query the next page. If a non-empty value is returned, pass it as is to the <code>nextToken</code> parameter in the next request. An empty string indicates that no more pages are available.</p>
     * 
     * <strong>example:</strong>
     * <p>c3lzOjIw</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>12A3B456-78CD-490E-90A1-00000000B002</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of registration records that meet the query conditions, returned in the first query. Subsequent pages return <code>-1</code>. You can use the total count returned on the first page.</p>
     * 
     * <strong>example:</strong>
     * <p>21</p>
     */
    @NameInMap("totalCount")
    public Integer totalCount;

    public static ListAiAgentRegistrationsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAiAgentRegistrationsResponseBody self = new ListAiAgentRegistrationsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAiAgentRegistrationsResponseBody setAgentList(java.util.List<ListAiAgentRegistrationsResponseBodyAgentList> agentList) {
        this.agentList = agentList;
        return this;
    }
    public java.util.List<ListAiAgentRegistrationsResponseBodyAgentList> getAgentList() {
        return this.agentList;
    }

    public ListAiAgentRegistrationsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAiAgentRegistrationsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAiAgentRegistrationsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAiAgentRegistrationsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListAiAgentRegistrationsResponseBodyAgentList extends TeaModel {
        /**
         * <p>The main feature description of the AI agent.</p>
         * 
         * <strong>example:</strong>
         * <p>Automatically performs root cause analysis on alerts, generates analysis reports, and sends notifications</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The English feature description of the AI agent.</p>
         * 
         * <strong>example:</strong>
         * <p>Automatically performs root cause analysis on alerts, generates reports, and notifies.</p>
         */
        @NameInMap("descriptionEn")
        public String descriptionEn;

        /**
         * <p>The primary display name of the AI agent.</p>
         * 
         * <strong>example:</strong>
         * <p>Intelligent Root Cause Analysis Agent</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The English display name of the AI agent.</p>
         * 
         * <strong>example:</strong>
         * <p>RCA Agent</p>
         */
        @NameInMap("nameEn")
        public String nameEn;

        /**
         * <p>The maximum rate for delivering events to the AI agent, in events per minute.</p>
         * 
         * <strong>example:</strong>
         * <p>5000</p>
         */
        @NameInMap("rateLimitPerMin")
        public Integer rateLimitPerMin;

        /**
         * <p>The source of the AI agent registration record. <code>SYSTEM</code> indicates a system-level registration.</p>
         * 
         * <strong>example:</strong>
         * <p>SYSTEM</p>
         */
        @NameInMap("source")
        public String source;

        /**
         * <p>The registration status of the AI agent. <code>ACTIVE</code> indicates that the AI agent is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>ACTIVE</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The unique identifier of the AI agent.</p>
         * 
         * <strong>example:</strong>
         * <p>agent-rca-001</p>
         */
        @NameInMap("uuid")
        public String uuid;

        public static ListAiAgentRegistrationsResponseBodyAgentList build(java.util.Map<String, ?> map) throws Exception {
            ListAiAgentRegistrationsResponseBodyAgentList self = new ListAiAgentRegistrationsResponseBodyAgentList();
            return TeaModel.build(map, self);
        }

        public ListAiAgentRegistrationsResponseBodyAgentList setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListAiAgentRegistrationsResponseBodyAgentList setDescriptionEn(String descriptionEn) {
            this.descriptionEn = descriptionEn;
            return this;
        }
        public String getDescriptionEn() {
            return this.descriptionEn;
        }

        public ListAiAgentRegistrationsResponseBodyAgentList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListAiAgentRegistrationsResponseBodyAgentList setNameEn(String nameEn) {
            this.nameEn = nameEn;
            return this;
        }
        public String getNameEn() {
            return this.nameEn;
        }

        public ListAiAgentRegistrationsResponseBodyAgentList setRateLimitPerMin(Integer rateLimitPerMin) {
            this.rateLimitPerMin = rateLimitPerMin;
            return this;
        }
        public Integer getRateLimitPerMin() {
            return this.rateLimitPerMin;
        }

        public ListAiAgentRegistrationsResponseBodyAgentList setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public ListAiAgentRegistrationsResponseBodyAgentList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListAiAgentRegistrationsResponseBodyAgentList setUuid(String uuid) {
            this.uuid = uuid;
            return this;
        }
        public String getUuid() {
            return this.uuid;
        }

    }

}
