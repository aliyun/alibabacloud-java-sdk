// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetQuotaRoutingRuleResponseBody extends TeaModel {
    /**
     * <p>The configuration of the specified routing rule.</p>
     */
    @NameInMap("data")
    public GetQuotaRoutingRuleResponseBodyData data;

    /**
     * <p>The ID of the request. You can use the request ID to query request logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetQuotaRoutingRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetQuotaRoutingRuleResponseBody self = new GetQuotaRoutingRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public GetQuotaRoutingRuleResponseBody setData(GetQuotaRoutingRuleResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetQuotaRoutingRuleResponseBodyData getData() {
        return this.data;
    }

    public GetQuotaRoutingRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetQuotaRoutingRuleResponseBodyData extends TeaModel {
        /**
         * <p>The routing mode of the rule. The example indicates the exclusive mode.</p>
         * 
         * <strong>example:</strong>
         * <p>EXCLUSIVE</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>The name of the routing rule.</p>
         * 
         * <strong>example:</strong>
         * <p>example_route_rule</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The matched job priority range.</p>
         */
        @NameInMap("priorityRange")
        public java.util.List<Integer> priorityRange;

        /**
         * <p>The list of matched product IDs.</p>
         */
        @NameInMap("productIdList")
        public java.util.List<String> productIdList;

        /**
         * <p>The list of matched project names.</p>
         */
        @NameInMap("projectList")
        public java.util.List<String> projectList;

        /**
         * <p>The additional settings of the rule, returned as key-value pairs.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;odps.sql.type.system.odps2&quot;:&quot;true&quot;}</p>
         */
        @NameInMap("settings")
        public java.util.Map<String, String> settings;

        /**
         * <p>The list of matched job types.</p>
         */
        @NameInMap("typeList")
        public java.util.List<String> typeList;

        /**
         * <p>The list of matched user identifiers.</p>
         */
        @NameInMap("userList")
        public java.util.List<String> userList;

        public static GetQuotaRoutingRuleResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetQuotaRoutingRuleResponseBodyData self = new GetQuotaRoutingRuleResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetQuotaRoutingRuleResponseBodyData setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public GetQuotaRoutingRuleResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetQuotaRoutingRuleResponseBodyData setPriorityRange(java.util.List<Integer> priorityRange) {
            this.priorityRange = priorityRange;
            return this;
        }
        public java.util.List<Integer> getPriorityRange() {
            return this.priorityRange;
        }

        public GetQuotaRoutingRuleResponseBodyData setProductIdList(java.util.List<String> productIdList) {
            this.productIdList = productIdList;
            return this;
        }
        public java.util.List<String> getProductIdList() {
            return this.productIdList;
        }

        public GetQuotaRoutingRuleResponseBodyData setProjectList(java.util.List<String> projectList) {
            this.projectList = projectList;
            return this;
        }
        public java.util.List<String> getProjectList() {
            return this.projectList;
        }

        public GetQuotaRoutingRuleResponseBodyData setSettings(java.util.Map<String, String> settings) {
            this.settings = settings;
            return this;
        }
        public java.util.Map<String, String> getSettings() {
            return this.settings;
        }

        public GetQuotaRoutingRuleResponseBodyData setTypeList(java.util.List<String> typeList) {
            this.typeList = typeList;
            return this;
        }
        public java.util.List<String> getTypeList() {
            return this.typeList;
        }

        public GetQuotaRoutingRuleResponseBodyData setUserList(java.util.List<String> userList) {
            this.userList = userList;
            return this;
        }
        public java.util.List<String> getUserList() {
            return this.userList;
        }

    }

}
