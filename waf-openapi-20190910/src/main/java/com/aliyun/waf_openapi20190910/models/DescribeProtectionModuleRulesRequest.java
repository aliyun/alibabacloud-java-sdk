// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeProtectionModuleRulesRequest extends TeaModel {
    /**
     * <p>The type of the protection feature configuration to query. Valid values:</p>
     * <ul>
     * <li><p><strong>waf-codec</strong>: queries the decoding settings of the rule DPI engine.</p>
     * </li>
     * <li><p><strong>tamperproof</strong>: queries the website tamper-proofing rule configurations.</p>
     * </li>
     * <li><p><strong>dlp</strong>: queries the sensitive information leakage prevention rule configurations.</p>
     * </li>
     * <li><p><strong>ng_account</strong>: queries the account security rule configurations.</p>
     * </li>
     * <li><p><strong>bot_crawler</strong>: queries the allowed crawler rule configurations.</p>
     * </li>
     * <li><p><strong>bot_intelligence</strong>: queries the bot threat intelligence rule configurations.</p>
     * </li>
     * <li><p><strong>antifraud</strong>: queries the data risk control protection request configurations.</p>
     * </li>
     * <li><p><strong>antifraud_js</strong>: queries the data risk control JavaScript insertion page configurations.</p>
     * </li>
     * <li><p><strong>bot_algorithm</strong>: queries the intelligent algorithm rule configurations.</p>
     * </li>
     * <li><p><strong>bot_wxbb_pkg</strong>: queries the version protection rules for app protection.</p>
     * </li>
     * <li><p><strong>bot_wxbb</strong>: queries the path protection rules for app protection.</p>
     * </li>
     * <li><p><strong>ac_blacklist</strong>: queries the IP blacklist rule configurations.</p>
     * </li>
     * <li><p><strong>ac_highfreq</strong>: queries the automatic IP address blocking rule configurations for high-frequency web attacks.</p>
     * </li>
     * <li><p><strong>ac_dirscan</strong>: queries the folder scan protection rule configurations.</p>
     * </li>
     * <li><p><strong>ac_custom</strong>: queries the custom protection policy rule configurations.</p>
     * </li>
     * <li><p><strong>whitelist</strong>: queries the whitelist rule configurations.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ac_highfreq</p>
     */
    @NameInMap("DefenseType")
    public String defenseType;

    /**
     * <p>The domain name to query. Details:</p>
     * <ul>
     * <li><p>If the <strong>DefenseType</strong> setting is a value other than <strong>ng_account</strong> (which means you are querying website protection settings other than account security rules), you must specify this parameter.</p>
     * <blockquote>
     * <p>You can invoke <a href="https://help.aliyun.com/document_detail/255880.html">DescribeDomainList</a> to query all domain names that are added to WAF.</p>
     * </blockquote>
     * </li>
     * <li><p>If the <strong>DefenseType</strong> setting is <strong>ng_account</strong> (which means you are querying account security rules), do not specify this parameter. Otherwise, an error message is returned.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p><a href="http://www.aliyundoc.com">www.aliyundoc.com</a></p>
     */
    @NameInMap("Domain")
    public String domain;

    /**
     * <p>The ID of the WAF instance.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/140857.html">DescribeInstanceInfo</a> to query the ID of the current WAF instance.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>waf_elasticity-cn-0xldbqt****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The language of the rule name. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * <li><strong>ja</strong>: Japanese.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The page number of the current page during paging. Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of rules to return on each page during paging. Default value: <strong>10</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The settings for the filtering and sorting of rules, expressed as a JSON format string. The JSON string contains the following parameters:</p>
     * <blockquote>
     * <p>This parameter must use the Base64 encoding format. Construct a JSON format string based on the following parameter description and then transform it into the Base64 encoding format.</p>
     * </blockquote>
     * <ul>
     * <li><p><strong>filter</strong>: JSON format string | Optional | The filter conditions, described as a JSON string format that contains the following parameters:</p>
     * <ul>
     * <li><p><strong>nameId</strong>: String | Optional | Queries rules whose rule ID is equal to this value or whose rule name contains this value.</p>
     * </li>
     * <li><p><strong>scene</strong>: String | Optional | The settings for the protection module to query. The valid values are the same as those of the <strong>DefenseType</strong> parameter.</p>
     * </li>
     * <li><p><strong>enabled</strong>: Boolean | Optional | The settings for the rule status to query. Valid values:</p>
     * <ul>
     * <li><p><strong>false</strong>: disabled.</p>
     * </li>
     * <li><p><strong>true</strong>: enabled.</p>
     * </li>
     * </ul>
     * </li>
     * <li><p><strong>status</strong>: Integer | Optional | The settings for the rule status to query. This parameter has the same meaning as the <strong>enabled</strong> parameter. Valid values:</p>
     * <ul>
     * <li><p><strong>0</strong>: disabled.</p>
     * </li>
     * <li><p><strong>1</strong>: enabled.</p>
     * </li>
     * </ul>
     * </li>
     * <li><p><strong>ruleId</strong>: Integer | Optional | The settings for the rule ID to query.</p>
     * </li>
     * <li><p><strong>ruleIdList</strong>: Array | Optional | The settings for the list of rule IDs to query. Separate multiple rule IDs with commas (,).</p>
     * </li>
     * <li><p><strong>sceneList</strong>: Array | Optional | The settings for the list of protection modules to query. The valid values are the same as those of the <strong>DefenseType</strong> parameter. Separate multiple protection modules with commas (,).</p>
     * </li>
     * <li><p><strong>originList</strong>: Array | Optional | The settings for the rule sources. Valid values: <strong>system</strong> (automatically generated by the system) and <strong>custom</strong> (manually created). Separate multiple sources with commas (,).</p>
     * </li>
     * <li><p><strong>tag</strong>: String | Optional | If the settings for the protection module to query is the Protection whitelist (<strong>whitelist</strong>), you can use this parameter to query whitelist rules that skip detection for a specified module. For the valid values and meanings of the <strong>tag</strong> parameter, see the description of whitelist rule configurations in the response parameters.</p>
     * </li>
     * <li><p><strong>origin</strong>: String | Optional | If the settings for the protection module to query is the Protection whitelist (<strong>whitelist</strong>), you can use this parameter to query whitelist rules automatically added by the WAF intelligent rule hosting feature. Set the value to <strong>ai</strong>. If you do not set this parameter, all whitelist rules are queried, including manually added rules and rules automatically added by the intelligent rule hosting feature.</p>
     * </li>
     * <li><p><strong>category</strong>: String | Optional | If the settings for the protection module to query is the Protection whitelist (<strong>whitelist</strong>), you can use this parameter to query a specified whitelist categorization. Valid values:</p>
     * <ul>
     * <li><p><strong>waf</strong>: website whitelist.</p>
     * </li>
     * <li><p><strong>ws</strong>: web intrusion prevention whitelist.</p>
     * </li>
     * <li><p><strong>ac</strong>: access control or throttling whitelist.</p>
     * </li>
     * <li><p><strong>ds</strong>: data security whitelist.</p>
     * </li>
     * </ul>
     * </li>
     * </ul>
     * </li>
     * <li><p><strong>orderBy</strong>: String | Optional | The sorting field. Valid values:</p>
     * <ul>
     * <li><p><strong>action</strong>: the action of the rule. This value is valid only when you query custom protection policy rules.</p>
     * </li>
     * <li><p><strong>gmt_modified</strong>: the last modification time. This is the default value.</p>
     * </li>
     * <li><p><strong>name</strong>: the rule name.</p>
     * </li>
     * <li><p><strong>status</strong>: the rule status.</p>
     * </li>
     * </ul>
     * </li>
     * <li><p><strong>desc</strong>: Boolean | Optional | Specifies whether to sort the rules in descending order. Valid values:</p>
     * <ul>
     * <li><p><strong>false</strong>: sorts the rules in ascending order.</p>
     * </li>
     * <li><p><strong>true</strong>: sorts the rules in descending order. This is the default value.</p>
     * </li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>e2ZpbHRlcjp7InJ1bGVJZCI6NDI3NTV9LG9yZGVyQnk6ImdtdF9tb2RpZmllZCIsZGVzYzp0cnVlfQ==</p>
     */
    @NameInMap("Query")
    public String query;

    /**
     * <p>The region where the WAF instance resides. Valid values:</p>
     * <ul>
     * <li><p><strong>cn-hangzhou</strong>: the Chinese mainland.</p>
     * </li>
     * <li><p><strong>ap-southeast-1</strong>: outside the Chinese mainland.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the resource group to which the WAF instance belongs in Resource Management.</p>
     * <p>If you do not specify this parameter, the default resource group is used.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfm2pz25js****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    public static DescribeProtectionModuleRulesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeProtectionModuleRulesRequest self = new DescribeProtectionModuleRulesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeProtectionModuleRulesRequest setDefenseType(String defenseType) {
        this.defenseType = defenseType;
        return this;
    }
    public String getDefenseType() {
        return this.defenseType;
    }

    public DescribeProtectionModuleRulesRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public DescribeProtectionModuleRulesRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeProtectionModuleRulesRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeProtectionModuleRulesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeProtectionModuleRulesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeProtectionModuleRulesRequest setQuery(String query) {
        this.query = query;
        return this;
    }
    public String getQuery() {
        return this.query;
    }

    public DescribeProtectionModuleRulesRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeProtectionModuleRulesRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

}
