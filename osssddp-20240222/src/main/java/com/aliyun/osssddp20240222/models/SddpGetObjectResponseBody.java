// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpGetObjectResponseBody extends TeaModel {
    /**
     * <p>The details of rule hits for the current object.</p>
     */
    @NameInMap("OssObjectDetail")
    public SddpGetObjectResponseBodyOssObjectDetail ossObjectDetail;

    /**
     * <p>The unique identifier of the request. You can use this ID to query call records.</p>
     * 
     * <strong>example:</strong>
     * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SddpGetObjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SddpGetObjectResponseBody self = new SddpGetObjectResponseBody();
        return TeaModel.build(map, self);
    }

    public SddpGetObjectResponseBody setOssObjectDetail(SddpGetObjectResponseBodyOssObjectDetail ossObjectDetail) {
        this.ossObjectDetail = ossObjectDetail;
        return this;
    }
    public SddpGetObjectResponseBodyOssObjectDetail getOssObjectDetail() {
        return this.ossObjectDetail;
    }

    public SddpGetObjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class SddpGetObjectResponseBodyOssObjectDetailRuleListModelTags extends TeaModel {
        /**
         * <p>The ID of the model tag.</p>
         * 
         * <strong>example:</strong>
         * <p>101</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The name of the model tag. This field is available only when the name is included in the response.</p>
         * 
         * <strong>example:</strong>
         * <p>Sensitive data</p>
         */
        @NameInMap("Name")
        public String name;

        public static SddpGetObjectResponseBodyOssObjectDetailRuleListModelTags build(java.util.Map<String, ?> map) throws Exception {
            SddpGetObjectResponseBodyOssObjectDetailRuleListModelTags self = new SddpGetObjectResponseBodyOssObjectDetailRuleListModelTags();
            return TeaModel.build(map, self);
        }

        public SddpGetObjectResponseBodyOssObjectDetailRuleListModelTags setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public SddpGetObjectResponseBodyOssObjectDetailRuleListModelTags setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class SddpGetObjectResponseBodyOssObjectDetailRuleList extends TeaModel {
        /**
         * <p>The categorization name of the rule hits.</p>
         * 
         * <strong>example:</strong>
         * <p>Contact information</p>
         */
        @NameInMap("CategoryName")
        public String categoryName;

        /**
         * <p>The number of times the rule is hit.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("Count")
        public Long count;

        /**
         * <p>The list of tags associated with the hit model.</p>
         */
        @NameInMap("ModelTags")
        public java.util.List<SddpGetObjectResponseBodyOssObjectDetailRuleListModelTags> modelTags;

        /**
         * <p>The risk level of the rule hits. The risk level ID. An ID of <code>1</code> corresponds to <code>S0</code>, and IDs <code>2</code> to <code>11</code> correspond to <code>S1</code> to <code>S10</code> in sequence. A larger number indicates a higher risk level.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("RiskLevelId")
        public Long riskLevelId;

        /**
         * <p>The name of the hit recognition rule.</p>
         * 
         * <strong>example:</strong>
         * <p>Email address</p>
         */
        @NameInMap("RuleName")
        public String ruleName;

        /**
         * <p>The list of hit samples returned for the rule.</p>
         */
        @NameInMap("SampleList")
        public java.util.List<String> sampleList;

        /**
         * <p>The original JSON array string of the hit samples. After parsing, it becomes a string array where each string represents a sample. For example, the following array contains one email sample. You can directly use the parsed SampleList field.</p>
         * <pre><code class="language-json">[
         *   &quot;name@example.com&quot;
         * ]
         * </code></pre>
         * 
         * <strong>example:</strong>
         * <p>[&quot;<a href="mailto:name@example.com">name@example.com</a>&quot;]</p>
         */
        @NameInMap("SampleListString")
        public String sampleListString;

        public static SddpGetObjectResponseBodyOssObjectDetailRuleList build(java.util.Map<String, ?> map) throws Exception {
            SddpGetObjectResponseBodyOssObjectDetailRuleList self = new SddpGetObjectResponseBodyOssObjectDetailRuleList();
            return TeaModel.build(map, self);
        }

        public SddpGetObjectResponseBodyOssObjectDetailRuleList setCategoryName(String categoryName) {
            this.categoryName = categoryName;
            return this;
        }
        public String getCategoryName() {
            return this.categoryName;
        }

        public SddpGetObjectResponseBodyOssObjectDetailRuleList setCount(Long count) {
            this.count = count;
            return this;
        }
        public Long getCount() {
            return this.count;
        }

        public SddpGetObjectResponseBodyOssObjectDetailRuleList setModelTags(java.util.List<SddpGetObjectResponseBodyOssObjectDetailRuleListModelTags> modelTags) {
            this.modelTags = modelTags;
            return this;
        }
        public java.util.List<SddpGetObjectResponseBodyOssObjectDetailRuleListModelTags> getModelTags() {
            return this.modelTags;
        }

        public SddpGetObjectResponseBodyOssObjectDetailRuleList setRiskLevelId(Long riskLevelId) {
            this.riskLevelId = riskLevelId;
            return this;
        }
        public Long getRiskLevelId() {
            return this.riskLevelId;
        }

        public SddpGetObjectResponseBodyOssObjectDetailRuleList setRuleName(String ruleName) {
            this.ruleName = ruleName;
            return this;
        }
        public String getRuleName() {
            return this.ruleName;
        }

        public SddpGetObjectResponseBodyOssObjectDetailRuleList setSampleList(java.util.List<String> sampleList) {
            this.sampleList = sampleList;
            return this;
        }
        public java.util.List<String> getSampleList() {
            return this.sampleList;
        }

        public SddpGetObjectResponseBodyOssObjectDetailRuleList setSampleListString(String sampleListString) {
            this.sampleListString = sampleListString;
            return this;
        }
        public String getSampleListString() {
            return this.sampleListString;
        }

    }

    public static class SddpGetObjectResponseBodyOssObjectDetail extends TeaModel {
        /**
         * <p>The hit details sorted by rule ID. An empty list is returned if no rules are hit for the object.</p>
         */
        @NameInMap("RuleList")
        public java.util.List<SddpGetObjectResponseBodyOssObjectDetailRuleList> ruleList;

        public static SddpGetObjectResponseBodyOssObjectDetail build(java.util.Map<String, ?> map) throws Exception {
            SddpGetObjectResponseBodyOssObjectDetail self = new SddpGetObjectResponseBodyOssObjectDetail();
            return TeaModel.build(map, self);
        }

        public SddpGetObjectResponseBodyOssObjectDetail setRuleList(java.util.List<SddpGetObjectResponseBodyOssObjectDetailRuleList> ruleList) {
            this.ruleList = ruleList;
            return this;
        }
        public java.util.List<SddpGetObjectResponseBodyOssObjectDetailRuleList> getRuleList() {
            return this.ruleList;
        }

    }

}
