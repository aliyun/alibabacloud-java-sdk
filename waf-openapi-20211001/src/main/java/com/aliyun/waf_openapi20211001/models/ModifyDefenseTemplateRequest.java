// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20211001.models;

import com.aliyun.tea.*;

public class ModifyDefenseTemplateRequest extends TeaModel {
    /**
     * <p>The client token that is used to ensure the idempotence of the request. You can use the client to generate the value, and you must ensure that the value is unique among different requests. Use a UUID. The client token must be 1 to 64 characters in length, and can contain only English letters, digits, and hyphens (-). It is case-sensitive.</p>
     * <ul>
     * <li><p>When you retry a request, use the same <strong>ClientToken</strong> and keep other business request parameters unchanged.</p>
     * </li>
     * <li><p>Within the idempotence validity period, if the original request has been successfully executed, a repeated request returns the business result of the original request.</p>
     * </li>
     * <li><p>If the original request is being processed, the <strong>IdempotentRequestInProgress</strong> error is returned. Try again later.</p>
     * </li>
     * <li><p>If you use the same ClientToken but the business request parameters are different, the <strong>IdempotentParameterMismatch</strong> error is returned.</p>
     * </li>
     * <li><p>The idempotence record of a successful request is valid for <strong>10</strong> minutes. After the validity period expires, repeated requests may be executed again.</p>
     * </li>
     * <li><p>If you do not specify this parameter, idempotence check is not performed.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>123e4567-e89b-12d3-a456-426614174000</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The description of the protection template to be modified.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The detailed template information. For more information, see the Detail parameter in <a href="https://help.aliyun.com/document_detail/461613.html">CreateDefenseTemplate</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;trafficFeature&quot;:&quot;{&quot;global&quot;:0,&quot;excludeStatus&quot;:1,&quot;conditions&quot;:[{&quot;key&quot;:&quot;URL&quot;,&quot;opValue&quot;:&quot;not-contain&quot;,&quot;values&quot;:&quot;test&quot;}]}&quot;}</p>
     */
    @NameInMap("Detail")
    public String detail;

    /**
     * <p>Specifies whether to enable the dry run mode. If you do not specify this parameter, a normal request is initiated. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: initiates a dry run request to check whether the request meets the execution conditions without performing the specified operations. If the dry run fails, the corresponding error code is returned. If the dry run succeeds, the Defense.Control.DryRunOperation error code is returned.</li>
     * <li><strong>false</strong>: initiates a normal request. If the check succeeds, the specified operations are performed.</li>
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
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/433756.html">DescribeInstance</a> operation to query the ID of the current WAF instance.</p>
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
     * <p>The ID of the protection template to be modified.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7392</p>
     */
    @NameInMap("TemplateId")
    public Long templateId;

    /**
     * <p>The name of the protection template to be modified. The name must be 1 to 255 characters in length, and can contain Chinese characters, English letters, digits, underscores (_), periods (.), and hyphens (-).</p>
     * <blockquote>
     * <p>The names of templates for the same protection scenario (<strong>DefenseScene</strong>) must be unique.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("TemplateName")
    public String templateName;

    public static ModifyDefenseTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyDefenseTemplateRequest self = new ModifyDefenseTemplateRequest();
        return TeaModel.build(map, self);
    }

    public ModifyDefenseTemplateRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public ModifyDefenseTemplateRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public ModifyDefenseTemplateRequest setDetail(String detail) {
        this.detail = detail;
        return this;
    }
    public String getDetail() {
        return this.detail;
    }

    public ModifyDefenseTemplateRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public ModifyDefenseTemplateRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ModifyDefenseTemplateRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ModifyDefenseTemplateRequest setResourceManagerResourceGroupId(String resourceManagerResourceGroupId) {
        this.resourceManagerResourceGroupId = resourceManagerResourceGroupId;
        return this;
    }
    public String getResourceManagerResourceGroupId() {
        return this.resourceManagerResourceGroupId;
    }

    public ModifyDefenseTemplateRequest setTemplateId(Long templateId) {
        this.templateId = templateId;
        return this;
    }
    public Long getTemplateId() {
        return this.templateId;
    }

    public ModifyDefenseTemplateRequest setTemplateName(String templateName) {
        this.templateName = templateName;
        return this;
    }
    public String getTemplateName() {
        return this.templateName;
    }

}
