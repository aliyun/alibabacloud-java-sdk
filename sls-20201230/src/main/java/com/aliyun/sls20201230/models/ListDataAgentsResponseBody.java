// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class ListDataAgentsResponseBody extends TeaModel {
    /**
     * <p>The list of DataAgents, sorted by creation time in descending order. An empty array is returned if no matching results are found.</p>
     */
    @NameInMap("items")
    public java.util.List<ListDataAgentsResponseBodyItems> items;

    /**
     * <p>The pagination cursor for the next page. This field is not returned when the last page is reached, and no further requests are needed.</p>
     * 
     * <strong>example:</strong>
     * <p>MjAyNi0wOC0xNFQxMDowMDowM1oAbXktYWdlbnQ</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListDataAgentsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListDataAgentsResponseBody self = new ListDataAgentsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListDataAgentsResponseBody setItems(java.util.List<ListDataAgentsResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListDataAgentsResponseBodyItems> getItems() {
        return this.items;
    }

    public ListDataAgentsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public static class ListDataAgentsResponseBodyItems extends TeaModel {
        /**
         * <p>The list of context model names associated with the DataAgent.</p>
         */
        @NameInMap("contextModels")
        public java.util.List<String> contextModels;

        /**
         * <p>The creation time in ISO 8601 format in the UTC time zone, accurate to seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-14T10:00:03Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The description of the DataAgent. An empty string is returned if not set.</p>
         * 
         * <strong>example:</strong>
         * <p>Responsible for analyzing order and revenue-related logs and generating daily summary reports</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The display name. An empty string is returned if not set, and it is not backfilled with the name value. When displaying, fall back to displayName || name.</p>
         * 
         * <strong>example:</strong>
         * <p>Order analysis assistant</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The name of the DataAgent.</p>
         * 
         * <strong>example:</strong>
         * <p>order-analysis-agent</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The ARN of the RAM role assumed by the DataAgent.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::123456789012****:role/sls-dataagent-role</p>
         */
        @NameInMap("roleArn")
        public String roleArn;

        /**
         * <p>The system prompt of the DataAgent. An empty string is returned if not set.</p>
         * 
         * <strong>example:</strong>
         * <p>You are a data analysis assistant for the order domain. Only answer questions related to orders and revenue. If you are unsure, explain the reason instead of guessing</p>
         */
        @NameInMap("systemPrompt")
        public String systemPrompt;

        /**
         * <p>The time of the last update. The format is the same as createdAt.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-15T09:20:31Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static ListDataAgentsResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListDataAgentsResponseBodyItems self = new ListDataAgentsResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListDataAgentsResponseBodyItems setContextModels(java.util.List<String> contextModels) {
            this.contextModels = contextModels;
            return this;
        }
        public java.util.List<String> getContextModels() {
            return this.contextModels;
        }

        public ListDataAgentsResponseBodyItems setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListDataAgentsResponseBodyItems setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListDataAgentsResponseBodyItems setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public ListDataAgentsResponseBodyItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListDataAgentsResponseBodyItems setRoleArn(String roleArn) {
            this.roleArn = roleArn;
            return this;
        }
        public String getRoleArn() {
            return this.roleArn;
        }

        public ListDataAgentsResponseBodyItems setSystemPrompt(String systemPrompt) {
            this.systemPrompt = systemPrompt;
            return this;
        }
        public String getSystemPrompt() {
            return this.systemPrompt;
        }

        public ListDataAgentsResponseBodyItems setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

}
