// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListFileDetectCustomRuleResponseBody extends TeaModel {
    /**
     * <p>The data details.</p>
     */
    @NameInMap("Data")
    public java.util.List<ListFileDetectCustomRuleResponseBodyData> data;

    /**
     * <p>The pagination information.</p>
     */
    @NameInMap("PageInfo")
    public ListFileDetectCustomRuleResponseBodyPageInfo pageInfo;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>52870893-48A7-5A9E-9E05-6253E5B6****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListFileDetectCustomRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListFileDetectCustomRuleResponseBody self = new ListFileDetectCustomRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public ListFileDetectCustomRuleResponseBody setData(java.util.List<ListFileDetectCustomRuleResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListFileDetectCustomRuleResponseBodyData> getData() {
        return this.data;
    }

    public ListFileDetectCustomRuleResponseBody setPageInfo(ListFileDetectCustomRuleResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public ListFileDetectCustomRuleResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public ListFileDetectCustomRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListFileDetectCustomRuleResponseBodyDataRuleContent extends TeaModel {
        /**
         * <p>The type of the matching item. Valid values:</p>
         * <ul>
         * <li><p><strong>MD5</strong>: The MD5 hash of the file.</p>
         * </li>
         * <li><p><strong>SHA256</strong>: The SHA-256 hash of the file.</p>
         * </li>
         * <li><p><strong>PATH</strong>: The file path.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PATH</p>
         */
        @NameInMap("ItemType")
        public String itemType;

        /**
         * <p>The value of the matching item.</p>
         * 
         * <strong>example:</strong>
         * <p>wei</p>
         */
        @NameInMap("ItemValue")
        public String itemValue;

        /**
         * <p>The matching operator. Valid values:</p>
         * <ul>
         * <li><p><strong>str_equal</strong>: Equal to.</p>
         * </li>
         * <li><p><strong>str_not_equal</strong>: Not equal to.</p>
         * </li>
         * <li><p><strong>contains</strong>: Contains.</p>
         * </li>
         * <li><p><strong>not_contains</strong>: Does not contain.</p>
         * </li>
         * <li><p><strong>regex</strong>: Regular expression match.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>str_equal</p>
         */
        @NameInMap("Operator")
        public String operator;

        public static ListFileDetectCustomRuleResponseBodyDataRuleContent build(java.util.Map<String, ?> map) throws Exception {
            ListFileDetectCustomRuleResponseBodyDataRuleContent self = new ListFileDetectCustomRuleResponseBodyDataRuleContent();
            return TeaModel.build(map, self);
        }

        public ListFileDetectCustomRuleResponseBodyDataRuleContent setItemType(String itemType) {
            this.itemType = itemType;
            return this;
        }
        public String getItemType() {
            return this.itemType;
        }

        public ListFileDetectCustomRuleResponseBodyDataRuleContent setItemValue(String itemValue) {
            this.itemValue = itemValue;
            return this;
        }
        public String getItemValue() {
            return this.itemValue;
        }

        public ListFileDetectCustomRuleResponseBodyDataRuleContent setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

    }

    public static class ListFileDetectCustomRuleResponseBodyData extends TeaModel {
        /**
         * <p>The selected asset scope. Valid values:</p>
         * <ul>
         * <li><strong>all_bucket</strong>: All buckets.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>all_bucket</p>
         */
        @NameInMap("AssetSelectionFlag")
        public String assetSelectionFlag;

        /**
         * <p>The list of buckets where the rule takes effect.</p>
         */
        @NameInMap("BucketList")
        public java.util.List<String> bucketList;

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>Custom defense configuration</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The name of the threat tag.</p>
         * 
         * <strong>example:</strong>
         * <p>WebShell</p>
         */
        @NameInMap("EventName")
        public String eventName;

        /**
         * <p>The time when the rule was last modified. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1731290400000</p>
         */
        @NameInMap("GmtModified")
        public Long gmtModified;

        /**
         * <p>The rule IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>8199</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The remark.</p>
         * 
         * <strong>example:</strong>
         * <p>Core business directory detection rule</p>
         */
        @NameInMap("Remark")
        public String remark;

        /**
         * <p>The risk level. Valid values:</p>
         * <ul>
         * <li><strong>high</strong>: High-risk.</li>
         * <li><strong>medium</strong>: Medium-risk.</li>
         * <li><strong>low</strong>: Low-risk.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>medium</p>
         */
        @NameInMap("RiskLevel")
        public String riskLevel;

        /**
         * <p>The rule content.</p>
         */
        @NameInMap("RuleContent")
        public java.util.List<ListFileDetectCustomRuleResponseBodyDataRuleContent> ruleContent;

        /**
         * <p>The product type for which the rule takes effect. Valid values:</p>
         * <ul>
         * <li><strong>OSS</strong>: Object Storage Service (OSS).</li>
         * <li><strong>NAS</strong>: File Storage NAS.
         * This parameter may be empty for historical rules.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OSS</p>
         */
        @NameInMap("Source")
        public String source;

        /**
         * <p>The status of the rule. Valid values:</p>
         * <ul>
         * <li><p><strong>0</strong>: Disabled.</p>
         * </li>
         * <li><p><strong>1</strong>: Enabled.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Status")
        public Integer status;

        public static ListFileDetectCustomRuleResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListFileDetectCustomRuleResponseBodyData self = new ListFileDetectCustomRuleResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListFileDetectCustomRuleResponseBodyData setAssetSelectionFlag(String assetSelectionFlag) {
            this.assetSelectionFlag = assetSelectionFlag;
            return this;
        }
        public String getAssetSelectionFlag() {
            return this.assetSelectionFlag;
        }

        public ListFileDetectCustomRuleResponseBodyData setBucketList(java.util.List<String> bucketList) {
            this.bucketList = bucketList;
            return this;
        }
        public java.util.List<String> getBucketList() {
            return this.bucketList;
        }

        public ListFileDetectCustomRuleResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListFileDetectCustomRuleResponseBodyData setEventName(String eventName) {
            this.eventName = eventName;
            return this;
        }
        public String getEventName() {
            return this.eventName;
        }

        public ListFileDetectCustomRuleResponseBodyData setGmtModified(Long gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public Long getGmtModified() {
            return this.gmtModified;
        }

        public ListFileDetectCustomRuleResponseBodyData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListFileDetectCustomRuleResponseBodyData setRemark(String remark) {
            this.remark = remark;
            return this;
        }
        public String getRemark() {
            return this.remark;
        }

        public ListFileDetectCustomRuleResponseBodyData setRiskLevel(String riskLevel) {
            this.riskLevel = riskLevel;
            return this;
        }
        public String getRiskLevel() {
            return this.riskLevel;
        }

        public ListFileDetectCustomRuleResponseBodyData setRuleContent(java.util.List<ListFileDetectCustomRuleResponseBodyDataRuleContent> ruleContent) {
            this.ruleContent = ruleContent;
            return this;
        }
        public java.util.List<ListFileDetectCustomRuleResponseBodyDataRuleContent> getRuleContent() {
            return this.ruleContent;
        }

        public ListFileDetectCustomRuleResponseBodyData setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public ListFileDetectCustomRuleResponseBodyData setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

    }

    public static class ListFileDetectCustomRuleResponseBodyPageInfo extends TeaModel {
        /**
         * <p>The number of entries returned on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("Count")
        public Integer count;

        /**
         * <p>The current page number of the returned result.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Integer currentPage;

        /**
         * <p>The maximum number of entries returned per page in a paging query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListFileDetectCustomRuleResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            ListFileDetectCustomRuleResponseBodyPageInfo self = new ListFileDetectCustomRuleResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public ListFileDetectCustomRuleResponseBodyPageInfo setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

        public ListFileDetectCustomRuleResponseBodyPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public ListFileDetectCustomRuleResponseBodyPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListFileDetectCustomRuleResponseBodyPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
