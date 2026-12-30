// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20211001.models;

import com.aliyun.tea.*;

public class CreateDefenseTemplateRequest extends TeaModel {
    /**
     * <p>The client token that is used to ensure the idempotence of the request. If you do not specify this parameter, idempotence is not verified. You can use the client to generate the value, and you must ensure that the value is unique among different requests. Use a UUID. The token must be 1 to 64 characters in length, and can contain only English letters, digits, and hyphens (-). The token is case-sensitive.</p>
     * <ul>
     * <li><p>When you retry a request, use the same <strong>ClientToken</strong> and keep other business request parameters unchanged.</p>
     * </li>
     * <li><p>Within the idempotence validity period, if the original request is successfully executed, a repeated request returns the business result of the original request.</p>
     * </li>
     * <li><p>If the original request is being processed, the <strong>IdempotentRequestInProgress</strong> error is returned. Try again later.</p>
     * </li>
     * <li><p>If you use the same <strong>ClientToken</strong> but different business request parameters, the <strong>IdempotentParameterMismatch</strong> error is returned.</p>
     * </li>
     * <li><p>The idempotence record of a successful request is valid for <strong>10</strong> minutes. A repeated request may be re-executed after the validity period expires.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>123e4567-e89b-12d3-a456-426614174000</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The protection scenario. For more information, see the <strong>DefenseScene</strong> parameter in <a href="https://help.aliyun.com/document_detail/461421.html">CreateDefenseRule</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>waf_group</p>
     */
    @NameInMap("DefenseScene")
    public String defenseScene;

    /**
     * <p>The sub-scenario of security protection template. This parameter is required only when security protection scenario (<strong>DefenseScene</strong>) is <strong>bot_manager</strong> or <strong>apisec_shield</strong>. You do not need to specify this parameter for other protection scenarios.</p>
     * <p>When <strong>DefenseScene</strong> is set to <strong>bot_manager</strong> (Bot Management), valid values:</p>
     * <ul>
     * <li><strong>web</strong>: web scenario template.</li>
     * <li><strong>app</strong>: app scenario template.</li>
     * <li><strong>bot_custom_acl</strong>: advanced custom rule template.</li>
     * </ul>
     * <p>When <strong>DefenseScene</strong> is set to <strong>apisec_shield</strong> (API Security Shield), valid values:</p>
     * <ul>
     * <li><strong>sensimask</strong>: sensitive data masking template.</li>
     * <li><strong>swagger</strong>: API contract validation template.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>web</p>
     */
    @NameInMap("DefenseSubScene")
    public String defenseSubScene;

    /**
     * <p>The description of the protection template to be created.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The detailed template information. The value is a JSON string. Different key-value pairs indicate different attributes of the protected object. For more information, see the Detail parameter description.</p>
     * <blockquote>
     * <p>This parameter applies only to the new basic protection (<strong>waf_base</strong>) and new Bot Management (<strong>bot_manager</strong>) scenarios. This parameter is required for the new Bot Management (<strong>bot_manager</strong>) scenario.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>{&quot;trafficFeature&quot;:&quot;{&quot;global&quot;:0,&quot;excludeStatus&quot;:1,&quot;conditions&quot;:[{&quot;key&quot;:&quot;URL&quot;,&quot;opValue&quot;:&quot;not-contain&quot;,&quot;values&quot;:&quot;test&quot;}]}&quot;}</p>
     */
    @NameInMap("Detail")
    public String detail;

    /**
     * <p>Specifies whether to enable the dry run mode. If you do not specify this parameter, a normal request is initiated. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: A dry run request is initiated to check whether the request meets the execution conditions without performing the specified operation. If the dry run fails, the corresponding error code is returned. If the dry run succeeds, the error code Defense.Control.DryRunOperation is returned.</p>
     * </li>
     * <li><p><strong>false</strong>: A normal request is initiated. The specified operation is performed after the check succeeds.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The ID of the WAF instance.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/433756.html">DescribeInstance</a> operation to query the ID of the WAF instance.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>waf_cdnsdf3****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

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
     * <p>The ID of the Alibaba Cloud resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfm***q</p>
     */
    @NameInMap("ResourceManagerResourceGroupId")
    public String resourceManagerResourceGroupId;

    /**
     * <p>The name of the protection template to be created. The name must be 1 to 255 characters in length, and can contain Chinese characters, English letters, digits, underscores (_), periods (.), and hyphens (-).</p>
     * <blockquote>
     * <p>Template names for the same protection scenario (<strong>DefenseScene</strong>) must be unique.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test221</p>
     */
    @NameInMap("TemplateName")
    public String templateName;

    /**
     * <p>The source of the protection template to be created. Set the value to <strong>custom</strong>, which indicates user-defined.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>custom</p>
     */
    @NameInMap("TemplateOrigin")
    public String templateOrigin;

    /**
     * <p>The status of the protection template to be created. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: disabled.</li>
     * <li><strong>1</strong>: enabled.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TemplateStatus")
    public Integer templateStatus;

    /**
     * <p>The type of the protection template to be created. Valid values:</p>
     * <ul>
     * <li><strong>user_default</strong>: user default protection.</li>
     * <li><strong>user_custom</strong>: user custom protection.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>user_default</p>
     */
    @NameInMap("TemplateType")
    public String templateType;

    /**
     * <p>The protected object groups to be unbound when you create a default protection template. Use the [<strong>&quot;group1&quot;,&quot;group2&quot;,...</strong>] format.</p>
     * <blockquote>
     * <p>This parameter takes effect only when you create a <strong>default template</strong> (set <strong>TemplateType</strong> to <strong>user_default</strong>).</p>
     * </blockquote>
     */
    @NameInMap("UnbindResourceGroups")
    public java.util.List<String> unbindResourceGroups;

    /**
     * <p>The protected objects to be unbound when you create a default protection template. Use the [<strong>&quot;XX1&quot;,&quot;XX2&quot;,...</strong>] format.</p>
     * <blockquote>
     * <p>This parameter takes effect only when you create a <strong>default template</strong> (set <strong>TemplateType</strong> to <strong>user_default</strong>).</p>
     * </blockquote>
     */
    @NameInMap("UnbindResources")
    public java.util.List<String> unbindResources;

    public static CreateDefenseTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDefenseTemplateRequest self = new CreateDefenseTemplateRequest();
        return TeaModel.build(map, self);
    }

    public CreateDefenseTemplateRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateDefenseTemplateRequest setDefenseScene(String defenseScene) {
        this.defenseScene = defenseScene;
        return this;
    }
    public String getDefenseScene() {
        return this.defenseScene;
    }

    public CreateDefenseTemplateRequest setDefenseSubScene(String defenseSubScene) {
        this.defenseSubScene = defenseSubScene;
        return this;
    }
    public String getDefenseSubScene() {
        return this.defenseSubScene;
    }

    public CreateDefenseTemplateRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateDefenseTemplateRequest setDetail(String detail) {
        this.detail = detail;
        return this;
    }
    public String getDetail() {
        return this.detail;
    }

    public CreateDefenseTemplateRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public CreateDefenseTemplateRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public CreateDefenseTemplateRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateDefenseTemplateRequest setResourceManagerResourceGroupId(String resourceManagerResourceGroupId) {
        this.resourceManagerResourceGroupId = resourceManagerResourceGroupId;
        return this;
    }
    public String getResourceManagerResourceGroupId() {
        return this.resourceManagerResourceGroupId;
    }

    public CreateDefenseTemplateRequest setTemplateName(String templateName) {
        this.templateName = templateName;
        return this;
    }
    public String getTemplateName() {
        return this.templateName;
    }

    public CreateDefenseTemplateRequest setTemplateOrigin(String templateOrigin) {
        this.templateOrigin = templateOrigin;
        return this;
    }
    public String getTemplateOrigin() {
        return this.templateOrigin;
    }

    public CreateDefenseTemplateRequest setTemplateStatus(Integer templateStatus) {
        this.templateStatus = templateStatus;
        return this;
    }
    public Integer getTemplateStatus() {
        return this.templateStatus;
    }

    public CreateDefenseTemplateRequest setTemplateType(String templateType) {
        this.templateType = templateType;
        return this;
    }
    public String getTemplateType() {
        return this.templateType;
    }

    public CreateDefenseTemplateRequest setUnbindResourceGroups(java.util.List<String> unbindResourceGroups) {
        this.unbindResourceGroups = unbindResourceGroups;
        return this;
    }
    public java.util.List<String> getUnbindResourceGroups() {
        return this.unbindResourceGroups;
    }

    public CreateDefenseTemplateRequest setUnbindResources(java.util.List<String> unbindResources) {
        this.unbindResources = unbindResources;
        return this;
    }
    public java.util.List<String> getUnbindResources() {
        return this.unbindResources;
    }

}
