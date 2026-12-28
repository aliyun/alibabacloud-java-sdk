// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifySearchConditionRequest extends TeaModel {
    /**
     * <p>The filter conditions. This parameter is in JSON format. Pay attention to the case sensitivity when you specify this parameter. This parameter contains the following fields:</p>
     * <ul>
     * <li><p><strong>filterParams</strong>: the filter parameters. This parameter is in JSON format and contains the following fields:</p>
     * <ul>
     * <li><p><strong>label</strong>: the display name for search in the console.</p>
     * </li>
     * <li><p><strong>value</strong>: the filter parameter conditions. This parameter is in JSON format and contains the following fields:</p>
     * <ul>
     * <li><strong>name</strong>: the field of the filter condition. For more information about the valid values of this field, see the description.</li>
     * <li><strong>value</strong>: the value of the filter condition field.</li>
     * </ul>
     * </li>
     * </ul>
     * </li>
     * <li><p><strong>LogicalExp</strong>: the logical relationship between multiple filter conditions. Valid values:</p>
     * <ul>
     * <li><strong>OR</strong>: OR</li>
     * <li><strong>AND</strong>: AND<blockquote>
     * <p>Valid values of <strong>name</strong>:</p>
     * <ul>
     * <li>If <strong>Type</strong> is set to <strong>ecs</strong>, you can call the <a href="~~DescribeCriteria~~">DescribeCriteria</a> operation to query the supported search conditions.</li>
     * <li>If <strong>Type</strong> is set to <strong>cloud_product</strong>, you can call the <a href="~~GetCloudAssetCriteria~~">GetCloudAssetCriteria</a> operation to query the supported search conditions.</li>
     * </ul>
     * </blockquote>
     * </li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;filterParams&quot;: [
     *         {
     *             &quot;label&quot;: &quot;UUID：xxx&quot;,
     *             &quot;value&quot;: &quot;{&quot;name&quot;:&quot;uuidList&quot;,&quot;value&quot;:&quot;xxx&quot;}&quot;
     *         }
     *     ],
     *     &quot;LogicalExp&quot;: &quot;OR&quot;
     * }</p>
     */
    @NameInMap("FilterConditions")
    public String filterConditions;

    /**
     * <p>The name of the common filter condition.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The ID of the member accounts in the resource folder. The member accounts are Alibaba Cloud accounts.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The source IP address of the request. You do not need to specify this parameter because the system automatically obtains it.</p>
     * 
     * <strong>example:</strong>
     * <p>27.223.XX.XX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    /**
     * <p>The asset type. Default value: <strong>ecs</strong>. Valid values:</p>
     * <ul>
     * <li><strong>ecs</strong>: server assets</li>
     * <li><strong>cloud_product</strong>: cloud services</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ecs</p>
     */
    @NameInMap("Type")
    public String type;

    public static ModifySearchConditionRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifySearchConditionRequest self = new ModifySearchConditionRequest();
        return TeaModel.build(map, self);
    }

    public ModifySearchConditionRequest setFilterConditions(String filterConditions) {
        this.filterConditions = filterConditions;
        return this;
    }
    public String getFilterConditions() {
        return this.filterConditions;
    }

    public ModifySearchConditionRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ModifySearchConditionRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ModifySearchConditionRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

    public ModifySearchConditionRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
