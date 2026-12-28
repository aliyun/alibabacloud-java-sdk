// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpGetTemplateResponseBody extends TeaModel {
    /**
     * <p>The list of categories and recognition models of the built-in template. Each record is categorized by CategoryType.</p>
     */
    @NameInMap("CategoryList")
    public java.util.List<SddpGetTemplateResponseBodyCategoryList> categoryList;

    /**
     * <p>The unique identifier of the request. You can use this ID to query call records.</p>
     * 
     * <strong>example:</strong>
     * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SddpGetTemplateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SddpGetTemplateResponseBody self = new SddpGetTemplateResponseBody();
        return TeaModel.build(map, self);
    }

    public SddpGetTemplateResponseBody setCategoryList(java.util.List<SddpGetTemplateResponseBodyCategoryList> categoryList) {
        this.categoryList = categoryList;
        return this;
    }
    public java.util.List<SddpGetTemplateResponseBodyCategoryList> getCategoryList() {
        return this.categoryList;
    }

    public SddpGetTemplateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class SddpGetTemplateResponseBodyCategoryList extends TeaModel {
        /**
         * <p>The record type in the template tree. <code>0</code> indicates a category node used to organize models. <code>1</code> indicates a model that performs recognition. Only model IDs can be passed to SddpUpdateTemplateRuleStatus.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CategoryType")
        public Integer categoryType;

        /**
         * <p>The hit threshold configuration of the model, returned as a JSON object string. OSS object recognition primarily reads the unstructuredAsset field.</p>
         * <table>
         * <thead>
         * <tr>
         * <th>Key</th>
         * <th>JSON type</th>
         * <th>Description</th>
         * </tr>
         * </thead>
         * <tbody><tr>
         * <td><code>unstructuredAsset</code></td>
         * <td>integer</td>
         * <td>The minimum number of hits for unstructured assets. For example, if the value is 3, the threshold is 3 hits.</td>
         * </tr>
         * <tr>
         * <td><code>structuredAsset</code></td>
         * <td>number</td>
         * <td>The hit ratio for structured assets that may be provided in a shared model, ranging from 0 to 1. For example, 0.01 indicates 1%.</td>
         * </tr>
         * </tbody></table>
         * <pre><code class="language-json">{
         *   &quot;unstructuredAsset&quot;: 3,
         *   &quot;structuredAsset&quot;: 0.01
         * }
         * </code></pre>
         * 
         * <strong>example:</strong>
         * <p>{&quot;unstructuredAsset&quot;:1}</p>
         */
        @NameInMap("Confidence")
        public String confidence;

        /**
         * <p>The description of the category or recognition model.</p>
         * 
         * <strong>example:</strong>
         * <p>Identifies email addresses in files</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The last modification time of the category or model record, as a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1797552000000</p>
         */
        @NameInMap("GmtModified")
        public Long gmtModified;

        /**
         * <p>The ID of the category or recognition model.</p>
         * 
         * <strong>example:</strong>
         * <p>2601</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The names of the built-in rules associated with the recognition model.</p>
         * 
         * <strong>example:</strong>
         * <p>Email address</p>
         */
        @NameInMap("IdentificationRuleNames")
        public String identificationRuleNames;

        /**
         * <p>The AI recognition switch. A value of <code>1</code> indicates that AI recognition is enabled for the model. A value of <code>0</code> indicates that AI recognition is disabled. The model switch is managed separately by the Status parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("LlmStatus")
        public Integer llmStatus;

        /**
         * <p>The name of the category or recognition model.</p>
         * 
         * <strong>example:</strong>
         * <p>Email address</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The ID of the parent category.</p>
         * 
         * <strong>example:</strong>
         * <p>2600</p>
         */
        @NameInMap("ParentCategoryId")
        public Long parentCategoryId;

        /**
         * <p>The risk level ID. ID <code>1</code> corresponds to <code>S0</code>, and IDs <code>2</code> to <code>11</code> correspond to <code>S1</code> through <code>S10</code> in sequence. A larger number indicates a higher risk level. This level represents the risk associated with a model hit.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("RiskLevelId")
        public Long riskLevelId;

        /**
         * <p>The model switch. A value of <code>1</code> indicates that the model is enabled for recognition. A value of <code>0</code> indicates that the model is disabled. You can use this parameter to adjust the data categories covered by the fixed OSS recognition template.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Status")
        public Integer status;

        public static SddpGetTemplateResponseBodyCategoryList build(java.util.Map<String, ?> map) throws Exception {
            SddpGetTemplateResponseBodyCategoryList self = new SddpGetTemplateResponseBodyCategoryList();
            return TeaModel.build(map, self);
        }

        public SddpGetTemplateResponseBodyCategoryList setCategoryType(Integer categoryType) {
            this.categoryType = categoryType;
            return this;
        }
        public Integer getCategoryType() {
            return this.categoryType;
        }

        public SddpGetTemplateResponseBodyCategoryList setConfidence(String confidence) {
            this.confidence = confidence;
            return this;
        }
        public String getConfidence() {
            return this.confidence;
        }

        public SddpGetTemplateResponseBodyCategoryList setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public SddpGetTemplateResponseBodyCategoryList setGmtModified(Long gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public Long getGmtModified() {
            return this.gmtModified;
        }

        public SddpGetTemplateResponseBodyCategoryList setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public SddpGetTemplateResponseBodyCategoryList setIdentificationRuleNames(String identificationRuleNames) {
            this.identificationRuleNames = identificationRuleNames;
            return this;
        }
        public String getIdentificationRuleNames() {
            return this.identificationRuleNames;
        }

        public SddpGetTemplateResponseBodyCategoryList setLlmStatus(Integer llmStatus) {
            this.llmStatus = llmStatus;
            return this;
        }
        public Integer getLlmStatus() {
            return this.llmStatus;
        }

        public SddpGetTemplateResponseBodyCategoryList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public SddpGetTemplateResponseBodyCategoryList setParentCategoryId(Long parentCategoryId) {
            this.parentCategoryId = parentCategoryId;
            return this;
        }
        public Long getParentCategoryId() {
            return this.parentCategoryId;
        }

        public SddpGetTemplateResponseBodyCategoryList setRiskLevelId(Long riskLevelId) {
            this.riskLevelId = riskLevelId;
            return this;
        }
        public Long getRiskLevelId() {
            return this.riskLevelId;
        }

        public SddpGetTemplateResponseBodyCategoryList setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

    }

}
