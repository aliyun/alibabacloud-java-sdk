// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20211001.models;

import com.aliyun.tea.*;

public class CreateDefenseResourceShrinkRequest extends TeaModel {
    /**
     * <p>The list of specified header fields.</p>
     * <blockquote>
     * <p>When XffStatus is set to 1, the first IP address in the specified header field is used as the originating IP address of the client to prevent XFF spoofing. If multiple headers are specified, the system attempts to obtain the originating IP address from the headers in sequence. If the first header does not contain an IP address, the system checks the second header, and so on. If no IP address is found in any of the specified headers, the first IP address in the X-Forwarded-For header is used. When XffStatus is set to 1, the first IP address is obtained.</p>
     * </blockquote>
     */
    @NameInMap("CustomHeaders")
    public String customHeadersShrink;

    /**
     * <p>The description of the protected object. The description can be up to 128 characters in length and can contain Chinese characters, English letters, digits, half-width spaces, underscores (_), colons (:), periods (.), and hyphens (-).</p>
     * 
     * <strong>example:</strong>
     * <p>ResourceTest</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The detailed parameters of the protected object, formatted as a JSON string constructed from a series of parameters.</p>
     * <blockquote>
     * <p>The specific parameters vary based on the specified <strong>cloud service</strong> (<strong>Product</strong>) and <strong>protection mode</strong> (<strong>Pattern</strong>). For more information, see <strong>Detail parameter description for protected objects</strong>.</p>
     * </blockquote>
     * <blockquote>
     * <p>Notice: When <strong>Product</strong> is set to <strong>ecs</strong>, <strong>clb4</strong>, <strong>clb7</strong>, or <strong>nlb</strong>, domain names added to WAF in regions in the Chinese mainland must have an ICP filing.</notice></p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;domain&quot;: &quot;zhhclb4test096-05111.test.com&quot;}</p>
     */
    @NameInMap("Detail")
    public String detail;

    /**
     * <p>Specifies whether to enable dry run mode. If this parameter is not specified, a normal request is sent. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Performs a dry run. The system only checks whether the request meets the execution conditions and does not perform the specified operation. If the dry run fails, the corresponding error code is returned. If the dry run succeeds, the error code Defense.Control.DryRunOperation is returned.</li>
     * <li><strong>false</strong>: Sends a normal request. The specified operation is performed after the check succeeds.</li>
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
     * <p>waf_v3prepaid_public_cn-4xl*******</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The ID of the account to which the protected object belongs in a multi-account scenario. By default, the protected object belongs to the WAF administrator account.</p>
     * 
     * <strong>example:</strong>
     * <p>123221XXX</p>
     */
    @NameInMap("OwnerUserId")
    public String ownerUserId;

    /**
     * <p>The protection mode of the protected object. Valid values:</p>
     * <ul>
     * <li><p><strong>domain</strong>: domain name mode.</p>
     * </li>
     * <li><p><strong>multi_service</strong>: hybrid cloud service mode.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p>Only the following combinations are supported: When <strong>Product</strong> is set to <strong>alb</strong>, <strong>ecs</strong>, <strong>clb4</strong>, <strong>clb7</strong>, or <strong>nlb</strong>, <strong>Pattern</strong> must be set to <strong>domain</strong>. When <strong>Product</strong> is set to <strong>waf</strong>, <strong>Pattern</strong> must be set to <strong>multi_service</strong>.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>domain</p>
     */
    @NameInMap("Pattern")
    public String pattern;

    /**
     * <p>The name of the cloud service. Valid values:</p>
     * <ul>
     * <li><p><strong>alb</strong>: ALB.</p>
     * </li>
     * <li><p><strong>ecs</strong>: ECS.</p>
     * </li>
     * <li><p><strong>clb4</strong>: CLB Layer 4.</p>
     * </li>
     * <li><p><strong>clb7</strong>: CLB Layer 7.</p>
     * </li>
     * <li><p><strong>nlb</strong>: NLB.</p>
     * </li>
     * <li><p><strong>waf</strong>: WAF.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs</p>
     */
    @NameInMap("Product")
    public String product;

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
     * <p>The name of the protected object.</p>
     * <blockquote>
     * <ul>
     * <li>Only protected objects in hybrid cloud service mode support custom protected object names.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>abctest.com</p>
     */
    @NameInMap("Resource")
    public String resource;

    /**
     * <p>The name of the protection group to which the protected object is added. This parameter is optional.</p>
     * 
     * <strong>example:</strong>
     * <p>testGroup</p>
     */
    @NameInMap("ResourceGroup")
    public String resourceGroup;

    /**
     * <p>The ID of the Alibaba Cloud resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfm***q</p>
     */
    @NameInMap("ResourceManagerResourceGroupId")
    public String resourceManagerResourceGroupId;

    /**
     * <p>The source of the protected object. Valid value:</p>
     * <ul>
     * <li><strong>custom</strong>: custom.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>custom</p>
     */
    @NameInMap("ResourceOrigin")
    public String resourceOrigin;

    /**
     * <p>The list of tags. You can add up to 20 tags.</p>
     */
    @NameInMap("Tag")
    public java.util.List<CreateDefenseResourceShrinkRequestTag> tag;

    /**
     * <p>Specifies whether to enable the X-Forwarded-For (XFF) proxy for the protected object. Valid values:</p>
     * <ul>
     * <li><p><strong>0</strong>: disabled (default).</p>
     * </li>
     * <li><p><strong>1</strong>: enabled.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("XffStatus")
    public Integer xffStatus;

    public static CreateDefenseResourceShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDefenseResourceShrinkRequest self = new CreateDefenseResourceShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateDefenseResourceShrinkRequest setCustomHeadersShrink(String customHeadersShrink) {
        this.customHeadersShrink = customHeadersShrink;
        return this;
    }
    public String getCustomHeadersShrink() {
        return this.customHeadersShrink;
    }

    public CreateDefenseResourceShrinkRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateDefenseResourceShrinkRequest setDetail(String detail) {
        this.detail = detail;
        return this;
    }
    public String getDetail() {
        return this.detail;
    }

    public CreateDefenseResourceShrinkRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public CreateDefenseResourceShrinkRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public CreateDefenseResourceShrinkRequest setOwnerUserId(String ownerUserId) {
        this.ownerUserId = ownerUserId;
        return this;
    }
    public String getOwnerUserId() {
        return this.ownerUserId;
    }

    public CreateDefenseResourceShrinkRequest setPattern(String pattern) {
        this.pattern = pattern;
        return this;
    }
    public String getPattern() {
        return this.pattern;
    }

    public CreateDefenseResourceShrinkRequest setProduct(String product) {
        this.product = product;
        return this;
    }
    public String getProduct() {
        return this.product;
    }

    public CreateDefenseResourceShrinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateDefenseResourceShrinkRequest setResource(String resource) {
        this.resource = resource;
        return this;
    }
    public String getResource() {
        return this.resource;
    }

    public CreateDefenseResourceShrinkRequest setResourceGroup(String resourceGroup) {
        this.resourceGroup = resourceGroup;
        return this;
    }
    public String getResourceGroup() {
        return this.resourceGroup;
    }

    public CreateDefenseResourceShrinkRequest setResourceManagerResourceGroupId(String resourceManagerResourceGroupId) {
        this.resourceManagerResourceGroupId = resourceManagerResourceGroupId;
        return this;
    }
    public String getResourceManagerResourceGroupId() {
        return this.resourceManagerResourceGroupId;
    }

    public CreateDefenseResourceShrinkRequest setResourceOrigin(String resourceOrigin) {
        this.resourceOrigin = resourceOrigin;
        return this;
    }
    public String getResourceOrigin() {
        return this.resourceOrigin;
    }

    public CreateDefenseResourceShrinkRequest setTag(java.util.List<CreateDefenseResourceShrinkRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<CreateDefenseResourceShrinkRequestTag> getTag() {
        return this.tag;
    }

    public CreateDefenseResourceShrinkRequest setXffStatus(Integer xffStatus) {
        this.xffStatus = xffStatus;
        return this;
    }
    public Integer getXffStatus() {
        return this.xffStatus;
    }

    public static class CreateDefenseResourceShrinkRequestTag extends TeaModel {
        /**
         * <p>The tag key.</p>
         * 
         * <strong>example:</strong>
         * <p>demoTagKey</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value.</p>
         * 
         * <strong>example:</strong>
         * <p>TagValue1</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateDefenseResourceShrinkRequestTag build(java.util.Map<String, ?> map) throws Exception {
            CreateDefenseResourceShrinkRequestTag self = new CreateDefenseResourceShrinkRequestTag();
            return TeaModel.build(map, self);
        }

        public CreateDefenseResourceShrinkRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateDefenseResourceShrinkRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
