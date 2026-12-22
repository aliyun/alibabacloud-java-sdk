// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeRulesRequest extends TeaModel {
    /**
     * <p>The application type. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: general</li>
     * <li><strong>1</strong>: WordPress</li>
     * <li><strong>2</strong>: DedeCMS</li>
     * <li><strong>3</strong>: Discuz</li>
     * <li><strong>4</strong>: phpCMS</li>
     * <li><strong>5</strong>: ECShop</li>
     * <li><strong>6</strong>: ShopEx</li>
     * <li><strong>7</strong>: Drupal</li>
     * <li><strong>8</strong>: Joomla</li>
     * <li><strong>9</strong>: MetInfo</li>
     * <li><strong>10</strong>: Struts2</li>
     * <li><strong>11</strong>: SpringBoot</li>
     * <li><strong>12</strong>: JBoss</li>
     * <li><strong>13</strong>: WebLogic</li>
     * <li><strong>14</strong>: WebSphere</li>
     * <li><strong>15</strong>: Tomcat</li>
     * <li><strong>16</strong>: ES</li>
     * <li><strong>17</strong>: ThinkPHP</li>
     * <li><strong>18</strong>: Fastjson</li>
     * <li><strong>19</strong>: ImageMagick</li>
     * <li><strong>20</strong>: PHPWind</li>
     * <li><strong>21</strong>: PHPAdmin</li>
     * <li><strong>99</strong>: other</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("ApplicationType")
    public Integer applicationType;

    /**
     * <p>CVE ID</p>
     * 
     * <strong>example:</strong>
     * <p>CVE-*-*5</p>
     */
    @NameInMap("CveIdKey")
    public String cveIdKey;

    /**
     * <p>Instance ID of the Web Application Firewall (WAF) instance.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/433756.html">DescribeInstance</a> operation to query instance ID of the WAF instance.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>waf-cn-*</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The language of the rule name. Valid values:</p>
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
     * <p>The page number. Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries to return on each page during paging for a paged query. Default value: <strong>10</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The protection type. Valid values:</p>
     * <ul>
     * <li><strong>11</strong>: SQL injection      </li>
     * <li><strong>12</strong>: cross-site scripting (XSS)              </li>
     * <li><strong>13</strong>: code execute    </li>
     * <li><strong>14</strong>: CRLF      </li>
     * <li><strong>15</strong>: local file inclusion (LFI) </li>
     * <li><strong>16</strong>: remote file inclusion (RFI)</li>
     * <li><strong>17</strong>: webshell             </li>
     * <li><strong>19</strong>: cross-site request forgery            </li>
     * <li><strong>20</strong>: other               </li>
     * <li><strong>21</strong>: SEMA</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>11</p>
     */
    @NameInMap("ProtectionType")
    public Integer protectionType;

    /**
     * <p>The region ID. Valid values: </p>
     * <ul>
     * <li><strong>cn</strong>: Chinese mainland (default)</li>
     * <li><strong>cn-hongkong</strong>: outside the Chinese mainland</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn</p>
     */
    @NameInMap("Region")
    public String region;

    /**
     * <p>The region where the WAF instance resides. Valid values:</p>
     * <ul>
     * <li><p><strong>cn-hangzhou</strong>: Chinese mainland</p>
     * </li>
     * <li><p><strong>ap-southeast-1</strong>: outside the Chinese mainland</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the resource group to which the WAF instance belongs in Resource Management. Default value: empty, which indicates the default resource group.</p>
     * <p>For more information about resource groups, see <a href="https://help.aliyun.com/document_detail/94485.html">Create a resource group</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-*</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The risk level of the check item to query. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: high risk</li>
     * <li><strong>1</strong>: medium risk</li>
     * <li><strong>2</strong>: low risk</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("RiskLevel")
    public Integer riskLevel;

    /**
     * <p>The ID of the regular expression rule group.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1012</p>
     */
    @NameInMap("RuleGroupId")
    public Long ruleGroupId;

    /**
     * <p>The ID of the rule. Fuzzy search is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>1131*0</p>
     */
    @NameInMap("RuleIdKey")
    public String ruleIdKey;

    /**
     * <p>The source IP address of the request. You do not need to specify this parameter. The system automatically obtains the value.</p>
     * 
     * <strong>example:</strong>
     * <p>42.84.<em>.</em></p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    public static DescribeRulesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeRulesRequest self = new DescribeRulesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeRulesRequest setApplicationType(Integer applicationType) {
        this.applicationType = applicationType;
        return this;
    }
    public Integer getApplicationType() {
        return this.applicationType;
    }

    public DescribeRulesRequest setCveIdKey(String cveIdKey) {
        this.cveIdKey = cveIdKey;
        return this;
    }
    public String getCveIdKey() {
        return this.cveIdKey;
    }

    public DescribeRulesRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeRulesRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeRulesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeRulesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeRulesRequest setProtectionType(Integer protectionType) {
        this.protectionType = protectionType;
        return this;
    }
    public Integer getProtectionType() {
        return this.protectionType;
    }

    public DescribeRulesRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public DescribeRulesRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeRulesRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public DescribeRulesRequest setRiskLevel(Integer riskLevel) {
        this.riskLevel = riskLevel;
        return this;
    }
    public Integer getRiskLevel() {
        return this.riskLevel;
    }

    public DescribeRulesRequest setRuleGroupId(Long ruleGroupId) {
        this.ruleGroupId = ruleGroupId;
        return this;
    }
    public Long getRuleGroupId() {
        return this.ruleGroupId;
    }

    public DescribeRulesRequest setRuleIdKey(String ruleIdKey) {
        this.ruleIdKey = ruleIdKey;
        return this;
    }
    public String getRuleIdKey() {
        return this.ruleIdKey;
    }

    public DescribeRulesRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

}
