// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sddp20260120.models;

import com.aliyun.tea.*;

public class CreateAuditRuleRequest extends TeaModel {
    /**
     * <p>The aggregation configuration of the custom audit rule, which is a JSON character string.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;field&quot;:&quot;count&quot;,&quot;function&quot;:&quot;SUM&quot;,&quot;period&quot;:&quot;HOUR&quot;,&quot;operator&quot;:&quot;&gt;&quot;,&quot;value&quot;:100}</p>
     */
    @NameInMap("AggConfig")
    public String aggConfig;

    /**
     * <p>The type of the content in the sensitive data detection rule. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: keyword</li>
     * <li><strong>2</strong>: regular expression</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("Category")
    public Integer category;

    /**
     * <p>The content of the sensitive data detection rule. Regular expressions or keywords are supported and used to match fields or text of sensitive data.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>(?:\D</p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <p>The content type. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: SQL injection exploitation attempt</li>
     * <li><strong>2</strong>: SQL injection bypass attempt</li>
     * <li><strong>3</strong>: stored procedure abuse</li>
     * <li><strong>4</strong>: buffer overflow</li>
     * <li><strong>5</strong>: error-based SQL injection</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ContentCategory")
    public Integer contentCategory;

    /**
     * <p>The description of the rule.</p>
     * 
     * <strong>example:</strong>
     * <p>Multiple access attempts to unauthorized resources: the current threshold is set to 10</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The language of the data asset. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese</li>
     * <li><strong>en</strong>: English</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The match type. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: rule match</li>
     * <li><strong>2</strong>: dictionary match</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("MatchType")
    public Integer matchType;

    /**
     * <p>The IDs of the models for sensitive data auditing.</p>
     * 
     * <strong>example:</strong>
     * <p>1452</p>
     */
    @NameInMap("ModelRuleIds")
    public String modelRuleIds;

    /**
     * <p>The name of the sensitive data detection rule. Fuzzy match is supported.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The name of the product to which the column data in the data asset table belongs. Valid values: <strong>MaxCompute</strong>, <strong>OSS</strong>, <strong>ADS</strong>, <strong>OTS</strong>, and <strong>RDS</strong></p>
     * 
     * <strong>example:</strong>
     * <p>MaxCompute</p>
     */
    @NameInMap("ProductCode")
    public String productCode;

    /**
     * <p>The ID of the product to which the data asset belongs. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: MaxCompute</li>
     * <li><strong>2</strong>: OSS</li>
     * <li><strong>3</strong>: ADS</li>
     * <li><strong>4</strong>: OTS</li>
     * <li><strong>5</strong>: RDS</li>
     * <li><strong>6</strong>: SELF_DB</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("ProductId")
    public Long productId;

    /**
     * <p>The sensitivity level ID of the sensitive data detection rule. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: N/A: no sensitive data detected</li>
     * <li><strong>2</strong>: S1: level 1 sensitive data</li>
     * <li><strong>3</strong>: S2: level 2 sensitive data</li>
     * <li><strong>4</strong>: S3: level 3 sensitive data</li>
     * <li><strong>5</strong>: S4: level 4 sensitive data</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("RiskLevelId")
    public Long riskLevelId;

    /**
     * <p>The feature type of the rule. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: data detection rule.</li>
     * <li><strong>2</strong>: audit rule.</li>
     * <li><strong>3</strong>: outlier detection rule.</li>
     * <li><strong>99</strong>: custom rule.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("RuleType")
    public Integer ruleType;

    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
     * 
     * <strong>example:</strong>
     * <p>106.11.XX.XX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    /**
     * <p>The statistical expression.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;time&quot;:&quot;24&quot;,&quot;groupby&quot;:&quot;1003&quot;,&quot;having&quot;:[{&quot;key&quot;:&quot;2001&quot;,&quot;value&quot;:&quot;50&quot;}]}</p>
     */
    @NameInMap("StatExpress")
    public String statExpress;

    /**
     * <p>Specifies whether to enable or disable the detection feature of the sensitive data detection rule. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: disabled  </li>
     * <li><strong>1</strong>: enabled</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Status")
    public Integer status;

    /**
     * <p>The type of assets supported by the rule. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: all assets</li>
     * <li><strong>1</strong>: structured assets</li>
     * <li><strong>2</strong>: unstructured assets</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SupportForm")
    public Integer supportForm;

    /**
     * <p>The code of the target product. Valid values: <strong>MaxCompute</strong>, <strong>OSS</strong>, <strong>ADS</strong>, <strong>OTS</strong>, and <strong>RDS</strong></p>
     * 
     * <strong>example:</strong>
     * <p>MaxCompute</p>
     */
    @NameInMap("Target")
    public String target;

    /**
     * <p>The IDs of the templates for sensitive data auditing.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TemplateRuleIds")
    public String templateRuleIds;

    /**
     * <p>The risk level. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: low risk</li>
     * <li><strong>2</strong>: medium risk</li>
     * <li><strong>3</strong>: high risk</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("WarnLevel")
    public Integer warnLevel;

    public static CreateAuditRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAuditRuleRequest self = new CreateAuditRuleRequest();
        return TeaModel.build(map, self);
    }

    public CreateAuditRuleRequest setAggConfig(String aggConfig) {
        this.aggConfig = aggConfig;
        return this;
    }
    public String getAggConfig() {
        return this.aggConfig;
    }

    public CreateAuditRuleRequest setCategory(Integer category) {
        this.category = category;
        return this;
    }
    public Integer getCategory() {
        return this.category;
    }

    public CreateAuditRuleRequest setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public CreateAuditRuleRequest setContentCategory(Integer contentCategory) {
        this.contentCategory = contentCategory;
        return this;
    }
    public Integer getContentCategory() {
        return this.contentCategory;
    }

    public CreateAuditRuleRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateAuditRuleRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public CreateAuditRuleRequest setMatchType(Integer matchType) {
        this.matchType = matchType;
        return this;
    }
    public Integer getMatchType() {
        return this.matchType;
    }

    public CreateAuditRuleRequest setModelRuleIds(String modelRuleIds) {
        this.modelRuleIds = modelRuleIds;
        return this;
    }
    public String getModelRuleIds() {
        return this.modelRuleIds;
    }

    public CreateAuditRuleRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateAuditRuleRequest setProductCode(String productCode) {
        this.productCode = productCode;
        return this;
    }
    public String getProductCode() {
        return this.productCode;
    }

    public CreateAuditRuleRequest setProductId(Long productId) {
        this.productId = productId;
        return this;
    }
    public Long getProductId() {
        return this.productId;
    }

    public CreateAuditRuleRequest setRiskLevelId(Long riskLevelId) {
        this.riskLevelId = riskLevelId;
        return this;
    }
    public Long getRiskLevelId() {
        return this.riskLevelId;
    }

    public CreateAuditRuleRequest setRuleType(Integer ruleType) {
        this.ruleType = ruleType;
        return this;
    }
    public Integer getRuleType() {
        return this.ruleType;
    }

    public CreateAuditRuleRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

    public CreateAuditRuleRequest setStatExpress(String statExpress) {
        this.statExpress = statExpress;
        return this;
    }
    public String getStatExpress() {
        return this.statExpress;
    }

    public CreateAuditRuleRequest setStatus(Integer status) {
        this.status = status;
        return this;
    }
    public Integer getStatus() {
        return this.status;
    }

    public CreateAuditRuleRequest setSupportForm(Integer supportForm) {
        this.supportForm = supportForm;
        return this;
    }
    public Integer getSupportForm() {
        return this.supportForm;
    }

    public CreateAuditRuleRequest setTarget(String target) {
        this.target = target;
        return this;
    }
    public String getTarget() {
        return this.target;
    }

    public CreateAuditRuleRequest setTemplateRuleIds(String templateRuleIds) {
        this.templateRuleIds = templateRuleIds;
        return this;
    }
    public String getTemplateRuleIds() {
        return this.templateRuleIds;
    }

    public CreateAuditRuleRequest setWarnLevel(Integer warnLevel) {
        this.warnLevel = warnLevel;
        return this;
    }
    public Integer getWarnLevel() {
        return this.warnLevel;
    }

}
